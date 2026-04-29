package TugasPBO_Praktek7;

public class Main {
    public static void main(String[] args) {
        StudentRegistration regis = new StudentRegistration();

        // Data untuk diuji coba
        String[] namaMhs = {"Micka Engelica", "", "Budi"};
        int[] umurMhs = {19, 20, 12};

        for (int i = 0; i < 3; i++) {
            try {
                // Memanggil method register
                regis.register(namaMhs[i], umurMhs[i]);
            } catch (InvalidNameException e) {
                // Blok Catch 1: Spesifik untuk Nama
                System.err.println("Error Nama: " + e.getMessage());
            } catch (InvalidAgeException e) {
                // Blok Catch 2: Spesifik untuk Umur
                System.err.println("Error Umur: " + e.getMessage());
            }
        }
    }
}