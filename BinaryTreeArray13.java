public class BinaryTreeArray13 {

    Mahasiswa13[] dataMahasiswa;
    int idxLast;

    public BinaryTreeArray13() {
        dataMahasiswa = new Mahasiswa13[20];
        idxLast = -1;
    }

    // ======================
    // TUGAS 4
    // ADD
    // ======================

    public void add(Mahasiswa13 data) {

        idxLast++;

        if (idxLast < dataMahasiswa.length) {
            dataMahasiswa[idxLast] = data;
        }
    }

    // ======================
    // INORDER
    // ======================

    public void traverseInOrder(int idxStart) {

        if (idxStart <= idxLast &&
                dataMahasiswa[idxStart] != null) {

            traverseInOrder(2 * idxStart + 1);

            dataMahasiswa[idxStart].tampilInformasi();

            traverseInOrder(2 * idxStart + 2);
        }
    }

    // ======================
    // TUGAS 4
    // PREORDER
    // ======================

    public void traversePreOrder(int idxStart) {

        if (idxStart <= idxLast &&
                dataMahasiswa[idxStart] != null) {

            dataMahasiswa[idxStart].tampilInformasi();

            traversePreOrder(2 * idxStart + 1);

            traversePreOrder(2 * idxStart + 2);
        }
    }
}