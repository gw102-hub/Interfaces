import javax.swing.*;

import static java.nio.file.StandardOpenOption.CREATE;

void main() {
    JFileChooser chooser = new JFileChooser();
    File selectedFile;
    String rec = "";
    ArrayList<String> shortWords = new ArrayList<>();
    ArrayList<String> lines = new ArrayList<>();
    Filter filter = new ShortWordFilter();

    Path target = new File(System.getProperty("user.dir")).toPath();
    target = target.resolve("src");

    try
    {

        // use the toolkit to get the current working directory of the IDE
        // Not sure if the toolkit is thread safe...

        chooser.setCurrentDirectory(target.toFile());

        if(chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION)
        {
            selectedFile = chooser.getSelectedFile();
            Path file = selectedFile.toPath();
            // Typical java pattern of inherited classes
            // we wrap a BufferedWriter around a lower level BufferedOutputStream
            InputStream in =
                    new BufferedInputStream(Files.newInputStream(file, CREATE));
            BufferedReader reader =
                    new BufferedReader(new InputStreamReader(in));

            // Finally we can read the file LOL!
            int line = 0;  // if we want to keep track of the line numbers
            while(reader.ready())
            {
                rec = reader.readLine();
                lines.add(rec);  // read all the lines into memory in an array list
                line++;
                // echo to screen
                System.out.printf("\nLine %4d %-60s ", line, rec);
            }
            reader.close(); // must close the file to seal it and flush buffer
            System.out.println("\n\nData file read!");



            String[] words;
            for(String l : lines)
            {
                words = l.split("//s+");

                for (String word : words) {
                    word = word.replaceAll("[^a-zA-Z]", "").trim();
                    if (!word.isEmpty() && filter.accept(word)) {
                        shortWords.add(word);
                    }
                }
            }
            System.out.println("Short words from file:");
            System.out.println("=".repeat(25));

            for (String word : shortWords) {
                System.out.println(word);
            }
            System.out.println("=".repeat(25));
            System.out.println("Total Short words Found: " + shortWords.size());


        }
        else  // user closed the file dialog wihtout choosing
        {
            System.out.println("Failed to choose a file to process");
            System.out.println("Run the program again!");
            System.exit(0);
        }
    }  // end of TRY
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