public class Main {

    public static void main(String[] args) {

        Notebook notebook = new Notebook.Builder(
                "Intel i7",
                "16GB",
                "512GB SSD"
        )
                .placaDeVideo("RTX 3050")
                .sistemaOperacional("Windows 11")
                .build();

        System.out.println("=== CONFIGURAÇÃO DO NOTEBOOK ===");
        System.out.println(notebook);
        System.out.println("===============================");
    }
}