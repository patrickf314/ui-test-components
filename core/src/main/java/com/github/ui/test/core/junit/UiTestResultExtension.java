package com.github.ui.test.core.junit;

import org.junit.jupiter.api.extension.AfterTestExecutionCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.ParameterContext;
import org.junit.jupiter.api.extension.ParameterResolutionException;
import org.junit.jupiter.api.extension.ParameterResolver;

/**
 * A JUnit extension which provides the {@link UiTestResult} as parameter for {@code @AfterEach} methods.
 * This allows closing a {@link com.github.ui.test.core.context.UiTestContext} depending on the test result:
 *
 * <pre>{@code
 * @AfterEach
 * void tearDown(UiTestResult result) {
 *     context.close(result.failed());
 * }
 * }</pre>
 */
public class UiTestResultExtension implements AfterTestExecutionCallback, ParameterResolver {

    private static final ExtensionContext.Namespace NAMESPACE = ExtensionContext.Namespace.create(UiTestResultExtension.class);

    @Override
    public void afterTestExecution(ExtensionContext context) {
        var result = new UiTestResult(context.getExecutionException().isPresent());
        context.getStore(NAMESPACE).put(UiTestResult.class, result);
    }

    @Override
    public boolean supportsParameter(ParameterContext parameterContext, ExtensionContext extensionContext) {
        return parameterContext.getParameter().getType() == UiTestResult.class;
    }

    @Override
    public UiTestResult resolveParameter(ParameterContext parameterContext, ExtensionContext extensionContext) {
        var result = extensionContext.getStore(NAMESPACE).get(UiTestResult.class, UiTestResult.class);
        if (result == null) {
            throw new ParameterResolutionException("UiTestResult is only available in @AfterEach methods.");
        }

        return result;
    }
}
