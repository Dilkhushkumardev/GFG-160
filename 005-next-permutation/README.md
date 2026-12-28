<!-- markdownlint-disable MD010 MD013 MD033 MD041 -->
<h2><a href="https://www.geeksforgeeks.org/problems/next-permutation5226/1">5. Next Permutation</a></h2><h3>Medium</h3><hr><p>Given an array of integers <code>arr[]</code> representing a permutation, implement the next permutation that rearranges the numbers into the lexicographically smallest greater (or next) permutation.</p>

<p>If no next permutation exists, rearrange the numbers into the lowest possible order (i.e., sorted in ascending order).</p>

<p>&nbsp;</p>
<p><strong class="example">Examples:</strong></p>

<pre>
<strong>Input:</strong> arr[] = [2, 4, 1, 7, 5, 0]
<strong>Output:</strong> [2, 4, 5, 0, 1, 7]
<strong>Explanation:</strong> The next permutation of the given array is [2, 4, 5, 0, 1, 7].
</pre>

<pre>
<strong>Input:</strong> arr[] = [3, 2, 1]
<strong>Output:</strong> [1, 2, 3]
<strong>Explanation:</strong> As arr[] is the last permutation, the next permutation is the lowest one.
</pre>

<pre>
<strong>Input:</strong> arr[] = [3, 4, 2, 5, 1]
<strong>Output:</strong> [3, 4, 5, 1, 2]
<strong>Explanation:</strong> The next permutation of the given array is [3, 4, 5, 1, 2].
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &le; arr.size() &le; 10<sup>5</sup></code></li>
	<li><code>0 &le; arr[i] &le; 10<sup>5</sup></code></li>
</ul>

<p>&nbsp;</p>
<p><strong>Expected Complexities:</strong></p>

<ul>
	<li><strong>Time Complexity:</strong> <code>O(n)</code></li>
	<li><strong>Auxiliary Space:</strong> <code>O(1)</code></li>
</ul>
