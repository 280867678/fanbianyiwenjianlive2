package cn.jiguang.p136z;

/* renamed from: cn.jiguang.z.a */
/* loaded from: classes.dex */
public class C1290a {
    /* renamed from: a */
    public static byte[] m18827a(byte[] bArr) {
        try {
            byte[] bArr2 = {32, 25, 8, 22, 17, 48};
            byte[] bArr3 = new byte[bArr.length];
            for (int i = 0; i < bArr.length; i++) {
                bArr3[i] = (byte) (bArr[i] ^ bArr2[(bArr.length + i) % bArr2.length]);
            }
            return bArr3;
        } catch (Throwable unused) {
            return new byte[0];
        }
    }

    /* renamed from: b */
    public static String m18826b(byte[] bArr) {
        return new String(m18827a(bArr));
    }
}
