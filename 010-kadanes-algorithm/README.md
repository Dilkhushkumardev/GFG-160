<!-- markdownlint-disable MD010 MD013 MD033 MD041 -->
<h2><a href="https://www.geeksforgeeks.org/problems/kadanes-algorithm-1587115620/1">10. Kadane's Algorithm</a></h2><h3>Medium</h3><hr><p>Given an integer array <code>arr[]</code>. You need to find the maximum sum of a subarray (containing at least one element) in the array <code>arr[]</code>.</p>

<p><strong>Note:</strong> A subarray is a continuous part of an array.</p>

<p>&nbsp;</p>
<p><strong class="example">Examples:</strong></p>

<pre>
<strong>Input:</strong> arr[] = [2, 3, -8, 7, -1, 2, 3]
<strong>Output:</strong> 11
<strong>Explanation:</strong> The subarray [7, -1, 2, 3] has the largest sum 11.
</pre>

<pre>
<strong>Input:</strong> arr[] = [-2, -4]
<strong>Output:</strong> -2
<strong>Explanation:</strong> The subarray [-2] has the largest sum -2.
</pre>

<pre>
<strong>Input:</strong> arr[] = [5, 4, 1, 7, 8]
<strong>Output:</strong> 25
<strong>Explanation:</strong> The subarray [5, 4, 1, 7, 8] has the largest sum 25.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &le; arr.size() &le; 10<sup>5</sup></code></li>
	<li><code>-10<sup>4</sup> &le; arr[i] &le; 10<sup>4</sup></code></li>
</ul>

<p>&nbsp;</p>
<p><strong>Expected Complexities:</strong></p>

<ul>
	<li><strong>Time Complexity:</strong> <code>O(n)</code></li>
	<li><strong>Auxiliary Space:</strong> <code>O(1)</code></li>
</ul>
