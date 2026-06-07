public class BinaryTreeMain13 {

    public static void main(String[] args) {

        BinaryTree13 bst = new BinaryTree13();

        bst.addRekursif(new Mahasiswa13(
                "244160121", "Ali", "A", 3.57));

        bst.addRekursif(new Mahasiswa13(
                "244160221", "Badar", "B", 3.85));

        bst.addRekursif(new Mahasiswa13(
                "244160185", "Candra", "C", 3.21));

        bst.addRekursif(new Mahasiswa13(
                "244160220", "Dewi", "B", 3.54));

        bst.addRekursif(new Mahasiswa13(
                "244160131", "Devi", "A", 3.72));

        bst.addRekursif(new Mahasiswa13(
                "244160205", "Ehsan", "D", 3.37));

        bst.addRekursif(new Mahasiswa13(
                "244160170", "Fizi", "B", 3.86));

        System.out.println("=== INORDER ===");
        bst.traverseInOrder(bst.getRoot());

        System.out.println("\n=== MIN IPK ===");
        bst.cariMinIPK();

        System.out.println("\n=== MAX IPK ===");
        bst.cariMaxIPK();

        System.out.println("\n=== IPK > 3.50 ===");
        bst.tampilMahasiswaIPKdiAtas(3.50);
    }
}