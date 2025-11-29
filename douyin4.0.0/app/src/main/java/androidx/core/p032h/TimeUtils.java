package androidx.core.p032h;

import androidx.annotation.RestrictTo;
import java.io.PrintWriter;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.core.h.l */
/* loaded from: classes.dex */
public final class TimeUtils {
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

    /* renamed from: a */
    public static final int f4904a = 19;

    /* renamed from: b */
    private static final int f4905b = 60;

    /* renamed from: c */
    private static final int f4906c = 3600;

    /* renamed from: d */
    private static final int f4907d = 86400;

    /* renamed from: e */
    private static final Object f4908e = new Object();

    /* renamed from: f */
    private static char[] f4909f = new char[24];

    /* renamed from: a */
    private static int m39331a(int i, int i2, boolean z, int i3) {
        if (i > 99 || (z && i3 >= 3)) {
            return i2 + 3;
        }
        if (i > 9 || (z && i3 >= 2)) {
            return i2 + 2;
        }
        if (z || i > 0) {
            return i2 + 1;
        }
        return 0;
    }

    /* renamed from: a */
    private static int m39325a(char[] cArr, int i, char c, int i2, boolean z, int i3) {
        int i4;
        if (!z && i <= 0) {
            return i2;
        }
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

    /* renamed from: a */
    private static int m39330a(long j, int i) {
        char c;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        long j2 = j;
        if (f4909f.length < i) {
            f4909f = new char[i];
        }
        char[] cArr = f4909f;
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
            int a = m39331a(i2, 1, false, 0);
            int a2 = a + m39331a(i3, 1, a > 0, 2);
            int a3 = a2 + m39331a(i5, 1, a2 > 0, 2);
            int a4 = a3 + m39331a(i4, 1, a3 > 0, 2);
            i6 = 0;
            for (int a5 = a4 + m39331a(i9, 2, true, a4 > 0 ? 3 : 0) + 1; a5 < i; a5++) {
                cArr[i6] = ' ';
                i6++;
            }
        } else {
            i6 = 0;
        }
        cArr[i6] = c;
        int i11 = i6 + 1;
        boolean z = i != 0;
        int a6 = m39325a(cArr, i2, 'd', i11, false, 0);
        int a7 = m39325a(cArr, i3, 'h', a6, a6 != i11, z ? 2 : 0);
        int a8 = m39325a(cArr, i5, 'm', a7, a7 != i11, z ? 2 : 0);
        int a9 = m39325a(cArr, i4, 's', a8, a8 != i11, z ? 2 : 0);
        int a10 = m39325a(cArr, i9, 'm', a9, true, (!z || a9 == i11) ? 0 : 3);
        cArr[a10] = 's';
        return a10 + 1;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public static void m39326a(long j, StringBuilder sb) {
        synchronized (f4908e) {
            sb.append(f4909f, 0, m39330a(j, 0));
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public static void m39327a(long j, PrintWriter printWriter, int i) {
        synchronized (f4908e) {
            printWriter.print(new String(f4909f, 0, m39330a(j, i)));
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public static void m39328a(long j, PrintWriter printWriter) {
        m39327a(j, printWriter, 0);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public static void m39329a(long j, long j2, PrintWriter printWriter) {
        if (j == 0) {
            printWriter.print("--");
        } else {
            m39327a(j - j2, printWriter, 0);
        }
    }

    private TimeUtils() {
    }
}
