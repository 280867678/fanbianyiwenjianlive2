package com;

import java.io.IOException;
import org.eclipse.jetty.http.AbstractC20557o;

/* compiled from: ۢۢۖۢۢۖۖۢۢۖۖۖۢۢۖۖۢۢۖۢۢۖۖۖۖۖۢۖۢۢ */
/* renamed from: com.oV */
/* loaded from: classes6.dex */
public final class C8588oV {

    /* renamed from: a */
    public static final C3492bg f27685a = C3492bg.encodeUtf8("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* renamed from: b */
    public static final String[] f27686b = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    /* renamed from: c */
    public static final String[] f27687c = new String[64];

    /* renamed from: d */
    public static final String[] f27688d = new String[256];

    static {
        int i;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            String[] strArr = f27688d;
            if (i3 >= strArr.length) {
                break;
            }
            strArr[i3] = C8600oh.m42072a("%8s", Integer.toBinaryString(i3)).replace(' ', '0');
            i3++;
        }
        String[] strArr2 = f27687c;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        for (int i4 = 0; i4 < 1; i4++) {
            f27687c[iArr[i4] | 8] = f27687c[i] + "|PADDED";
        }
        String[] strArr3 = f27687c;
        strArr3[4] = "END_HEADERS";
        strArr3[32] = "PRIORITY";
        strArr3[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i5 = 0; i5 < 3; i5++) {
            int i6 = iArr2[i5];
            for (int i7 = 0; i7 < 1; i7++) {
                int i8 = iArr[i7];
                int i9 = i8 | i6;
                f27687c[i9] = f27687c[i8] + '|' + f27687c[i6];
                f27687c[i9 | 8] = f27687c[i8] + '|' + f27687c[i6] + "|PADDED";
            }
        }
        while (true) {
            String[] strArr4 = f27687c;
            if (i2 < strArr4.length) {
                if (strArr4[i2] == null) {
                    strArr4[i2] = f27688d[i2];
                }
                i2++;
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public static IllegalArgumentException m42092a(String str, Object... objArr) {
        throw new IllegalArgumentException(C8600oh.m42072a(str, objArr));
    }

    /* renamed from: a */
    public static String m42091a(boolean z, int i, int i2, byte b, byte b2) {
        String str;
        String str2;
        String str3;
        String[] strArr = f27686b;
        String a = b < strArr.length ? strArr[b] : C8600oh.m42072a("0x%02x", Byte.valueOf(b));
        if (b2 == 0) {
            str = "";
        } else {
            if (!(b == 2 || b == 3)) {
                if (b == 4 || b == 6) {
                    str = b2 == 1 ? "ACK" : f27688d[b2];
                } else if (!(b == 7 || b == 8)) {
                    String[] strArr2 = f27687c;
                    String str4 = b2 < strArr2.length ? strArr2[b2] : f27688d[b2];
                    if (b == 5 && (b2 & 4) != 0) {
                        str2 = "HEADERS";
                        str3 = "PUSH_PROMISE";
                    } else if (b != 0 || (b2 & AbstractC20557o.f63715b) == 0) {
                        str = str4;
                    } else {
                        str2 = "PRIORITY";
                        str3 = "COMPRESSED";
                    }
                    str = str4.replace(str2, str3);
                }
            }
            str = f27688d[b2];
        }
        Object[] objArr = new Object[5];
        objArr[0] = z ? "<<" : ">>";
        objArr[1] = Integer.valueOf(i);
        objArr[2] = Integer.valueOf(i2);
        objArr[3] = a;
        objArr[4] = str;
        return C8600oh.m42072a("%s 0x%08x %5d %-13s %s", objArr);
    }

    /* renamed from: b */
    public static IOException m42090b(String str, Object... objArr) {
        throw new IOException(C8600oh.m42072a(str, objArr));
    }
}
