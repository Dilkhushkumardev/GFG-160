<!-- markdownlint-disable MD010 MD013 MD033 MD041 -->
<h2><a href="https://www.geeksforgeeks.org/problems/rotate-array-by-n-elements-1587115621/1">4. Rotate Array</a></h2><h3>Medium</h3><hr><p>Given an array <code>arr[]</code>. Rotate the array to the left (counter-clockwise direction) by <code>d</code> steps, where <em>d</em> is a positive integer. Do the mentioned change in the array in place.</p>

<p><strong>Note:</strong> Consider the array as circular.</p>

<p>&nbsp;</p>
<p><strong class="example">Examples:</strong></p>

<pre>
<strong>Input:</strong> arr[] = [1, 2, 3, 4, 5], d = 2
<strong>Output:</strong> [3, 4, 5, 1, 2]
<strong>Explanation:</strong> when rotated by 2 elements, it becomes [3, 4, 5, 1, 2].
</pre>

<pre>
<strong>Input:</strong> arr[] = [2, 4, 6, 8, 10, 12, 14, 16, 18, 20], d = 3
<strong>Output:</strong> [8, 10, 12, 14, 16, 18, 20, 2, 4, 6]
<strong>Explanation:</strong> when rotated by 3 elements, it becomes [8, 10, 12, 14, 16, 18, 20, 2, 4, 6].
</pre>

<pre>
<strong>Input:</strong> arr[] = [7, 3, 9, 1], d = 9
<strong>Output:</strong> [3, 9, 1, 7]
<strong>Explanation:</strong> when we rotate 9 times, we'll get [3, 9, 1, 7] as resultant array.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &le; arr.size(), d &le; 10<sup>5</sup></code></li>
	<li><code>0 &le; arr[i] &le; 10<sup>5</sup></code></li>
</ul>

<p>&nbsp;</p>
<p><strong>Expected Complexities:</strong></p>

<ul>
	<li><strong>Time Complexity:</strong> <code>O(n)</code></li>
	<li><strong>Auxiliary Space:</strong> <code>O(1)</code></li>
</ul>
