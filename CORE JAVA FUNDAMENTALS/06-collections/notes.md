# Collections Framework

## Main interfaces
- `List`: ordered, index-based, permits duplicates. Common implementations: `ArrayList`, `LinkedList`.
- `Set`: unique elements. `HashSet` has no guaranteed iteration order; `LinkedHashSet` preserves insertion order; `TreeSet` sorts.
- `Map`: key-value pairs with unique keys. `HashMap` is general-purpose and does not guarantee order; `LinkedHashMap` preserves insertion order; `TreeMap` sorts keys.
- `Queue`: commonly processes elements in FIFO order. `PriorityQueue` orders by priority/natural ordering rather than insertion order.

## Choosing HashMap vs alternatives
Use `HashMap` for fast average-case key lookup when ordering is not required. Use `LinkedHashMap` when insertion/access order matters. Use `TreeMap` when sorted keys or range queries are needed.

## Comparable vs Comparator
- `Comparable<T>` defines a class's natural ordering through `compareTo`.
- `Comparator<T>` defines external/custom ordering through `compare`.
- Comparators can be composed using methods such as `thenComparing`.

## Iteration
Use enhanced `for` for simple traversal, `Iterator` when safe removal during iteration is needed (`iterator.remove()`), and streams for declarative transformations. Avoid structurally modifying most collections directly inside an enhanced for loop.
