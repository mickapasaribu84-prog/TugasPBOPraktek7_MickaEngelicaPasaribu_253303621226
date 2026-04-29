package TugasPBO_Praktek7;

public class StudentRegistration {
    public void register(String nama, int umur) throws InvalidNameException, InvalidAgeException {
        if (nama.isEmpty()) {
            // Meledak karena input nama kosong (Syarat Mutlak!)
            throw new InvalidNameException("Nama tidak boleh kosong!");
        }
        
        if (umur < 16 || umur > 60) {
            // Meledak karena umur tidak memenuhi syarat (Syarat Mutlak!)
            throw new InvalidAgeException("Umur tidak memenuhi syarat Universitas!");
        }
        
        System.out.println("Pendaftaran Mahasiswa " + nama + " Berhasil!");
    }
}