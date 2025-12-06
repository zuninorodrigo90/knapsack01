import org.json.*;
import java.util.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {
        long totalStart = System.currentTimeMillis();

        Scanner scanner = new Scanner(System.in);

        System.out.println("Select what you want to run:");
        System.out.println("1 - Easy instances");
        System.out.println("2 - Hard instances");
        System.out.println("3 - All instances");
        System.out.print("Option: ");

        int option = scanner.nextInt();

        // Load index.json
        JSONArray indexArray = new JSONArray(
                InstanceReader.read("knapsack/index.json")
        );

        // Load solution.json
        JSONArray solutionArray = new JSONArray(
                InstanceReader.read("knapsack/solutions.json").toString()
        );

        for (int k = 0; k < indexArray.length(); k++) {

            JSONObject entry = indexArray.getJSONObject(k);
            JSONArray tags = entry.getJSONArray("tags");

            boolean isEasy = tags.toList().contains("easy");
            boolean isHard = tags.toList().contains("hard");

            // Filtering based on user choice
            if (option == 1 && !isEasy) continue;
            if (option == 2 && !isHard) continue;

            String file = entry.getString("file_name");
            JSONObject json = new JSONObject(InstanceReader.read("knapsack/" + file));

            int itemCount = json.getInt("item_count");
            int capacity = json.getInt("capacity");

            JSONArray wArr = json.getJSONArray("item_weights");
            JSONArray vArr = json.getJSONArray("item_values");

            int[] weights = new int[itemCount];
            int[] values  = new int[itemCount];

            for (int i = 0; i < itemCount; i++) {
                weights[i] = wArr.getInt(i);
                values[i] = vArr.getInt(i);
            }

            long start = System.currentTimeMillis();
            Knapsack.Result result = Knapsack.solve(weights, values, capacity);
            long end = System.currentTimeMillis();

            int totalWeight = result.items.stream()
                    .mapToInt(i -> weights[i])
                    .sum();

            int totalValue = result.maxValue;

            // --- Compare against solution.json ---
            int optimalValue = findOptimalValue(json.getString("instance_name"), solutionArray);

            boolean correct = (totalValue == optimalValue);

            // ----------------- OUTPUT -----------------
            System.out.println("====================================");
            System.out.println("Instance: " + json.getString("instance_name"));
            System.out.println("Difficulty: " + tags);
            System.out.println("Total Value (your result): " + totalValue);
            System.out.println("Optimal Value: " + optimalValue);
            System.out.println("Total Weight: " + totalWeight);
            System.out.println("Selected Items: " + result.items);
            System.out.println("Runtime: " + (end - start) + " ms");

            if (correct)
                System.out.println("Status: ✔ CORRECT");
            else
                System.out.println("Status: ✖ INCORRECT");
        }
        long totalEnd = System.currentTimeMillis();
        System.out.println("Total execution time: " + (totalEnd - totalStart) + " ms");

        scanner.close();
    }

    // Helper: find the optimal solution for an instance
    private static int findOptimalValue(String instanceName, JSONArray solutionArray) {
        for (int i = 0; i < solutionArray.length(); i++) {
            JSONObject sol = solutionArray.getJSONObject(i);
            if (sol.getString("instance_name").equals(instanceName)) {
                return sol.getInt("solution");
            }
        }
        throw new RuntimeException("Optimal value not found for instance: " + instanceName);
    }
}
