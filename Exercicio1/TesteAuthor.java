public class TesteAuthor{
	
	public static void main (String [] args){
		
		System.out.println();
		Author author = new Author("Lucas", "Kaueh@gmail.com", 'm');
		
		System.out.println ("Autor: " + author.toString());
		
		System.out.println("Nome:" + author.getName());
		System.out.println("Email: " + author.getEmail());
		System.out.println("Genero: " + author.getGender());
		
		author.setEmail("Lucas@gmail.com");
		System.out.println ("Email modificado com setter: " + author.getEmail());
		System.out.println ("Autor: " + author.toString());
		
	}
}