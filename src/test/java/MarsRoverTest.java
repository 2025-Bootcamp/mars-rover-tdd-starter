import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MarsRoverTest {
    @Test
    @DisplayName("一、汇报位置状态")
    void test_initial_position_and_direction() {
        // Given 火星车在坐标 (0, 0) 面向北方
        MarsRover rover = new MarsRover(0, 0, Direction.N);

        // When 创建火星车实例获取当前状态
        // Then 报告状态应为 "(0, 0) N"
        assertEquals("(0, 0) N", rover.report());
    }

    @Test
    @DisplayName("二、前后移动")
    void test_move_forward_north() {
        // Given 火星车在 (0, 0) 面向北方
        MarsRover rover = new MarsRover(0, 0, Direction.N);

        // When 执行命令 "M"
        rover.execute("M");

        // Then 报告状态应为 "(0, 1) N"
        assertEquals("(0, 1) N", rover.report());
    }

    @Test
    @DisplayName("二、前后移动")
    void test_move_backward_north() {
        // Given 火星车在 (0, 0) 面向北方
        MarsRover rover = new MarsRover(0, 0, Direction.N);

        // When 执行命令 "B"
        rover.execute("B");

        // Then 报告状态应为 "(0, -1) N"
        assertEquals("(0, -1) N", rover.report());
    }

    @Test
    @DisplayName("三、方向转动")
    void test_turn_left_from_north() {
        // Given 火星车在 (0, 0) 面向北方
        MarsRover rover = new MarsRover(0, 0, Direction.N);

        // When 执行命令 "L"
        rover.execute("L");

        // Then 报告状态应为 "(0, 0) W"
        assertEquals("(0, 0) W", rover.report());
    }

    @Test
    @DisplayName("三、方向转动")
    void test_turn_right_from_north() {
        // Given 火星车在 (0, 0) 面向北方
        MarsRover rover = new MarsRover(0, 0, Direction.N);

        // When 执行命令 "R"
        rover.execute("R");

        // Then 报告状态应为 "(0, 0) E"
        assertEquals("(0, 0) E", rover.report());
    }

    @Test
    @DisplayName("四、批量执行命令")
    void test_execute_multiple_commands() {
        // Given 火星车在 (0, 0) 面向北方
        MarsRover rover = new MarsRover(0, 0, Direction.N);

        // When 执行命令 "MRMLM"
        rover.execute("MRMLM");

        // Then 报告状态应为 "(1, 2) N"
        assertEquals("(1, 2) N", rover.report());
    }

    @Test
    @DisplayName("五、处理无效指令")
    void test_commands_with_invalid_command() {
        // Given 火星车接收到无效命令（如 "X"）
        MarsRover rover = new MarsRover(0, 0, Direction.N);

        // When 执行包含无效命令的指令串
        // Then 提示指令异常，拒绝执行
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> rover.execute("MXR"));
        assertEquals("命令包含非法字符，拒绝执行", exception.getMessage());
    }
}
