import javax.swing.*;
import java.awt.event.*;
import java.io.*;

public class notepad extends JFrame implements ActionListener {

    JTextArea textArea;
    JMenuItem openItem, saveItem, exitItem;

    public notepad() {

        setTitle("Simple Notepad");
        setSize(600,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        textArea = new JTextArea();
        add(new JScrollPane(textArea));

        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");

        openItem = new JMenuItem("Open");
        saveItem = new JMenuItem("Save");
        exitItem = new JMenuItem("Exit");

        openItem.addActionListener(this);
        saveItem.addActionListener(this);
        exitItem.addActionListener(this);

        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.add(exitItem);

        menuBar.add(fileMenu);
        setJMenuBar(menuBar);
    }

    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == openItem) {

            JFileChooser chooser = new JFileChooser();
            int option = chooser.showOpenDialog(this);

            if(option == JFileChooser.APPROVE_OPTION) {
                File file = chooser.getSelectedFile();

                try {
                    BufferedReader reader = new BufferedReader(new FileReader(file));
                    textArea.read(reader, null);
                    reader.close();
                } catch(Exception ex) {
                    ex.printStackTrace();
                }
            }
        }

        if(e.getSource() == saveItem) {

            JFileChooser chooser = new JFileChooser();
            int option = chooser.showSaveDialog(this);

            if(option == JFileChooser.APPROVE_OPTION) {
                File file = chooser.getSelectedFile();

                try {
                    BufferedWriter writer = new BufferedWriter(new FileWriter(file));
                    textArea.write(writer);
                    writer.close();
                } catch(Exception ex) {
                    ex.printStackTrace();
                }
            }
        }

        if(e.getSource() == exitItem) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new notepad().setVisible(true);
    }
}