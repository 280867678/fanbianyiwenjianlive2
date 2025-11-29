package p063c.p118i.p182b.p184b;

import com.google.errorprone.annotations.CanIgnoreReturnValue;

/* renamed from: c.i.b.b.h0 */
/* loaded from: classes.dex */
public final class C2682h0 {
    /* JADX INFO: Access modifiers changed from: package-private */
    @CanIgnoreReturnValue
    /* renamed from: a */
    public static Object m13192a(Object obj, int i) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("at index " + i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @CanIgnoreReturnValue
    /* renamed from: b */
    public static Object[] m13193b(Object... objArr) {
        return m13194c(objArr, objArr.length);
    }

    @CanIgnoreReturnValue
    /* renamed from: c */
    static Object[] m13194c(Object[] objArr, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            m13192a(objArr[i2], i2);
        }
        return objArr;
    }

    /* renamed from: d */
    public static <T> T[] m13195d(T[] tArr, int i) {
        return (T[]) C2694j0.m13241b(tArr, i);
    }
}
