package software.ulpgc.kata5.architecture;

import java.util.stream.Stream;

public interface Recorder {
    void record(Stream<Movie> movies);
}
