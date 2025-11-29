package p054c.p055a.p060e;

import java.io.IOException;
import p054c.p055a.Util;
import p462d.ByteString;

/* renamed from: c.a.e.e */
/* loaded from: classes.dex */
public final class Http2 {

    /* renamed from: a */
    static final ByteString f4618a = ByteString.m274a("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* renamed from: d */
    private static final String[] f4621d = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    /* renamed from: b */
    static final String[] f4619b = new String[64];

    /* renamed from: c */
    static final String[] f4620c = new String[256];

    static {
        int[] iArr;
        int i = 0;
        int i2 = 0;
        while (true) {
            String[] strArr = f4620c;
            if (i2 >= strArr.length) {
                break;
            }
            strArr[i2] = Util.m21471a("%8s", Integer.toBinaryString(i2)).replace(' ', '0');
            i2++;
        }
        String[] strArr2 = f4619b;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr2 = {1};
        strArr2[8] = "PADDED";
        for (int i3 : iArr2) {
            f4619b[i3 | 8] = f4619b[i3] + "|PADDED";
        }
        String[] strArr3 = f4619b;
        strArr3[4] = "END_HEADERS";
        strArr3[32] = "PRIORITY";
        strArr3[36] = "END_HEADERS|PRIORITY";
        for (int i4 : new int[]{4, 32, 36}) {
            for (int i5 : iArr2) {
                int i6 = i5 | i4;
                f4619b[i6] = f4619b[i5] + '|' + f4619b[i4];
                f4619b[i6 | 8] = f4619b[i5] + '|' + f4619b[i4] + "|PADDED";
            }
        }
        while (true) {
            String[] strArr4 = f4619b;
            if (i < strArr4.length) {
                if (strArr4[i] == null) {
                    strArr4[i] = f4620c[i];
                }
                i++;
            } else {
                return;
            }
        }
    }

    private Http2() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static IllegalArgumentException m21383a(String str, Object... objArr) {
        throw new IllegalArgumentException(Util.m21471a(str, objArr));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static IOException m21381b(String str, Object... objArr) throws IOException {
        throw new IOException(Util.m21471a(str, objArr));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m21382a(boolean z, int i, int i2, byte b, byte b2) {
        String[] strArr = f4621d;
        String a = b < strArr.length ? strArr[b] : Util.m21471a("0x%02x", Byte.valueOf(b));
        String a2 = m21384a(b, b2);
        Object[] objArr = new Object[5];
        objArr[0] = z ? "<<" : ">>";
        objArr[1] = Integer.valueOf(i);
        objArr[2] = Integer.valueOf(i2);
        objArr[3] = a;
        objArr[4] = a2;
        return Util.m21471a("%s 0x%08x %5d %-13s %s", objArr);
    }

    /* renamed from: a */
    static String m21384a(byte b, byte b2) {
        if (b2 == 0) {
            return "";
        }
        switch (b) {
            case 2:
            case 3:
            case 7:
            case 8:
                return f4620c[b2];
            case 4:
            case 6:
                return b2 == 1 ? "ACK" : f4620c[b2];
            case 5:
            default:
                String[] strArr = f4619b;
                String str = b2 < strArr.length ? strArr[b2] : f4620c[b2];
                if (b != 5 || (b2 & 4) == 0) {
                    return (b != 0 || (b2 & 32) == 0) ? str : str.replace("PRIORITY", "COMPRESSED");
                }
                return str.replace("HEADERS", "PUSH_PROMISE");
        }
    }
}
