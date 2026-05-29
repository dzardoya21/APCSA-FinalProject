import java.util.*;

public class MadLib extends ConsoleProgram
{
    // Private constants
    private static final char PLACEHOLDER_START_CHARACTER = '[';
    private static final char PLACEHOLDER_END_CHARACTER = ']';

    // File reader to get the template from the "madlib.txt" file
    private MadLibFileReader madLibFileReader = new MadLibFileReader();

    public void run()
    {
        // Gets the template from madlib.txt
        String template = madLibFileReader.getMadLibTemplate();

        // Check for null or empty template
        if(template == null || template.length() == 0)
        {
            System.out.println("Template is empty.");
            return;
        }

        // Generate completed Mad Lib
        String completedMadLib = replaceAllPlaceholders(template);

        // Print final result
        System.out.println("\nFinal Mad Lib Story:");
        System.out.println(completedMadLib);
    }

    /**
     * Finds all placeholders in the template.
     */
    private ArrayList<String> getPlaceholders(String template)
    {
        ArrayList<String> placeholders = new ArrayList<String>();

        for(int searchIndex = 0; searchIndex < template.length(); searchIndex++)
        {
            char ch = template.charAt(searchIndex);

            if(ch == PLACEHOLDER_START_CHARACTER)
            {
                String currentPlaceholder = "" + ch;
                int placeholderIndex = searchIndex + 1;

                while(ch != PLACEHOLDER_END_CHARACTER &&
                      placeholderIndex < template.length())
                {
                    ch = template.charAt(placeholderIndex);
                    currentPlaceholder += ch;
                    placeholderIndex++;
                }

                if(ch != PLACEHOLDER_END_CHARACTER)
                {
                    System.out.println(
                        "Malformed template! Unclosed placeholder beginning at index: "
                        + searchIndex
                    );
                    return null;
                }

                searchIndex = placeholderIndex - 1;

                placeholders.add(currentPlaceholder);
            }
        }

        return placeholders;
    }


    private ArrayList<String> getReplacements(ArrayList<String> placeholders)
    {
        ArrayList<String> replacements = new ArrayList<String>();

        for(String placeholder : placeholders)
        {
            String prompt = placeholder.substring(1, placeholder.length() - 1);

            String userInput = readLine("Enter a " + prompt + ": ");

            replacements.add(userInput);
        }

        return replacements;
    }

    
    private String replacePlaceholder(String template,
                                      String placeholder,
                                      String replacement)
    {
        int index = template.indexOf(placeholder);

        if(index == -1)
        {
            return template;
        }

        String before = template.substring(0, index);
        String after = template.substring(index + placeholder.length());

        return before + replacement + after;
    }


    private String replaceAllPlaceholders(String template)
    {
        ArrayList<String> placeholders = getPlaceholders(template);

        if(placeholders == null)
        {
            return "Error: Malformed template.";
        }

        if(placeholders.size() == 0)
        {
            System.out.println("No placeholders found.");
            return template;
        }

        ArrayList<String> replacements = getReplacements(placeholders);

        for(int i = 0; i < placeholders.size(); i++)
        {
            template = replacePlaceholder(
                template,
                placeholders.get(i),
                replacements.get(i)
            );
        }

        return template;
    }
}