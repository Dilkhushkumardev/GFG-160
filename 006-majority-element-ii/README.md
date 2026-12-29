<!-- markdownlint-disable MD010 MD013 MD033 MD041 -->
<h2><a href="https://www.geeksforgeeks.org/problems/majority-vote/1">6. Majority Element - More Than n/3</a></h2><h3>Medium</h3><hr><p>Given an array <code>arr[]</code> consisting of <code>n</code> integers, find all the array elements which occur more than <code>floor(n/3)</code> times. Return the resulting array in strictly increasing order. If no such elements exist, return an empty array.</p>

<p>&nbsp;</p>
<p><strong class="example">Examples:</strong></p>

<pre>
<strong>Input:</strong> arr[] = [2, 2, 3, 1, 3, 2, 1, 1]
<strong>Output:</strong> [1, 2]
<strong>Explanation:</strong> The frequency of 1 and 2 is 3, which is more than floor(8/3) = 2.
</pre>

<pre>
<strong>Input:</strong> arr[] = [-5, 3, -5]
<strong>Output:</strong> [-5]
<strong>Explanation:</strong> The frequency of -5 is 2, which is more than floor(3/3) = 1.
</pre>

<pre>
<strong>Input:</strong> arr[] = [3, 2, 2, 4, 1, 4]
<strong>Output:</strong> []
<strong>Explanation:</strong> There is no majority element.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &le; arr.size() &le; 10<sup>6</sup></code></li>
	<li><code>-10<sup>5</sup> &le; arr[i] &le; 10<sup>5</sup></code></li>
</ul>

<p>&nbsp;</p>
<p><strong>Expected Complexities:</strong></p>

<ul>
	<li><strong>Time Complexity:</strong> <code>O(n)</code></li>
	<li><strong>Auxiliary Space:</strong> <code>O(1)</code></li>
</ul>
