
public class TicTacToe {

	public static void main(String[] args) {
		char [][] board = { 
				{ ' ', '|', ' ', '|', ' ' }, 
				{ '–', '+', '–', '+', '–'}, 
				{ ' ', '|', ' ', '|', ' ' }, 
				{ '–', '+', '–', '+', '–'}, 
				{ ' ', '|', ' ', '|', ' ' } 
				};
		
		System.out.println("Will you like to play Tic-Tac-Toe?");
		
		boardPrint(board);
		
	}
	
	public static void boardPrint( char[][] a) {
		for (int i = 0; i < 5; i++) {
			
			for (int j = 0; j < 5; j++) {
				System.out.print(a[i][j]);
			}
			System.out.println();
		}
	}
	

}
