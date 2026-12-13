package com.github.ui.test.core;

import com.github.ui.test.core.assertion.UiTestAssertFactory;
import com.github.ui.test.core.component.UiTestComponentFactory;
import com.github.ui.test.core.predicate.UiTestComponentPredicateFactory;
import com.github.ui.test.core.selector.SelectorFactory;

import java.util.function.Supplier;

/**
 * A test environment contains all structures
 * provided by a specific framework for UI testing.
 * <p>
 * Choose a specific framework and initialize the environment
 * with this implementation.
 * Then, all functions like of {@link com.github.ui.test.core.component.UiTestComponent},
 * {@link com.github.ui.test.core.predicate.UiTestComponentPredicate}, ... use this
 * implementation
 * <p>
 * The environment is registered per thread to allow running UI tests in parallel.
 * Hence, each thread running UI tests has to set up and close its own environment.
 */
public abstract class UiTestEnvironment implements AutoCloseable {

    private static final ThreadLocal<UiTestEnvironment> INSTANCE = new ThreadLocal<>();

    /**
     * Getter for the environment registered for the current thread.
     *
     * @return the UI test environment
     * @throws IllegalStateException if no environment has been registered for the current thread.
     */
    public static UiTestEnvironment getEnvironment() {
        var instance = INSTANCE.get();
        if (instance == null) {
            throw new IllegalStateException("UiTestEnvironment has not been registered for the current thread.");
        }

        return instance;
    }

    /**
     * Ensures that the environment of the current thread
     * is of a given type.
     * If no environment is set, then the supplier is used to create a
     * new instance.
     *
     * @param environmentType     the environment type
     * @param environmentSupplier the environment supplier
     * @param <T>                 the type of the environment
     */
    protected static <T extends UiTestEnvironment> void ensureCorrectEnvironment(Class<T> environmentType, Supplier<T> environmentSupplier) {
        var instance = INSTANCE.get();
        if (instance == null) {
            instance = environmentSupplier.get();
            INSTANCE.set(instance);
        }

        if (!environmentType.isInstance(instance)) {
            throw new IllegalStateException("A different UiTestEnvironment has been registered.");
        }
    }

    /**
     * Removes the environment registered for the current thread.
     */
    protected static void unregisterEnvironment() {
        INSTANCE.remove();
    }

    @Override
    public abstract void close();

    /**
     * Getter for the component factory
     *
     * @return the component factory
     */
    public abstract UiTestComponentFactory getComponentFactory();

    /**
     * Getter for the predicate factory
     *
     * @return the predicate factory
     */
    public abstract UiTestComponentPredicateFactory getPredicateFactory();

    /**
     * Getter for the selector factory
     *
     * @return the selector factory
     */
    public abstract SelectorFactory getSelectorFactory();

    /**
     * Getter for the assert factory
     *
     * @return the assert factory
     */
    public abstract UiTestAssertFactory getAssertFactory();

}
