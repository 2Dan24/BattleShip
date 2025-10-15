import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
	
public class TitleScreen extends JFrame 
{
	public TitleScreen() {
		setTitle("BattleShip");
		setSize(800, 600);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setLayout(new BorderLayout());
		
		JPanel panel = new JPanel();
		panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
		
		JPanel panel2 = new JPanel();
		panel2.setLayout(new BoxLayout(panel2, BoxLayout.Y_AXIS));
		
		ImageIcon battleImage = new ImageIcon("C:/Users/daniel/Downloads/battleship.jpg");
		JLabel image = new JLabel(battleImage);
		image.setPreferredSize(new Dimension(battleImage.getIconWidth(), battleImage.getIconHeight()));
		
		JLabel title = new JLabel("BattleShip");
		title.setFont(new Font("Sigmar", Font.BOLD, 50));
		title.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		JButton startButton = new JButton("Start Game");
		startButton.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		startButton.addActionListener(e -> {
			dispose();
			Battleship game = new Battleship();
			game.Board();
	});
		panel.add(Box.createVerticalGlue());
		panel.add(title);
		panel.add(Box.createRigidArea(new Dimension(0, 20)));
		panel.add(startButton);
		panel.add(Box.createVerticalGlue());
		
		panel2.add(image);
		add(panel2);
		add(panel, BorderLayout.SOUTH);
		setVisible(true);
		
		

		
		
}
	public static void main(String[] args)
    {
       new TitleScreen();
    }
	
}
	
