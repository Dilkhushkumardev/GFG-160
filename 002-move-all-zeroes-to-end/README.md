<!-- markdownlint-disable MD010 MD013 MD033 MD041 -->
<h2><a href="https://www.geeksforgeeks.org/problems/move-all-zeroes-to-end-of-array0751/1">2. Move All Zeroes to End</a></h2><h3>Easy</h3><hr><p>Given an array <code>arr[]</code> of non-negative integers, move all the zeros to the end of the array while maintaining the relative order of the non-zero elements. Perform the operation in place, without using an extra array.</p>

<p>&nbsp;</p>
<p><strong class="example">Examples:</strong></p>

<pre>
<strong>Input:</strong> arr[] = [1, 2, 0, 4, 3, 0, 5, 0]
<strong>Output:</strong> [1, 2, 4, 3, 5, 0, 0, 0]
<strong>Explanation:</strong> The three zeros are moved to the end while the order of the non-zero elements remains unchanged.
</pre>

<pre>
<strong>Input:</strong> arr[] = [10, 20, 30]
<strong>Output:</strong> [10, 20, 30]
<strong>Explanation:</strong> No change in array as there are no 0s.
</pre>

<pre>
<strong>Input:</strong> arr[] = [0, 0]
<strong>Output:</strong> [0, 0]
<strong>Explanation:</strong> No change in array as there are all 0s.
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
