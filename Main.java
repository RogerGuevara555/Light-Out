import java.util.Scanner;

public class Main {

	static final char luz = 'x';
	static final char shadow = ' ';
	static boolean[][] board = new boolean[5][5];
	

	public static void main (String[] args) {
		run(board);
	}


	static void run (boolean[][] iBoard) {
		boolean[][] board = iBoard.clone();
		clearScreen();
		System.out.println("\nJuega poniendo las coordenadas separadas por espacio\n(ej. '2 3')");
		while (true) {
			String b = makePrintableBoard(board);
			System.out.println("\n"+ b);
			System.out.print("\n > ");
			int[] usrPlay = getUsrIn();
			clearScreen();
			if (validIn(usrPlay, board)) board = play(board, usrPlay);
			else System.out.print("Entrada fuera de rango");
		}
	}

	public static void clearScreen() {  
	    System.out.print("\033[H\033[2J");
    	System.out.flush();
	}

	static String makePrintableBoard (boolean[][] b) {
		int y = b.length;
		int x = b[0].length;
		String pBoard = "    ";

		for (int i = 1; i <= x; i++) 
			pBoard += String.format("|%d|", i);
		pBoard += "\n";
		for (int iy = 0; iy < y; iy++) {
			String row = String.format("|%d| ", iy+1);
			for (int ix = 0; ix < x; ix++) {
				char slot;
				if (b[iy][ix]) slot = luz;
				else 		   slot = shadow;
				row += String.format("[%c]", slot);
			}
			pBoard += row + "\n";
		}

		return pBoard;
	}

	static int[] getUsrIn () {
		Scanner sc = new Scanner(System.in);
		int xIn = sc.nextInt();
		int yIn = sc.nextInt();
		return new int[] {yIn, xIn};
	}

	static boolean[][] play (boolean[][] b, int[] coord) {
		int y = coord[0]-1;
		int x = coord[1]-1;
		boolean[][] newBoard = b.clone();
		                    newBoard[y][x]   ^= true;
		if (y+1 < b.length) newBoard[y+1][x] ^= true;
		if (x+1 < b.length) newBoard[y][x+1] ^= true;
		if (y-1 >= 0)       newBoard[y-1][x] ^= true;
		if (x-1 >= 0)       newBoard[y][x-1] ^= true;
		return newBoard;
	}

	static boolean validIn (int[] in, boolean[][] b) {
		int y = in[0];
		int x = in[1];
		int ylen = b.length;
		int xlen = b[0].length;
		boolean conditionY = y > 0 && y <= ylen;
		boolean conditionX = x > 0 && x <= xlen;
		return conditionY && conditionX;
	}
}
