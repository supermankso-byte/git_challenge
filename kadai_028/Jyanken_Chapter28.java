package kadai_28;

import java.util.Scanner;
import java.util.HashMap;

public class Jyanken_Chapter28 {

	public String getMyChoice() {
		Scanner sc = new Scanner(System.in);
		
		while (true) {
			String choice = sc.next();
			
			if(choice.equals("r") || choice.equals("s") || choice.equals("p")) {
				return choice;
			} else {
				System.out.println("入力した文字が違います。『r,s,p』のなかで一つを選んでください。");
			}
			
		}
	}
	
	public String getRandom() {
		String[] cup = {"r", "s", "p"};
		int random = (int) Math.floor(Math.random()*3);
		return cup[random];
	}
	
	public void playGame () {
		HashMap<String, String> pGame = new HashMap<> ();
		pGame.put("r", "グー");
		pGame.put("s", "チョキ");
		pGame.put("p", "パー");
		
	  while (true) {
		String choice = getMyChoice();
		String random = getRandom ();
	    
		System.out.println("自分の手は"+choice +",対戦相手の手は"+random);
		
		if (choice.equals(random)) {
			System.out.println("あいこです");
			System.out.println("もう一回お願いします。");
			
		} else if (   choice.equals("r")&&random.equals("s") 
				   || choice.equals("s")&&random.equals("p")
				   || choice.equals("p")&&random.equals("r")) {
			System.out.println("自分の勝ちです");
			break;
		} else {
			System.out.println("自分の負けです");
			break;
		}
	}
	}
	
}
