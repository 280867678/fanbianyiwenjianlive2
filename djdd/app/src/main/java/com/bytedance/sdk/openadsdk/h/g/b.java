package com.bytedance.sdk.openadsdk.h.g;

import com.pgl.sys.ces.out.ISdkLite;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: MD5.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static final MessageDigest f3302a = a();

    /* renamed from: b  reason: collision with root package name */
    private static final char[] f3303b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    private b() {
    }

    private static MessageDigest a() {
        try {
            return MessageDigest.getInstance(m2237("뿷锦朐").intern());
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    /* renamed from: ًًٌٌٍٍٍََُِّّّّْْْٕٕٜٖٟٓٝٗٓ٘٘٘ٓٛٙٝٛٙٔٔٛٚ  reason: not valid java name and contains not printable characters */
    private static String m2237(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 49050));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 38210));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 26405));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٌٌٍٍََُّّْٕٖٜٖٝٔٚٚٝٞٞٝٞٛٝٝٗٓٓٝ٘ٝٓٚ٘ٚ  reason: not valid java name and contains not printable characters */
    private static int m2238(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-638286107);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static String a(String str) {
        byte[] digest;
        MessageDigest messageDigest = f3302a;
        if (messageDigest == null) {
            return "";
        }
        byte[] bytes = str.getBytes(d.f3312a);
        synchronized (b.class) {
            digest = messageDigest.digest(bytes);
        }
        return a(digest);
    }

    public static String a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        char[] cArr = new char[bArr.length << 1];
        int i2 = 0;
        for (byte b2 : bArr) {
            int i3 = i2 + 1;
            char[] cArr2 = f3303b;
            cArr[i2] = cArr2[(b2 & 240) >> 4];
            i2 = i3 + 1;
            cArr[i3] = cArr2[b2 & 15];
        }
        return new String(cArr);
    }
}
