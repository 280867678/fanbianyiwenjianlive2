package e.j0.j;

import b.a.a.a.a;
import d.j.b.d;
import e.j0.c;
import f.h;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: d  reason: collision with root package name */
    public static final String[] f3213d;

    /* renamed from: e  reason: collision with root package name */
    public static final e f3214e = new e();

    /* renamed from: a  reason: collision with root package name */
    public static final h f3210a = h.f3438f.b("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* renamed from: b  reason: collision with root package name */
    public static final String[] f3211b = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    /* renamed from: c  reason: collision with root package name */
    public static final String[] f3212c = new String[64];

    static {
        String[] strArr = new String[256];
        for (int i = 0; i < 256; i++) {
            String binaryString = Integer.toBinaryString(i);
            d.c(binaryString, "Integer.toBinaryString(it)");
            String h = c.h("%8s", binaryString);
            d.d(h, "$this$replace");
            String replace = h.replace(' ', '0');
            d.c(replace, "(this as java.lang.Strin…replace(oldChar, newChar)");
            strArr[i] = replace;
        }
        f3213d = strArr;
        String[] strArr2 = f3212c;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        for (int i2 = 0; i2 < 1; i2++) {
            int i3 = iArr[i2];
            String[] strArr3 = f3212c;
            strArr3[i3 | 8] = strArr3[i3] + ((Object) "|PADDED");
        }
        String[] strArr4 = f3212c;
        strArr4[4] = "END_HEADERS";
        strArr4[32] = "PRIORITY";
        strArr4[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i4 = 0; i4 < 3; i4++) {
            int i5 = iArr2[i4];
            for (int i6 = 0; i6 < 1; i6++) {
                int i7 = iArr[i6];
                String[] strArr5 = f3212c;
                int i8 = i7 | i5;
                strArr5[i8] = strArr5[i7] + "|" + strArr5[i5];
                StringBuilder sb = new StringBuilder();
                sb.append(strArr5[i7]);
                sb.append("|");
                strArr5[i8 | 8] = a.g(sb, strArr5[i5], "|PADDED");
            }
        }
        int length = f3212c.length;
        for (int i9 = 0; i9 < length; i9++) {
            String[] strArr6 = f3212c;
            if (strArr6[i9] == null) {
                strArr6[i9] = f3213d[i9];
            }
        }
    }

    public final String a(int i) {
        String[] strArr = f3211b;
        return i < strArr.length ? strArr[i] : c.h("0x%02x", Integer.valueOf(i));
    }

    public final String b(boolean z, int i, int i2, int i3, int i4) {
        String str;
        String str2;
        String str3;
        String str4;
        String a2 = a(i3);
        if (i4 == 0) {
            str = "";
        } else {
            if (!(i3 == 2 || i3 == 3)) {
                if (i3 == 4 || i3 == 6) {
                    str = i4 == 1 ? "ACK" : f3213d[i4];
                } else if (!(i3 == 7 || i3 == 8)) {
                    String[] strArr = f3212c;
                    if (i4 < strArr.length) {
                        str2 = strArr[i4];
                        d.b(str2);
                    } else {
                        str2 = f3213d[i4];
                    }
                    if (i3 == 5 && (i4 & 4) != 0) {
                        str4 = "HEADERS";
                        str3 = "PUSH_PROMISE";
                    } else if (i3 != 0 || (i4 & 32) == 0) {
                        str = str2;
                    } else {
                        str4 = "PRIORITY";
                        str3 = "COMPRESSED";
                    }
                    str = d.m.e.q(str2, str4, str3, false, 4);
                }
            }
            str = f3213d[i4];
        }
        return c.h("%s 0x%08x %5d %-13s %s", z ? "<<" : ">>", Integer.valueOf(i), Integer.valueOf(i2), a2, str);
    }
}
