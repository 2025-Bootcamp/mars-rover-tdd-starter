
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
class MarsRoverTest {
    @Test
    void test_moveForwardFacingNorth() {
        // Given
        MarsRover rover = new MarsRover(0, 0, Direction.N);
        // When
        rover.execute("M");
        // Then
        assertEquals("(0, 1) N", rover.report());
    }
    @Test
    void test_moveForwardFacingSouth() {
        // Given
        MarsRover rover = new MarsRover(0, 0, Direction.S);
        // When
        rover.execute("M");
        // Then
        assertEquals("(0, -1) S", rover.report());
    }
    @Test
    void test_moveForwardFacingEast() {
        // Given
        MarsRover rover = new MarsRover(0, 0, Direction.E);
        // When
        rover.execute("M");
        // Then
        assertEquals("(1, 0) E", rover.report());
    }
    @Test
    void test_moveForwardFacingWest() {
        // Given
        MarsRover rover = new MarsRover(0, 0, Direction.W);
        // When
        rover.execute("M");
        // Then
        assertEquals("(-1, 0) W", rover.report());
    }
    @Test
    void test_moveBackFacingNorth() {
        // Given
        MarsRover rover = new MarsRover(0, 0, Direction.N);
        // When
        rover.execute("B");
        // Then
        assertEquals("(0, -1) N", rover.report());
    }
    @Test
    void test_moveBackFacingSouth() {
        // Given
        MarsRover rover = new MarsRover(0, 0, Direction.S);
        // When
        rover.execute("B");
        // Then
        assertEquals("(0, 1) S", rover.report());
    }
    @Test
    void test_moveBackFacingEast() {
        // Given
        MarsRover rover = new MarsRover(0, 0, Direction.E);
        // When
        rover.execute("B");
        // Then
        assertEquals("(-1, 0) E", rover.report());
    }
    @Test
    void test_moveBackFacingWest() {
        // Given
        MarsRover rover = new MarsRover(0, 0, Direction.W);
        // When
        rover.execute("B");
        // Then
        assertEquals("(1, 0) W", rover.report());
    }



}