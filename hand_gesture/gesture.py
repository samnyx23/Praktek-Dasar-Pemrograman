import cv2
import mediapipe as mp
import time

# ======== 1. KONFIGURASI DATA PERKENALAN (silakan diubah sesuai dirimu) ========
DATA_PERKENALAN = {
    "open_palm": "Halo semuanya! 👋",
    "fist": "Nama saya subhan",
    "one_finger": "Saya dari OKU Timur, Sumatera Selatan",
    "peace": "Hobi saya coding & belajar AI",
    "thumbs_up": "Terima kasih sudah menonton! 🙌",
}

# ======== 2. SETUP MEDIAPIPE HANDS ========
mp_hands = mp.solutions.hands
mp_drawing = mp.solutions.drawing_utils
mp_drawing_styles = mp.solutions.drawing_styles

hands_detector = mp_hands.Hands(
    static_image_mode=False,
    max_num_hands=1,
    min_detection_confidence=0.7,
    min_tracking_confidence=0.6,
)

# Index landmark ujung jari & sendi tengah (untuk cek posisi jari)
TIP_IDS = [4, 8, 12, 16, 20]   # jempol, telunjuk, tengah, manis, kelingking
PIP_IDS = [3, 6, 10, 14, 18]


def hitung_jari(landmarks, label_tangan):
    """
    Mengembalikan list boolean [jempol, telunjuk, tengah, manis, kelingking]
    True artinya jari tersebut terangkat/terbuka.
    """
    jari_terbuka = []

    # --- Jempol: dibandingkan berdasarkan sumbu X (karena arah gerak beda) ---
    if label_tangan == "Right":
        jari_terbuka.append(
            landmarks[TIP_IDS[0]].x < landmarks[PIP_IDS[0]].x
        )
    else:  # Left
        jari_terbuka.append(
            landmarks[TIP_IDS[0]].x > landmarks[PIP_IDS[0]].x
        )

    # --- 4 jari lainnya: dibandingkan berdasarkan sumbu Y ---
    for tip_id, pip_id in zip(TIP_IDS[1:], PIP_IDS[1:]):
        jari_terbuka.append(landmarks[tip_id].y < landmarks[pip_id].y)

    return jari_terbuka


def deteksi_gesture(jari_terbuka):
    """
    Menentukan nama gesture berdasarkan pola jari yang terbuka.
    jari_terbuka = [jempol, telunjuk, tengah, manis, kelingking]
    """
    jumlah_terbuka = sum(jari_terbuka)
    jempol, telunjuk, tengah, manis, kelingking = jari_terbuka

    if jumlah_terbuka == 5:
        return "open_palm"
    if jumlah_terbuka == 0:
        return "fist"
    if telunjuk and not tengah and not manis and not kelingking and not jempol:
        return "one_finger"
    if telunjuk and tengah and not manis and not kelingking and not jempol:
        return "peace"
    if jempol and not telunjuk and not tengah and not manis and not kelingking:
        return "thumbs_up"

    return None


def main():
    cap = cv2.VideoCapture(0)  # 0 = kamera default/laptop

    if not cap.isOpened():
        print("Tidak bisa mengakses kamera. Pastikan webcam tersambung.")
        return

    pesan_aktif = ""
    gesture_terakhir = None
    waktu_ganti_pesan = 0

    print("Program berjalan. Tekan 'q' pada jendela kamera untuk keluar.")

    while True:
        sukses, frame = cap.read()
        if not sukses:
            print("Gagal membaca frame dari kamera.")
            break

        # Kamera di-flip biar seperti cermin (lebih natural buat user)
        frame = cv2.flip(frame, 1)
        frame_rgb = cv2.cvtColor(frame, cv2.COLOR_BGR2RGB)

        hasil = hands_detector.process(frame_rgb)

        gesture_saat_ini = None

        if hasil.multi_hand_landmarks and hasil.multi_handedness:
            for hand_landmarks, handedness in zip(
                hasil.multi_hand_landmarks, hasil.multi_handedness
            ):
                label_tangan = handedness.classification[0].label  # "Left"/"Right"

                mp_drawing.draw_landmarks(
                    frame,
                    hand_landmarks,
                    mp_hands.HAND_CONNECTIONS,
                    mp_drawing_styles.get_default_hand_landmarks_style(),
                    mp_drawing_styles.get_default_hand_connections_style(),
                )

                jari_terbuka = hitung_jari(hand_landmarks.landmark, label_tangan)
                gesture_saat_ini = deteksi_gesture(jari_terbuka)

        # Update pesan hanya kalau gesture berubah (biar teks tidak "kedip-kedip")
        if gesture_saat_ini and gesture_saat_ini != gesture_terakhir:
            pesan_aktif = DATA_PERKENALAN.get(gesture_saat_ini, "")
            gesture_terakhir = gesture_saat_ini
            waktu_ganti_pesan = time.time()

        # Kalau tidak ada tangan terdeteksi cukup lama, kosongkan status gesture
        if not gesture_saat_ini:
            gesture_terakhir = None

        # ======== Tampilkan UI teks di frame ========
        tinggi, lebar, _ = frame.shape
        overlay = frame.copy()
        cv2.rectangle(overlay, (0, tinggi - 90), (lebar, tinggi), (0, 0, 0), -1)
        frame = cv2.addWeighted(overlay, 0.6, frame, 0.4, 0)

        cv2.putText(
            frame,
            pesan_aktif if pesan_aktif else "Tunjukkan gesture tanganmu...",
            (20, tinggi - 40),
            cv2.FONT_HERSHEY_SIMPLEX,
            0.9,
            (255, 255, 255),
            2,
            cv2.LINE_AA,
        )
        cv2.putText(
            frame,
            "Tekan 'q' untuk keluar",
            (20, 30),
            cv2.FONT_HERSHEY_SIMPLEX,
            0.6,
            (0, 255, 255),
            2,
            cv2.LINE_AA,
        )

        cv2.imshow("Perkenalan Hand Gesture", frame)

        if cv2.waitKey(1) & 0xFF == ord("q"):
            break

    cap.release()
    cv2.destroyAllWindows()


if __name__ == "__main__":
    main()