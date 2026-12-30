<!-- markdownlint-disable MD010 MD013 MD033 MD041 -->
<h2><a href="https://www.geeksforgeeks.org/problems/stock-buy-and-sell2615/1">7. Stock Buy and Sell – Multiple Transactions</a></h2><h3>Medium</h3><hr><p>Given an integer array <code>prices[]</code>, where <code>prices[i]</code> is the price of a given stock on the <code>i</code>th day. Each day you may decide to either buy or sell the stock at <code>prices[i]</code>, you can even buy and sell the stock on the same day, return the <strong>maximum profit</strong> that you can get.</p>

<p><strong>Note:</strong> A stock can only be sold if it has been bought previously and multiple stocks cannot be held on any given day.</p>

<p>&nbsp;</p>
<p><strong class="example">Examples:</strong></p>

<pre>
<strong>Input:</strong> prices[] = [100, 180, 260, 310, 40, 535, 695]
<strong>Output:</strong> 865
<strong>Explanation:</strong> Buy the stock on day 0 and sell it on day 3 =&gt; 310 - 100 = 210. Buy the stock on day 4 and sell it on day 6 =&gt; 695 - 40 = 655. Maximum Profit = 210 + 655 = 865.
</pre>

<pre>
<strong>Input:</strong> prices[] = [4, 2, 2, 2, 4]
<strong>Output:</strong> 2
<strong>Explanation:</strong> Buy the stock on day 3 and sell it on day 4 =&gt; 4 - 2 = 2. Maximum Profit = 2.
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
