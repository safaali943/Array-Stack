public class Main {
    public static void main(String[] args) {

        // Abuurin stack cusub oo nooca String ah
        ArrayStack<String> myUser = new ArrayStack<>();

        // Ku dar walxo (push)
        myUser.push("Safa");
        myUser.push("Bella");
        myUser.push("Ayaan");
        myUser.pop();

        // Muuji walxaha (display)
        myUser.display();

        // Tijaabi peek (walaxa ugu sarreeya)
        System.out.println("Top element: " + myUser.peek());

        // Tijaabi pop (ka saar walaxa ugu sarreeya)
        System.out.println("Popped element: " + myUser.pop());

        // Dib u muuji walxaha kadib pop
        myUser.display();

        // Cabbirka stack
        System.out.println("Size: " + myUser.size());

        // Tijaabi haddii uu empty yahay
        System.out.println("Is empty? " + myUser.isEmpty());

    }
    }