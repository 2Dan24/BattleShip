import javax.swing.*;
import java.awt.*;
	
public class TitleScreen 
{
	public TitleScreen() {
		JFrame frame = new JFrame();
		frame.setTitle("BattleShip");
		frame.setSize(750, 550);
		frame.setLocationRelativeTo(null);
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frame.setLayout(new BorderLayout());
		frame.setResizable(false);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
		
		JPanel panel = new JPanel();
		panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
		
		JPanel panel2 = new JPanel();
		panel2.setLayout(new BoxLayout(panel2, BoxLayout.Y_AXIS));
		
		ImageIcon battleImage = new ImageIcon(getClass().getResource("/battleship.jpg"));
		JLabel image = new JLabel(battleImage);
		image.setPreferredSize(new Dimension(battleImage.getIconWidth(), battleImage.getIconHeight()));
		
		JLabel title = new JLabel("BattleShip");
		title.setFont(new Font("Sigmar", Font.BOLD, 50));
		title.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		JButton startButton = new JButton("Start Game");
		startButton.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		startButton.addActionListener(e -> {
			//Label for Difficulty window
			JLabel choose = new JLabel("Pick a difficulty", JLabel.CENTER);
			//Making difficulty window
			JDialog difficulty = new JDialog(frame, "Difficulty Settings", true);
			difficulty.setSize(200, 300);
			difficulty.setLocationRelativeTo(frame);
			difficulty.setResizable(false);
			//Adding label to window
			difficulty.add(choose, BorderLayout.CENTER);

			//Creating buttons for difficulty window
			JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
			JButton easy = new JButton("Easy");
			JButton med = new JButton("Medium");
			JButton hard = new JButton("Hard");

			easy.addActionListener(e2 -> {
				int easyDif = 1;
				Battleship easyGame = new Battleship();
				easyGame.Board(easyDif);
				frame.dispose();
			});

				med.addActionListener(e3 -> {
				int medDif = 2;
				Battleship medGame = new Battleship();
				medGame.Board(medDif);
				frame.dispose();
			});

				hard.addActionListener(e4 -> {
				int hardDif = 3;
				Battleship hardGame = new Battleship();
				hardGame.Board(hardDif);
				frame.dispose();
			});

			buttonPanel.add(easy);
			buttonPanel.add(med);
			buttonPanel.add(hard);

			difficulty.add(buttonPanel);
			difficulty.setVisible(true);
	});

		panel.add(Box.createVerticalGlue());
		panel.add(title);
		panel.add(Box.createRigidArea(new Dimension(0, 20)));
		panel.add(startButton);
		panel.add(Box.createVerticalGlue());
		
		panel2.add(image);
		frame.add(panel2);
		frame.add(panel, BorderLayout.SOUTH);
		frame.setVisible(true);
		
		

		
		
}
	public static void main(String[] args)
    {
       new TitleScreen();
    }
	
}
	
