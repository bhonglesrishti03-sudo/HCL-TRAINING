# Memory Management

## Stack vs heap
- Each thread has its own JVM stack, containing method frames, local variables and partial results.
- The heap is shared across threads and stores objects and arrays.
- References may be stored in stack frames while the objects they refer to live on the heap.
- Class metadata is maintained in the method area; common HotSpot JVM implementations use native memory for Metaspace.

## Garbage collection
The garbage collector reclaims heap memory occupied by objects that are no longer reachable from GC roots. Developers generally do not manually free Java objects. Calling `System.gc()` is only a request/hint and does not guarantee immediate collection.

## Common memory pitfalls
- Keeping unnecessary references in static fields or long-lived collections.
- Not closing external resources such as files, sockets and database connections.
- Loading very large data sets into memory unnecessarily.
- Creating excessive temporary objects in performance-sensitive code.
- A memory leak in Java usually means objects remain reachable even though the application no longer needs them.

`OutOfMemoryError` and `StackOverflowError` are different: the former indicates a memory allocation failure; the latter commonly results from excessive call-stack use such as uncontrolled recursion.
