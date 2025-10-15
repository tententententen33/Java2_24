
public class PetApp {

	public static void main(String[] args) {
		
		Pet pet0 = new Pet();
		Pet pet1 = new Pet("ポチ");
		Pet pet2 = new Pet("ミケ");
		Pet pet3 = new Pet("ハナ",3);
		Pet pet4 = new Pet("モモ",2,"うさぎ");

		pet0.showInfo();
		pet1.showInfo();
		pet2.showInfo();
		pet3.showInfo();
		pet4.showInfo();
	}

}
