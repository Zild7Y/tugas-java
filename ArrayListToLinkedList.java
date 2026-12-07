
import java.util.LinkedList; // Menggunakan LinkedList (fungsi yg berubah)

public class ArrayListToLinkedList {
    public static void main(String[] args) {

        // Membuat LinkedList untuk menyimpan nama mahasiswa (fungsi yg berubah)
        LinkedList<String> students = new LinkedList<String>();

        // Menambahkan data mahasiswa
        students.add("Arwa");
        students.add("Maryam");
        students.add("Yusuf");
        students.add("Joseph");
        students.add("Neva");

        // Mengambil data pada index ke-2
        System.out.print(students.get(2));

        // Menghitung jumlah data
        System.out.print(students.size());

        // Menampilkan semua data mahasiswa
        for (String name : students) {
            System.out.println(name);
        }

        // Menghapus data pada index ke-3 (Joseph)
        students.remove(3);

        // Menampilkan data setelah Joseph dihapus
        for (String name : students) {
            System.out.println(name);
        }

        // Mengubah data index ke-3 menjadi Dalia
        students.set(3, "Dalia");

        // Menampilkan data setelah diubah
        for (String name : students) {
            System.out.println(name);
        }

        // Menghapus semua data
        students.clear();

        // Menampilkan jumlah data setelah dihapus (hasilnya 0)
        System.out.println(students.size());
    }
}
//kapan menggunakan ArrayList dan LinkedList 

//ArrayList lebih cocok digunakan ketika program sering mengambil atau membaca data berdasarkan 
//indeks karena proses pencarian datanya lebih cepat

//LinkedList lebih cocok digunakan ketika program sering menambahkan atau menghapus data di bagian 
//awal atau tengah, terutama jika posisi node sudah diketahui