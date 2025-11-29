package com.amazonaws.util;

/* loaded from: classes2.dex */
public enum Base16 {
    ;
    

    /* renamed from: a */
    private static final Base16Codec f9121a = new Base16Codec();

    public static String encodeAsString(byte... bArr) {
        if (bArr == null) {
            return null;
        }
        return bArr.length == 0 ? "" : CodecUtils.toStringDirect(f9121a.mo61961a(bArr));
    }

    public static byte[] encode(byte[] bArr) {
        return (bArr == null || bArr.length == 0) ? bArr : f9121a.mo61961a(bArr);
    }

    public static byte[] decode(String str) {
        if (str == null) {
            return null;
        }
        if (str.length() == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[str.length()];
        return f9121a.mo61960a(bArr, CodecUtils.sanitize(str, bArr));
    }

    public static byte[] decode(byte[] bArr) {
        return (bArr == null || bArr.length == 0) ? bArr : f9121a.mo61960a(bArr, bArr.length);
    }
}
