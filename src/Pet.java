
public class Pet {

	String name;
	int age;
	String type;
	
	Pet(String n){
		name = n;
		age = 0;
		type = "不明";
	}
	
	Pet(){
		name = "未設定";
		age = 0;
		type = "不明";
		System.out.println("新しいペットを登録しました（未設定）");
	}
	
	void showInfo() {
		System.out.println(type + "の" + name + ":" + age + "歳");
	}
}
