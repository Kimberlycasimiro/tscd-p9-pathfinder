package software.ulpgc.pathfinder;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FileGraphLoaderTest {
	@TempDir
	Path dir;

	private GraphContainer load(String content) throws IOException {
		Path file = dir.resolve("graph.csv");
		Files.writeString(file, content);
		return new FileGraphLoader(file.toFile()).load();
	}

	@Test
	void cargaElGrafoYCalculaElCaminoMasCorto() throws IOException {
		GraphContainer graph = load("A,B,1\nB,C,2\nA,C,5\n");
		assertEquals(List.of("A", "B", "C"), graph.shortestPathBetween("A", "C"));
		assertEquals(3.0, graph.pathWeightBetween("A", "C"));
	}

	@Test
	void ignoraLasLineasConFormatoIncorrecto() throws IOException {
		GraphContainer graph = load("A,B,1\nlinea sin comas\nB,C,no-es-un-numero\n");
		assertEquals(1.0, graph.pathWeightBetween("A", "B"));
		assertThrows(IllegalArgumentException.class, () -> graph.pathWeightBetween("A", "C"));
	}

	@Test
	void unFicheroInexistenteLanzaIOException() {
		FileGraphLoader loader = new FileGraphLoader(new File(dir.toFile(), "no-existe.csv"));
		assertThrows(IOException.class, loader::load);
	}
}
