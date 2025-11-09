package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static java.nio.file.StandardOpenOption.CREATE;

public class CustomFrame extends JFrame implements ActionListener {

////    String[] movies = {"Napeloean", "Oppenheimer", "Damsel"};
////    JComboBox movieChoice = new JComboBox(movies)
        JComboBox<String> movieChoice = new JComboBox<>();
        JTextField numberOfTickets = new JTextField(5);
        JTextField movieTicketPrice = new JTextField(5);
        JTextArea finalReport = new JTextArea(7, 10);
        JMenuBar menuBar = new JMenuBar();
        JLabel lblMovie = new JLabel("MOVIE:");
        JLabel lblNumTickets = new JLabel("NUMBER OF TICKETS:");
        JLabel lblTicketPrice = new JLabel("TICKET PRICE:");
        JLabel lblTicketReport = new JLabel("TICKET REPORT:");
        private JMenuItem exit, process, clear;



        public CustomFrame(){
            super("MOVIE TICKETS");
            setSize(400, 400);

            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLocationRelativeTo(null);

            JMenu file = new JMenu("File");
            exit = new JMenuItem("Exit");
            file.add(exit);

            JMenu tools = new JMenu("Tools");
            process = new JMenuItem("Process");
            clear = new JMenuItem("Clear");
            tools.add(process);
            tools.add(clear);

            menuBar.add(file);
            menuBar.add(tools);

            setJMenuBar(menuBar);


            JPanel main = new JPanel(new GridLayout(3, 2));
            main.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            movieChoice.addItem("Napoleon");
            movieChoice.addItem("Oppenheimer");
            movieChoice.addItem("Damsel");

            main.add(lblMovie);
            main.add(movieChoice);
            main.add(lblNumTickets);
            main.add(numberOfTickets);
            main.add(lblTicketPrice);
            main.add(movieTicketPrice);

            JPanel reportPanel = new JPanel(new GridLayout(2, 1));
            reportPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            reportPanel.add(lblTicketReport);
            finalReport.setEditable(false);
            reportPanel.add(finalReport);



            JPanel container = new JPanel(new GridLayout(2, 1));
//            container.setBorder(BorderFactory.createEmptyBorder(2, 1));
            container.add(main);
            container.add(reportPanel);

            add(container);

            exit.addActionListener(this);
            process.addActionListener(this);
            clear.addActionListener(this);

            setVisible(true);



        }


    @Override
    public void actionPerformed(ActionEvent e) {
            Object source = e.getSource();

            if (source == exit){
                System.exit(0);
            }
            if (source == clear){
                finalReport.setText("");
                movieChoice.setSelectedIndex(0);
                numberOfTickets.setText("");
                movieTicketPrice.setText("");
            }
            if (source == process){
                IMovieTickets movieTickets = new MovieTickets();
                MovieTicketData movieTicketData = new MovieTicketData((String) movieChoice.getSelectedItem(), numberOfTickets.getText(), movieTicketPrice.getText());
                boolean result = movieTickets.ValidateData(movieTicketData);

                if (result){
                    movieTickets.CalculateTotalTicketPrice(numberOfTickets.getText(), movieTicketPrice.getText());

                    String output = "MOVIE TICKET REPORT\n" +
                            "**********************************\n" +
                            "MOVIE NAME: " + movieChoice.getSelectedItem() + "\n" +
                            "MOVIE TICKET PRICE: R " + Double.parseDouble(movieTicketPrice.getText()) + "\n" +
                            "NUMBER OF TICKETS: " + numberOfTickets.getText() + "\n" +
                            "TOTAL TICKET PRICE: R " + movieTickets.CalculateTotalTicketPrice(numberOfTickets.getText(), movieTicketPrice.getText()) + "\n" +
                            "**********************************";

                    finalReport.setText(output);
                    Path file = Paths.get("report.txt");
                    byte[] data = output.getBytes();
                    OutputStream outputStream = null;
                    try{
                        outputStream = new BufferedOutputStream(Files.newOutputStream(file, CREATE));
                        outputStream.write(data);
                        outputStream.flush();
                        outputStream.close();

                    } catch (IOException ex) {
                        System.out.println("Message: " + ex);
                    }
                }


            }

    }
}




