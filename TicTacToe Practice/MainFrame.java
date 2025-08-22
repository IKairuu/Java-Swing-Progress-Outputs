import javax.swing.JFrame ;
import javax.swing.JOptionPane;
import javax.swing.JButton;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Dimension;
import java.awt.GridLayout;

public class MainFrame extends JFrame implements ActionListener {
    JButton buttons[] = new JButton[9] ;
    boolean x_turn = true ;

    MainFrame()
    {
        this.setTitle("Tic-Tac-Toe") ;
        this.setLayout(new GridLayout(3,3)) ;
        this.setSize(new Dimension(200, 200));
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(true);
        add_buttons();
    }

    public void actionPerformed(ActionEvent move)
    {
       for (JButton button : buttons)
       {
            if (button == move.getSource())
            {
                if (x_turn)
                {
                    if (button.getText().equals("X") || button.getText().equals("O"))
                    {
                         JOptionPane.showMessageDialog(null, "Invalid point", "Invalid", JOptionPane.ERROR_MESSAGE);
                    }
                    else
                    {
                        button.setText("X");
                        x_turn = false ;
                    }
                    
                }
                else
                {
                    if (button.getText().equals("X") || button.getText().equals("O"))
                    {
                         JOptionPane.showMessageDialog(null, "Invalid point", "Invalid", JOptionPane.ERROR_MESSAGE);
                    }
                    else
                    {
                        button.setText("O");
                        x_turn = true ;
                    }
                }
                check_winner();
            }
       }
    }

    public void check_winner()
    {
        if ((buttons[0].getText() == "X" && buttons[1].getText() == "X" && buttons[2].getText() == "X") || 
        (buttons[3].getText() == "X" && buttons[4].getText() == "X" && buttons[5].getText() == "X") ||
        (buttons[6].getText() == "X" && buttons[7].getText() == "X" && buttons[8].getText() == "X") || 
        (buttons[0].getText() == "X" && buttons[3].getText() == "X" && buttons[6].getText() == "X") ||
        (buttons[1].getText() == "X" && buttons[4].getText() == "X" && buttons[7].getText() == "X") ||
        (buttons[2].getText() == "X" && buttons[5].getText() == "X" && buttons[8].getText() == "X") ||
        (buttons[0].getText() == "X" && buttons[4].getText() == "X" && buttons[8].getText() == "X") || 
        (buttons[2].getText() == "X" && buttons[4].getText() == "X" && buttons[6].getText() == "X"))
        {
            JOptionPane.showMessageDialog(null, "X Wins", "GAME OVER", JOptionPane.INFORMATION_MESSAGE);
            System.exit(0);
        }
        else if ((buttons[0].getText() == "O" && buttons[1].getText() == "O" && buttons[2].getText() == "O") || 
        (buttons[3].getText() == "O" && buttons[4].getText() == "O" && buttons[5].getText() == "O") ||
        (buttons[6].getText() == "O" && buttons[7].getText() == "O" && buttons[8].getText() == "O") || 
        (buttons[0].getText() == "O" && buttons[3].getText() == "O" && buttons[6].getText() == "O") ||
        (buttons[1].getText() == "O" && buttons[4].getText() == "O" && buttons[7].getText() == "O") ||
        (buttons[2].getText() == "O" && buttons[5].getText() == "O" && buttons[8].getText() == "O") ||
        (buttons[0].getText() == "O" && buttons[4].getText() == "O" && buttons[8].getText() == "O") || 
        (buttons[2].getText() == "O" && buttons[4].getText() == "O" && buttons[6].getText() == "O"))
        {
            JOptionPane.showMessageDialog(null, "O Wins", "GAME OVER", JOptionPane.INFORMATION_MESSAGE);
            System.exit(0);
        }
        else
        {
            int space_left = 0 ;
            for (JButton button : buttons)
            {
                if (button.getText().equals(" "))
                {
                    space_left += 1 ;
                }
            }

            if (space_left <= 0)
            {
                JOptionPane.showMessageDialog(null, "Its a Tie", "GAME OVER", JOptionPane.INFORMATION_MESSAGE);
                System.exit(0);
            }
        }
    }

    public void add_buttons()
    {
        for (int a = 0 ; a < 9 ; a++)
        {
            buttons[a] = new JButton(" ") ;
            buttons[a].setFocusable(false);
            buttons[a].addActionListener(this);
            this.add(buttons[a]) ;
        }
    }
    
}
