import java.util.Scanner;
public class CheckAlcApp {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		DrinkServiceCheck drinkCheck = new DrinkServiceCheck();
		
		String title = drinkCheck.showTitle();
		System.out.println(title);
		
		System.out.println("生まれた西暦を入力してください");
		int year = scanner.nextInt();
		scanner.nextLine();
		int age = drinkCheck.ageCalc(year);
		System.out.println("今年は" + age + "歳になる年です");
		
		System.out.println("本日、運転しているか回答してください");
		System.out.println("はい(Y)　または　いいえ(N)");
		String driver = scanner.nextLine();
		boolean AlcServe = drinkCheck.lastCheck(age,driver);
		
		if(AlcServe == true) {
			System.out.println("アルコール飲料の提供ができます");
		}else {
			System.out.println("ソフトドリンクのみ提供ができます");
		}
	}
}
