// Class untuk merepresentasikan sebuah Study Session
class StudySession {
    String title;
    int duration; // durasi dalam menit

    // Constructor
    public StudySession(String title, int duration) {
        this.title = title;
        this.duration = duration;
    }

    // Method untuk menampilkan info sesi
    public void showInfo() {
        System.out.println("Belajar: " + title + " (" + duration + " menit)");
    }
}

// Class utama
public class StudyPlanner {
    public static void main(String[] args) {
        // Membuat array of object (isi array berupa objek StudySession)
        StudySession[] sessions = {
            new StudySession("Matematika", 60),
            new StudySession("Fisika", 90),
            new StudySession("Bahasa Inggris", 45)
        };

        // Menampilkan semua sesi dengan Enhanced For Loop
        for (StudySession session : sessions) {
            session.showInfo();
        }
    }
}
