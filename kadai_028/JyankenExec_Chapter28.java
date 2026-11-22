package kadai_28;

import java.util.Scanner;

public class JyankenExec_Chapter28 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Jyanken_Chapter28 game = new Jyanken_Chapter28();
		
		System.out.println("自分のじゃんけんの手を入力しましょう");
		System.out.println("グーはrockのrを入力しましょう");
		System.out.println("チョキはscissorsのsを入力しましょう");
		System.out.println("パーはpaperのpを入力しましょう");
		
		game.playGame();
	}

}
