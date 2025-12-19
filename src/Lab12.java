//Allows us to use the FileChooser wizard GUI to pick files
import javax.sound.sampled.Line;
import javax.swing.*;
//Needed imports for working w/ IO (input/output)
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

import static java.nio.file.StandardOpenOption.CREATE;

public class  Lab12 {
    //need to add the "throws IOException" after typical main phrase
    public static void main(String[] args) throws IOException   {

        JFileChooser chooser = new JFileChooser();


        try {

            File workingDirectory = new File(System.getProperty("user.dir"));
            chooser.setCurrentDirectory(workingDirectory);

            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                File selectedFile = chooser.getSelectedFile();
                Path file = selectedFile.toPath();
                InputStream in = new BufferedInputStream(Files.newInputStream(file, CREATE));
                BufferedReader reader = new BufferedReader(new InputStreamReader(in));

                Scanner fileScan = new Scanner(selectedFile);
                System.out.println("File Path: " + file);
                int totaLine = 0;
                int totalSpaces = 0;
                int totaWords = 0;
                int totalCharacter = 0;


                while (fileScan.hasNextLine()) {
                    String line = fileScan.nextLine();
                    System.out.println(totaLine + ": " + line);

                    int spaces = countSpaces(line);
                    int chars = line.length();
                    int words = spaces + 1;

                    rec = reader.readLine();
                    totalCharacter += rec.length();

                    line++;
                    System.out.printf("\nLine%4d: %-60s ", line, rec);

                }
                reader.close();
                System.out.println("\n\nData file read!");
                System.out.println("\nFile Summary");
                System.out.println("Number of Lines: " + totaLine);
                System.out.println("Number of Words: " + totaWords);
                System.out.println("Number of Spaces: " + totalSpaces);
                System.out.println("Number of Characters: " + totalCharacter);


            } else {
                System.out.println("File not selected. Please restart program.");
                System.exit(0); //Shuts down program
            }
        }

        catch (FileNotFoundException e) {
            System.out.println("File not found!");
            e.printStackTrace();
        }

        catch (IOException e) {
            e.printStackTrace();
        }

        public static int countSpaces(String s) {
            int count = 0;
            for (char c : s.toCharArray()) {
                if (c == ' ') count++;
            }
            return count;
        }

    }
}