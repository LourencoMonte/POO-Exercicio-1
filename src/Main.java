
public class Main {
    public static void main(String[] args) {
        Produto mouse = new Produto("Mouse", -1, 25);

        System.out.println(mouse.getNome() + " - R$" + mouse.getPreco());
    }
}