package com.interview;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class SolutionTest {

    @Test
    @DisplayName("Solution can be instantiated")
    void solutionCanBeInstantiated() {
        assertThat(new Solution()).isNotNull();
    }
}
