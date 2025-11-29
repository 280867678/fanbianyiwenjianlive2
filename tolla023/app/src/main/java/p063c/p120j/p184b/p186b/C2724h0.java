package p063c.p120j.p184b.p186b;

import com.google.errorprone.annotations.CanIgnoreReturnValue;

/* renamed from: c.j.b.b.h0 */
/* loaded from: classes.dex */
public final class C2724h0 {
    /* JADX INFO: Access modifiers changed from: package-private */
    @CanIgnoreReturnValue
    /* renamed from: a */
    public static Object m17293a(Object obj, int i) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("at index " + i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @CanIgnoreReturnValue
    /* renamed from: b */
    public static Object[] m17292b(Object... objArr) {
        return m17291c(objArr, objArr.length);
    }

    @CanIgnoreReturnValue
    /* renamed from: c */
    static Object[] m17291c(Object[] objArr, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            m17293a(objArr[i2], i2);
        }
        return objArr;
    }

    /* renamed from: d */
    public static <T> T[] m17290d(T[] tArr, int i) {
        return (T[]) C2736j0.m17248b(tArr, i);
    }
}
