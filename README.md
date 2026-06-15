To run this program use these commands:

javac KevinBacon.java
java KevinBacon

Then you should write the source actor's name as it is written in the movies.txt, for example:
Enter the source actor: Damon, Matt

or

java KevinBacon.java <<< "Damon, Matt"

----------------------------------------------------------------

I created two classes: Graph and Vertex.

Vertex class holds:
- name: actor or movie name
- neighbors: list of connected vertices
- distance: distance from source actor (used in BFS), -1 means unvisited
- previous: previous vertex in the path (used in BFS)

Graph class holds:
- vertices: list of all Vertex objects

----------------------------------------------------------------


In this program, there are no direct edges between actors. Edges only exist between actors and movies.
I did not create movies as edges because every actor in a movie would have to be connected to the others.
If a movie has n actors, then each actor would need n-1 edges for this movie. But with this approach, we only need n edges for one movie.


GRAPH STRUCTURE (Bipartite Graph)

    ACTORS                    MOVIES                    ACTORS
    -------                   ------                    -------

                           +------------+
    [Damon, Matt] --------| Movie A    |-------- [Actor 1]
           |               +------------+              |
           |                                           |
           |               +------------+              |
           +---------------| Movie B    |--------------+
                           +------------+         
                                 |
                                 |
                           [Actor 2]


- Actors and movies are both vertices
- Edges only connect actors to movies (not actor to actor)
- This creates a bipartite graph structure


HOW BFS FINDS THE PATH

Since actors are connected through movies, the path looks like:
Damon -> Movie1 -> Actor2 -> Movie2 -> Actor3
  d=0     d=1       d=2       d=3       d=4

The movie acts as a "bridge" between actors.
So the real Bacon Number = distance / 2

Example:
- distance = 2 means Bacon Number = 1 (one movie apart)
- distance = 4 means Bacon Number = 2 (two movies apart)



