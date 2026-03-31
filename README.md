# Acyclic-Checker
The acyclicity checker determines whether a directed graph contains a cycle using a sink elimination approach. It identifies vertices with zero out-degree, removes them, and updates predecessor vertices efficiently using adjacency lists.  If all vertices are removed, the graph is acyclic. Otherwise, DFS detects and reconstructs a cycle
