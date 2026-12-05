package software.ulpgc.pathfinder;

import org.jgrapht.Graph;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.SimpleWeightedGraph;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GraphContainerErrorsTest {
	// A-B conectados; E es un vertice aislado
	private final GraphContainer graph = new GraphContainer(graph());

	private static Graph<String, DefaultEdge> graph() {
		Graph<String, DefaultEdge> g = new SimpleWeightedGraph<>(DefaultEdge.class);
		g.addVertex("A");
		g.addVertex("B");
		g.addVertex("E");
		g.addEdge("A", "B");
		g.setEdgeWeight("A", "B", 2.5);
		return g;
	}

	@Test
	void elPesoDeUnCaminoExistenteEsLaSumaDeSusAristas() {
		assertEquals(2.5, graph.pathWeightBetween("A", "B"));
	}

	@Test
	void unVerticeInexistenteEnElPesoLanzaExcepcion() {
		assertThrows(IllegalArgumentException.class, () -> graph.pathWeightBetween("A", "Z"));
		assertThrows(IllegalArgumentException.class, () -> graph.pathWeightBetween("Z", "A"));
	}

	@Test
	void sinCaminoEntreVerticesExistentesLanzaExcepcion() {
		IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
				() -> graph.shortestPathBetween("A", "E"));
		assertEquals("No path exists between source and target", e.getMessage());
		assertThrows(IllegalArgumentException.class, () -> graph.pathWeightBetween("A", "E"));
	}
}
