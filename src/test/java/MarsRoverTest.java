
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MarsRoverTest {
    @Test
    void test_move_forward_facing_north() {
        // Given
        MarsRover rover = new MarsRover(0, 0, Direction.N);
        // When
        rover.execute("M");
        // Then
        assertEquals("(0, 1) N", rover.report());
    }
    @Test
    void test_move_forward_facing_south() {
        // Given
        MarsRover rover = new MarsRover(0, 0, Direction.S);
        // When
        rover.execute("M");
        // Then
        assertEquals("(0, -1) S", rover.report());
    }
    @Test
    void test_move_forward_facing_east() {
        // Given
        MarsRover rover = new MarsRover(0, 0, Direction.E);
        // When
        rover.execute("M");
        // Then
        assertEquals("(1, 0) E", rover.report());
    }
    @Test
    void test_move_forward_facing_west() {
        // Given
        MarsRover rover = new MarsRover(0, 0, Direction.W);
        // When
        rover.execute("M");
        // Then
        assertEquals("(-1, 0) W", rover.report());
    }
    @Test
    void test_move_back_facing_north() {
        // Given
        MarsRover rover = new MarsRover(0, 0, Direction.N);
        // When
        rover.execute("B");
        // Then
        assertEquals("(0, -1) N", rover.report());
    }
    @Test
    void test_move_back_facing_south() {
        // Given
        MarsRover rover = new MarsRover(0, 0, Direction.S);
        // When
        rover.execute("B");
        // Then
        assertEquals("(0, 1) S", rover.report());
    }
    @Test
    void test_move_back_facing_east() {
        // Given
        MarsRover rover = new MarsRover(0, 0, Direction.E);
        // When
        rover.execute("B");
        // Then
        assertEquals("(-1, 0) E", rover.report());
    }
    @Test
    void test_move_back_facing_west() {
        // Given
        MarsRover rover = new MarsRover(0, 0, Direction.W);
        // When
        rover.execute("B");
        // Then
        assertEquals("(1, 0) W", rover.report());
    }
    @Test
    void test_from_north_turn_left() {
        // Given
        MarsRover rover = new MarsRover(0, 0, Direction.N);
        // When
        rover.execute("L");
        // Then
        assertEquals("(0, 0) W", rover.report());
    }
    @Test
    void test_from_south_turn_left() {
        // Given
        MarsRover rover = new MarsRover(0, 0, Direction.S);
        // When
        rover.execute("L");
        // Then
        assertEquals("(0, 0) E", rover.report());
    }
    @Test
    void test_from_east_turn_left() {
        // Given
        MarsRover rover = new MarsRover(0, 0, Direction.E);
        // When
        rover.execute("L");
        // Then
        assertEquals("(0, 0) N", rover.report());
    }
    @Test
    void test_from_west_turn_left() {
        // Given
        MarsRover rover = new MarsRover(0, 0, Direction.W);
        // When
        rover.execute("L");
        // Then
        assertEquals("(0, 0) S", rover.report());
    }
    @Test
    void test_from_north_turn_right() {
        // Given
        MarsRover rover = new MarsRover(0, 0, Direction.N);
        // When
        rover.execute("R");
        // Then
        assertEquals("(0, 0) E", rover.report());
    }
    @Test
    void test_from_south_turn_right() {
        // Given
        MarsRover rover = new MarsRover(0, 0, Direction.S);
        // When
        rover.execute("R");
        // Then
        assertEquals("(0, 0) W", rover.report());
    }
    @Test
    void test_from_east_turn_right() {
        // Given
        MarsRover rover = new MarsRover(0, 0, Direction.E);
        // When
        rover.execute("R");
        // Then
        assertEquals("(0, 0) S", rover.report());
    }
    @Test
    void test_from_west_turn_right() {
        // Given
        MarsRover rover = new MarsRover(0, 0, Direction.W);
        // When
        rover.execute("R");
        // Then
        assertEquals("(0, 0) N", rover.report());
    }

    @Test
    void test_execute_batch_commands() {
        // Given
        MarsRover rover = new MarsRover(0, 0, Direction.N);
        // When
        rover.execute("MRMLM");
        // Then
        assertEquals("(1, 2) N", rover.report());
    }
    @Test
    void test_invalidCommandThrowsException() {
        MarsRover rover = new MarsRover(0, 0, Direction.N);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            rover.execute("MABCD");
        });
        assertEquals("Wrong command", exception.getMessage());
    }





}