package p044b.p047c.p049b;

import java.util.Arrays;
import java.util.List;

/* renamed from: b.c.b.d */
/* loaded from: classes.dex */
public class Intrinsics {
    private Intrinsics() {
    }

    /* renamed from: a */
    public static void m21621a(Object obj, String str) {
        if (obj == null) {
            throw ((IllegalStateException) m21619a(new IllegalStateException(str + " must not be null")));
        }
    }

    /* renamed from: b */
    public static void m21617b(Object obj, String str) {
        if (obj == null) {
            m21620a(str);
        }
    }

    /* renamed from: a */
    private static void m21620a(String str) {
        StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[3];
        String className = stackTraceElement.getClassName();
        String methodName = stackTraceElement.getMethodName();
        throw ((IllegalArgumentException) m21619a(new IllegalArgumentException("Parameter specified as non-null is null: method " + className + "." + methodName + ", parameter " + str)));
    }

    /* renamed from: a */
    public static boolean m21622a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* renamed from: a */
    private static <T extends Throwable> T m21619a(T t) {
        return (T) m21618a((Throwable) t, Intrinsics.class.getName());
    }

    /* renamed from: a */
    static <T extends Throwable> T m21618a(T t, String str) {
        StackTraceElement[] stackTrace = t.getStackTrace();
        int length = stackTrace.length;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            if (str.equals(stackTrace[i2].getClassName())) {
                i = i2;
            }
        }
        List subList = Arrays.asList(stackTrace).subList(i + 1, length);
        t.setStackTrace((StackTraceElement[]) subList.toArray(new StackTraceElement[subList.size()]));
        return t;
    }
}
