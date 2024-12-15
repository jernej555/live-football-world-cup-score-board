# Live Football World Cup Score Board


## Implementation assumptions
* Since team can only play 1 team at a time update score and finish match API are designed around home team
* Thread safety achieved with ReentrantReadWriteLock (ideal for low-write, high-read workloads)