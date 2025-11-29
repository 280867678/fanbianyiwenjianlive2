package p446h.p447i0.p454i;

import com.p380uc.crashsdk.export.LogType;
import p421f.p424c0.C7122p;
import p421f.p435x.p437c.C7261l;
import p446h.p447i0.C7340b;
import p460i.C7589i;

/* renamed from: h.i0.i.e */
/* loaded from: classes2.dex */
public final class C7428e {

    /* renamed from: d */
    private static final String[] f29867d;

    /* renamed from: e */
    public static final C7428e f29868e = new C7428e();

    /* renamed from: a */
    public static final C7589i f29864a = C7589i.f30253b.m591d("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* renamed from: b */
    private static final String[] f29865b = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    /* renamed from: c */
    private static final String[] f29866c = new String[64];

    static {
        String m2137u;
        String[] strArr = new String[LogType.UNEXP];
        for (int i = 0; i < 256; i++) {
            String binaryString = Integer.toBinaryString(i);
            C7261l.m1864d(binaryString, "Integer.toBinaryString(it)");
            m2137u = C7122p.m2137u(C7340b.m1499q("%8s", binaryString), ' ', '0', false, 4, null);
            strArr[i] = m2137u;
        }
        f29867d = strArr;
        String[] strArr2 = f29866c;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        for (int i2 = 0; i2 < 1; i2++) {
            int i3 = iArr[i2];
            String[] strArr3 = f29866c;
            strArr3[i3 | 8] = C7261l.m1857k(strArr3[i3], "|PADDED");
        }
        String[] strArr4 = f29866c;
        strArr4[4] = "END_HEADERS";
        strArr4[32] = "PRIORITY";
        strArr4[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i4 = 0; i4 < 3; i4++) {
            int i5 = iArr2[i4];
            for (int i6 = 0; i6 < 1; i6++) {
                int i7 = iArr[i6];
                String[] strArr5 = f29866c;
                int i8 = i7 | i5;
                strArr5[i8] = strArr5[i7] + "|" + strArr5[i5];
                strArr5[i8 | 8] = strArr5[i7] + "|" + strArr5[i5] + "|PADDED";
            }
        }
        int length = f29866c.length;
        for (int i9 = 0; i9 < length; i9++) {
            String[] strArr6 = f29866c;
            if (strArr6[i9] == null) {
                strArr6[i9] = f29867d[i9];
            }
        }
    }

    private C7428e() {
    }

    /* renamed from: a */
    public final String m1155a(int i, int i2) {
        String str;
        boolean z;
        int i3;
        Object obj;
        String str2;
        String str3;
        String m2136v;
        if (i2 == 0) {
            return "";
        }
        if (i != 2 && i != 3) {
            if (i == 4 || i == 6) {
                return i2 == 1 ? "ACK" : f29867d[i2];
            } else if (i != 7 && i != 8) {
                String[] strArr = f29866c;
                if (i2 < strArr.length) {
                    str = strArr[i2];
                    C7261l.m1865c(str);
                } else {
                    str = f29867d[i2];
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
                m2136v = C7122p.m2136v(str4, str2, str3, z, i3, obj);
                return m2136v;
            }
        }
        return f29867d[i2];
    }

    /* renamed from: b */
    public final String m1154b(int i) {
        String[] strArr = f29865b;
        return i < strArr.length ? strArr[i] : C7340b.m1499q("0x%02x", Integer.valueOf(i));
    }

    /* renamed from: c */
    public final String m1153c(boolean z, int i, int i2, int i3, int i4) {
        return C7340b.m1499q("%s 0x%08x %5d %-13s %s", z ? "<<" : ">>", Integer.valueOf(i), Integer.valueOf(i2), m1154b(i3), m1155a(i3, i4));
    }
}
