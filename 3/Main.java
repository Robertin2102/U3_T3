public class Main {
    public static void main(String[] args) {
        BinarySearchTree tree = new BinarySearchTree();
        int[] numb= {10,9,11,12,2,4};
        for(int i: numb){
            tree.insert(i);
        }
        System.out.println("Imprimiendo");
        tree.printInOrder();
    }
}