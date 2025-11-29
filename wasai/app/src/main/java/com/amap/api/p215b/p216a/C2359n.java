package com.amap.api.p215b.p216a;

import com.autonavi.amap.mapcore.tools.GlMapUtil;
import com.huawei.hms.framework.common.ContainerUtils;
import com.tencent.qcloud.core.util.IOUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* compiled from: Encrypt.java */
/* renamed from: com.amap.api.b.a.n */
/* loaded from: classes.dex */
public class C2359n {

    /* renamed from: a */
    private static final char[] f11411a = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', IOUtils.DIR_SEPARATOR_UNIX};

    /* renamed from: b */
    private static final byte[] f11412b = new byte[128];

    static {
        for (int i = 0; i < 128; i++) {
            f11412b[i] = -1;
        }
        for (int i2 = 65; i2 <= 90; i2++) {
            f11412b[i2] = (byte) (i2 - 65);
        }
        for (int i3 = 97; i3 <= 122; i3++) {
            f11412b[i3] = (byte) ((i3 - 97) + 26);
        }
        for (int i4 = 48; i4 <= 57; i4++) {
            f11412b[i4] = (byte) ((i4 - 48) + 52);
        }
        byte[] bArr = f11412b;
        bArr[43] = 62;
        bArr[47] = 63;
    }

    /* renamed from: a */
    public static byte[] m13159a(byte[] bArr) throws CertificateException, InvalidKeySpecException, NoSuchAlgorithmException, NullPointerException, IOException, InvalidKeyException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException {
        KeyGenerator instance = KeyGenerator.getInstance("AES");
        if (instance == null) {
            return null;
        }
        instance.init(256);
        byte[] encoded = instance.generateKey().getEncoded();
        PublicKey d = C2369s.m13073d();
        if (d == null) {
            return null;
        }
        byte[] a = m13158a(encoded, d);
        byte[] a2 = m13157a(encoded, bArr);
        byte[] bArr2 = new byte[a.length + a2.length];
        System.arraycopy(a, 0, bArr2, 0, a.length);
        System.arraycopy(a2, 0, bArr2, a.length, a2.length);
        return bArr2;
    }

    /* renamed from: b */
    public static String m13154b(byte[] bArr) {
        try {
            return m13149d(bArr);
        } catch (Throwable th) {
            C2222ab.m13687a(th, "er", "e64");
            return null;
        }
    }

    /* renamed from: a */
    public static String m13160a(String str) {
        return C2369s.m13081a(m13155b(str));
    }

    /* renamed from: c */
    public static String m13151c(byte[] bArr) {
        try {
            return m13149d(bArr);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    static byte[] m13157a(byte[] bArr, byte[] bArr2) {
        try {
            return m13153b(bArr, bArr2);
        } catch (Throwable th) {
            C2222ab.m13687a(th, "er", "asEn");
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m13156a(byte[] bArr, byte[] bArr2, byte[] bArr3) throws Exception {
        return m13148d(bArr, bArr2, bArr3);
    }

    /* renamed from: b */
    private static byte[] m13153b(byte[] bArr, byte[] bArr2) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException {
        return m13150c(bArr, bArr2, C2369s.m13076c());
    }

    /* renamed from: b */
    public static byte[] m13152b(byte[] bArr, byte[] bArr2, byte[] bArr3) throws IllegalBlockSizeException, InvalidKeyException, BadPaddingException, NoSuchAlgorithmException, NoSuchPaddingException {
        return m13150c(bArr, bArr2, bArr3);
    }

    /* renamed from: c */
    private static byte[] m13150c(byte[] bArr, byte[] bArr2, byte[] bArr3) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, BadPaddingException, IllegalBlockSizeException {
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr3);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        Cipher instance = Cipher.getInstance("AES/CBC/PKCS5Padding");
        try {
            instance.init(1, secretKeySpec, ivParameterSpec);
        } catch (InvalidAlgorithmParameterException e) {
            e.printStackTrace();
        }
        return instance.doFinal(bArr2);
    }

    /* renamed from: d */
    private static byte[] m13148d(byte[] bArr, byte[] bArr2, byte[] bArr3) throws Exception {
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr3);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        Cipher instance = Cipher.getInstance("AES/CBC/PKCS5Padding");
        instance.init(2, secretKeySpec, ivParameterSpec);
        return instance.doFinal(bArr2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static byte[] m13158a(byte[] bArr, Key key) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException {
        Cipher instance = Cipher.getInstance(C2369s.m13075c(C2376z.f11441a));
        instance.init(1, key);
        return instance.doFinal(bArr);
    }

    /* renamed from: b */
    public static byte[] m13155b(String str) {
        int i;
        byte b;
        int i2;
        byte b2;
        int i3 = 0;
        if (str == null) {
            return new byte[0];
        }
        byte[] a = C2369s.m13085a(str);
        int length = a.length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        while (i3 < length) {
            while (true) {
                i = i3 + 1;
                b = f11412b[a[i3]];
                if (i >= length || b != -1) {
                    break;
                }
                i3 = i;
            }
            if (b == -1) {
                break;
            }
            while (true) {
                i2 = i + 1;
                b2 = f11412b[a[i]];
                if (i2 >= length || b2 != -1) {
                    break;
                }
                i = i2;
            }
            if (b2 == -1) {
                break;
            }
            byteArrayOutputStream.write((b << 2) | ((b2 & 48) >>> 4));
            while (i2 != length) {
                int i4 = i2 + 1;
                byte b3 = a[i2];
                if (b3 == 61) {
                    return byteArrayOutputStream.toByteArray();
                }
                byte b4 = f11412b[b3];
                if (i4 < length && b4 == -1) {
                    i2 = i4;
                } else if (b4 == -1) {
                    break;
                } else {
                    byteArrayOutputStream.write(((b2 & 15) << 4) | ((b4 & 60) >>> 2));
                    while (i4 != length) {
                        int i5 = i4 + 1;
                        byte b5 = a[i4];
                        if (b5 == 61) {
                            return byteArrayOutputStream.toByteArray();
                        }
                        byte b6 = f11412b[b5];
                        if (i5 < length && b6 == -1) {
                            i4 = i5;
                        } else if (b6 == -1) {
                            break;
                        } else {
                            byteArrayOutputStream.write(b6 | ((b4 & 3) << 6));
                            i3 = i5;
                        }
                    }
                    return byteArrayOutputStream.toByteArray();
                }
            }
            return byteArrayOutputStream.toByteArray();
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: d */
    private static String m13149d(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        int length = bArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            int i2 = i + 1;
            int i3 = bArr[i] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD;
            if (i2 == length) {
                stringBuffer.append(f11411a[i3 >>> 2]);
                stringBuffer.append(f11411a[(i3 & 3) << 4]);
                stringBuffer.append("==");
                break;
            }
            int i4 = i2 + 1;
            int i5 = bArr[i2] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD;
            if (i4 == length) {
                stringBuffer.append(f11411a[i3 >>> 2]);
                stringBuffer.append(f11411a[((i3 & 3) << 4) | ((i5 & GlMapUtil.DEVICE_DISPLAY_DPI_MEDIAN) >>> 4)]);
                stringBuffer.append(f11411a[(i5 & 15) << 2]);
                stringBuffer.append(ContainerUtils.KEY_VALUE_DELIMITER);
                break;
            }
            i = i4 + 1;
            int i6 = bArr[i4] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD;
            stringBuffer.append(f11411a[i3 >>> 2]);
            stringBuffer.append(f11411a[((i3 & 3) << 4) | ((i5 & GlMapUtil.DEVICE_DISPLAY_DPI_MEDIAN) >>> 4)]);
            stringBuffer.append(f11411a[((i5 & 15) << 2) | ((i6 & 192) >>> 6)]);
            stringBuffer.append(f11411a[i6 & 63]);
        }
        return stringBuffer.toString();
    }
}
