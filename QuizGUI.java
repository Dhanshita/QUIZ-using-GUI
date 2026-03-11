import javax.swing.*;
import java.awt.event.*;

public class QuizGUI extends JFrame implements ActionListener {

    JLabel question;
    JRadioButton opt1, opt2, opt3, opt4;
    JButton next;
    ButtonGroup bg;

    int count = 0;
    int score = 0;

    String questions[] = {
        "1. Java is developed by?",
        "2. Which keyword is used for inheritance?",
        "3. Which package contains Swing classes?"
    };

    String options[][] = {
        {"Microsoft", "Sun Microsystems", "Google", "IBM"},
        {"this", "super", "extends", "implements"},
        {"java.awt", "java.util", "javax.swing", "java.io"}
    };

    int answers[] = {1, 2, 2};

    QuizGUI() {

        question = new JLabel();
        question.setBounds(30,40,400,30);

        opt1 = new JRadioButton();
        opt1.setBounds(50,80,200,30);

        opt2 = new JRadioButton();
        opt2.setBounds(50,110,200,30);

        opt3 = new JRadioButton();
        opt3.setBounds(50,140,200,30);

        opt4 = new JRadioButton();
        opt4.setBounds(50,170,200,30);

        bg = new ButtonGroup();
        bg.add(opt1);
        bg.add(opt2);
        bg.add(opt3);
        bg.add(opt4);

        next = new JButton("Next");
        next.setBounds(150,220,100,30);
        next.addActionListener(this);

        add(question);
        add(opt1);
        add(opt2);
        add(opt3);
        add(opt4);
        add(next);

        setLayout(null);
        setSize(500,350);
        setVisible(true);

        setQuestion();
    }

    void setQuestion() {
        question.setText(questions[count]);
        opt1.setText(options[count][0]);
        opt2.setText(options[count][1]);
        opt3.setText(options[count][2]);
        opt4.setText(options[count][3]);
        bg.clearSelection();
    }

    public void actionPerformed(ActionEvent e) {

        int answer = -1;

        if(opt1.isSelected()) answer = 0;
        if(opt2.isSelected()) answer = 1;
        if(opt3.isSelected()) answer = 2;
        if(opt4.isSelected()) answer = 3;

        if(answer == answers[count])
            score++;

        count++;

        if(count < questions.length) {
            setQuestion();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Quiz Finished!\nYour Score: " + score);
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new QuizGUI();
    }
}