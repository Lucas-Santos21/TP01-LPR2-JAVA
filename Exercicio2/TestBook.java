public class TestBook {

    public static void main(String[] args){

         Author[] authors = new Author[2];
        authors[0] = new Author("Autor 01", "autor01@somewhere.com.br", 'm');
        authors[1] = new Author("Autor 02", "autor02@nowhere.com.br", 'm');

        // Criando a instância de Book
        Book testeBook = new Book("Java for Dummy", authors, 19.99, 99);

        // Imprimindo a representação completa do Book (toString)
        System.out.println();
        System.out.println("Informacoes do Livro: ");
        System.out.println();
        System.out.println(testeBook);
        System.out.println();

        // Imprimindo apenas os nomes dos autores
        System.out.println("Nomes dos autores: " + testeBook.getAuthorNames());
        System.out.println();

        // Testando setters
        System.out.println("Novo preco: 29.99");
        System.out.println("Nova quantidade: 120");
        testeBook.setPrice(29.99);
        testeBook.setQty(120);
        System.out.println();

        System.out.println("Depois de modificar preço e quantidade:");
        System.out.println();
        System.out.println(testeBook);

    }
    
}
