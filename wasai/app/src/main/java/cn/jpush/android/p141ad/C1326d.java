package cn.jpush.android.p141ad;

/* renamed from: cn.jpush.android.ad.d */
/* loaded from: classes.dex */
public class C1326d {
    /* renamed from: a */
    public static byte[] m18601a(byte[] bArr) {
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
    public static String m18600b(byte[] bArr) {
        return new String(m18601a(bArr));
    }
}
