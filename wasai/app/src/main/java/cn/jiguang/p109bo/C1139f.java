package cn.jiguang.p109bo;

/* renamed from: cn.jiguang.bo.f */
/* loaded from: classes.dex */
public class C1139f {
    /* renamed from: a */
    public static String m19773a(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (byte b : bArr) {
            m19774a(stringBuffer, b);
            stringBuffer.append(' ');
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    private static void m19774a(StringBuffer stringBuffer, byte b) {
        stringBuffer.append("0123456789ABCDEF".charAt((b >> 4) & 15));
        stringBuffer.append("0123456789ABCDEF".charAt(b & 15));
    }
}
