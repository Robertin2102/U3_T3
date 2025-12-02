public class BinarySearchTree {
    private Node root;//Raiz del arbol BST
    //==================================
    //Metodo publico para insertar/
    //==================================

    public void insert(int value) {
        //Invocacion recursiva para saber en donde se coloca el nuevo nodo
        root = insertRecursive(root, value);

    }
    private Node insertRecursive(Node current, int valor) {

        //Caso base, cuando current sea null, entonces aqui se crea un nuevo nodo
        if(current == null) {
            return new Node(valor);
        }
        //si el valor a insertar es menor que el valor actual, entonces vamos al subarbol izquierdo
        if(valor < current.value) {
            current.left = insertRecursive(current.left, valor);
        }
        //Si el valor a insertar es mayor que el valor actual, entonces vamos al subarbol derecho
        else if(valor > current.value) {
            current.right = insertRecursive(current.right, valor);
        }

        //Cuando los valores son iguales no se hace nada
        return current;
    }

    public void printInOrder(){
        printInOrderRecursive(root);

    }
    private void printInOrderRecursive(Node current){
        if(current != null){
            //Recorrer la parte de la izquierda
            printInOrderRecursive(current.left);
            System.out.println(current.value);
            printInOrderRecursive(current.right);

        }
    }
}