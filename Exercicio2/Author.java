

public class Author
{
	private String name;
	private String email;
	private char gender;
	
	public Author(String name, String email, char gender)
	{
		this.name = name;
		setEmail(email);

		char genero = Character.toLowerCase(gender);

		if(genero == 'm' || genero == 'f')
		{
			this.gender = gender;
		}
		else
		{
			System.out.println();
			System.out.println("O genero passado nao e valido, digite 'm' para masculino ou 'f' para feminino");
			System.out.println();  
			throw new IllegalArgumentException("Genero invalido.");			
		}		
	}
	
	public String getName()
	{
		return this.name;
	}
	
	public String getEmail()
	{
		return this.email;
	}
	
	public void setEmail(String email)
	{
		this.email = email;
	}
	
	public char getGender()
	{
		return this.gender;
	}
	
	@Override
	public String toString()
	{
		String retorno = "Author[name = " + getName() + ", email = " + getEmail() + ", gender = " + getGender() +"]";
		
		return retorno;
	}
}