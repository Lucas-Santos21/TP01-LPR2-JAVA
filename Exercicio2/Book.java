public class Book {

    private String name;
    private Author[] authors;
    private double price;
    private int qty = 0;

    public Book(String name, Author[] authors, double price){

        this.name = name;
        this.authors = authors;
        setPrice(price);

    }

    public Book(String name, Author[] authors, double price, int qty){

        this.name = name;
        this.authors = authors;
        setPrice(price);
        setQty(qty);

    }

    public String getName(){

        return this.name;

    }

    public Author[] getAuthors(){

        return this.authors;

    }

    public double getPrice(){

        return this.price;

    }

    public int getQty(){

        return this.qty;

    }

    public void setPrice(double price){

        this.price = price;

    }

    public void setQty(int qty){

        this.qty = qty;

    }

    @Override
    public String toString(){

        String autoresStr = "";

        for(int i = 0; i < authors.length; i++){

            autoresStr += authors[i].toString();

            if(i < authors.length - 1){
                autoresStr += ",";
                
            }

        }

        return "Book[name=" + getName() + ",authors={" + autoresStr + "},price=" + getPrice() + ",qty=" + getQty() + "]";

    }

    public String getAuthorNames(){

        String nomes = "";

        for(int i = 0; i < authors.length; i++){
            
            nomes += authors[i].getName();

            if(i < authors.length - 1) {
                
                nomes += ",";

            }

        }

        return nomes;

    }

}
