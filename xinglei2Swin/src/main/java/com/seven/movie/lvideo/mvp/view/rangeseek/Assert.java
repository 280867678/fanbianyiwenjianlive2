package com.seven.movie.lvideo.mvp.view.rangeseek;

public class Assert {
    public static <T> T fail(Object obj) {
        throw new AssertionError(obj);
    }

    public static <T> T fail() {
        throw new AssertionError("failure");
    }

    public static void assertNotNull(Object obj) {
        if (obj == null) {
            throw new AssertionError("unexpected null");
        }
    }

    public static void assertNull(Object obj) {
        assertEquals(null, obj);
    }

    public static void assertTrue(Object obj) {
        assertEquals(Boolean.valueOf(true), obj);
    }

    public static void assertFalse(Object obj) {
        assertEquals(Boolean.valueOf(false), obj);
    }

    public static void assertEquals(int i, int i2) {
        assertEquals(Integer.valueOf(i), Integer.valueOf(i2));
    }

    public static void assertEquals(Object obj, Object obj2) {
        if (obj == obj2) {
            return;
        }
        if (obj == null || obj2 == null || !obj.equals(obj2)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("expected ");
            stringBuilder.append(obj);
            stringBuilder.append(", got ");
            stringBuilder.append(obj2);
            throw new AssertionError(stringBuilder.toString());
        }
    }

    public static void assertNotEquals(Object obj, Object obj2) {
        if (obj.equals(obj2) != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("unexpected equality: ");
            stringBuilder.append(obj2);
            throw new AssertionError(stringBuilder.toString());
        }
    }

    public static void assertSame(Object obj, Object obj2) {
        if (obj != obj2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("expected ");
            stringBuilder.append(obj);
            stringBuilder.append(", got ");
            stringBuilder.append(obj2);
            throw new AssertionError(stringBuilder.toString());
        }
    }

    public static void assertNotSame(Object obj, Object obj2) {
        if (obj == obj2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("unexpected ");
            stringBuilder.append(obj2);
            throw new AssertionError(stringBuilder.toString());
        }
    }

    public static void assertGreaterThan(int i, int i2) {
        if (i <= i2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("unexpected ");
            stringBuilder.append(i);
            stringBuilder.append(" <= ");
            stringBuilder.append(i2);
            throw new AssertionError(stringBuilder.toString());
        }
    }

    public static void assertLessOrEqual(int i, int i2) {
        if (i > i2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("unexpected ");
            stringBuilder.append(i);
            stringBuilder.append(" > ");
            stringBuilder.append(i2);
            throw new AssertionError(stringBuilder.toString());
        }
    }
}
