import java.util.*;

class UsernameChecker {

    private HashMap<String, Integer> users = new HashMap<>();
    private HashMap<String, Integer> attempts = new HashMap<>();

    public boolean checkAvailability(String username) {
        attempts.put(username, attempts.getOrDefault(username, 0) + 1);
        return !users.containsKey(username);
    }

    public void registerUser(String username, int userId) {
        users.put(username, userId);
    }

    public List<String> suggestAlternatives(String username) {
        List<String> suggestions = new ArrayList<>();

        for (int i = 1; i <= 5; i++) {
            String suggestion = username + i;
            if (!users.containsKey(suggestion)) {
                suggestions.add(suggestion);
            }
        }

        suggestions.add(username.replace("_", "."));

        return suggestions;
    }

    public String getMostAttempted() {
        String mostAttempted = "";
        int max = 0;

        for (String user : attempts.keySet()) {
            if (attempts.get(user) > max) {
                max = attempts.get(user);
                mostAttempted = user;
            }
        }

        return mostAttempted;
    }



    public static void main(String[] args) {

        UsernameChecker checker = new UsernameChecker();

        checker.registerUser("ankit_mandal", 1);

        System.out.println(checker.checkAvailability("ankit_mandal"));
        System.out.println(checker.checkAvailability("shivam"));

        System.out.println(checker.suggestAlternatives("ankit_mandal"));

        System.out.println(checker.getMostAttempted());
    }
}