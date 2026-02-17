import java.util.*;

public class Claude {
    static void main (String[] args) {
        Scanner sc = new Scanner(System.in);

        Map<Integer, Set<Integer>> friendList = new HashMap<>();
        Set<String> seenEdges = new HashSet<>();

        int numEdges = sc.nextInt();
        for (int i = 0; i < numEdges; i++) {
            int personA = sc.nextInt();
            int personB = sc.nextInt();

            int smaller = Math.min(personA, personB);
            int bigger = Math.max(personA, personB);
            String edgeKey = smaller + "-" + bigger;

            if (seenEdges.add(edgeKey)) {
                // new friendship! add both ways
                if (!friendList.containsKey(personA)) friendList.put(personA, new HashSet<>());
                if (!friendList.containsKey(personB)) friendList.put(personB, new HashSet<>());
                friendList.get(personA).add(personB);
                friendList.get(personB).add(personA);
            }
        }

        long closedTriples = 0;
        long openTriples = 0;

        for (int person : friendList.keySet()) {
            List<Integer> friends = new ArrayList<>(friendList.get(person));
            int numFriends = friends.size();

            for (int i = 0; i < numFriends; i++) {
                for (int j = i + 1; j < numFriends; j++) {
                    int friendA = friends.get(i);
                    int friendB = friends.get(j);

                    int smaller = Math.min(friendA, friendB);
                    int bigger = Math.max(friendA, friendB);
                    String edgeKey = smaller + "-" + bigger;

                    if (seenEdges.contains(edgeKey)) {
                        closedTriples++;
                    } else {
                        openTriples++;
                    }
                }
            }
        }

        closedTriples /= 3;
        System.out.println(closedTriples + " " + openTriples);    }
}