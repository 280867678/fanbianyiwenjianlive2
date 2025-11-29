package p006b.p028g.p037k;

import java.io.PrintWriter;

/* renamed from: b.g.k.i */
/* loaded from: classes.dex */
public final class C1082i {

    /* renamed from: a */
    private static final Object f5645a = new Object();

    /* renamed from: b */
    private static char[] f5646b = new char[24];

    /* renamed from: a */
    private static int m21849a(int i, int i2, boolean z, int i3) {
        if (i > 99 || (z && i3 >= 3)) {
            return i2 + 3;
        }
        if (i > 9 || (z && i3 >= 2)) {
            return i2 + 2;
        }
        if (!z && i <= 0) {
            return 0;
        }
        return i2 + 1;
    }

    /* renamed from: b */
    public static void m21848b(long j, long j2, PrintWriter printWriter) {
        if (j == 0) {
            printWriter.print("--");
        } else {
            m21846d(j - j2, printWriter, 0);
        }
    }

    /* renamed from: c */
    public static void m21847c(long j, PrintWriter printWriter) {
        m21846d(j, printWriter, 0);
    }

    /* renamed from: d */
    public static void m21846d(long j, PrintWriter printWriter, int i) {
        synchronized (f5645a) {
            printWriter.print(new String(f5646b, 0, m21845e(j, i)));
        }
    }

    /* renamed from: e */
    private static int m21845e(long j, int i) {
        char c;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        long j2 = j;
        if (f5646b.length < i) {
            f5646b = new char[i];
        }
        char[] cArr = f5646b;
        int i7 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        if (i7 == 0) {
            int i8 = i - 1;
            while (i8 > 0) {
                cArr[0] = ' ';
            }
            cArr[0] = '0';
            return 1;
        }
        if (i7 > 0) {
            c = '+';
        } else {
            c = '-';
            j2 = -j2;
        }
        int i9 = (int) (j2 % 1000);
        int floor = (int) Math.floor(j2 / 1000);
        if (floor > 86400) {
            i2 = floor / 86400;
            floor -= 86400 * i2;
        } else {
            i2 = 0;
        }
        if (floor > 3600) {
            i3 = floor / 3600;
            floor -= i3 * 3600;
        } else {
            i3 = 0;
        }
        if (floor > 60) {
            int i10 = floor / 60;
            i4 = floor - (i10 * 60);
            i5 = i10;
        } else {
            i4 = floor;
            i5 = 0;
        }
        if (i != 0) {
            int m21849a = m21849a(i2, 1, false, 0);
            int m21849a2 = m21849a + m21849a(i3, 1, m21849a > 0, 2);
            int m21849a3 = m21849a2 + m21849a(i5, 1, m21849a2 > 0, 2);
            int m21849a4 = m21849a3 + m21849a(i4, 1, m21849a3 > 0, 2);
            i6 = 0;
            for (int m21849a5 = m21849a4 + m21849a(i9, 2, true, m21849a4 > 0 ? 3 : 0) + 1; m21849a5 < i; m21849a5++) {
                cArr[i6] = ' ';
                i6++;
            }
        } else {
            i6 = 0;
        }
        cArr[i6] = c;
        int i11 = i6 + 1;
        boolean z = i != 0;
        int m21844f = m21844f(cArr, i2, 'd', i11, false, 0);
        int m21844f2 = m21844f(cArr, i3, 'h', m21844f, m21844f != i11, z ? 2 : 0);
        int m21844f3 = m21844f(cArr, i5, 'm', m21844f2, m21844f2 != i11, z ? 2 : 0);
        int m21844f4 = m21844f(cArr, i4, 's', m21844f3, m21844f3 != i11, z ? 2 : 0);
        int m21844f5 = m21844f(cArr, i9, 'm', m21844f4, true, (!z || m21844f4 == i11) ? 0 : 3);
        cArr[m21844f5] = 's';
        return m21844f5 + 1;
    }

    /* renamed from: f */
    private static int m21844f(char[] cArr, int i, char c, int i2, boolean z, int i3) {
        int i4;
        if (z || i > 0) {
            if ((!z || i3 < 3) && i <= 99) {
                i4 = i2;
            } else {
                int i5 = i / 100;
                cArr[i2] = (char) (i5 + 48);
                i4 = i2 + 1;
                i -= i5 * 100;
            }
            if ((z && i3 >= 2) || i > 9 || i2 != i4) {
                int i6 = i / 10;
                cArr[i4] = (char) (i6 + 48);
                i4++;
                i -= i6 * 10;
            }
            cArr[i4] = (char) (i + 48);
            int i7 = i4 + 1;
            cArr[i7] = c;
            return i7 + 1;
        }
        return i2;
    }
}
