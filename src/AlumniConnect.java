import java.util.*;

public class AlumniConnect {
    static void main() {
        Scanner  cin = new Scanner(System.in);
        int numOfConnections = cin.nextInt();
        String person;
        Map<Integer, Set<Integer>> friendLists = new HashMap<>();
        Set<String> seenFriends = new HashSet<>();

        for (int i = 0; i < numOfConnections * 2; i++) {
            person = cin.next();
            Set<Integer> persons = friendLists.get(person);
            if (persons == null) {
                persons = new HashSet<>();

            }
        }
    }
}