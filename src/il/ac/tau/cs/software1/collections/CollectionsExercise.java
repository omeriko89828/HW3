package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		// For every character c, and every string s: in how many dictionaries c is mapped to s
		Map<Character, Map<String, Integer>> counts = new HashMap<>();

		for (Map<Character, Set<String>> dict : mapsList) {
			for (Map.Entry<Character, Set<String>> entry : dict.entrySet()) {
				Map<String, Integer> countsOfChar = counts.get(entry.getKey());
				if (countsOfChar == null) {
					countsOfChar = new HashMap<>();
					counts.put(entry.getKey(), countsOfChar);
				}
				// A set has every string at most once, so each dictionary adds at most 1 to a string
				for (String s : entry.getValue()) {
					countsOfChar.put(s, countsOfChar.getOrDefault(s, 0) + 1);
				}
			}
		}

		// The value of c is its largest count (0 if c was mapped only to empty sets)
		Map<Character, Integer> result = new HashMap<>();
		for (Map.Entry<Character, Map<String, Integer>> entry : counts.entrySet()) {
			int max = 0;
			for (int count : entry.getValue().values()) {
				max = Math.max(max, count);
			}
			result.put(entry.getKey(), max);
		}
		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		// Sort a copy, so that the given list is not changed
		List<Integer> sorted = new ArrayList<>(lst);
		// Collections.sort is stable: numbers with the same remainder keep their order
		Collections.sort(sorted, new Comparator<Integer>() {
			@Override
			public int compare(Integer a, Integer b) {
				return Double.compare(Math.cos(a % p), Math.cos(b % p));
			}
		});
		return sorted;
	}
}
