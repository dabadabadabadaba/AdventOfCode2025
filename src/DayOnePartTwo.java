
// Same problem as before except count EVERY time the dial lands on 0
// Dial starts at 50
// distance / 100 = number of wrap arounds
// distance % 100 = how far past 100
//

import java.io.File;
import java.io.IOException;
import java.util.Scanner;


public class DayOnePartTwo {
    public static int calculatePassword() {
        int start = 50;
        int count = 0;
        int result;

        try {
            Scanner input = new Scanner(new File("src/DayOneInput.txt"));
            while (input.hasNextLine()) {
                DayOnePartOne.Rotation rotation = DayOnePartOne.returnPartsFromInput(input.nextLine());
                char letter = rotation.direction();
                int distance = rotation.distance();

                // full wraps
                count += distance / 100;

                if (letter == 'R') {
                    result = (start + distance) % 100;
                    // partial wraps
                    if (start + (distance % 100) >= 100 ) {
                        count++;
                    }
                    start = result;
                    if (start == 0) count++;
                }

                if (letter == 'L') {
                    result = ((start - distance) % 100 + 100) % 100;
                    if ((start - (distance % 100)) < 0) {
                        count++;
                    }
                    start = result;
                    if (start == 0) count++;
                }

            }
        }
        catch (IOException e) {
            System.out.println("File not found");
        }
        return count;
    }
}
