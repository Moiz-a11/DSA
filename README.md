# Placement DSA - Java

Daily DSA practice for campus placements, one problem at a time.

## Progress

| Day | Problem | Topic | Approach | Complexity |
| --- | --- | --- | --- | --- |
| 1 | Two Sum | Arrays / HashMap | Store visited values and look up the complement | O(n) time, O(n) space |
| 2 | Maximum Subarray | Arrays | Kadane's algorithm: extend or restart subarray at each index | O(n) time, O(1) space |
| 3 | Best Time to Buy and Sell Stock | Arrays | Track minimum price so far, maximise sell-minus-buy in one pass | O(n) time, O(1) space |
| 4 | Valid Anagram | Strings | Count letter frequencies in s, decrement while scanning t | O(n) time, O(1) space |
| 5 | Valid Palindrome | Strings / Two Pointers | Skip non-alphanumeric characters, compare both ends ignoring case | O(n) time, O(1) space |
| 6 | Longest Substring Without Repeating Characters | Strings / Sliding Window / HashMap | Sliding window with last-seen index map; jump left past duplicates | O(n) time, O(min(n, alphabet)) space |
| 7 | Valid Parentheses | Stack | Push opening brackets; closing bracket must match stack top | O(n) time, O(n) space |
| 8 | Binary Search | Binary Search | Compare the middle element and discard half the search space each step | O(log n) time, O(1) space |
| 9 | Reverse Linked List | Linked List | Three pointers (prev, curr, next); flip each link in one pass | O(n) time, O(1) space |
| 10 | Merge Two Sorted Lists | Linked List | Dummy node + tail pointer; always attach the smaller head, then splice the remainder | O(n + m) time, O(1) space |
| 11 | Maximum Depth of Binary Tree | Trees / DFS | Recursive DFS: depth is 1 + deeper subtree, empty tree is 0 | O(n) time, O(h) space |
| 12 | Binary Tree Level Order Traversal | Trees / BFS | Queue BFS: snapshot queue size to collect one level at a time | O(n) time, O(n) space |
| 13 | Number of Islands | Graphs / DFS | Scan grid; each unvisited land cell starts a DFS flood fill that sinks its island | O(m * n) time, O(m * n) space |
