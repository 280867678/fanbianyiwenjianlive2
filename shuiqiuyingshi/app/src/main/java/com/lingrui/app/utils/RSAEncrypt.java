package com.lingrui.app.utils;

import java.io.ByteArrayOutputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;

/* loaded from: classes6.dex */
public class RSAEncrypt {
    public static final Charset CHARSET_UTF8 = StandardCharsets.UTF_8;
    public static final String ECB_PKCS1_PADDING = "RSA/ECB/PKCS1Padding";
    public static final String KEY_ALGORITHM = "RSA";
    private static final int MAX_DECRYPT_BLOCK = 128;
    private static final int MAX_ENCRYPT_BLOCK = 117;
    public static final String REQUEST_PRIVATE_KEY = "MIICdgIBADANBgkqhkiG9w0BAQEFAASCAmAwggJcAgEAAoGBAMEO6DeJ3g+VTCEm\nlbjOD7ZrbPk79+xzla7/+Vx11dxevGd11mh3ECfRXuyX4igbJWDBjAZkL6JsAWjW\nMmvTXD4AWQTdj1AP/2t8RnFjQcngrd3mnX34BgXA304CUOepY+NUR+hvFpJZ1elw\n05xSLHAL8KnmrgWartsgOEa2yd01AgMBAAECgYBIr/coqgTssxaVyLRIf3UVBr9h\n231ODnrGB+R4NnmN3jFrdseCT4nKpB7sT4c7+HSLSHQTF/eDXMzvDu6vAEZS/TXu\nrea9SMV4JVx5s+UhAVkNQcLPt60Uy32n2dvWHxBJ0iOwra1FxEGKUzkXJNOGl5Ry\n432YBVoFmQdWL9RuIQJBAPom20VXQtMCguOnUMioMNBMrYhv5LPYxtghHIrGn+/3\n57aWl57guUyPym/Zhr9QsTlAfBEc5+s4FH6PU1VdfI0CQQDFkllcvEcNVrQ3F2HB\nF69Ngf+WUNuhG0gtqJbVohSRHHXuagrMxDJnuAf8A22gRsn8OpCKmngCdmcmp/kl\nsv1JAkEA3PWvn8tZcov4U+C6AdRW8deZPTghGx9zXPu6e3bBVbVzzpusqCE2bENi\n/HN3i8xaDwk/zdnrnaE2sSgm4vOmDQJAEUrF14ADF//GtiutuqDADyCZpiZdkrQ4\nlQZ0bS5Kboj3KW7Oky142+sXh88lASow84qMrBTo/A4w6Qk6nToVQQJAcYDg6M+5\nAjXLsOv8iZQ0ZZVxDIAHAe0sY/jE2zfN6K8CuLNYxCdBSnxdeILzsku2NwwPBaLf\no7/Tl0rg7sO0AQ==\n";
    public static final String REQUEST_PUBLIC_KEY = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDBDug3id4PlUwhJpW4zg+2a2z5\nO/fsc5Wu//lcddXcXrxnddZodxAn0V7sl+IoGyVgwYwGZC+ibAFo1jJr01w+AFkE\n3Y9QD/9rfEZxY0HJ4K3d5p19+AYFwN9OAlDnqWPjVEfobxaSWdXpcNOcUixwC/Cp\n5q4Fmq7bIDhGtsndNQIDAQAB\n";
    public static final String RESPONSE_PRIVATE_KEY = "MIICdwIBADANBgkqhkiG9w0BAQEFAASCAmEwggJdAgEAAoGBAL7WXD09MzbK8i3I\n0Rsg76zuRFEItrQ908umVh5hRbbiNVLVc53e9Ex0jfAlstQXxkV3rR2bT7ThRz6Z\nnpLuYpbMsAmbUXuhaJW9eHVoM7KlpJhlUCOdK1RoqHeFJUfj0qKaL1/O18Sztd4l\nFHumW5Hz0mWjtbUgimEelJvpfjs1AgMBAAECgYBwFEFUDg94DLUzQo/c2PkqnT0u\nQmnbbbxoDKbjbMme4TfkEEy42WqtRH7gHaPrgJMH1YOssbycRPqsv1gsfykS1luO\nTAO0EIZKRx1caZsdJfc17rRrCitP9jcBmXm7lX16OH5A1ffbOICy/MKFVs7ON836\nqN3v24j1t0aActKYQQJBAPlet22mfeFe7GpDM2I2hdgDvochbYZSuL1Gt3wHJzk5\nNql7eW+VDIh0JTtSem02KdKmF6urm4PBvkrNuKeM+1kCQQDD6UD+r0mLWHVDrGv4\n0q7TGz6vfVQnpPferoty8NcLTIYXrMY+9VieAGzof1VuKuTLF++VoEo1bxB2SbP1\nqS89AkAz54QUfagL5d8dixlB4wle2gCpTcrnP4aWVwbP+Qkv/vmis0GmeQafzFUH\nkPZMjw6LeujIYbK/7O630TQTI+QZAkEAoXom6kWMtuBId2ks7cCp/LMeLgN9U9fz\nvoXbxvegKF4AwI7WMJqFWmY7Xj9mKRIN1yB5h7jAsd5DkVwaisfSeQJBALfrWoWS\nh44ASfjZgm7mL0qGVkYzKCbbKsIDe2mHWGgFhN0QdLz59i5icN9CvnAdu1Bwm8zB\nmhR7kKqxhxX0g+Y=\n";
    public static final String RESPONSE_PUBLIC_KEY = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQC+1lw9PTM2yvItyNEbIO+s7kRR\nCLa0PdPLplYeYUW24jVS1XOd3vRMdI3wJbLUF8ZFd60dm0+04Uc+mZ6S7mKWzLAJ\nm1F7oWiVvXh1aDOypaSYZVAjnStUaKh3hSVH49Kimi9fztfEs7XeJRR7pluR89Jl\no7W1IIphHpSb6X47NQIDAQAB\n";

    public static PublicKey getPublicKey(String str) {
        try {
            return KeyFactory.getInstance(KEY_ALGORITHM).generatePublic(new X509EncodedKeySpec(DataUtils.base64Decode(str)));
        } catch (Exception e) {
            handleException(e);
            return null;
        }
    }

    public static PrivateKey getPrivateKey(String str) {
        try {
            return KeyFactory.getInstance(KEY_ALGORITHM).generatePrivate(new PKCS8EncodedKeySpec(DataUtils.base64Decode(str)));
        } catch (Exception e) {
            handleException(e);
            return null;
        }
    }

    private static void handleException(Exception exc) {
        exc.printStackTrace();
        LogUtils.e(exc.getMessage());
    }

    public static String encryptByPublicKey(String str, String str2) {
        byte[] doFinal;
        try {
            byte[] bytes = str.getBytes(CHARSET_UTF8);
            Cipher cipher = Cipher.getInstance(ECB_PKCS1_PADDING);
            cipher.init(1, getPublicKey(str2));
            int length = bytes.length;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int i = 0;
            int i2 = 0;
            while (true) {
                int i3 = length - i;
                if (i3 > 0) {
                    if (i3 > 117) {
                        doFinal = cipher.doFinal(bytes, i, 117);
                    } else {
                        doFinal = cipher.doFinal(bytes, i, i3);
                    }
                    byteArrayOutputStream.write(doFinal, 0, doFinal.length);
                    i2++;
                    i = i2 * 117;
                } else {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    return DataUtils.base64Encode(byteArray);
                }
            }
        } catch (Exception e) {
            handleException(e);
            return null;
        }
    }

    public static String decryptByPrivateKey(String str, String str2) {
        byte[] doFinal;
        try {
            byte[] base64Decode = DataUtils.base64Decode(str);
            Cipher cipher = Cipher.getInstance(ECB_PKCS1_PADDING);
            cipher.init(2, getPrivateKey(str2));
            int length = base64Decode.length;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int i = 0;
            int i2 = 0;
            while (true) {
                int i3 = length - i;
                if (i3 > 0) {
                    if (i3 > 128) {
                        doFinal = cipher.doFinal(base64Decode, i, 128);
                    } else {
                        doFinal = cipher.doFinal(base64Decode, i, i3);
                    }
                    byteArrayOutputStream.write(doFinal, 0, doFinal.length);
                    i2++;
                    i = i2 * 128;
                } else {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    return new String(byteArray, CHARSET_UTF8);
                }
            }
        } catch (Exception e) {
            handleException(e);
            return null;
        }
    }
}
