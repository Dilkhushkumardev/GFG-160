<!-- markdownlint-disable MD010 MD013 MD033 MD041 -->
<h2><a href="https://www.geeksforgeeks.org/problems/minimize-the-heights3351/1">9. Minimize the Heights II</a></h2><h3>Medium</h3><hr><p>Given an array <code>arr[]</code> denoting heights of <code>n</code> towers and a positive integer <code>k</code>. For each tower, you must perform <strong>exactly one</strong> of the following operations <strong>exactly once</strong>:</p>

<ul>
	<li>Increase the height of the tower by <code>k</code></li>
	<li>Decrease the height of the tower by <code>k</code></li>
</ul>

<p>Find out the minimum possible difference between the height of the shortest and tallest towers after you have modified each tower.</p>

<p><strong>Note:</strong> It is compulsory to increase or decrease the height by <code>k</code> for each tower. After the operation, the resultant array should not contain any negative integers.</p>

<p>&nbsp;</p>
<p><strong class="example">Examples:</strong></p>

<pre>
<strong>Input:</strong> k = 2, arr[] = [1, 5, 8, 10]
<strong>Output:</strong> 5
<strong>Explanation:</strong> The array can be modified as [1+k, 5-k, 8-k, 10-k] = [3, 3, 6, 8]. The difference between the largest and the smallest is 8 - 3 = 5.
</pre>

<pre>
<strong>Input:</strong> k = 3, arr[] = [3, 9, 12, 16, 20]
<strong>Output:</strong> 11
<strong>Explanation:</strong> The array can be modified as [3+k, 9+k, 12-k, 16-k, 20-k] = [6, 12, 9, 13, 17]. The difference between the largest and the smallest is 17 - 6 = 11.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &le; k &le; 10<sup>7</sup></code></li>
	<li><code>1 &le; arr.size() &le; 10<sup>5</sup></code></li>
	<li><code>1 &le; arr[i] &le; 10<sup>7</sup></code></li>
</ul>

<p>&nbsp;</p>
<p><strong>Expected Complexities:</strong></p>

<ul>
	<li><strong>Time Complexity:</strong> <code>O(n log n)</code></li>
	<li><strong>Auxiliary Space:</strong> <code>O(1)</code></li>
</ul>
