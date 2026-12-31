<!-- markdownlint-disable MD010 MD013 MD033 MD041 -->
<h2><a href="https://www.geeksforgeeks.org/problems/buy-stock-2/1">8. Stock Buy and Sell – One Transaction</a></h2><h3>Easy</h3><hr><p>Given an array <code>prices[]</code> of non-negative integers, representing the prices of the stocks on different days. The task is to find the maximum profit possible by buying and selling the stocks on different days when <strong>at most one</strong> transaction is allowed. Here one transaction means 1 buy + 1 sell. If it is not possible to make a profit then return <code>0</code>.</p>

<p><strong>Note:</strong> Stock must be bought before being sold.</p>

<p>&nbsp;</p>
<p><strong class="example">Examples:</strong></p>

<pre>
<strong>Input:</strong> prices[] = [7, 10, 1, 3, 6, 9, 2]
<strong>Output:</strong> 8
<strong>Explanation:</strong> You can buy the stock on day 2 at price = 1 and sell it on day 5 at price = 9. Hence, the profit is 8.
</pre>

<pre>
<strong>Input:</strong> prices[] = [7, 6, 4, 3, 1]
<strong>Output:</strong> 0
<strong>Explanation:</strong> Here the prices are in decreasing order, hence if we buy any day then we cannot sell it at a greater price. Hence, the answer is 0.
</pre>

<pre>
<strong>Input:</strong> prices[] = [1, 3, 6, 9, 11]
<strong>Output:</strong> 10
<strong>Explanation:</strong> Since the array is sorted in increasing order, we can make maximum profit by buying at price[0] and selling at price[n-1].
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &le; prices.size() &le; 10<sup>5</sup></code></li>
	<li><code>0 &le; prices[i] &le; 10<sup>4</sup></code></li>
</ul>

<p>&nbsp;</p>
<p><strong>Expected Complexities:</strong></p>

<ul>
	<li><strong>Time Complexity:</strong> <code>O(n)</code></li>
	<li><strong>Auxiliary Space:</strong> <code>O(1)</code></li>
</ul>
