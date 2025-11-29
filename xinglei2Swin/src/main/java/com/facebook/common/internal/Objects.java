package com.facebook.common.internal;

import java.util.Arrays;
import javax.annotation.CheckReturnValue;
import javax.annotation.Nullable;

public final class Objects {
    private Objects() {
    }

    @CheckReturnValue
    public static boolean equal(@Nullable Object obj, @Nullable Object obj2) {
        if (obj != obj2) {
            if (obj == null || obj.equals(obj2) == null) {
                return null;
            }
        }
        return true;
    }

    public static int hashCode(@Nullable Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    public static Objects$ToStringHelper toStringHelper(Object obj) {
        return new Objects$ToStringHelper(simpleName(obj.getClass()), null);
    }

    public static Objects$ToStringHelper toStringHelper(Class<?> cls) {
        return new Objects$ToStringHelper(simpleName(cls), null);
    }

    public static Objects$ToStringHelper toStringHelper(String str) {
        return new Objects$ToStringHelper(str, null);
    }

    private static String simpleName(Class<?> cls) {
        cls = cls.getName().replaceAll("\\$[0-9]+", "\\$");
        int lastIndexOf = cls.lastIndexOf(36);
        if (lastIndexOf == -1) {
            lastIndexOf = cls.lastIndexOf(46);
        }
        return cls.substring(lastIndexOf + 1);
    }

    public static <T> T firstNonNull(@Nullable T t, @Nullable T t2) {
        return t != null ? t : Preconditions.checkNotNull(t2);
    }
}
