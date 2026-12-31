# Design HashSet

| Field | Value |
|-------|-------|
| **Platform** | LeetCode |
| **Difficulty** | Easy |
| **Language** | java |
| **Solved On** | December 31, 2026 |
| **Link** | [View Problem](https://leetcode.com/problems/design-hashset/) |
| **Runtime** | 15 ms |
| **Memory** | 56.8 MB |

## Approach

we hashed the val of the key as index of the array

## Problem Description

<div class="lce-company-row" id="lce-company-row"><button class="lce-company-chip" title="Wix has asked this, but not in the last 6 months"><img src="https://www.google.com/s2/favicons?domain=wix.com&amp;sz=32">Wix</button><button class="lce-company-chip" title="Google has asked this, but not in the last 6 months"><img src="https://www.google.com/s2/favicons?domain=google.com&amp;sz=32">Google</button><button class="lce-company-chip" title="Bloomberg has asked this, but not in the last 6 months"><img src="https://www.google.com/s2/favicons?domain=bloomberg.com&amp;sz=32">Bloomberg</button><button class="lce-company-chip" title="Meta has asked this, but not in the last 6 months"><img src="https://www.google.com/s2/favicons?domain=meta.com&amp;sz=32">Meta</button><button class="lce-company-chip" title="Amazon has asked this, but not in the last 6 months"><img src="https://www.google.com/s2/favicons?domain=amazon.com&amp;sz=32">Amazon</button></div><p>Design a HashSet without using any built-in hash table libraries.</p>

<p>Implement <code>MyHashSet</code> class:</p>

<ul>
	<li><code>void add(key)</code> Inserts the value <code>key</code> into the HashSet.</li>
	<li><code>bool contains(key)</code> Returns whether the value <code>key</code> exists in the HashSet or not.</li>
	<li><code>void remove(key)</code> Removes the value <code>key</code> in the HashSet. If <code>key</code> does not exist in the HashSet, do nothing.</li>
</ul>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre style="display: block;"><strong>Input</strong>
["MyHashSet", "add", "add", "contains", "contains", "add", "contains", "remove", "contains"]
[[], [1], [2], [1], [3], [2], [2], [2], [2]]
<strong>Output</strong>
[null, null, null, true, false, null, true, null, false]

<strong>Explanation</strong>
MyHashSet myHashSet = new MyHashSet();
myHashSet.add(1);      // set = [1]
myHashSet.add(2);      // set = [1, 2]
myHashSet.contains(1); // return True
myHashSet.contains(3); // return False, (not found)
myHashSet.add(2);      // set = [1, 2]
myHashSet.contains(2); // return True
myHashSet.remove(2);   // set = [1]
myHashSet.contains(2); // return False, (already removed)</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>0 &lt;= key &lt;= 10<sup>6</sup></code></li>
	<li>At most <code>10<sup>4</sup></code> calls will be made to <code>add</code>, <code>remove</code>, and <code>contains</code>.</li>
</ul>


##  Top Community Optimal Approach

<details>
<summary>Click to expand</summary>

**Title**: The "One Liner" solution that you should NOT give!!
**Author**: [@irounik](https://leetcode.com/irounik/)
**Upvotes**: 149 👍
**Link**: [View Original Post](https://leetcode.com/problems/design-hashset/solutions/1621844/)

---

So this is something you should not do, because we are here to learn something.
Never the less OOPs is very powerful, and here\'s a perfect example: 
```
// Let inheritece handle every thing
class MyHashSet extends HashSet<Integer> {}
```

</details>
