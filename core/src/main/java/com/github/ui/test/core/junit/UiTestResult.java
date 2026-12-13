package com.github.ui.test.core.junit;

/**
 * The result of a test execution, which can be injected into {@code @AfterEach} methods
 * by the {@link UiTestResultExtension}.
 *
 * @param failed whether the test has failed
 */
public record UiTestResult(boolean failed) {
}
