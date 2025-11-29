package e.j.b.s;

import com.tencent.qcloud.core.util.IOUtils;

/* compiled from: CodaBarWriter.java */
/* loaded from: classes.dex */
public final class b extends r {

    /* renamed from: a  reason: collision with root package name */
    public static final char[] f11163a = {'A', 'B', 'C', 'D'};

    /* renamed from: b  reason: collision with root package name */
    public static final char[] f11164b = {'T', 'N', '*', 'E'};

    /* renamed from: c  reason: collision with root package name */
    public static final char[] f11165c = {IOUtils.DIR_SEPARATOR_UNIX, ':', '+', '.'};

    /* renamed from: d  reason: collision with root package name */
    public static final char f11166d = f11163a[0];

    @Override // e.j.b.s.r
    public boolean[] a(String str) {
        int i2;
        if (str.length() < 2) {
            str = f11166d + str + f11166d;
        } else {
            char upperCase = Character.toUpperCase(str.charAt(0));
            char upperCase2 = Character.toUpperCase(str.charAt(str.length() - 1));
            boolean a2 = a.a(f11163a, upperCase);
            boolean a3 = a.a(f11163a, upperCase2);
            boolean a4 = a.a(f11164b, upperCase);
            boolean a5 = a.a(f11164b, upperCase2);
            if (a2) {
                if (!a3) {
                    throw new IllegalArgumentException("Invalid start/end guards: ".concat(String.valueOf(str)));
                }
            } else if (a4) {
                if (!a5) {
                    throw new IllegalArgumentException("Invalid start/end guards: ".concat(String.valueOf(str)));
                }
            } else if (a3 || a5) {
                throw new IllegalArgumentException("Invalid start/end guards: ".concat(String.valueOf(str)));
            } else {
                str = f11166d + str + f11166d;
            }
        }
        int i3 = 20;
        for (int i4 = 1; i4 < str.length() - 1; i4++) {
            if (Character.isDigit(str.charAt(i4)) || str.charAt(i4) == '-' || str.charAt(i4) == '$') {
                i3 += 9;
            } else if (a.a(f11165c, str.charAt(i4))) {
                i3 += 10;
            } else {
                throw new IllegalArgumentException("Cannot encode : '" + str.charAt(i4) + '\'');
            }
        }
        boolean[] zArr = new boolean[i3 + (str.length() - 1)];
        int i5 = 0;
        for (int i6 = 0; i6 < str.length(); i6++) {
            char upperCase3 = Character.toUpperCase(str.charAt(i6));
            if (i6 == 0 || i6 == str.length() - 1) {
                if (upperCase3 == '*') {
                    upperCase3 = 'C';
                } else if (upperCase3 == 'E') {
                    upperCase3 = 'D';
                } else if (upperCase3 == 'N') {
                    upperCase3 = 'B';
                } else if (upperCase3 == 'T') {
                    upperCase3 = 'A';
                }
            }
            int i7 = 0;
            while (true) {
                char[] cArr = a.f11157d;
                if (i7 >= cArr.length) {
                    i2 = 0;
                    break;
                } else if (upperCase3 == cArr[i7]) {
                    i2 = a.f11158e[i7];
                    break;
                } else {
                    i7++;
                }
            }
            int i8 = 0;
            boolean z = true;
            while (true) {
                int i9 = 0;
                while (i8 < 7) {
                    zArr[i5] = z;
                    i5++;
                    if (((i2 >> (6 - i8)) & 1) == 0 || i9 == 1) {
                        z = !z;
                        i8++;
                    } else {
                        i9++;
                    }
                }
                break;
            }
            if (i6 < str.length() - 1) {
                zArr[i5] = false;
                i5++;
            }
        }
        return zArr;
    }
}
