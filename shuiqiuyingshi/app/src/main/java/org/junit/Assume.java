package org.junit;

import java.util.Arrays;
import org.hamcrest.CoreMatchers;
import org.hamcrest.Matcher;
import org.junit.internal.AssumptionViolatedException;

/* loaded from: classes4.dex */
public class Assume {
    public static void assumeTrue(boolean b2) {
        assumeThat(Boolean.valueOf(b2), CoreMatchers.is(true));
    }

    public static void assumeFalse(boolean b2) {
        assumeTrue(!b2);
    }

    public static void assumeTrue(String message, boolean b2) {
        if (!b2) {
            throw new AssumptionViolatedException(message);
        }
    }

    public static void assumeFalse(String message, boolean b2) {
        assumeTrue(message, !b2);
    }

    public static void assumeNotNull(Object... objects) {
        assumeThat(Arrays.asList(objects), CoreMatchers.everyItem(CoreMatchers.notNullValue()));
    }

    public static <T> void assumeThat(T actual, Matcher<T> matcher) {
        if (!matcher.matches(actual)) {
            throw new AssumptionViolatedException((Object) actual, (Matcher<?>) matcher);
        }
    }

    public static <T> void assumeThat(String message, T actual, Matcher<T> matcher) {
        if (!matcher.matches(actual)) {
            throw new AssumptionViolatedException(message, actual, matcher);
        }
    }

    public static void assumeNoException(Throwable t) {
        assumeThat(t, CoreMatchers.nullValue());
    }

    public static void assumeNoException(String message, Throwable t) {
        assumeThat(message, t, CoreMatchers.nullValue());
    }
}
