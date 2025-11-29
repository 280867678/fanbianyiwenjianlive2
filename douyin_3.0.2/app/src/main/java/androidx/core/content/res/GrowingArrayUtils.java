package androidx.core.content.res;

import java.lang.reflect.Array;

/* renamed from: androidx.core.content.res.e */
/* loaded from: classes.dex */
final class GrowingArrayUtils {

    /* renamed from: a */
    static final /* synthetic */ boolean f3353a = !GrowingArrayUtils.class.desiredAssertionStatus();

    /* renamed from: a */
    public static int m35824a(int i) {
        if (i <= 4) {
            return 8;
        }
        return i * 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object[], java.lang.Object] */
    /* JADX WARN: Unknown variable types count: 1 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static <T> T[] m35818a(T[] r2, int r3, T r4) {
        /*
            boolean r0 = androidx.core.content.res.GrowingArrayUtils.f3353a
            if (r0 != 0) goto L_0x000e
            int r0 = r2.length
            if (r3 > r0) goto L_0x0008
            goto L_0x000e
        L_0x0008:
            java.lang.AssertionError r2 = new java.lang.AssertionError
            r2.<init>()
            throw r2
        L_0x000e:
            int r0 = r3 + 1
            int r1 = r2.length
            if (r0 <= r1) goto L_0x002a
            java.lang.Class r0 = r2.getClass()
            java.lang.Class r0 = r0.getComponentType()
            int r1 = m35824a(r3)
            java.lang.Object r0 = java.lang.reflect.Array.newInstance(r0, r1)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            r1 = 0
            java.lang.System.arraycopy(r2, r1, r0, r1, r3)
            r2 = r0
        L_0x002a:
            r2[r3] = r4
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.GrowingArrayUtils.m35818a(java.lang.Object[], int, java.lang.Object):java.lang.Object[]");
    }

    /* renamed from: a */
    public static int[] m35823a(int[] iArr, int i, int i2) {
        if (f3353a || i <= iArr.length) {
            if (i + 1 > iArr.length) {
                int[] iArr2 = new int[m35824a(i)];
                System.arraycopy(iArr, 0, iArr2, 0, i);
                iArr = iArr2;
            }
            iArr[i] = i2;
            return iArr;
        }
        throw new AssertionError();
    }

    /* renamed from: a */
    public static long[] m35820a(long[] jArr, int i, long j) {
        if (f3353a || i <= jArr.length) {
            if (i + 1 > jArr.length) {
                long[] jArr2 = new long[m35824a(i)];
                System.arraycopy(jArr, 0, jArr2, 0, i);
                jArr = jArr2;
            }
            jArr[i] = j;
            return jArr;
        }
        throw new AssertionError();
    }

    /* renamed from: a */
    public static boolean[] m35816a(boolean[] zArr, int i, boolean z) {
        if (f3353a || i <= zArr.length) {
            if (i + 1 > zArr.length) {
                boolean[] zArr2 = new boolean[m35824a(i)];
                System.arraycopy(zArr, 0, zArr2, 0, i);
                zArr = zArr2;
            }
            zArr[i] = z;
            return zArr;
        }
        throw new AssertionError();
    }

    /* renamed from: a */
    public static <T> T[] m35819a(T[] tArr, int i, int i2, T t) {
        if (!f3353a && i > tArr.length) {
            throw new AssertionError();
        } else if (i + 1 <= tArr.length) {
            System.arraycopy(tArr, i2, tArr, i2 + 1, i - i2);
            tArr[i2] = t;
            return tArr;
        } else {
            T[] tArr2 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), m35824a(i)));
            System.arraycopy(tArr, 0, tArr2, 0, i2);
            tArr2[i2] = t;
            System.arraycopy(tArr, i2, tArr2, i2 + 1, tArr.length - i2);
            return tArr2;
        }
    }

    /* renamed from: a */
    public static int[] m35822a(int[] iArr, int i, int i2, int i3) {
        if (!f3353a && i > iArr.length) {
            throw new AssertionError();
        } else if (i + 1 <= iArr.length) {
            System.arraycopy(iArr, i2, iArr, i2 + 1, i - i2);
            iArr[i2] = i3;
            return iArr;
        } else {
            int[] iArr2 = new int[m35824a(i)];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            iArr2[i2] = i3;
            System.arraycopy(iArr, i2, iArr2, i2 + 1, iArr.length - i2);
            return iArr2;
        }
    }

    /* renamed from: a */
    public static long[] m35821a(long[] jArr, int i, int i2, long j) {
        if (!f3353a && i > jArr.length) {
            throw new AssertionError();
        } else if (i + 1 <= jArr.length) {
            System.arraycopy(jArr, i2, jArr, i2 + 1, i - i2);
            jArr[i2] = j;
            return jArr;
        } else {
            long[] jArr2 = new long[m35824a(i)];
            System.arraycopy(jArr, 0, jArr2, 0, i2);
            jArr2[i2] = j;
            System.arraycopy(jArr, i2, jArr2, i2 + 1, jArr.length - i2);
            return jArr2;
        }
    }

    /* renamed from: a */
    public static boolean[] m35817a(boolean[] zArr, int i, int i2, boolean z) {
        if (!f3353a && i > zArr.length) {
            throw new AssertionError();
        } else if (i + 1 <= zArr.length) {
            System.arraycopy(zArr, i2, zArr, i2 + 1, i - i2);
            zArr[i2] = z;
            return zArr;
        } else {
            boolean[] zArr2 = new boolean[m35824a(i)];
            System.arraycopy(zArr, 0, zArr2, 0, i2);
            zArr2[i2] = z;
            System.arraycopy(zArr, i2, zArr2, i2 + 1, zArr.length - i2);
            return zArr2;
        }
    }

    private GrowingArrayUtils() {
    }
}
