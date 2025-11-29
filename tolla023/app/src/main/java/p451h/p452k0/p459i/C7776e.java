package p451h.p452k0.p459i;

import com.p385uc.crashsdk.export.LogType;
import p426f.p429c0.C7464p;
import p426f.p440x.p442c.C7603l;
import p451h.p452k0.C7687b;
import p466i.C7955i;

/* renamed from: h.k0.i.e */
/* loaded from: classes2.dex */
public final class C7776e {

    /* renamed from: d */
    private static final String[] f30630d;

    /* renamed from: e */
    public static final C7776e f30631e = new C7776e();

    /* renamed from: a */
    public static final C7955i f30627a = C7955i.f31122b.m629d("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* renamed from: b */
    private static final String[] f30628b = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    /* renamed from: c */
    private static final String[] f30629c = new String[64];

    static {
        String m2262v;
        String[] strArr = new String[LogType.UNEXP];
        for (int i = 0; i < 256; i++) {
            String binaryString = Integer.toBinaryString(i);
            C7603l.m1981d(binaryString, "Integer.toBinaryString(it)");
            m2262v = C7464p.m2262v(C7687b.m1601q("%8s", binaryString), ' ', '0', false, 4, null);
            strArr[i] = m2262v;
        }
        f30630d = strArr;
        String[] strArr2 = f30629c;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        for (int i2 = 0; i2 < 1; i2++) {
            int i3 = iArr[i2];
            String[] strArr3 = f30629c;
            strArr3[i3 | 8] = C7603l.m1974k(strArr3[i3], "|PADDED");
        }
        String[] strArr4 = f30629c;
        strArr4[4] = "END_HEADERS";
        strArr4[32] = "PRIORITY";
        strArr4[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i4 = 0; i4 < 3; i4++) {
            int i5 = iArr2[i4];
            for (int i6 = 0; i6 < 1; i6++) {
                int i7 = iArr[i6];
                String[] strArr5 = f30629c;
                int i8 = i7 | i5;
                strArr5[i8] = strArr5[i7] + "|" + strArr5[i5];
                strArr5[i8 | 8] = strArr5[i7] + "|" + strArr5[i5] + "|PADDED";
            }
        }
        int length = f30629c.length;
        for (int i9 = 0; i9 < length; i9++) {
            String[] strArr6 = f30629c;
            if (strArr6[i9] == null) {
                strArr6[i9] = f30630d[i9];
            }
        }
    }

    private C7776e() {
    }

    /* renamed from: a */
    public final String m1254a(int i, int i2) {
        String str;
        boolean z;
        int i3;
        Object obj;
        String str2;
        String str3;
        String m2261w;
        if (i2 == 0) {
            return "";
        }
        if (i != 2 && i != 3) {
            if (i == 4 || i == 6) {
                return i2 == 1 ? "ACK" : f30630d[i2];
            } else if (i != 7 && i != 8) {
                String[] strArr = f30629c;
                if (i2 < strArr.length) {
                    str = strArr[i2];
                    C7603l.m1982c(str);
                } else {
                    str = f30630d[i2];
                }
                String str4 = str;
                if (i == 5 && (i2 & 4) != 0) {
                    z = false;
                    i3 = 4;
                    obj = null;
                    str2 = "HEADERS";
                    str3 = "PUSH_PROMISE";
                } else if (i != 0 || (i2 & 32) == 0) {
                    return str4;
                } else {
                    z = false;
                    i3 = 4;
                    obj = null;
                    str2 = "PRIORITY";
                    str3 = "COMPRESSED";
                }
                m2261w = C7464p.m2261w(str4, str2, str3, z, i3, obj);
                return m2261w;
            }
        }
        return f30630d[i2];
    }

    /* renamed from: b */
    public final String m1253b(int i) {
        String[] strArr = f30628b;
        return i < strArr.length ? strArr[i] : C7687b.m1601q("0x%02x", Integer.valueOf(i));
    }

    /* renamed from: c */
    public final String m1252c(boolean z, int i, int i2, int i3, int i4) {
        return C7687b.m1601q("%s 0x%08x %5d %-13s %s", z ? "<<" : ">>", Integer.valueOf(i), Integer.valueOf(i2), m1253b(i3), m1254a(i3, i4));
    }
}
