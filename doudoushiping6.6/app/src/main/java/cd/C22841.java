package cd;

import java.lang.reflect.Array;

/* renamed from: cd.̗̗̗̗̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
final class C22841 {

    /* renamed from: ̗̖̙̖̖̖̙  reason: not valid java name and contains not printable characters */
    static final /* synthetic */ boolean f69314 = !C22841.class.desiredAssertionStatus();

    /* renamed from: ̙̙̗̙  reason: not valid java name and contains not printable characters */
    public static int m73285(int i) {
        if (i <= 4) {
            return 8;
        }
        return i * 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object[], java.lang.Object] */
    /* renamed from: ̗ */
    public static <T> T[] m68943(T[] tArr, int i, T t) {
        if (f69314 || i <= tArr.length) {
            if (i + 1 > tArr.length) {
                ?? r0 = (Object[]) Array.newInstance(tArr.getClass().getComponentType(), m73285(i));
                System.arraycopy(tArr, 0, r0, 0, i);
                tArr = r0;
            }
            tArr[i] = t;
            return tArr;
        }
        throw new AssertionError();
    }

    /* renamed from: ̗ */
    public static int[] m68948(int[] iArr, int i, int i2) {
        if (f69314 || i <= iArr.length) {
            if (i + 1 > iArr.length) {
                int[] iArr2 = new int[m73285(i)];
                System.arraycopy(iArr, 0, iArr2, 0, i);
                iArr = iArr2;
            }
            iArr[i] = i2;
            return iArr;
        }
        throw new AssertionError();
    }

    /* renamed from: ̗ */
    public static long[] m68945(long[] jArr, int i, long j) {
        if (f69314 || i <= jArr.length) {
            if (i + 1 > jArr.length) {
                long[] jArr2 = new long[m73285(i)];
                System.arraycopy(jArr, 0, jArr2, 0, i);
                jArr = jArr2;
            }
            jArr[i] = j;
            return jArr;
        }
        throw new AssertionError();
    }

    /* renamed from: ̗ */
    public static boolean[] m68941(boolean[] zArr, int i, boolean z) {
        if (f69314 || i <= zArr.length) {
            if (i + 1 > zArr.length) {
                boolean[] zArr2 = new boolean[m73285(i)];
                System.arraycopy(zArr, 0, zArr2, 0, i);
                zArr = zArr2;
            }
            zArr[i] = z;
            return zArr;
        }
        throw new AssertionError();
    }

    /* renamed from: ̗ */
    public static <T> T[] m68944(T[] tArr, int i, int i2, T t) {
        if (!f69314 && i > tArr.length) {
            throw new AssertionError();
        } else if (i + 1 <= tArr.length) {
            System.arraycopy(tArr, i2, tArr, i2 + 1, i - i2);
            tArr[i2] = t;
            return tArr;
        } else {
            T[] tArr2 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), m73285(i)));
            System.arraycopy(tArr, 0, tArr2, 0, i2);
            tArr2[i2] = t;
            System.arraycopy(tArr, i2, tArr2, i2 + 1, tArr.length - i2);
            return tArr2;
        }
    }

    /* renamed from: ̗ */
    public static int[] m68947(int[] iArr, int i, int i2, int i3) {
        if (!f69314 && i > iArr.length) {
            throw new AssertionError();
        } else if (i + 1 <= iArr.length) {
            System.arraycopy(iArr, i2, iArr, i2 + 1, i - i2);
            iArr[i2] = i3;
            return iArr;
        } else {
            int[] iArr2 = new int[m73285(i)];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            iArr2[i2] = i3;
            System.arraycopy(iArr, i2, iArr2, i2 + 1, iArr.length - i2);
            return iArr2;
        }
    }

    /* renamed from: ̗ */
    public static long[] m68946(long[] jArr, int i, int i2, long j) {
        if (!f69314 && i > jArr.length) {
            throw new AssertionError();
        } else if (i + 1 <= jArr.length) {
            System.arraycopy(jArr, i2, jArr, i2 + 1, i - i2);
            jArr[i2] = j;
            return jArr;
        } else {
            long[] jArr2 = new long[m73285(i)];
            System.arraycopy(jArr, 0, jArr2, 0, i2);
            jArr2[i2] = j;
            System.arraycopy(jArr, i2, jArr2, i2 + 1, jArr.length - i2);
            return jArr2;
        }
    }

    /* renamed from: ̗ */
    public static boolean[] m68942(boolean[] zArr, int i, int i2, boolean z) {
        if (!f69314 && i > zArr.length) {
            throw new AssertionError();
        } else if (i + 1 <= zArr.length) {
            System.arraycopy(zArr, i2, zArr, i2 + 1, i - i2);
            zArr[i2] = z;
            return zArr;
        } else {
            boolean[] zArr2 = new boolean[m73285(i)];
            System.arraycopy(zArr, 0, zArr2, 0, i2);
            zArr2[i2] = z;
            System.arraycopy(zArr, i2, zArr2, i2 + 1, zArr.length - i2);
            return zArr2;
        }
    }

    private C22841() {
    }
}
