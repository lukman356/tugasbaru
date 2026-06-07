public class BinaryTree13 {

    Node13 root;

    public BinaryTree13() {
        root = null;
    }

    public boolean isEmpty() {
        return root == null;
    }

    // ======================
    // ADD ITERATIF
    // ======================
    public void add(Mahasiswa13 data) {
        Node13 newNode = new Node13(data);

        if (isEmpty()) {
            root = newNode;
            return;
        }

        Node13 current = root;
        Node13 parent;

        while (true) {
            parent = current;

            if (data.ipk < current.data.ipk) {
                current = current.left;

                if (current == null) {
                    parent.left = newNode;
                    return;
                }
            } else {
                current = current.right;

                if (current == null) {
                    parent.right = newNode;
                    return;
                }
            }
        }
    }

    // ======================
    // TUGAS 1
    // ADD REKURSIF
    // ======================

    public void addRekursif(Mahasiswa13 data) {
        root = addRekursif(root, data);
    }

    private Node13 addRekursif(Node13 current, Mahasiswa13 data) {

        if (current == null) {
            return new Node13(data);
        }

        if (data.ipk < current.data.ipk) {
            current.left = addRekursif(current.left, data);
        } else {
            current.right = addRekursif(current.right, data);
        }

        return current;
    }

    // ======================
    // INORDER
    // ======================

    public void traverseInOrder(Node13 node) {
        if (node != null) {
            traverseInOrder(node.left);
            node.data.tampilInformasi();
            traverseInOrder(node.right);
        }
    }

    // ======================
    // PREORDER
    // ======================

    public void traversePreOrder(Node13 node) {
        if (node != null) {
            node.data.tampilInformasi();
            traversePreOrder(node.left);
            traversePreOrder(node.right);
        }
    }

    // ======================
    // POSTORDER
    // ======================

    public void traversePostOrder(Node13 node) {
        if (node != null) {
            traversePostOrder(node.left);
            traversePostOrder(node.right);
            node.data.tampilInformasi();
        }
    }

    // ======================
    // FIND
    // ======================

    public boolean find(double ipk) {

        Node13 current = root;

        while (current != null) {

            if (current.data.ipk == ipk) {
                return true;
            }

            if (ipk < current.data.ipk) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        return false;
    }

    // ======================
    // TUGAS 2
    // MIN IPK
    // ======================

    public void cariMinIPK() {

        Node13 current = root;

        while (current.left != null) {
            current = current.left;
        }

        System.out.println("Mahasiswa dengan IPK Minimum");
        current.data.tampilInformasi();
    }

    // ======================
    // TUGAS 2
    // MAX IPK
    // ======================

    public void cariMaxIPK() {

        Node13 current = root;

        while (current.right != null) {
            current = current.right;
        }

        System.out.println("Mahasiswa dengan IPK Maksimum");
        current.data.tampilInformasi();
    }

    // ======================
    // TUGAS 3
    // IPK DI ATAS BATAS
    // ======================

    public void tampilMahasiswaIPKdiAtas(double ipkBatas) {
        tampilMahasiswaIPKdiAtas(root, ipkBatas);
    }

    private void tampilMahasiswaIPKdiAtas(Node13 node, double ipkBatas) {

        if (node != null) {

            tampilMahasiswaIPKdiAtas(node.left, ipkBatas);

            if (node.data.ipk > ipkBatas) {
                node.data.tampilInformasi();
            }

            tampilMahasiswaIPKdiAtas(node.right, ipkBatas);
        }
    }

    public Node13 getRoot() {
        return root;
    }
}