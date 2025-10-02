package library.entity;


	import jakarta.persistence.Entity;
	import jakarta.persistence.GeneratedValue;
	import jakarta.persistence.GenerationType;
	import jakarta.persistence.Id;


	@Entity
	public class Library {
		
		@Id
		@GeneratedValue(strategy = GenerationType.SEQUENCE)
		private int id;
		private String title;
		private String author;
		private String isbn;
		private int avaCopy;
		public int getId() {
			return id;
		}
		public void setId(int id) {
			this.id = id;
		}
		public String getTitle() {
			return title;
		}
		public void setTitle(String title) {
			this.title = title;
		}
		public String getAuthor() {
			return author;
		}
		public void setAuthor(String author) {
			this.author = author;
		}
		public String getIsbn() {
			return isbn;
		}
		public void setIsbn(String isbn) {
			this.isbn = isbn;
		}
		public int getAvaCopy() {
			return avaCopy;
		}
		public void setAvaCopy(int avaCopy) {
			this.avaCopy = avaCopy;
		}
		@Override
		public String toString() {
			return "Library [id=" + id + ", title=" + title + ", author=" + author + ", isbn=" + isbn + ", avaCopy="
					+ avaCopy + "]";
		}
		
		

}
