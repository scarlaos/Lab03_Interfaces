import javax.swing.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static java.nio.file.StandardOpenOption.CREATE;

public class ShortLister {
    public static void main(String[] args)
    {
        JFileChooser chooser = new JFileChooser();
        File selectedFile;

        try {

            File workingDirectory = new File(System.getProperty("user.dir"));


            chooser.setCurrentDirectory(workingDirectory);


            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                selectedFile = chooser.getSelectedFile();
                Path file = selectedFile.toPath();

                BufferedReader reader =
                        new BufferedReader(new InputStreamReader(Files.newInputStream(file)));

                List<String>wordsList = new ArrayList<>();
                String lines;

                while ((lines =reader.readLine()) != null) {


                    String [] words = lines.split("\\s+ ");
                    for (String word : words) {
                        wordsList.add(word);
                    }



                }
                reader.close();

                System.out.println("Here are the words before they are sorted into < 5: ");
                for (String word : wordsList) {

                    System.out.print(word + ", ");
                }

                System.out.println("\n\nStrings < 5: ");

                ShortWordFilter shortWordFilter = new ShortWordFilter();
                for(String word : wordsList){
                    if (shortWordFilter.accept(word)) {
                        System.out.println(word + " ");
                    }
                }


                System.out.println("\n\nData file read!");


            } else
            {
                System.out.println("No file selected!!! ... exiting.\nRun the program again and select a file.");
            }
        }
        catch (FileNotFoundException e)
        {
            System.out.println("File not found!!!");
            e.printStackTrace();
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
    }
}
