import java.io.File;
import java.io.IOException;
import java.util.Scanner;

// Dial starts at 50, with 0-99
// L moves the dial left, to lower numbers
// R moves the dial right, to higher numbers
// Left from 0 overflows to 99
// Right from 99 overflows to 0
// Count the number of times the dial ends at 0
// 0-99 = 100

public class DayOnePartOne {

    // record as workaround to return two values from method
    public record Rotation(char direction, int distance) {}

    public static Rotation returnPartsFromInput(String line) {
        String[] parts = line.split("(?<=\\D)(?=\\d)");

        String letterPart = parts[0];
        String  distancePart= parts[1];

        char direction = letterPart.charAt(0);
        int distance = Integer.parseInt(distancePart);
        return new Rotation(direction, distance);
    }
    public static int calculateCode() {
        int start = 50;
        int count = 0;
        int result;

        try {
            Scanner input = new Scanner(new File("src/DayOneInput.txt"));
                while (input.hasNextLine()) {
                    Rotation rotation = returnPartsFromInput(input.nextLine());
                    char letter = rotation.direction();
                    int distance = rotation.distance();

                    if (letter == 'R') {
                        result = start + distance;
                        while (result > 99) {
                            result -= 100;
                        }
                        start = result;
                        if (start == 0) count++;
                    }

                    if (letter == 'L') {
                        result = start - distance;
                        while (result < 0) {
                            result += 100;
                        }
                        start = result;
                        if (start == 0) count++;
                    }
                }
        }
        catch(IOException e) {
            System.out.println("File not found");
        }
        return count;
    }
}
