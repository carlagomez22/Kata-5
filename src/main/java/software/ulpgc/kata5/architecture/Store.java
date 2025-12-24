package software.ulpgc.kata5.architecture;

import java.util.stream.Stream;

public interface Store {
    Stream<Movie> movies();
}
