<!-- markdownlint-disable MD010 MD013 MD033 MD041 -->
<h2><a href="https://www.geeksforgeeks.org/problems/second-largest3735/1">1. Second Largest</a></h2><h3>Easy</h3><hr><p>Given an array of positive integers <code>arr[]</code>, return the second largest element from the array. If the second largest element doesn't exist then return <code>-1</code>.</p>

<p><strong>Note:</strong> The second largest element should not be equal to the largest element.</p>

<p>&nbsp;</p>
<p><strong class="example">Examples:</strong></p>

<pre>
<strong>Input:</strong> arr[] = [12, 35, 1, 10, 34, 1]
<strong>Output:</strong> 34
<strong>Explanation:</strong> The largest element of the array is 35 and the second largest element is 34.
</pre>

<pre>
<strong>Input:</strong> arr[] = [10, 5, 10]
<strong>Output:</strong> 5
<strong>Explanation:</strong> The largest element of the array is 10 and the second largest element is 5.
</pre>

<pre>
<strong>Input:</strong> arr[] = [10, 10, 10]
<strong>Output:</strong> -1
<strong>Explanation:</strong> The largest element of the array is 10 and the second largest element does not exist.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>2 &le; arr.size() &le; 10<sup>5</sup></code></li>
	<li><code>1 &le; arr[i] &le; 10<sup>5</sup></code></li>
</ul>

<p>&nbsp;</p>
<p><strong>Expected Complexities:</strong></p>

<ul>
	<li><strong>Time Complexity:</strong> <code>O(n)</code></li>
	<li><strong>Auxiliary Space:</strong> <code>O(1)</code></li>
</ul>
