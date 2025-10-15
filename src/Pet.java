
public class Pet {
	String name;
	int age;
	String type;
	
	public Pet() {
		name = "未設定";
		age = 0;
		type = "不明";
		System.out.println("新しいペットを登録しました（未設定）");
	}
	
	public Pet(String n) {
		name = n;
		age = 0;
		type = "不明";
	}
	
	public Pet(String n,int a) {
		name = n;
		age = a;
		type = "不明";
	}
	
	public Pet(String n,int a,String t) {
		name = n;
		age = a;
		type = t;
	}
	
	public void showInfo() {
		System.out.println(type + "の" + name + ":" + age + "歳");
	}
}
