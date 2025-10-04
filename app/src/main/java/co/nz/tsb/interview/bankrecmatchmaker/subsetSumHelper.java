package co.nz.tsb.interview.bankrecmatchmaker;

import java.util.ArrayList;
import java.util.List;


//Task 3: When a subset of the accounting records sum to be an exact match of the remaining total, then automatically select them.
// This method can be expensive
public class subsetSumHelper {
    public static List<List<MatchItem>> findSubsets(List<MatchItem>  records, Float targetSum) {
        List<List<MatchItem>> result = new ArrayList<>();
        List<MatchItem> currentSubset = new ArrayList<>();
        findSubsetsRecursive(records, targetSum, 0, currentSubset, result);
        return result;
    }

    private static void findSubsetsRecursive(List<MatchItem>  records, float remainingSum, int index,
                                             List<MatchItem> currentSubset,
                                             List<List<MatchItem>> result) {
        // Base case: If remainingSum is 0, a valid subset is found
        if (remainingSum == 0f) {
            result.add(new ArrayList<>(currentSubset)); // Add a copy
            return;
        }

        // Base case: If no more elements or remainingSum is negative
        if (index == records.size() || remainingSum < 0f) {
            return;
        }

        // Option 1: Include the current element
        currentSubset.add(records.get(index));
        findSubsetsRecursive(records, remainingSum - records.get(index).getTotal(), index + 1, currentSubset, result);
        currentSubset.remove(currentSubset.size() - 1); // Backtrack

        // Option 2: Exclude the current element
        findSubsetsRecursive(records, remainingSum, index + 1, currentSubset, result);
    }
}
