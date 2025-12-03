import java.sql.Connection;
import java.sql.Statement;

public class setupDatabase {
    public static void main(String[] args) {
        try (Connection conn = Koneksi.getConnection();
            Statement stmt = conn.createStatement()) {

            String sqlAdmin = """
                CREATE TABLE IF NOT EXISTS Admin (
                    id_admin INT PRIMARY KEY AUTO_INCREMENT,
                    nama_admin VARCHAR(20) NOT NULL,
                    password VARCHAR(100) NOT NULL,
                    status ENUM('aktif', 'nonaktif') not null default 'aktif',
                    tanggal_dibuat DATETIME not null default CURRENT_TIMESTAMP
                )
            """;
            stmt.execute(sqlAdmin);
            System.out.println("Tabel Admin berhasil dibuat!");

            String sqlLog_Aktivitas = """
                CREATE TABLE IF NOT EXISTS Log_Aktivitas (
                    id_log BIGINT PRIMARY KEY AUTO_INCREMENT,
                    id_admin INT,
                    waktu DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
                    tipe_aksi VARCHAR(100) NOT NULL,
                    tabel_terdampak VARCHAR(100),
                    detail TEXT,
                    FOREIGN KEY (id_admin) REFERENCES Admin(id_admin)
                )
            """;
            stmt.execute(sqlLog_Aktivitas);
            System.out.println("Tabel Log_Aktivitas berhasil dibuat!");

            String sqlHotel = """
                CREATE TABLE IF NOT EXISTS Hotel (
                    id_hotel INT PRIMARY KEY AUTO_INCREMENT,
                    nama VARCHAR(255) NOT NULL,
                    alamat TEXT,
                    kota VARCHAR(100),
                    deskripsi TEXT,
                    rating DECIMAL(2,1)
                )
            """;
            stmt.execute(sqlHotel);
            System.out.println("Tabel Hotel berhasil dibuat!");

            String sqlTipe_Kamar = """
                CREATE TABLE IF NOT EXISTS Tipe_Kamar (
                    id_tipe INT PRIMARY KEY AUTO_INCREMENT,
                    nama_tipe VARCHAR(100) NOT NULL,
                    deskripsi TEXT,
                    kapasitas INT NOT NULL
                )
            """;
            stmt.execute(sqlTipe_Kamar);
            System.out.println("Tabel Tipe_Kamar berhasil dibuat!");

            String sqlKamar = """
                CREATE TABLE IF NOT EXISTS Kamar (
                    id_kamar INT PRIMARY KEY AUTO_INCREMENT,
                    id_hotel INT NOT NULL,
                    nomor_kamar VARCHAR(10) NOT NULL,
                    id_tipe INT NOT NULL,
                    harga_dasar DECIMAL(10,2) NOT NULL,
                    status ENUM('Tersedia', 'Terisi', 'Perawatan') NOT NULL DEFAULT 'Tersedia',
                    FOREIGN KEY (id_hotel) REFERENCES Hotel(id_hotel),
                    FOREIGN KEY (id_tipe) REFERENCES Tipe_Kamar(id_tipe)
                )
            """;
            stmt.execute(sqlKamar);
            System.out.println("Tabel Kamar berhasil dibuat!");

            String sqlPelanggan = """
                CREATE TABLE IF NOT EXISTS Pelanggan (
                    id_pelanggan INT PRIMARY KEY AUTO_INCREMENT,
                    nama_depan VARCHAR(100) NOT NULL,
                    nama_belakang VARCHAR(100),
                    email VARCHAR(255) UNIQUE NOT NULL,
                    telepon VARCHAR(20),
                    kata_sandi VARCHAR(255) NOT NULL
                )
            """;
            stmt.execute(sqlPelanggan);
            System.out.println("Tabel Pelanggan berhasil dibuat!");

            String sqlReservasi = """
                CREATE TABLE IF NOT EXISTS Reservasi (
                    id_reservasi INT PRIMARY KEY AUTO_INCREMENT,
                    id_kamar INT NOT NULL,
                    id_pelanggan INT NOT NULL,
                    tanggal_checkin DATE NOT NULL,
                    tanggal_checkout DATE NOT NULL,
                    total_harga DECIMAL(10,2) NOT NULL,
                    status_reservasi ENUM('Dikonfirmasi', 'Tertunda', 'Dibatalkan', 'Selesai') NOT NULL DEFAULT 'Tertunda',
                    tanggal_reservasi DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
                    FOREIGN KEY (id_kamar) REFERENCES Kamar(id_kamar),
                    FOREIGN KEY (id_pelanggan) REFERENCES Pelanggan(id_pelanggan)
                )
            """;
            stmt.execute(sqlReservasi);
            System.out.println("Tabel Reservasi berhasil dibuat!");

        } catch (Exception e) {
        e.printStackTrace();
        }
    }
}
