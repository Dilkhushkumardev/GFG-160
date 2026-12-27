<!-- markdownlint-disable MD010 MD013 MD033 MD041 -->
<h2><a href="https://www.geeksforgeeks.org/problems/reverse-an-array/0">3. Reverse Array</a></h2><h3>Easy</h3><hr><p>Given an array of integers <code>arr[]</code>, reverse the array in place.</p>

<p>&nbsp;</p>
<p><strong class="example">Examples:</strong></p>

<pre>
<strong>Input:</strong> arr = [1, 4, 3, 2, 6, 5]
<strong>Output:</strong> [5, 6, 2, 3, 4, 1]
<strong>Explanation:</strong> The elements of the array are [1, 4, 3, 2, 6, 5]. After reversing the array, the first element goes to the last position, the second element goes to the second last position and so on. Hence, the answer is [5, 6, 2, 3, 4, 1].
</pre>

<pre>
<strong>Input:</strong> arr = [4, 5, 2]
<strong>Output:</strong> [2, 5, 4]
<strong>Explanation:</strong> The elements of the array are [4, 5, 2]. The reversed array will be [2, 5, 4].
</pre>

<pre>
<strong>Input:</strong> arr = [1]
<strong>Output:</strong> [1]
<strong>Explanation:</strong> The array has only single element, hence the reversed array is same as the original.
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
