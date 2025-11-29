package com.bytedance.sdk.openadsdk.utils;

import com.pgl.sys.ces.out.ISdkLite;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SignatureException;
import javax.security.cert.Certificate;
import javax.security.cert.CertificateException;
import javax.security.cert.X509Certificate;

/* compiled from: VerifyCertsChain.java */
/* loaded from: classes.dex */
public class ah {
    public static boolean a(Certificate[] certificateArr) {
        if (certificateArr == null) {
            return true;
        }
        int length = certificateArr.length;
        int i2 = 0;
        while (i2 < length) {
            X509Certificate[] a2 = a(certificateArr, i2);
            if (!a(a2)) {
                return false;
            }
            i2 += a2.length;
        }
        return true;
    }

    /* renamed from: ًًٍٍٍُُُُُِِْْٜٖٖٟٖٕٕٙٔٗٝٗٙٝٚٓٓٞٝٔٞٝٞٗٙٙ  reason: not valid java name and contains not printable characters */
    private static int m2429(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-579100144);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٌٌٍٍٍََُِِِِّٕٕٟٜٖٟٟٙٞٞٞ٘ٔٛٙٓ٘ٔٗٗ٘ٓ  reason: not valid java name and contains not printable characters */
    private static String m2430(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 4909));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 65403));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 19707));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    private static X509Certificate[] a(Certificate[] certificateArr, int i2) {
        int i3 = i2;
        while (i3 < certificateArr.length - 1) {
            int i4 = i3 + 1;
            if (!((X509Certificate) certificateArr[i3]).getIssuerDN().equals(((X509Certificate) certificateArr[i4]).getSubjectDN())) {
                break;
            }
            i3 = i4;
        }
        int i5 = (i3 - i2) + 1;
        X509Certificate[] x509CertificateArr = new X509Certificate[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            x509CertificateArr[i6] = (X509Certificate) certificateArr[i2 + i6];
        }
        return x509CertificateArr;
    }

    private static boolean a(X509Certificate[] x509CertificateArr) {
        int length = x509CertificateArr.length;
        int i2 = 0;
        while (i2 < length - 1) {
            X509Certificate x509Certificate = x509CertificateArr[i2];
            i2++;
            try {
                x509Certificate.verify(x509CertificateArr[i2].getPublicKey());
            } catch (InvalidKeyException | NoSuchAlgorithmException | NoSuchProviderException | SignatureException | CertificateException e2) {
                e2.printStackTrace();
                return false;
            }
        }
        return true;
    }
}
