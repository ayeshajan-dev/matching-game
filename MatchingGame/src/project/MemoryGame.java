package project;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collections;

public class MemoryGame {

    // Variables
    int counter = 0;
    int[] a = new int[6];
    int score = 0;
    int value1, value2, value3, value4, value5, value6, value7, value8, value9, value10, value11, value12, value13, value14, value15, value16;
    int cardClicked1 = -1;
    int cardClicked2 = -1;
    int[] valueOfCards = new int[2];
    int cardNum1 = 0;
    int cardNum2 = 0;

    // to hold values: 0,0,1,1,2,3,3,3,4,4,5,5,6,6,7,7,
    ArrayList<Integer> orderedCards = new ArrayList<>();

    // to hold orderedCards after randomizing
    ArrayList<Integer> gameBoard = new ArrayList<>();

    // hold selected cards
    ArrayList<Integer> storedCards = new ArrayList<>();

    // Image variables, located in resource folder
    ImageIcon pic1 = new ImageIcon(getClass().getResource("/resources/max1.jpg"));
    ImageIcon pic2 = new ImageIcon(getClass().getResource("/resources/lewis2.jpg"));
    ImageIcon pic3 = new ImageIcon(getClass().getResource("/resources/lewis3.jpg"));
    ImageIcon pic4 = new ImageIcon(getClass().getResource("/resources/george4.png"));
    ImageIcon pic5 = new ImageIcon(getClass().getResource("/resources/max5.jpg"));
    ImageIcon pic6 = new ImageIcon(getClass().getResource("/resources/alonso6.png"));
    ImageIcon pic7 = new ImageIcon(getClass().getResource("/resources/hamilton7.jpeg"));
    ImageIcon pic8 = new ImageIcon(getClass().getResource("/resources/perez8.jpg"));
    ImageIcon pic9 = new ImageIcon(getClass().getResource("/resources/ocon9.jpg"));
    ImageIcon pic10 = new ImageIcon(getClass().getResource("/resources/max10.jpg"));
    ImageIcon back = new ImageIcon(getClass().getResource("/resources/uhh.png"));
    ImageIcon done = new ImageIcon(getClass().getResource("/resources/done.png"));

    ArrayList<JButton> buttons1 = new ArrayList<>();

    private JFrame frame;
    private JTextField scoreBoard;
    private JButton card7;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                	MemoryGame window = new MemoryGame();
                    window.frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the application.
     */
    public MemoryGame() {
        initialize();
    }

    /**
     * Initialize the contents of the frame.
     */
    private void initialize() {
        frame = new JFrame();
        frame.getContentPane().setBackground(new Color(235, 226, 234));
        frame.getContentPane().setForeground(new Color(223, 208, 222));
        frame.setBounds(100, 100, 532, 734);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(null);

        JButton card1 = new JButton("");
        card1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (buttons1.contains(card1)) {

                    // prevents player from clicking the card twice
                    if ((cardNum1 != 1) && (cardNum2 != 1)) {

                        // get value for this card
                        value1 = gameBoard.get(0);

                        // check if first or second card clicked
                        if ((cardClicked1 == -1)) {

                            cardClicked1 = value1;

                            // display image
                            switch (cardClicked1) {
                                case 0:
                                    card1.setIcon(pic1);
                                    break;
                                case 1:
                                    card1.setIcon(pic2);
                                    break;
                                case 2:
                                    card1.setIcon(pic3);
                                    break;
                                case 3:
                                    card1.setIcon(pic4);
                                    break;
                                case 4:
                                    card1.setIcon(pic5);
                                    break;
                                case 5:
                                    card1.setIcon(pic6);
                                    break;
                                case 6:
                                    card1.setIcon(pic7);
                                    break;
                                case 7:
                                    card1.setIcon(pic8);
                                    break;
                            }

                            // input the value of card into Array to compare later
                            valueOfCards[0] = value1;
                            cardNum1 = 1;
                        }

                        // if second card clicked
                        else if (cardClicked2 == -1) {

                            cardClicked2 = value1;

                            // display image
                            switch (cardClicked2) {
                                case 0:
                                    card1.setIcon(pic1);
                                    break;
                                case 1:
                                    card1.setIcon(pic2);
                                    break;
                                case 2:
                                    card1.setIcon(pic3);
                                    break;
                                case 3:
                                    card1.setIcon(pic4);
                                    break;
                                case 4:
                                    card1.setIcon(pic5);
                                    break;
                                case 5:
                                    card1.setIcon(pic6);
                                    break;
                                case 6:
                                    card1.setIcon(pic7);
                                    break;
                                case 7:
                                    card1.setIcon(pic8);
                                    break;
                            }

                            // input the value of card into Array to compare later
                            valueOfCards[1] = value1;
                            cardNum2 = 1;

                            // increment & display score
                            score++;
                            scoreBoard.setText(String.valueOf(score));
                        }
                    }

                }

            }
        });

        card1.setBounds(33, 67, 89, 118);
        frame.getContentPane().add(card1);

        JButton card2 = new JButton("");
        card2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (buttons1.contains(card2)) {

                    // prevents player from clicking the card twice
                    if ((cardNum1 != 2) && (cardNum2 != 2)) {

                        // get value for this card
                        value2 = gameBoard.get(1);

                        // check if first or second card clicked
                        if ((cardClicked1 == -1)) {

                            cardClicked1 = value2;

                            // display image
                            switch (cardClicked1) {
                                case 0:
                                    card2.setIcon(pic1);
                                    break;
                                case 1:
                                    card2.setIcon(pic2);
                                    break;
                                case 2:
                                    card2.setIcon(pic3);
                                    break;
                                case 3:
                                    card2.setIcon(pic4);
                                    break;
                                case 4:
                                    card2.setIcon(pic5);
                                    break;
                                case 5:
                                    card2.setIcon(pic6);
                                    break;
                                case 6:
                                    card2.setIcon(pic7);
                                    break;
                                case 7:
                                    card2.setIcon(pic8);
                                    break;
                            }

                            // input the value of card into Array to compare later
                            valueOfCards[0] = value2;
                            cardNum1 = 2;
                        }

                        // if second card clicked
                        else if (cardClicked2 == -1) {

                            cardClicked2 = value2;

                            // display image
                            switch (cardClicked2) {
                                case 0:
                                    card2.setIcon(pic1);
                                    break;
                                case 1:
                                    card2.setIcon(pic2);
                                    break;
                                case 2:
                                    card2.setIcon(pic3);
                                    break;
                                case 3:
                                    card2.setIcon(pic4);
                                    break;
                                case 4:
                                    card2.setIcon(pic5);
                                    break;
                                case 5:
                                    card2.setIcon(pic6);
                                    break;
                                case 6:
                                    card2.setIcon(pic7);
                                    break;
                                case 7:
                                    card2.setIcon(pic8);
                                    break;
                            }

                            // input the value of card into Array to compare later
                            valueOfCards[1] = value2;
                            cardNum2 = 2;

                            // increment & display score
                            score++;
                            scoreBoard.setText(String.valueOf(score));
                        }
                    }

                }

            }
        });
        card2.setBounds(142, 67, 89, 118);
        frame.getContentPane().add(card2);

        JButton card3 = new JButton("");
        card3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (buttons1.contains(card3)) {

                    // prevents player from clicking the card twice
                    if ((cardNum1 != 3) && (cardNum2 != 3)) {

                        // get value for this card
                        value3 = gameBoard.get(2);

                        // check if first or second card clicked
                        if ((cardClicked1 == -1)) {

                            cardClicked1 = value3;

                            // display image
                            switch (cardClicked1) {
                                case 0:
                                    card3.setIcon(pic1);
                                    break;
                                case 1:
                                    card3.setIcon(pic2);
                                    break;
                                case 2:
                                    card3.setIcon(pic3);
                                    break;
                                case 3:
                                    card3.setIcon(pic4);
                                    break;
                                case 4:
                                    card3.setIcon(pic5);
                                    break;
                                case 5:
                                    card3.setIcon(pic6);
                                    break;
                                case 6:
                                    card3.setIcon(pic7);
                                    break;
                                case 7:
                                    card3.setIcon(pic8);
                                    break;
                            }

                            // input the value of card into Array to compare later
                            valueOfCards[0] = value3;
                            cardNum1 = 3;
                        }

                        // if second card clicked
                        else if (cardClicked2 == -1) {

                            cardClicked2 = value3;

                            // display image
                            switch (cardClicked2) {
                                case 0:
                                    card3.setIcon(pic1);
                                    break;
                                case 1:
                                    card3.setIcon(pic2);
                                    break;
                                case 2:
                                    card3.setIcon(pic3);
                                    break;
                                case 3:
                                    card3.setIcon(pic4);
                                    break;
                                case 4:
                                    card3.setIcon(pic5);
                                    break;
                                case 5:
                                    card3.setIcon(pic6);
                                    break;
                                case 6:
                                    card3.setIcon(pic7);
                                    break;
                                case 7:
                                    card3.setIcon(pic8);
                                    break;
                            }

                            // input the value of card into Array to compare later
                            valueOfCards[1] = value3;
                            cardNum2 = 3;

                            // increment & display score
                            score++;
                            scoreBoard.setText(String.valueOf(score));
                        }
                    }

                }

            }
        });
        card3.setBounds(251, 67, 89, 118);
        frame.getContentPane().add(card3);

        JButton card4 = new JButton("");
        card4.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (buttons1.contains(card4)) {

                    // prevents player from clicking the card twice
                    if ((cardNum1 != 4) && (cardNum2 != 4)) {

                        // get value for this card
                        value4 = gameBoard.get(3);

                        // check if first or second card clicked
                        if ((cardClicked1 == -1)) {

                            cardClicked1 = value4;

                            // display image
                            switch (cardClicked1) {
                                case 0:
                                    card4.setIcon(pic1);
                                    break;
                                case 1:
                                    card4.setIcon(pic2);
                                    break;
                                case 2:
                                    card4.setIcon(pic3);
                                    break;
                                case 3:
                                    card4.setIcon(pic4);
                                    break;
                                case 4:
                                    card4.setIcon(pic5);
                                    break;
                                case 5:
                                    card4.setIcon(pic6);
                                    break;
                                case 6:
                                    card4.setIcon(pic7);
                                    break;
                                case 7:
                                    card4.setIcon(pic8);
                                    break;
                            }

                            // input the value of card into Array to compare later
                            valueOfCards[0] = value4;
                            cardNum1 = 4;
                        }

                        // if second card clicked
                        else if (cardClicked2 == -1) {

                            cardClicked2 = value4;

                            // display image
                            switch (cardClicked2) {
                                case 0:
                                    card4.setIcon(pic1);
                                    break;
                                case 1:
                                    card4.setIcon(pic2);
                                    break;
                                case 2:
                                    card4.setIcon(pic3);
                                    break;
                                case 3:
                                    card4.setIcon(pic4);
                                    break;
                                case 4:
                                    card4.setIcon(pic5);
                                    break;
                                case 5:
                                    card4.setIcon(pic6);
                                    break;
                                case 6:
                                    card4.setIcon(pic7);
                                    break;
                                case 7:
                                    card4.setIcon(pic8);
                                    break;
                            }

                            // input the value of card into Array to compare later
                            valueOfCards[1] = value4;
                            cardNum2 = 4;

                            // increment & display score
                            score++;
                            scoreBoard.setText(String.valueOf(score));
                        }
                    }

                }

            }
        });
        card4.setBounds(363, 67, 89, 118);
        frame.getContentPane().add(card4);

        JButton card8 = new JButton("");
        card8.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (buttons1.contains(card8)) {

                    // prevents player from clicking the card twice
                    if ((cardNum1 != 8) && (cardNum2 != 8)) {

                        // get value for this card
                        value8 = gameBoard.get(7);

                        // check if first or second card clicked
                        if ((cardClicked1 == -1)) {

                            cardClicked1 = value8;

                            // display image
                            switch (cardClicked1) {
                                case 0:
                                    card8.setIcon(pic1);
                                    break;
                                case 1:
                                    card8.setIcon(pic2);
                                    break;
                                case 2:
                                    card8.setIcon(pic3);
                                    break;
                                case 3:
                                    card8.setIcon(pic4);
                                    break;
                                case 4:
                                    card8.setIcon(pic5);
                                    break;
                                case 5:
                                    card8.setIcon(pic6);
                                    break;
                                case 6:
                                    card8.setIcon(pic7);
                                    break;
                                case 7:
                                    card8.setIcon(pic8);
                                    break;
                            }

                            // input the value of card into Array to compare later
                            valueOfCards[0] = value8;
                            cardNum1 = 8;
                        }

                        // if second card clicked
                        else if (cardClicked2 == -1) {

                            cardClicked2 = value8;

                            // display image
                            switch (cardClicked2) {
                                case 0:
                                    card8.setIcon(pic1);
                                    break;
                                case 1:
                                    card8.setIcon(pic2);
                                    break;
                                case 2:
                                    card8.setIcon(pic3);
                                    break;
                                case 3:
                                    card8.setIcon(pic4);
                                    break;
                                case 4:
                                    card8.setIcon(pic5);
                                    break;
                                case 5:
                                    card8.setIcon(pic6);
                                    break;
                                case 6:
                                    card8.setIcon(pic7);
                                    break;
                                case 7:
                                    card8.setIcon(pic8);
                                    break;
                            }

                            // input the value of card into Array to compare later
                            valueOfCards[1] = value8;
                            cardNum2 = 8;

                            // increment & display score
                            score++;
                            scoreBoard.setText(String.valueOf(score));
                        }
                    }

                }

            }
        });
        card8.setBounds(363, 197, 89, 118);
        frame.getContentPane().add(card8);

        card7 = new JButton("");
        card7.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (buttons1.contains(card7)) {

                    // prevents player from clicking the card twice
                    if ((cardNum1 != 7) && (cardNum2 != 7)) {

                        // get value for this card
                        value7 = gameBoard.get(6);

                        // check if first or second card clicked
                        if ((cardClicked1 == -1)) {

                            cardClicked1 = value7;

                            // display image
                            switch (cardClicked1) {
                                case 0:
                                    card7.setIcon(pic1);
                                    break;
                                case 1:
                                    card7.setIcon(pic2);
                                    break;
                                case 2:
                                    card7.setIcon(pic3);
                                    break;
                                case 3:
                                    card7.setIcon(pic4);
                                    break;
                                case 4:
                                    card7.setIcon(pic5);
                                    break;
                                case 5:
                                    card7.setIcon(pic6);
                                    break;
                                case 6:
                                    card7.setIcon(pic7);
                                    break;
                                case 7:
                                    card7.setIcon(pic8);
                                    break;
                            }

                            // input the value of card into Array to compare later
                            valueOfCards[0] = value7;
                            cardNum1 = 7;
                        }

                        // if second card clicked
                        else if (cardClicked2 == -1) {

                            cardClicked2 = value7;

                            // display image
                            switch (cardClicked2) {
                                case 0:
                                    card7.setIcon(pic1);
                                    break;
                                case 1:
                                    card7.setIcon(pic2);
                                    break;
                                case 2:
                                    card7.setIcon(pic3);
                                    break;
                                case 3:
                                    card7.setIcon(pic4);
                                    break;
                                case 4:
                                    card7.setIcon(pic5);
                                    break;
                                case 5:
                                    card7.setIcon(pic6);
                                    break;
                                case 6:
                                    card7.setIcon(pic7);
                                    break;
                                case 7:
                                    card7.setIcon(pic8);
                                    break;
                            }

                            // input the value of card into Array to compare later
                            valueOfCards[1] = value7;
                            cardNum2 = 7;

                            // increment & display score
                            score++;
                            scoreBoard.setText(String.valueOf(score));
                        }
                    }

                }

            }
        });
        card7.setBounds(251, 197, 89, 118);
        frame.getContentPane().add(card7);

        JButton card6 = new JButton("");
        card6.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (buttons1.contains(card6)) {

                    // prevents player from clicking the card twice
                    if ((cardNum1 != 6) && (cardNum2 != 6)) {

                        // get value for this card
                        value6 = gameBoard.get(5);

                        // check if first or second card clicked
                        if ((cardClicked1 == -1)) {

                            cardClicked1 = value6;

                            // display image
                            switch (cardClicked1) {
                                case 0:
                                    card6.setIcon(pic1);
                                    break;
                                case 1:
                                    card6.setIcon(pic2);
                                    break;
                                case 2:
                                    card6.setIcon(pic3);
                                    break;
                                case 3:
                                    card6.setIcon(pic4);
                                    break;
                                case 4:
                                    card6.setIcon(pic5);
                                    break;
                                case 5:
                                    card6.setIcon(pic6);
                                    break;
                                case 6:
                                    card6.setIcon(pic7);
                                    break;
                                case 7:
                                    card6.setIcon(pic8);
                                    break;
                            }

                            // input the value of card into Array to compare later
                            valueOfCards[0] = value6;
                            cardNum1 = 6;
                        }

                        // if second card clicked
                        else if (cardClicked2 == -1) {

                            cardClicked2 = value6;

                            // display image
                            switch (cardClicked2) {
                                case 0:
                                    card6.setIcon(pic1);
                                    break;
                                case 1:
                                    card6.setIcon(pic2);
                                    break;
                                case 2:
                                    card6.setIcon(pic3);
                                    break;
                                case 3:
                                    card6.setIcon(pic4);
                                    break;
                                case 4:
                                    card6.setIcon(pic5);
                                    break;
                                case 5:
                                    card6.setIcon(pic6);
                                    break;
                                case 6:
                                    card6.setIcon(pic7);
                                    break;
                                case 7:
                                    card6.setIcon(pic8);
                                    break;
                            }

                            // input the value of card into Array to compare later
                            valueOfCards[1] = value6;
                            cardNum2 = 6;

                            // increment & display score
                            score++;
                            scoreBoard.setText(String.valueOf(score));
                        }
                    }

                }

            }
        });
        card6.setBounds(142, 197, 89, 118);
        frame.getContentPane().add(card6);

        JButton card5 = new JButton("");
        card5.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (buttons1.contains(card5)) {

                    // prevents player from clicking the card twice
                    if ((cardNum1 != 5) && (cardNum2 != 5)) {

                        // get value for this card
                        value5 = gameBoard.get(4);

                        // check if first or second card clicked
                        if ((cardClicked1 == -1)) {

                            cardClicked1 = value5;

                            // display image
                            switch (cardClicked1) {
                                case 0:
                                    card5.setIcon(pic1);
                                    break;
                                case 1:
                                    card5.setIcon(pic2);
                                    break;
                                case 2:
                                    card5.setIcon(pic3);
                                    break;
                                case 3:
                                    card5.setIcon(pic4);
                                    break;
                                case 4:
                                    card5.setIcon(pic5);
                                    break;
                                case 5:
                                    card5.setIcon(pic6);
                                    break;
                                case 6:
                                    card5.setIcon(pic7);
                                    break;
                                case 7:
                                    card5.setIcon(pic8);
                                    break;
                            }

                            // input the value of card into Array to compare later
                            valueOfCards[0] = value5;
                            cardNum1 = 5;
                        }

                        // if second card clicked
                        else if (cardClicked2 == -1) {

                            cardClicked2 = value5;

                            // display image
                            switch (cardClicked2) {
                                case 0:
                                    card5.setIcon(pic1);
                                    break;
                                case 1:
                                    card5.setIcon(pic2);
                                    break;
                                case 2:
                                    card5.setIcon(pic3);
                                    break;
                                case 3:
                                    card5.setIcon(pic4);
                                    break;
                                case 4:
                                    card5.setIcon(pic5);
                                    break;
                                case 5:
                                    card5.setIcon(pic6);
                                    break;
                                case 6:
                                    card5.setIcon(pic7);
                                    break;
                                case 7:
                                    card5.setIcon(pic8);
                                    break;
                            }

                            // input the value of card into Array to compare later
                            valueOfCards[1] = value5;
                            cardNum2 = 5;

                            // increment & display score
                            score++;
                            scoreBoard.setText(String.valueOf(score));
                        }
                    }

                }

            }
        });
        card5.setBounds(33, 197, 89, 118);
        frame.getContentPane().add(card5);

        JButton card12 = new JButton("");
        card12.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (buttons1.contains(card12)) {

                    // prevents player from clicking the card twice
                    if ((cardNum1 != 12) && (cardNum2 != 12)) {

                        // get value for this card
                        value12 = gameBoard.get(11);

                        // check if first or second card clicked
                        if ((cardClicked1 == -1)) {

                            cardClicked1 = value12;

                            // display image
                            switch (cardClicked1) {
                                case 0:
                                    card12.setIcon(pic1);
                                    break;
                                case 1:
                                    card12.setIcon(pic2);
                                    break;
                                case 2:
                                    card12.setIcon(pic3);
                                    break;
                                case 3:
                                    card12.setIcon(pic4);
                                    break;
                                case 4:
                                    card12.setIcon(pic5);
                                    break;
                                case 5:
                                    card12.setIcon(pic6);
                                    break;
                                case 6:
                                    card12.setIcon(pic7);
                                    break;
                                case 7:
                                    card12.setIcon(pic8);
                                    break;
                            }

                            // input the value of card into Array to compare later
                            valueOfCards[0] = value12;
                            cardNum1 = 12;
                        }

                        // if second card clicked
                        else if (cardClicked2 == -1) {

                            cardClicked2 = value12;

                            // display image
                            switch (cardClicked2) {
                                case 0:
                                    card12.setIcon(pic1);
                                    break;
                                case 1:
                                    card12.setIcon(pic2);
                                    break;
                                case 2:
                                    card12.setIcon(pic3);
                                    break;
                                case 3:
                                    card12.setIcon(pic4);
                                    break;
                                case 4:
                                    card12.setIcon(pic5);
                                    break;
                                case 5:
                                    card12.setIcon(pic6);
                                    break;
                                case 6:
                                    card12.setIcon(pic7);
                                    break;
                                case 7:
                                    card12.setIcon(pic8);
                                    break;
                            }

                            // input the value of card into Array to compare later
                            valueOfCards[1] = value12;
                            cardNum2 = 12;

                            // increment & display score
                            score++;
                            scoreBoard.setText(String.valueOf(score));
                        }
                    }

                }

            }
        });
        card12.setBounds(363, 326, 89, 118);
        frame.getContentPane().add(card12);

        JButton card11 = new JButton("");
        card11.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (buttons1.contains(card11)) {

                    // prevents player from clicking the card twice
                    if ((cardNum1 != 11) && (cardNum2 != 11)) {

                        // get value for this card
                        value11 = gameBoard.get(10);

                        // check if first or second card clicked
                        if ((cardClicked1 == -1)) {

                            cardClicked1 = value11;

                            // display image
                            switch (cardClicked1) {
                                case 0:
                                    card11.setIcon(pic1);
                                    break;
                                case 1:
                                    card11.setIcon(pic2);
                                    break;
                                case 2:
                                    card11.setIcon(pic3);
                                    break;
                                case 3:
                                    card11.setIcon(pic4);
                                    break;
                                case 4:
                                    card11.setIcon(pic5);
                                    break;
                                case 5:
                                    card11.setIcon(pic6);
                                    break;
                                case 6:
                                    card11.setIcon(pic7);
                                    break;
                                case 7:
                                    card11.setIcon(pic8);
                                    break;
                            }

                            // input the value of card into Array to compare later
                            valueOfCards[0] = value11;
                            cardNum1 = 11;
                        }

                        // if second card clicked
                        else if (cardClicked2 == -1) {

                            cardClicked2 = value11;

                            // display image
                            switch (cardClicked2) {
                                case 0:
                                    card11.setIcon(pic1);
                                    break;
                                case 1:
                                    card11.setIcon(pic2);
                                    break;
                                case 2:
                                    card11.setIcon(pic3);
                                    break;
                                case 3:
                                    card11.setIcon(pic4);
                                    break;
                                case 4:
                                    card11.setIcon(pic5);
                                    break;
                                case 5:
                                    card11.setIcon(pic6);
                                    break;
                                case 6:
                                    card11.setIcon(pic7);
                                    break;
                                case 7:
                                    card11.setIcon(pic8);
                                    break;
                            }

                            // input the value of card into Array to compare later
                            valueOfCards[1] = value11;
                            cardNum2 = 11;

                            // increment & display score
                            score++;
                            scoreBoard.setText(String.valueOf(score));
                        }
                    }

                }

            }
        });
        card11.setBounds(251, 326, 89, 118);
        frame.getContentPane().add(card11);

        JButton card10 = new JButton("");
        card10.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (buttons1.contains(card10)) {

                    // prevents player from clicking the card twice
                    if ((cardNum1 != 10) && (cardNum2 != 10)) {

                        // get value for this card
                        value10 = gameBoard.get(9);

                        // check if first or second card clicked
                        if ((cardClicked1 == -1)) {

                            cardClicked1 = value10;

                            // display image
                            switch (cardClicked1) {
                                case 0:
                                    card10.setIcon(pic1);
                                    break;
                                case 1:
                                    card10.setIcon(pic2);
                                    break;
                                case 2:
                                    card10.setIcon(pic3);
                                    break;
                                case 3:
                                    card10.setIcon(pic4);
                                    break;
                                case 4:
                                    card10.setIcon(pic5);
                                    break;
                                case 5:
                                    card10.setIcon(pic6);
                                    break;
                                case 6:
                                    card10.setIcon(pic7);
                                    break;
                                case 7:
                                    card10.setIcon(pic8);
                                    break;
                            }

                            // input the value of card into Array to compare later
                            valueOfCards[0] = value10;
                            cardNum1 = 10;
                        }

                        // if second card clicked
                        else if (cardClicked2 == -1) {

                            cardClicked2 = value10;

                            // display image
                            switch (cardClicked2) {
                                case 0:
                                    card10.setIcon(pic1);
                                    break;
                                case 1:
                                    card10.setIcon(pic2);
                                    break;
                                case 2:
                                    card10.setIcon(pic3);
                                    break;
                                case 3:
                                    card10.setIcon(pic4);
                                    break;
                                case 4:
                                    card10.setIcon(pic5);
                                    break;
                                case 5:
                                    card10.setIcon(pic6);
                                    break;
                                case 6:
                                    card10.setIcon(pic7);
                                    break;
                                case 7:
                                    card10.setIcon(pic8);
                                    break;
                            }

                            // input the value of card into Array to compare later
                            valueOfCards[1] = value10;
                            cardNum2 = 10;

                            // increment & display score
                            score++;
                            scoreBoard.setText(String.valueOf(score));
                        }
                    }

                }

            }
        });
        card10.setBounds(142, 326, 89, 118);
        frame.getContentPane().add(card10);

        JButton card9 = new JButton("");
        card9.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (buttons1.contains(card9)) {

                    // prevents player from clicking the card twice
                    if ((cardNum1 != 9) && (cardNum2 != 9)) {

                        // get value for this card
                        value9 = gameBoard.get(8);

                        // check if first or second card clicked
                        if ((cardClicked1 == -1)) {

                            cardClicked1 = value9;

                            // display image
                            switch (cardClicked1) {
                                case 0:
                                    card9.setIcon(pic1);
                                    break;
                                case 1:
                                    card9.setIcon(pic2);
                                    break;
                                case 2:
                                    card9.setIcon(pic3);
                                    break;
                                case 3:
                                    card9.setIcon(pic4);
                                    break;
                                case 4:
                                    card9.setIcon(pic5);
                                    break;
                                case 5:
                                    card9.setIcon(pic6);
                                    break;
                                case 6:
                                    card9.setIcon(pic7);
                                    break;
                                case 7:
                                    card9.setIcon(pic8);
                                    break;
                            }

                            // input the value of card into Array to compare later
                            valueOfCards[0] = value9;
                            cardNum1 = 9;
                        }

                        // if second card clicked
                        else if (cardClicked2 == -1) {

                            cardClicked2 = value9;

                            // display image
                            switch (cardClicked2) {
                                case 0:
                                    card9.setIcon(pic1);
                                    break;
                                case 1:
                                    card9.setIcon(pic2);
                                    break;
                                case 2:
                                    card9.setIcon(pic3);
                                    break;
                                case 3:
                                    card9.setIcon(pic4);
                                    break;
                                case 4:
                                    card9.setIcon(pic5);
                                    break;
                                case 5:
                                    card9.setIcon(pic6);
                                    break;
                                case 6:
                                    card9.setIcon(pic7);
                                    break;
                                case 7:
                                    card9.setIcon(pic8);
                                    break;
                            }

                            // input the value of card into Array to compare later
                            valueOfCards[1] = value9;
                            cardNum2 = 9;

                            // increment & display score
                            score++;
                            scoreBoard.setText(String.valueOf(score));
                        }
                    }

                }

            }
        });
        card9.setBounds(33, 326, 89, 118);
        frame.getContentPane().add(card9);

        JButton card16 = new JButton("");
        card16.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (buttons1.contains(card16)) {

                    // prevents player from clicking the card twice
                    if ((cardNum1 != 16) && (cardNum2 != 16)) {

                        // get value for this card
                        value16 = gameBoard.get(15);

                        // check if first or second card clicked
                        if ((cardClicked1 == -1)) {

                            cardClicked1 = value16;

                            // display image
                            switch (cardClicked1) {
                                case 0:
                                    card16.setIcon(pic1);
                                    break;
                                case 1:
                                    card16.setIcon(pic2);
                                    break;
                                case 2:
                                    card16.setIcon(pic3);
                                    break;
                                case 3:
                                    card16.setIcon(pic4);
                                    break;
                                case 4:
                                    card16.setIcon(pic5);
                                    break;
                                case 5:
                                    card16.setIcon(pic6);
                                    break;
                                case 6:
                                    card16.setIcon(pic7);
                                    break;
                                case 7:
                                    card16.setIcon(pic8);
                                    break;
                            }

                            // input the value of card into Array to compare later
                            valueOfCards[0] = value16;
                            cardNum1 = 16;
                        }

                        // if second card clicked
                        else if (cardClicked2 == -1) {

                            cardClicked2 = value16;

                            // display image
                            switch (cardClicked2) {
                                case 0:
                                    card16.setIcon(pic1);
                                    break;
                                case 1:
                                    card16.setIcon(pic2);
                                    break;
                                case 2:
                                    card16.setIcon(pic3);
                                    break;
                                case 3:
                                    card16.setIcon(pic4);
                                    break;
                                case 4:
                                    card16.setIcon(pic5);
                                    break;
                                case 5:
                                    card16.setIcon(pic6);
                                    break;
                                case 6:
                                    card16.setIcon(pic7);
                                    break;
                                case 7:
                                    card16.setIcon(pic8);
                                    break;
                            }

                            // input the value of card into Array to compare later
                            valueOfCards[1] = value16;
                            cardNum2 = 16;

                            // increment & display score
                            score++;
                            scoreBoard.setText(String.valueOf(score));
                        }
                    }

                }

            }
        });
        card16.setBounds(363, 455, 89, 118);
        frame.getContentPane().add(card16);

        JButton card15 = new JButton("");
        card15.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (buttons1.contains(card15)) {

                    // prevents player from clicking the card twice
                    if ((cardNum1 != 15) && (cardNum2 != 15)) {

                        // get value for this card
                        value15 = gameBoard.get(14);

                        // check if first or second card clicked
                        if ((cardClicked1 == -1)) {

                            cardClicked1 = value15;

                            // display image
                            switch (cardClicked1) {
                                case 0:
                                    card15.setIcon(pic1);
                                    break;
                                case 1:
                                    card15.setIcon(pic2);
                                    break;
                                case 2:
                                    card15.setIcon(pic3);
                                    break;
                                case 3:
                                    card15.setIcon(pic4);
                                    break;
                                case 4:
                                    card15.setIcon(pic5);
                                    break;
                                case 5:
                                    card15.setIcon(pic6);
                                    break;
                                case 6:
                                    card15.setIcon(pic7);
                                    break;
                                case 7:
                                    card15.setIcon(pic8);
                                    break;
                            }

                            // input the value of card into Array to compare later
                            valueOfCards[0] = value15;
                            cardNum1 = 15;
                        }

                        // if second card clicked
                        else if (cardClicked2 == -1) {

                            cardClicked2 = value15;

                            // display image
                            switch (cardClicked2) {
                                case 0:
                                    card15.setIcon(pic1);
                                    break;
                                case 1:
                                    card15.setIcon(pic2);
                                    break;
                                case 2:
                                    card15.setIcon(pic3);
                                    break;
                                case 3:
                                    card15.setIcon(pic4);
                                    break;
                                case 4:
                                    card15.setIcon(pic5);
                                    break;
                                case 5:
                                    card15.setIcon(pic6);
                                    break;
                                case 6:
                                    card15.setIcon(pic7);
                                    break;
                                case 7:
                                    card15.setIcon(pic8);
                                    break;
                            }

                            // input the value of card into Array to compare later
                            valueOfCards[1] = value15;
                            cardNum2 = 15;

                            // increment & display score
                            score++;
                            scoreBoard.setText(String.valueOf(score));
                        }
                    }

                }

            }
        });
        card15.setBounds(251, 455, 89, 118);
        frame.getContentPane().add(card15);

        JButton card14 = new JButton("");
        card14.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (buttons1.contains(card14)) {

                    // prevents player from clicking the card twice
                    if ((cardNum1 != 14) && (cardNum2 != 14)) {

                        // get value for this card
                        value14 = gameBoard.get(13);

                        // check if first or second card clicked
                        if ((cardClicked1 == -1)) {

                            cardClicked1 = value14;

                            // display image
                            switch (cardClicked1) {
                                case 0:
                                    card14.setIcon(pic1);
                                    break;
                                case 1:
                                    card14.setIcon(pic2);
                                    break;
                                case 2:
                                    card14.setIcon(pic3);
                                    break;
                                case 3:
                                    card14.setIcon(pic4);
                                    break;
                                case 4:
                                    card14.setIcon(pic5);
                                    break;
                                case 5:
                                    card14.setIcon(pic6);
                                    break;
                                case 6:
                                    card14.setIcon(pic7);
                                    break;
                                case 7:
                                    card14.setIcon(pic8);
                                    break;
                            }

                            // input the value of card into Array to compare later
                            valueOfCards[0] = value14;
                            cardNum1 = 14;
                        }

                        // if second card clicked
                        else if (cardClicked2 == -1) {

                            cardClicked2 = value14;

                            // display image
                            switch (cardClicked2) {
                                case 0:
                                    card14.setIcon(pic1);
                                    break;
                                case 1:
                                    card14.setIcon(pic2);
                                    break;
                                case 2:
                                    card14.setIcon(pic3);
                                    break;
                                case 3:
                                    card14.setIcon(pic4);
                                    break;
                                case 4:
                                    card14.setIcon(pic5);
                                    break;
                                case 5:
                                    card14.setIcon(pic6);
                                    break;
                                case 6:
                                    card14.setIcon(pic7);
                                    break;
                                case 7:
                                    card14.setIcon(pic8);
                                    break;
                            }

                            // input the value of card into Array to compare later
                            valueOfCards[1] = value14;
                            cardNum2 = 14;

                            // increment & display score
                            score++;
                            scoreBoard.setText(String.valueOf(score));
                        }
                    }

                }

            }
        });
        card14.setBounds(142, 455, 89, 118);
        frame.getContentPane().add(card14);

        JButton card13 = new JButton("");
        card13.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (buttons1.contains(card13)) {

                    // prevents player from clicking the card twice
                    if ((cardNum1 != 13) && (cardNum2 != 13)) {

                        // get value for this card
                        value13 = gameBoard.get(12);

                        // check if first or second card clicked
                        if ((cardClicked1 == -1)) {

                            cardClicked1 = value13;

                            // display image
                            switch (cardClicked1) {
                                case 0:
                                    card13.setIcon(pic1);
                                    break;
                                case 1:
                                    card13.setIcon(pic2);
                                    break;
                                case 2:
                                    card13.setIcon(pic3);
                                    break;
                                case 3:
                                    card13.setIcon(pic4);
                                    break;
                                case 4:
                                    card13.setIcon(pic5);
                                    break;
                                case 5:
                                    card13.setIcon(pic6);
                                    break;
                                case 6:
                                    card13.setIcon(pic7);
                                    break;
                                case 7:
                                    card13.setIcon(pic8);
                                    break;
                            }

                            // input the value of card into Array to compare later
                            valueOfCards[0] = value13;
                            cardNum1 = 13;
                        }

                        // if second card clicked
                        else if (cardClicked2 == -1) {

                            cardClicked2 = value13;

                            // display image
                            switch (cardClicked2) {
                                case 0:
                                    card13.setIcon(pic1);
                                    break;
                                case 1:
                                    card13.setIcon(pic2);
                                    break;
                                case 2:
                                    card13.setIcon(pic3);
                                    break;
                                case 3:
                                    card13.setIcon(pic4);
                                    break;
                                case 4:
                                    card13.setIcon(pic5);
                                    break;
                                case 5:
                                    card13.setIcon(pic6);
                                    break;
                                case 6:
                                    card13.setIcon(pic7);
                                    break;
                                case 7:
                                    card13.setIcon(pic8);
                                    break;
                            }

                            // input the value of card into Array to compare later
                            valueOfCards[1] = value13;
                            cardNum2 = 13;

                            // increment & display score
                            score++;
                            scoreBoard.setText(String.valueOf(score));
                        }
                    }

                }

            }
        });
        card13.setBounds(33, 455, 89, 118);
        frame.getContentPane().add(card13);

        JButton playButton = new JButton("Play");
        playButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                // clear out arrays and counters
                orderedCards.clear();
                gameBoard.clear();
                buttons1.clear();
                score = 0;
                scoreBoard.setText("0");
                
                // reset cardClicked1 and cardClicked2
                cardClicked1 = -1;
                cardClicked2 = -1;

                // populate orderedCards
                for (int i = 0; i < 8; i++) {
                    orderedCards.add(i);
                    orderedCards.add(i);
                }

                // shuffle orderedCards
                Collections.shuffle(orderedCards);

                // populate gameBoard
                for (int i = 0; i < 16; i++) {
                    gameBoard.add(orderedCards.get(i));
                }

                // re-populate buttons arrayList
                buttons1.add(card1);
                buttons1.add(card2);
                buttons1.add(card3);
                buttons1.add(card4);
                buttons1.add(card5);
                buttons1.add(card6);
                buttons1.add(card7);
                buttons1.add(card8);
                buttons1.add(card9);
                buttons1.add(card10);
                buttons1.add(card11);
                buttons1.add(card12);
                buttons1.add(card13);
                buttons1.add(card14);
                buttons1.add(card15);
                buttons1.add(card16);

                // set cards to back
                for (int i = 0; i < buttons1.size(); i++) {
                    buttons1.get(i).setIcon(back);
                }

            }
        });
        playButton.setBounds(68, 604, 78, 23);
        frame.getContentPane().add(playButton);

        JButton guessAgainButton = new JButton("Guess Again");
        guessAgainButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                // check if two cards have been flipped
                if ((cardClicked1 != -1) && (cardClicked2 != -1)) {

                    // check if cards match
                    if (valueOfCards[0] == valueOfCards[1]) {

                        switch (cardNum1) {
                            case 1:
                                card1.setIcon(done);
                                buttons1.remove(card1);
                                break;
                            case 2:
                                card2.setIcon(done);
                                buttons1.remove(card2);
                                break;
                            case 3:
                                card3.setIcon(done);
                                buttons1.remove(card3);
                                break;
                            case 4:
                                card4.setIcon(done);
                                buttons1.remove(card4);
                                break;
                            case 5:
                                card5.setIcon(done);
                                buttons1.remove(card5);
                                break;
                            case 6:
                                card6.setIcon(done);
                                buttons1.remove(card6);
                                break;
                            case 7:
                                card7.setIcon(done);
                                buttons1.remove(card7);
                                break;
                            case 8:
                                card8.setIcon(done);
                                buttons1.remove(card8);
                                break;
                            case 9:
                                card9.setIcon(done);
                                buttons1.remove(card9);
                                break;
                            case 10:
                                card10.setIcon(done);
                                buttons1.remove(card10);
                                break;
                            case 11:
                                card11.setIcon(done);
                                buttons1.remove(card11);
                                break;
                            case 12:
                                card12.setIcon(done);
                                buttons1.remove(card12);
                                break;
                            case 13:
                                card13.setIcon(done);
                                buttons1.remove(card13);
                                break;
                            case 14:
                                card14.setIcon(done);
                                buttons1.remove(card14);
                                break;
                            case 15:
                                card15.setIcon(done);
                                buttons1.remove(card15);
                                break;
                            case 16:
                                card16.setIcon(done);
                                buttons1.remove(card16);
                                break;
                        }

                        switch (cardNum2) {
                            case 1:
                                card1.setIcon(done);
                                buttons1.remove(card1);
                                break;
                            case 2:
                                card2.setIcon(done);
                                buttons1.remove(card2);
                                break;
                            case 3:
                                card3.setIcon(done);
                                buttons1.remove(card3);
                                break;
                            case 4:
                                card4.setIcon(done);
                                buttons1.remove(card4);
                                break;
                            case 5:
                                card5.setIcon(done);
                                buttons1.remove(card5);
                                break;
                            case 6:
                                card6.setIcon(done);
                                buttons1.remove(card6);
                                break;
                            case 7:
                                card7.setIcon(done);
                                buttons1.remove(card7);
                                break;
                            case 8:
                                card8.setIcon(done);
                                buttons1.remove(card8);
                                break;
                            case 9:
                                card9.setIcon(done);
                                buttons1.remove(card9);
                                break;
                            case 10:
                                card10.setIcon(done);
                                buttons1.remove(card10);
                                break;
                            case 11:
                                card11.setIcon(done);
                                buttons1.remove(card11);
                                break;
                            case 12:
                                card12.setIcon(done);
                                buttons1.remove(card12);
                                break;
                            case 13:
                                card13.setIcon(done);
                                buttons1.remove(card13);
                                break;
                            case 14:
                                card14.setIcon(done);
                                buttons1.remove(card14);
                                break;
                            case 15:
                                card15.setIcon(done);
                                buttons1.remove(card15);
                                break;
                            case 16:
                                card16.setIcon(done);
                                buttons1.remove(card16);
                                break;
                        }
                    } else {

                        // flip cards back
                        for (int i = 0; i < buttons1.size(); i++) {
                            buttons1.get(i).setIcon(back);
                        }

                    }

                    // reset click counter
                    cardClicked1 = -1;
                    cardClicked2 = -1;

                    // reset cardNum1 and cardNum2
                    cardNum1 = 0;
                    cardNum2 = 0;

                }

            }
        });
        guessAgainButton.setBounds(170, 604, 121, 23);
        frame.getContentPane().add(guessAgainButton);

        JButton exitButton = new JButton("Exit");
        exitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                System.exit(0);

            }
        });
        exitButton.setBounds(312, 604, 121, 23);
        frame.getContentPane().add(exitButton);

        JLabel instructionsLabel = new JLabel("click \"Play\" to start, then click \"Guess Again\" after each guess");
        instructionsLabel.setFont(new Font("Tahoma", Font.BOLD, 10));
        instructionsLabel.setBounds(99, 655, 323, 14);
        frame.getContentPane().add(instructionsLabel);

        JLabel titleLabel_1 = new JLabel("Matching Game");
        titleLabel_1.setForeground(new Color(148, 69, 97));
        titleLabel_1.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 18));
        titleLabel_1.setBounds(180, 11, 156, 31);
        frame.getContentPane().add(titleLabel_1);

        scoreBoard = new JTextField();
        scoreBoard.setBounds(462, 19, 32, 20);
        frame.getContentPane().add(scoreBoard);
        scoreBoard.setColumns(10);

        JLabel scoreLabel = new JLabel("score:");
        scoreLabel.setFont(new Font("Tahoma", Font.BOLD, 9));
        scoreLabel.setBounds(462, 37, 46, 14);
        frame.getContentPane().add(scoreLabel);
    }
}