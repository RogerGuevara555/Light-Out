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
		while (true) {
			String b = makePrintableBoard(board);
			System.out.println("\n"+ b);
			System.out.print("\n > ");
			int[] lastPlay = getUsrIn();
			board = play(board, lastPlay);
		}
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
}
