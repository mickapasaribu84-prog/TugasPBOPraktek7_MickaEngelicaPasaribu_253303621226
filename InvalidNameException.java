package TugasPBO_Praktek7;

public class InvalidNameException extends Exception {
    public InvalidNameException(String message) {
        super(message); // Memanggil super agar pesan error tersimpan
    }
}