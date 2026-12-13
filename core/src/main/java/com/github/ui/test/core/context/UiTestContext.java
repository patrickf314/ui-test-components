package com.github.ui.test.core.context;

import com.github.ui.test.core.component.UiTestPage;
import com.github.ui.test.core.data.UiTestCookie;

import java.util.List;
import java.util.function.Function;

public interface UiTestContext {

    String getTestName();

    void close();

    /**
     * Closes the context. Implementations may use the test result to decide which artifacts
     * (e.g. traces) are kept.
     *
     * @param testFailed whether the test using this context has failed
     */
    default void close(boolean testFailed) {
        close();
    }

    <T extends UiTestPage> T openNewPage(Function<UiTestPageContext, T> pageConstructor, String baseUrl, String path);

    List<UiTestCookie> getCookies();

    void clearCookies();
}
