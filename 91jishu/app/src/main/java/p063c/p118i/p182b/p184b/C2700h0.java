package p063c.p118i.p182b.p184b;

import com.google.errorprone.annotations.CanIgnoreReturnValue;

/* renamed from: c.i.b.b.h0 */
/* loaded from: classes.dex */
public final class C2700h0 {
    /* JADX INFO: Access modifiers changed from: package-private */
    @CanIgnoreReturnValue
    /* renamed from: a */
    public static Object m16286a(Object obj, int i) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("at index " + i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @CanIgnoreReturnValue
    /* renamed from: b */
    public static Object[] m16285b(Object... objArr) {
        return m16284c(objArr, objArr.length);
    }

    @CanIgnoreReturnValue
    /* renamed from: c */
    static Object[] m16284c(Object[] objArr, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            m16286a(objArr[i2], i2);
        }
        return objArr;
    }

    /* renamed from: d */
    public static <T> T[] m16283d(T[] tArr, int i) {
        return (T[]) C2712j0.m16241b(tArr, i);
    }
}
