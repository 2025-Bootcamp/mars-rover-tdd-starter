import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MarsRoverTest {
    @Test
    @DisplayName("一、汇报位置状态")
    void test_initial_position_and_direction() {
        // Given
        MarsRover rover = new MarsRover(0, 0, Direction.N);

        // When & Then
        assertEquals("(0, 0) N", rover.report());
    }
}
