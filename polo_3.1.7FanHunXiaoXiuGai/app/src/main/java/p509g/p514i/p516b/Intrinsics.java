package p509g.p514i.p516b;

import com.amazonaws.services.p010s3.model.InstructionFileId;
import java.util.Arrays;
import kotlin.KotlinNullPointerException;

/* renamed from: g.i.b.d */
/* loaded from: classes2.dex */
public class Intrinsics {
    /* renamed from: a */
    public static void m379a() {
        KotlinNullPointerException kotlinNullPointerException = new KotlinNullPointerException();
        m375a(kotlinNullPointerException);
        throw kotlinNullPointerException;
    }

    /* renamed from: b */
    public static void m373b(Object obj, String str) {
        if (obj == null) {
            m376a(str);
            throw null;
        }
    }

    /* renamed from: a */
    public static void m377a(Object obj, String str) {
        if (obj == null) {
            IllegalStateException illegalStateException = new IllegalStateException(str + " must not be null");
            m375a(illegalStateException);
            throw illegalStateException;
        }
    }

    /* renamed from: a */
    public static void m376a(String str) {
        StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[3];
        String className = stackTraceElement.getClassName();
        String methodName = stackTraceElement.getMethodName();
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Parameter specified as non-null is null: method " + className + InstructionFileId.DOT + methodName + ", parameter " + str);
        m375a(illegalArgumentException);
        throw illegalArgumentException;
    }

    /* renamed from: a */
    public static boolean m378a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* renamed from: a */
    public static <T extends Throwable> T m375a(T t) {
        m374a((Throwable) t, Intrinsics.class.getName());
        return t;
    }

    /* renamed from: a */
    public static <T extends Throwable> T m374a(T t, String str) {
        StackTraceElement[] stackTrace = t.getStackTrace();
        int length = stackTrace.length;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            if (str.equals(stackTrace[i2].getClassName())) {
                i = i2;
            }
        }
        t.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i + 1, length));
        return t;
    }
}
