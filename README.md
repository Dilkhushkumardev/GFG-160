<div align="center">

<img src="https://raw.githubusercontent.com/PushMyCode-HQ/PushMyCode-HQ.github.io/main/128.png" width="70" height="70" alt="PushMyCode Logo" />

# 🧠 GFG-160 — Coding Solutions

![Total Solved](https://img.shields.io/badge/Total_Solved-1-blue?style=for-the-badge)
![Streak](https://img.shields.io/badge/Streak-1_days-orange?style=for-the-badge)
![Last Synced](https://img.shields.io/badge/Last_Synced-2026--12--25-green?style=for-the-badge)

> 🚀 Styled after [**PushMyCode**](https://github.com/PushMyCode-HQ) — solve it, forget it, it's on GitHub.

</div>

---

## 📊 Stats

| Difficulty | Solved |
|:---:|:---:|
| 🟢 Easy | **1** |
| 🟡 Medium | **0** |
| 🔴 Hard | **0** |
| **Total** | **1** |

## 🛠️ Languages

| Language | Solutions |
|:---:|:---:|
| Java | **1** |

## 📂 Repository Structure

```
📦 GFG-160/
├── README.md
└── Day01_SecondLargest.java
```

---

## 📋 Solved Problems

| Day | Problem | Difficulty | Language | Complexity | Solution |
|:---:|:---|:---:|:---:|:---:|:---:|
| 01 | [Second Largest](https://practice.geeksforgeeks.org/problems/second-largest3735/1) | ![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green) | Java | `O(n)` / `O(1)` | [Day01_SecondLargest.java](./Day01_SecondLargest.java) |

<details>
<summary><b>📄 Day 01: Second Largest — Problem & Solution Details</b></summary>

### Second Largest

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

#### Problem

Given an array of positive integers **arr[]**, return the second largest element from the array. If the second largest element doesn't exist then return **-1**.

> **Note:** The second largest element should not be equal to the largest element.

**Examples:**

```
Input: arr[] = [12, 35, 1, 10, 34, 1]
Output: 34
Explanation: The largest element of the array is 35 and the second largest element is 34.
```

```
Input: arr[] = [10, 5, 10]
Output: 5
Explanation: The largest element of the array is 10 and the second largest element is 5.
```

```
Input: arr[] = [10, 10, 10]
Output: -1
Explanation: The largest element of the array is 10 and the second largest element does not exist.
```

**Constraints:**
- `2 <= arr.size() <= 10^5`
- `1 <= arr[i] <= 10^5`

#### Solution

**Language:** Java  
**Time Complexity:** `O(n)`  
**Auxiliary Space:** `O(1)`  
**Submitted:** 2026-12-25  

```java
class Solution {
    public int getSecondLargest(int[] arr) {
        // code here
        int largest = -1;
        int secondLargest = -1;
        
        for(int num : arr){
            if(num > largest){
                secondLargest = largest;
                largest = num;
            }else if(num > secondLargest && num != largest){
                secondLargest = num;
            }
        }
        return secondLargest;
    }
}
```

🔗 [View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/second-largest3735/1)

</details>

---

<div align="center">

*Last updated: 2026-12-25* · Styled after [**PushMyCode**](https://github.com/PushMyCode-HQ)

</div>
