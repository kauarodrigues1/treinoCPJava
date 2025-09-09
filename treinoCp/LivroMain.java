package treinoCp;

public class LivroMain {

	public static void main(String[] args) {
		Livro l1 = new Livro("The one thing", "kaua", 0, 100);
		l1.desconto(.99);
		System.out.println(l1.getAutor());
	}

}
