<h2><a href="https://www.geeksforgeeks.org/problems/java-streams-average/1?selectedLang=java">Java Stream Operations</a></h2><h3>Difficulty Level : Difficulty: Basic</h3><hr><div class="problems_problem_content__Xm_eO" style="--text-color: var(--problem-text-color);"><p data-path-to-node="4"><span style="font-size: 14pt;">Given an integer array arr[], implement functions using Java Streams:</span></p><ul><li data-path-to-node="5,0,0"><span style="font-size: 14pt;"><strong>double streamAverage(int[] arr): </strong>Return the average of all elements in the array as a double.</span></li><li data-path-to-node="5,0,0"><span style="font-size: 14pt;"><strong>int streamMin(int[] arr):</strong> Return the minimum element in the array.</span></li><li data-path-to-node="5,2,0"><span style="font-size: 14pt;"><strong>int streamMax(int[] arr):</strong> Return the maximum element in the array.</span></li><li data-path-to-node="5,3,0"><span style="font-size: 14pt;"><strong>int streamSum(int[] arr):</strong> Return the sum of all elements in the array.</span></li><li data-path-to-node="5,3,0"><span style="font-size: 14pt;"><strong>int streamFilter(int[] arr): </strong>Return the maximum odd element in the array. If no odd element exists, return -1.</span></li></ul><p data-path-to-node="6"><span style="font-size: 14pt;">Your task is to complete the five methods in the Solution class. </span><span style="font-size: 14pt;">The driver code will handle printing the results.</span></p><p><strong><span style="font-size: 18px;">Examples:</span></strong></p><pre><span style="font-size: 14pt;"><strong>Input:</strong> arr[] = [1, 2, 3, 4]
<strong>Output:</strong> [2.5, 1, 4, 10, 3]
<strong>Explanation:</strong>
Average: (1 + 2 + 3 + 4) / 4 = 2.5
Min: Minimum element is 1
Max: Maximum element is 4
Sum: 1 + 2 + 3 + 4 = 10<br>Filter: Maximum odd element is 3.</span></pre><pre><span style="font-size: 14pt;"><strong>Input:</strong> arr[] = [10, 5, 20]
<strong>Output:</strong> [11.666666666666666, 5, 20, 35, 5]
<strong>Explanation:</strong>
Average: 35 / 3 = 11.666666666666666
Min: Minimum element is 5
Max: Maximum element is 20
Sum: 10 + 5 + 20 = 35<br>Filter: Maximum odd element is 5.</span></pre></div><br><p><span style=font-size:18px><strong>Topic Tags : </strong><br><code>Java</code>&nbsp;<code>Java-Collections</code>&nbsp;