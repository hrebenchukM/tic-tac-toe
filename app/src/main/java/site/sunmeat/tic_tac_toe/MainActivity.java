package site.sunmeat.tic_tac_toe;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;


//WindowsApp Winforms MVP
public class MainActivity extends AppCompatActivity {

    Button[] buttons = new Button[9];
    int[] board = new int[9]; // 0 пусто, 1 = X, 2 = O
    boolean gameOver = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        buttons[0] = findViewById(R.id.button1);
        buttons[1] = findViewById(R.id.button2);
        buttons[2] = findViewById(R.id.button3);
        buttons[3] = findViewById(R.id.button4);
        buttons[4] = findViewById(R.id.button5);
        buttons[5] = findViewById(R.id.button6);
        buttons[6] = findViewById(R.id.button7);
        buttons[7] = findViewById(R.id.button8);
        buttons[8] = findViewById(R.id.button9);

        for (int i = 0; i < 9; i++) {
            final int index = i;
            buttons[i].setOnClickListener(v -> playerMove(index));
        }

        findViewById(R.id.buttonReStart).setOnClickListener(v -> restartGame());
        restartGame();
    }

    private void playerMove(int index) {
        if (gameOver) return;
        if (board[index] != 0) return;

        board[index] = 1; // игрок = X
        buttons[index].setText("X");

        if (checkWin(1)) {
            gameOver = true;
            showMessage("Ви виграли!");
            return;
        }

        if (isBoardFull()) {
            gameOver = true;
            showMessage("Нічия!");
            return;
        }

        computerMove();
    }

    private void computerMove() {
        int pos;
        do {
            pos = (int) (Math.random() * 9);
        } while (board[pos] != 0);

        board[pos] = 2; //O (компьютер)
        buttons[pos].setText("O");

        if (checkWin(2)) {
            gameOver = true;
            showMessage("Комп'ютер переміг!");
            return;
        }

        if (isBoardFull()) {
            gameOver = true;
            showMessage("Нічия!");
        }
    }

    private boolean checkWin(int p) {
        int[][] wins = {
                {0,1,2},{3,4,5},{6,7,8},
                {0,3,6},{1,4,7},{2,5,8},
                {0,4,8},{2,4,6}
        };

        for (int[] w : wins) {
            if (board[w[0]] == p && board[w[1]] == p && board[w[2]] == p)
                return true;
        }
        return false;
    }

    private boolean isBoardFull() {
        for (int i : board) if (i == 0) return false;
        return true;
    }

    private void restartGame() {
        for (int i = 0; i < 9; i++) {
            board[i] = 0;
            buttons[i].setText("");
        }
        gameOver = false;
    }

    private void showMessage(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }
}
