package treinoCp;

public class Livro {
	
	private String titulo;
	private String autor;
	private double desconto;
	private double preco;
	
	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public double getDesconto() {
		return desconto;
	}

	public void setDesconto(double desconto) {
		this.desconto = desconto;
	}

	public double getPreco() {
		return preco;
	}

	public void setPreco(double preco) {
		this.preco = preco;
	}

	
	public Livro(String titulo, String autor, double desconto, double preco) {
		super();
		this.titulo = titulo;
		this.autor = autor;
		this.desconto = desconto;
		this.preco = preco;
	}
	
	public Livro() {
		super();
		this.titulo = "";
		this.autor = "";
		this.desconto = 0;
		this.preco = 0;
	}	
		public void desconto(double percentual) {
			this.preco = this.preco * percentual;
			System.out.println("O preco do livro" + this.titulo + "com desconto fica:" + this.preco);	
	}
}
