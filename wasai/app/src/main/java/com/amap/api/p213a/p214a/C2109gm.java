package com.amap.api.p213a.p214a;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.amap.api.p213a.p214a.SDKInfo;
import com.huawei.hms.framework.common.ContainerUtils;
import com.tencent.imsdk.TIMImageElem;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;
import org.json.JSONObject;

/* compiled from: Utils.java */
/* renamed from: com.amap.api.a.a.gm */
/* loaded from: classes.dex */
public class C2109gm {

    /* renamed from: a */
    static String f9974a;

    /* renamed from: a */
    public static Method m14883a(Class cls, String str, Class<?>... clsArr) {
        try {
            return cls.getDeclaredMethod(m14871c(str), clsArr);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static String m14888a(Context context) {
        String str = "";
        if (Build.VERSION.SDK_INT >= 21) {
            try {
                String[] strArr = (String[]) Build.class.getDeclaredField("SUPPORTED_ABIS").get(null);
                if (strArr != null && strArr.length >= 1) {
                    str = strArr[0];
                }
            } catch (Throwable th) {
                BasicLogHandler.m14831a(th, "ut", "gct");
            }
        }
        return TextUtils.isEmpty(str) ? Build.CPU_ABI : str;
    }

    /* renamed from: a */
    public static boolean m14887a(Context context, String str) {
        if (context == null || context.checkCallingOrSelfPermission(str) != 0) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 23 && context.getApplicationInfo().targetSdkVersion >= 23) {
            try {
                if (((Integer) context.getClass().getMethod("checkSelfPermission", String.class).invoke(context, str)).intValue() != 0) {
                    return false;
                }
            } catch (Throwable unused) {
            }
        }
        return true;
    }

    /* renamed from: a */
    public static SDKInfo m14891a() throws AMapCoreException {
        return new SDKInfo.C2108a("collection", "1.0", "AMap_collection_1.0").m14898a(new String[]{"com.amap.api.collection"}).m14901a();
    }

    /* renamed from: b */
    public static SDKInfo m14877b() throws AMapCoreException {
        return new SDKInfo.C2108a("co", "1.0.0", "AMap_co_1.0.0").m14898a(new String[]{"com.amap.co", "com.amap.opensdk.co", "com.amap.location"}).m14901a();
    }

    /* renamed from: a */
    public static void m14884a(ByteArrayOutputStream byteArrayOutputStream, String str) {
        if (TextUtils.isEmpty(str)) {
            try {
                byteArrayOutputStream.write(new byte[]{0});
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            int length = str.length();
            if (length > 255) {
                length = TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
            }
            m14885a(byteArrayOutputStream, (byte) length, m14882a(str));
        }
    }

    /* renamed from: a */
    public static String m14878a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return new String(bArr);
        }
    }

    /* renamed from: a */
    public static byte[] m14882a(String str) {
        if (TextUtils.isEmpty(str)) {
            return new byte[0];
        }
        try {
            return str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return str.getBytes();
        }
    }

    /* renamed from: a */
    public static void m14885a(ByteArrayOutputStream byteArrayOutputStream, byte b, byte[] bArr) {
        try {
            byteArrayOutputStream.write(new byte[]{b});
            int i = b & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD;
            if (i < 255 && i > 0) {
                byteArrayOutputStream.write(bArr);
            } else if (i == 255) {
                byteArrayOutputStream.write(bArr, 0, TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
            }
        } catch (IOException e) {
            BasicLogHandler.m14831a(e, "ut", "wFie");
        }
    }

    /* renamed from: b */
    public static String m14875b(String str) {
        if (str == null) {
            return null;
        }
        String c = Encrypt.m14967c(m14882a(str));
        try {
            return ((char) ((c.length() % 26) + 65)) + c;
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* renamed from: c */
    public static String m14871c(String str) {
        return str.length() < 2 ? "" : Encrypt.m14976a(str.substring(1));
    }

    /* renamed from: a */
    public static boolean m14879a(JSONObject jSONObject, String str) {
        return jSONObject != null && jSONObject.has(str);
    }

    /* renamed from: c */
    public static byte[] m14872c() {
        try {
            String[] split = new StringBuffer("16,16,18,77,15,911,121,77,121,911,38,77,911,99,86,67,611,96,48,77,84,911,38,67,021,301,86,67,611,98,48,77,511,77,48,97,511,58,48,97,511,84,501,87,511,96,48,77,221,911,38,77,121,37,86,67,25,301,86,67,021,96,86,67,021,701,86,67,35,56,86,67,611,37,221,87").reverse().toString().split(",");
            byte[] bArr = new byte[split.length];
            for (int i = 0; i < split.length; i++) {
                bArr[i] = Byte.parseByte(split[i]);
            }
            String[] split2 = new StringBuffer(new String(Encrypt.m14971b(new String(bArr)))).reverse().toString().split(",");
            byte[] bArr2 = new byte[split2.length];
            for (int i2 = 0; i2 < split2.length; i2++) {
                bArr2[i2] = Byte.parseByte(split2[i2]);
            }
            return bArr2;
        } catch (Throwable th) {
            BasicLogHandler.m14831a(th, "ut", "gIV");
            return new byte[16];
        }
    }

    /* renamed from: a */
    static String m14880a(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (sb.length() > 0) {
                sb.append(ContainerUtils.FIELD_DELIMITER);
            }
            sb.append(entry.getKey());
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb.append(entry.getValue());
        }
        return sb.toString();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:17:0x0033
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    public static java.lang.String m14881a(java.lang.Throwable r3) {
        /*
            r0 = 0
            java.io.StringWriter r1 = new java.io.StringWriter     // Catch: Throwable -> 0x003d
            r1.<init>()     // Catch: Throwable -> 0x003d
            java.io.PrintWriter r2 = new java.io.PrintWriter     // Catch: Throwable -> 0x0036
            r2.<init>(r1)     // Catch: Throwable -> 0x0036
            r3.printStackTrace(r2)     // Catch: Throwable -> 0x0031
            java.lang.Throwable r3 = r3.getCause()     // Catch: Throwable -> 0x0031
        L_0x0012:
            if (r3 == 0) goto L_0x001c
            r3.printStackTrace(r2)     // Catch: Throwable -> 0x0031
            java.lang.Throwable r3 = r3.getCause()     // Catch: Throwable -> 0x0031
            goto L_0x0012
        L_0x001c:
            java.lang.String r3 = r1.toString()     // Catch: Throwable -> 0x0031
            r1.close()     // Catch: Throwable -> 0x0024
            goto L_0x0028
        L_0x0024:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0028:
            r2.close()     // Catch: Throwable -> 0x002c
            goto L_0x0030
        L_0x002c:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0030:
            return r3
        L_0x0031:
            r3 = move-exception
            goto L_0x0040
        L_0x0033:
            r3 = move-exception
            r2 = r0
            goto L_0x0059
        L_0x0036:
            r3 = move-exception
            r2 = r0
            goto L_0x0040
        L_0x0039:
            r3 = move-exception
            r1 = r0
            r2 = r1
            goto L_0x0059
        L_0x003d:
            r3 = move-exception
            r1 = r0
            r2 = r1
        L_0x0040:
            r3.printStackTrace()     // Catch: all -> 0x0058
            if (r1 == 0) goto L_0x004d
            r1.close()     // Catch: Throwable -> 0x0049
            goto L_0x004d
        L_0x0049:
            r3 = move-exception
            r3.printStackTrace()
        L_0x004d:
            if (r2 == 0) goto L_0x0057
            r2.close()     // Catch: Throwable -> 0x0053
            goto L_0x0057
        L_0x0053:
            r3 = move-exception
            r3.printStackTrace()
        L_0x0057:
            return r0
        L_0x0058:
            r3 = move-exception
        L_0x0059:
            if (r1 == 0) goto L_0x0063
            r1.close()     // Catch: Throwable -> 0x005f
            goto L_0x0063
        L_0x005f:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0063:
            if (r2 == 0) goto L_0x006d
            r2.close()     // Catch: Throwable -> 0x0069
            goto L_0x006d
        L_0x0069:
            r0 = move-exception
            r0.printStackTrace()
        L_0x006d:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p213a.p214a.C2109gm.m14881a(java.lang.Throwable):java.lang.String");
    }

    /* renamed from: b */
    public static String m14874b(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        boolean z = true;
        try {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (z) {
                    z = false;
                    stringBuffer.append(entry.getKey());
                    stringBuffer.append(ContainerUtils.KEY_VALUE_DELIMITER);
                    stringBuffer.append(entry.getValue());
                } else {
                    stringBuffer.append(ContainerUtils.FIELD_DELIMITER);
                    stringBuffer.append(entry.getKey());
                    stringBuffer.append(ContainerUtils.KEY_VALUE_DELIMITER);
                    stringBuffer.append(entry.getValue());
                }
            }
        } catch (Throwable th) {
            BasicLogHandler.m14831a(th, "ut", "abP");
        }
        return stringBuffer.toString();
    }

    /* renamed from: c */
    public static String m14870c(Map<String, String> map) {
        return m14867d(m14880a(map));
    }

    /* renamed from: d */
    public static String m14867d(String str) {
        try {
        } catch (Throwable th) {
            BasicLogHandler.m14831a(th, "ut", "sPa");
        }
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String[] split = str.split(ContainerUtils.FIELD_DELIMITER);
        Arrays.sort(split);
        StringBuffer stringBuffer = new StringBuffer();
        for (String str2 : split) {
            stringBuffer.append(str2);
            stringBuffer.append(ContainerUtils.FIELD_DELIMITER);
        }
        String stringBuffer2 = stringBuffer.toString();
        if (stringBuffer2.length() > 1) {
            return (String) stringBuffer2.subSequence(0, stringBuffer2.length() - 1);
        }
        return str;
    }

    /* renamed from: b */
    public static byte[] m14873b(byte[] bArr) {
        try {
            return m14859h(bArr);
        } catch (Throwable th) {
            BasicLogHandler.m14831a(th, "ut", "gZp");
            return new byte[0];
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:16:0x0044
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: c */
    public static byte[] m14869c(byte[] r5) {
        /*
            r0 = 0
            if (r5 == 0) goto L_0x008a
            int r1 = r5.length
            if (r1 != 0) goto L_0x0008
            goto L_0x008a
        L_0x0008:
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: Throwable -> 0x004e
            r1.<init>()     // Catch: Throwable -> 0x004e
            java.util.zip.ZipOutputStream r2 = new java.util.zip.ZipOutputStream     // Catch: Throwable -> 0x0047
            r2.<init>(r1)     // Catch: Throwable -> 0x0047
            java.util.zip.ZipEntry r3 = new java.util.zip.ZipEntry     // Catch: Throwable -> 0x0042
            java.lang.String r4 = "log"
            r3.<init>(r4)     // Catch: Throwable -> 0x0042
            r2.putNextEntry(r3)     // Catch: Throwable -> 0x0042
            r2.write(r5)     // Catch: Throwable -> 0x0042
            r2.closeEntry()     // Catch: Throwable -> 0x0042
            r2.finish()     // Catch: Throwable -> 0x0042
            byte[] r0 = r1.toByteArray()     // Catch: Throwable -> 0x0042
            r2.close()     // Catch: Throwable -> 0x002d
            goto L_0x0035
        L_0x002d:
            r5 = move-exception
            java.lang.String r2 = "ut"
            java.lang.String r3 = "zp1"
            com.amap.api.p213a.p214a.BasicLogHandler.m14831a(r5, r2, r3)
        L_0x0035:
            r1.close()     // Catch: Throwable -> 0x0039
            goto L_0x006b
        L_0x0039:
            r5 = move-exception
            java.lang.String r1 = "ut"
            java.lang.String r2 = "zp2"
            com.amap.api.p213a.p214a.BasicLogHandler.m14831a(r5, r1, r2)
            goto L_0x006b
        L_0x0042:
            r5 = move-exception
            goto L_0x0051
        L_0x0044:
            r5 = move-exception
            r2 = r0
            goto L_0x006d
        L_0x0047:
            r5 = move-exception
            r2 = r0
            goto L_0x0051
        L_0x004a:
            r5 = move-exception
            r1 = r0
            r2 = r1
            goto L_0x006d
        L_0x004e:
            r5 = move-exception
            r1 = r0
            r2 = r1
        L_0x0051:
            java.lang.String r3 = "ut"
            java.lang.String r4 = "zp"
            com.amap.api.p213a.p214a.BasicLogHandler.m14831a(r5, r3, r4)     // Catch: all -> 0x006c
            if (r2 == 0) goto L_0x0066
            r2.close()     // Catch: Throwable -> 0x005e
            goto L_0x0066
        L_0x005e:
            r5 = move-exception
            java.lang.String r2 = "ut"
            java.lang.String r3 = "zp1"
            com.amap.api.p213a.p214a.BasicLogHandler.m14831a(r5, r2, r3)
        L_0x0066:
            if (r1 == 0) goto L_0x006b
            r1.close()     // Catch: Throwable -> 0x0039
        L_0x006b:
            return r0
        L_0x006c:
            r5 = move-exception
        L_0x006d:
            if (r2 == 0) goto L_0x007b
            r2.close()     // Catch: Throwable -> 0x0073
            goto L_0x007b
        L_0x0073:
            r0 = move-exception
            java.lang.String r2 = "ut"
            java.lang.String r3 = "zp1"
            com.amap.api.p213a.p214a.BasicLogHandler.m14831a(r0, r2, r3)
        L_0x007b:
            if (r1 == 0) goto L_0x0089
            r1.close()     // Catch: Throwable -> 0x0081
            goto L_0x0089
        L_0x0081:
            r0 = move-exception
            java.lang.String r1 = "ut"
            java.lang.String r2 = "zp2"
            com.amap.api.p213a.p214a.BasicLogHandler.m14831a(r0, r1, r2)
        L_0x0089:
            throw r5
        L_0x008a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p213a.p214a.C2109gm.m14869c(byte[]):byte[]");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static PublicKey m14868d() throws CertificateException, InvalidKeySpecException, NoSuchAlgorithmException, NullPointerException, IOException {
        Certificate certificate;
        Throwable th;
        try {
            certificate = new ByteArrayInputStream(Encrypt.m14971b("MIICnjCCAgegAwIBAgIJAJ0Pdzos7ZfYMA0GCSqGSIb3DQEBBQUAMGgxCzAJBgNVBAYTAkNOMRMwEQYDVQQIDApTb21lLVN0YXRlMRAwDgYDVQQHDAdCZWlqaW5nMREwDwYDVQQKDAhBdXRvbmF2aTEfMB0GA1UEAwwWY29tLmF1dG9uYXZpLmFwaXNlcnZlcjAeFw0xMzA4MTUwNzU2NTVaFw0yMzA4MTMwNzU2NTVaMGgxCzAJBgNVBAYTAkNOMRMwEQYDVQQIDApTb21lLVN0YXRlMRAwDgYDVQQHDAdCZWlqaW5nMREwDwYDVQQKDAhBdXRvbmF2aTEfMB0GA1UEAwwWY29tLmF1dG9uYXZpLmFwaXNlcnZlcjCBnzANBgkqhkiG9w0BAQEFAAOBjQAwgYkCgYEA8eWAyHbFPoFPfdx5AD+D4nYFq4dbJ1p7SIKt19Oz1oivF/6H43v5Fo7s50pD1UF8+Qu4JoUQxlAgOt8OCyQ8DYdkaeB74XKb1wxkIYg/foUwN1CMHPZ9O9ehgna6K4EJXZxR7Y7XVZnbjHZIVn3VpPU/Rdr2v37LjTw+qrABJxMCAwEAAaNQME4wHQYDVR0OBBYEFOM/MLGP8xpVFuVd+3qZkw7uBvOTMB8GA1UdIwQYMBaAFOM/MLGP8xpVFuVd+3qZkw7uBvOTMAwGA1UdEwQFMAMBAf8wDQYJKoZIhvcNAQEFBQADgYEA4LY3g8aAD8JkxAOqUXDDyLuCCGOc2pTIhn0TwMNaVdH4hZlpTeC/wuRD5LJ0z3j+IQ0vLvuQA5uDjVyEOlBrvVIGwSem/1XGUo13DfzgAJ5k1161S5l+sFUo5TxpHOXr8Z5nqJMjieXmhnE/I99GFyHpQmw4cC6rhYUhdhtg+Zk="));
            try {
                CertificateFactory instance = CertificateFactory.getInstance("X.509");
                KeyFactory instance2 = KeyFactory.getInstance("RSA");
                certificate = instance.generateCertificate(certificate);
                if (!(certificate == null || instance2 == null)) {
                    PublicKey generatePublic = instance2.generatePublic(new X509EncodedKeySpec(certificate.getPublicKey().getEncoded()));
                    try {
                        certificate.close();
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                    return generatePublic;
                }
                return null;
            } catch (Throwable th3) {
                th = th3;
                try {
                    th.printStackTrace();
                    if (certificate != null) {
                        try {
                            certificate.close();
                        } catch (Throwable th4) {
                            th4.printStackTrace();
                        }
                    }
                    return null;
                } finally {
                    if (certificate != null) {
                        try {
                            certificate.close();
                        } catch (Throwable th5) {
                            th5.printStackTrace();
                        }
                    }
                }
            }
        } catch (Throwable th6) {
            th = th6;
            certificate = null;
        }
    }

    /* renamed from: d */
    public static byte[] m14866d(byte[] bArr) {
        try {
            return m14859h(bArr);
        } catch (Throwable th) {
            th.printStackTrace();
            return new byte[0];
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static String m14864e(byte[] bArr) {
        try {
            return m14860g(bArr);
        } catch (Throwable th) {
            BasicLogHandler.m14831a(th, "ut", "h2s");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static String m14862f(byte[] bArr) {
        try {
            return m14860g(bArr);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: g */
    public static String m14860g(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        if (bArr == null) {
            return null;
        }
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD);
            if (hexString.length() == 1) {
                hexString = '0' + hexString;
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    /* renamed from: e */
    public static byte[] m14865e(String str) {
        if (str.length() % 2 != 0) {
            str = "0" + str;
        }
        byte[] bArr = new byte[str.length() / 2];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) Integer.parseInt(str.substring(i2, i2 + 2), 16);
        }
        return bArr;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:15:0x0023
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: h */
    private static byte[] m14859h(byte[] r3) throws java.io.IOException, java.lang.Throwable {
        /*
            r0 = 0
            if (r3 != 0) goto L_0x0004
            return r0
        L_0x0004:
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: Throwable -> 0x0030
            r1.<init>()     // Catch: Throwable -> 0x0030
            java.util.zip.GZIPOutputStream r2 = new java.util.zip.GZIPOutputStream     // Catch: Throwable -> 0x0029
            r2.<init>(r1)     // Catch: Throwable -> 0x0029
            r2.write(r3)     // Catch: Throwable -> 0x0025
            r2.finish()     // Catch: Throwable -> 0x0025
            byte[] r3 = r1.toByteArray()     // Catch: Throwable -> 0x0025
            r2.close()     // Catch: Throwable -> 0x0021
            r1.close()     // Catch: Throwable -> 0x001f
            return r3
        L_0x001f:
            r3 = move-exception
            throw r3
        L_0x0021:
            r3 = move-exception
            throw r3
        L_0x0023:
            r3 = move-exception
            goto L_0x0035
        L_0x0025:
            r3 = move-exception
            goto L_0x002b
        L_0x0027:
            r3 = move-exception
            goto L_0x0036
        L_0x0029:
            r3 = move-exception
            r2 = r0
        L_0x002b:
            r0 = r1
            goto L_0x0032
        L_0x002d:
            r3 = move-exception
            r1 = r0
            goto L_0x0036
        L_0x0030:
            r3 = move-exception
            r2 = r0
        L_0x0032:
            throw r3     // Catch: all -> 0x0033
        L_0x0033:
            r3 = move-exception
            r1 = r0
        L_0x0035:
            r0 = r2
        L_0x0036:
            if (r0 == 0) goto L_0x003e
            r0.close()     // Catch: Throwable -> 0x003c
            goto L_0x003e
        L_0x003c:
            r3 = move-exception
            throw r3
        L_0x003e:
            if (r1 == 0) goto L_0x0046
            r1.close()     // Catch: Throwable -> 0x0044
            goto L_0x0046
        L_0x0044:
            r3 = move-exception
            throw r3
        L_0x0046:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p213a.p214a.C2109gm.m14859h(byte[]):byte[]");
    }

    /* renamed from: a */
    public static String m14890a(long j) {
        try {
            return new SimpleDateFormat("yyyyMMdd HH:mm:ss:SSS", Locale.CHINA).format(new Date(j));
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static String m14889a(long j, String str) {
        try {
            return new SimpleDateFormat(str, Locale.CHINA).format(new Date(j));
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    static {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 80; i++) {
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
        }
        f9974a = sb.toString();
    }

    /* renamed from: a */
    public static void m14886a(Context context, String str, String str2, JSONObject jSONObject) {
        String str3 = "";
        String e = AppInfo.m15054e(context);
        String b = MD5.m14931b(e);
        String str4 = "";
        String str5 = "";
        String str6 = "";
        String a = AppInfo.m15061a(context);
        String str7 = "";
        try {
            if (jSONObject.has("info")) {
                str3 = jSONObject.getString("info");
                str6 = "请在高德开放平台官网中搜索\"" + str3 + "\"相关内容进行解决";
            }
            if ("INVALID_USER_SCODE".equals(str3)) {
                if (jSONObject.has("sec_code")) {
                    str4 = jSONObject.getString("sec_code");
                }
                if (jSONObject.has("sec_code_debug")) {
                    str5 = jSONObject.getString("sec_code_debug");
                }
                if (b.equals(str4) || b.equals(str5)) {
                    str6 = "请在高德开放平台官网中搜索\"请求内容过长导致业务调用失败\"相关内容进行解决";
                }
            } else if ("INVALID_USER_KEY".equals(str3)) {
                if (jSONObject.has("key")) {
                    str7 = jSONObject.getString("key");
                }
                if (str7.length() > 0 && !a.equals(str7)) {
                    str6 = "请在高德开放平台官网上发起技术咨询工单—>账号与Key问题，咨询INVALID_USER_KEY如何解决";
                }
            }
        } catch (Throwable unused) {
        }
        m14861g(f9974a);
        m14861g("                                   鉴权错误信息                                  ");
        m14861g(f9974a);
        m14863f("SHA1Package:" + e);
        m14863f("key:" + a);
        m14863f("csid:" + str);
        m14863f("gsid:" + str2);
        m14863f("json:" + jSONObject.toString());
        m14861g("                                                                               ");
        m14861g(str6);
        m14861g(f9974a);
    }

    /* renamed from: f */
    static void m14863f(String str) {
        if (str.length() < 78) {
            StringBuilder sb = new StringBuilder();
            sb.append("|");
            sb.append(str);
            for (int i = 0; i < 78 - str.length(); i++) {
                sb.append(" ");
            }
            sb.append("|");
            m14861g(sb.toString());
            return;
        }
        String substring = str.substring(0, 78);
        m14861g("|" + substring + "|");
        m14863f(str.substring(78));
    }

    /* renamed from: b */
    public static boolean m14876b(Context context) {
        return MccUtil.m14751a(context);
    }

    /* renamed from: g */
    private static void m14861g(String str) {
        Log.i("authErrLog", str);
    }
}
