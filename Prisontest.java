public class Prisontest {
    
    public static void main(String[] args) {
        // Inisialisasi dua prisoner sesuai instruksi
        Prisoner bubba = new Prisoner("Bubba", 2.08, 4);   // 6'10" ≈ 2,08 m
        Prisoner twitch = new Prisoner("Twitch", 1.73, 3); // 5'8"  ≈ 1,73 m

        // Cetak properti keduanya
        System.out.println("== Data Prisoners ==");
        bubba.printInfo();
        System.out.println();
        twitch.printInfo();
    }
}

// Kelas Prisoner berdasarkan deskripsi pada slide
class Prisoner {
    String name;
    double heightMeters;
    int sentenceYears;

    Prisoner(String name, double heightMeters, int sentenceYears) {
        this.name = name;
        this.heightMeters = heightMeters;
        this.sentenceYears = sentenceYears;
    }

    void printInfo() {
        System.out.println("Name     : " + name);
        System.out.printf ("Height   : %.2f m%n", heightMeters);
        System.out.println("Sentence : " + sentenceYears + " years");
    }
}

    

