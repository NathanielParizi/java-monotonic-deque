# Monotonic deque in Java

Find the maximum or minimum of every contiguous window of a fixed width. The deque stores indices in arrival order so the oldest candidate is always at the front.

For a maximum, remove the front index when it leaves the window. Before adding the incoming value, remove candidates from the back whose values are smaller or equal. The new value is at least as large and expires later, so those candidates can never improve a future maximum. The remaining values decrease from front to back, putting the maximum at the front. For a minimum, reverse the comparison.

For example, when the width-three window slides from `[3, -1, -3]` to `[-1, -3, 5]`, the old maximum 3 expires. The incoming 5 displaces both smaller candidates and becomes the new maximum.

## Big O complexity

For n inputs and a window width k between 1 and n, either method takes **O(n) time**, **O(k) auxiliary space**, and **O(n − k + 1) output space**. Each index enters once and leaves at most once, so all deque removals together take linear time. An invalid width throws IllegalArgumentException.

## Run

```sh
javac MonotonicDeque.java
java MonotonicDeque
```

Expected maximums and minimums

```text
[3, 3, 5, 5, 6, 7]
[-1, -3, -3, -3, 3, 3]
```
