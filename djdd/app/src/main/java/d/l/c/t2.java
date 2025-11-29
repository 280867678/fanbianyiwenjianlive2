package d.l.c;

/* loaded from: classes.dex */
public class t2 {
    private static void a(byte[] bArr) {
        if (bArr.length >= 2) {
            bArr[0] = 99;
            bArr[1] = 100;
        }
    }

    public static byte[] a(String str, byte[] bArr) {
        byte[] a2 = w.a(str);
        try {
            a(a2);
            return h6.a(a2, bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] b(String str, byte[] bArr) {
        byte[] a2 = w.a(str);
        try {
            a(a2);
            return h6.b(a2, bArr);
        } catch (Exception unused) {
            return null;
        }
    }
}
