package p448h.p449i0.p456i;

import com.p381uc.crashsdk.export.LogType;
import p423f.p426c0.C7095p;
import p423f.p437x.p439c.C7234l;
import p448h.p449i0.C7313b;
import p462i.C7562i;

/* renamed from: h.i0.i.e */
/* loaded from: classes2.dex */
public final class C7401e {

    /* renamed from: d */
    private static final String[] f27018d;

    /* renamed from: e */
    public static final C7401e f27019e = new C7401e();

    /* renamed from: a */
    public static final C7562i f27015a = C7562i.f27404b.mo26082d("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* renamed from: b */
    private static final String[] f27016b = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    /* renamed from: c */
    private static final String[] f27017c = new String[64];

    static {
        String m30323u;
        String[] strArr = new String[LogType.UNEXP];
        for (int i = 0; i < 256; i++) {
            String binaryString = Integer.toBinaryString(i);
            C7234l.m30616d(binaryString, "Integer.toBinaryString(it)");
            m30323u = C7095p.m30323u(C7313b.m31015q("%8s", binaryString), ' ', '0', false, 4, null);
            strArr[i] = m30323u;
        }
        f27018d = strArr;
        String[] strArr2 = f27017c;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        for (int i2 = 0; i2 < 1; i2++) {
            int i3 = iArr[i2];
            String[] strArr3 = f27017c;
            strArr3[i3 | 8] = C7234l.m30623k(strArr3[i3], "|PADDED");
        }
        String[] strArr4 = f27017c;
        strArr4[4] = "END_HEADERS";
        strArr4[32] = "PRIORITY";
        strArr4[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i4 = 0; i4 < 3; i4++) {
            int i5 = iArr2[i4];
            for (int i6 = 0; i6 < 1; i6++) {
                int i7 = iArr[i6];
                String[] strArr5 = f27017c;
                int i8 = i7 | i5;
                strArr5[i8] = strArr5[i7] + "|" + strArr5[i5];
                strArr5[i8 | 8] = strArr5[i7] + "|" + strArr5[i5] + "|PADDED";
            }
        }
        int length = f27017c.length;
        for (int i9 = 0; i9 < length; i9++) {
            String[] strArr6 = f27017c;
            if (strArr6[i9] == null) {
                strArr6[i9] = f27018d[i9];
            }
        }
    }

    private C7401e() {
    }

    /* renamed from: a */
    public final String mo25570a(int i, int i2) {
        String str;
        boolean z;
        int i3;
        Object obj;
        String str2;
        String str3;
        String m30324v;
        if (i2 == 0) {
            return "";
        }
        if (i != 2 && i != 3) {
            if (i == 4 || i == 6) {
                return i2 == 1 ? "ACK" : f27018d[i2];
            } else if (i != 7 && i != 8) {
                String[] strArr = f27017c;
                if (i2 < strArr.length) {
                    str = strArr[i2];
                    C7234l.m30615c(str);
                } else {
                    str = f27018d[i2];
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
                m30324v = C7095p.m30324v(str4, str2, str3, z, i3, obj);
                return m30324v;
            }
        }
        return f27018d[i2];
    }

    /* renamed from: b */
    public final String mo25571b(int i) {
        String[] strArr = f27016b;
        return i < strArr.length ? strArr[i] : C7313b.m31015q("0x%02x", Integer.valueOf(i));
    }

    /* renamed from: c */
    public final String mo25572c(boolean z, int i, int i2, int i3, int i4) {
        return C7313b.m31015q("%s 0x%08x %5d %-13s %s", z ? "<<" : ">>", Integer.valueOf(i), Integer.valueOf(i2), mo25571b(i3), mo25570a(i3, i4));
    }
}
