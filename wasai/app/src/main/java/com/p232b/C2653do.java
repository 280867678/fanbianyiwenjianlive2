package com.p232b;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.framework.common.ContainerUtils;
import com.p232b.C2651dn;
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
/* renamed from: com.b.do */
/* loaded from: classes.dex */
public final class C2653do {

    /* renamed from: a */
    static String f13258a;

    static {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 80; i++) {
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
        }
        f13258a = sb.toString();
    }

    /* renamed from: a */
    public static String m11733a() {
        String str = "";
        if (Build.VERSION.SDK_INT >= 21) {
            try {
                String[] strArr = (String[]) Build.class.getDeclaredField("SUPPORTED_ABIS").get(null);
                if (strArr != null && strArr.length > 0) {
                    str = strArr[0];
                }
            } catch (Throwable th) {
                C2660h.m11693a(th, "ut", "gct");
            }
        }
        return TextUtils.isEmpty(str) ? Build.CPU_ABI : str;
    }

    /* renamed from: a */
    public static String m11732a(long j) {
        try {
            return new SimpleDateFormat("yyyyMMdd HH:mm:ss:SSS", Locale.CHINA).format(new Date(j));
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static String m11731a(long j, String str) {
        try {
            return new SimpleDateFormat(str, Locale.CHINA).format(new Date(j));
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:18:0x002f
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    public static java.lang.String m11723a(java.lang.Throwable r3) {
        /*
            r0 = 0
            java.io.StringWriter r1 = new java.io.StringWriter     // Catch: Throwable -> 0x0039
            r1.<init>()     // Catch: Throwable -> 0x0039
            java.io.PrintWriter r2 = new java.io.PrintWriter     // Catch: Throwable -> 0x0032
            r2.<init>(r1)     // Catch: Throwable -> 0x0032
            r3.printStackTrace(r2)     // Catch: Throwable -> 0x002d
        L_0x000e:
            java.lang.Throwable r3 = r3.getCause()     // Catch: Throwable -> 0x002d
            if (r3 == 0) goto L_0x0018
            r3.printStackTrace(r2)     // Catch: Throwable -> 0x002d
            goto L_0x000e
        L_0x0018:
            java.lang.String r3 = r1.toString()     // Catch: Throwable -> 0x002d
            r1.close()     // Catch: Throwable -> 0x0020
            goto L_0x0024
        L_0x0020:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0024:
            r2.close()     // Catch: Throwable -> 0x0028
            goto L_0x002c
        L_0x0028:
            r0 = move-exception
            r0.printStackTrace()
        L_0x002c:
            return r3
        L_0x002d:
            r3 = move-exception
            goto L_0x003c
        L_0x002f:
            r3 = move-exception
            r2 = r0
            goto L_0x0055
        L_0x0032:
            r3 = move-exception
            r2 = r0
            goto L_0x003c
        L_0x0035:
            r3 = move-exception
            r1 = r0
            r2 = r1
            goto L_0x0055
        L_0x0039:
            r3 = move-exception
            r1 = r0
            r2 = r1
        L_0x003c:
            r3.printStackTrace()     // Catch: all -> 0x0054
            if (r1 == 0) goto L_0x0049
            r1.close()     // Catch: Throwable -> 0x0045
            goto L_0x0049
        L_0x0045:
            r3 = move-exception
            r3.printStackTrace()
        L_0x0049:
            if (r2 == 0) goto L_0x0053
            r2.close()     // Catch: Throwable -> 0x004f
            goto L_0x0053
        L_0x004f:
            r3 = move-exception
            r3.printStackTrace()
        L_0x0053:
            return r0
        L_0x0054:
            r3 = move-exception
        L_0x0055:
            if (r1 == 0) goto L_0x005f
            r1.close()     // Catch: Throwable -> 0x005b
            goto L_0x005f
        L_0x005b:
            r0 = move-exception
            r0.printStackTrace()
        L_0x005f:
            if (r2 == 0) goto L_0x0069
            r2.close()     // Catch: Throwable -> 0x0065
            goto L_0x0069
        L_0x0065:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0069:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.C2653do.m11723a(java.lang.Throwable):java.lang.String");
    }

    /* renamed from: a */
    public static String m11722a(Map<String, String> map) {
        String value;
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
                    value = entry.getValue();
                } else {
                    stringBuffer.append(ContainerUtils.FIELD_DELIMITER);
                    stringBuffer.append(entry.getKey());
                    stringBuffer.append(ContainerUtils.KEY_VALUE_DELIMITER);
                    value = entry.getValue();
                }
                stringBuffer.append(value);
            }
        } catch (Throwable th) {
            C2660h.m11693a(th, "ut", "abP");
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public static String m11720a(byte[] bArr) {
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
    public static Method m11725a(Class cls, String str, Class<?>... clsArr) {
        try {
            return cls.getDeclaredMethod(m11714c(str), clsArr);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static void m11728a(Context context, String str, String str2, JSONObject jSONObject) {
        String str3 = "";
        String e = C2627dd.m11853e(context);
        String b = C2647dk.m11768b(e);
        String str4 = "";
        String str5 = "";
        String str6 = "";
        String a = C2627dd.m11860a(context);
        String str7 = "";
        try {
            if (jSONObject.has("info")) {
                str3 = jSONObject.getString("info");
                str6 = "请在高德开放平台官网中搜索\"" + str3 + "\"相关内容进行解决";
            }
        } catch (Throwable unused) {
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
                Log.i("authErrLog", f13258a);
                Log.i("authErrLog", "                                   鉴权错误信息                                  ");
                Log.i("authErrLog", f13258a);
                m11706f("SHA1Package:" + e);
                m11706f("key:" + a);
                m11706f("csid:" + str);
                m11706f("gsid:" + str2);
                m11706f("json:" + jSONObject.toString());
                Log.i("authErrLog", "                                                                               ");
                Log.i("authErrLog", str6);
                Log.i("authErrLog", f13258a);
            }
        } else if ("INVALID_USER_KEY".equals(str3)) {
            if (jSONObject.has("key")) {
                str7 = jSONObject.getString("key");
            }
            if (str7.length() > 0 && !a.equals(str7)) {
                str6 = "请在高德开放平台官网上发起技术咨询工单—>账号与Key问题，咨询INVALID_USER_KEY如何解决";
            }
        }
        Log.i("authErrLog", f13258a);
        Log.i("authErrLog", "                                   鉴权错误信息                                  ");
        Log.i("authErrLog", f13258a);
        m11706f("SHA1Package:" + e);
        m11706f("key:" + a);
        m11706f("csid:" + str);
        m11706f("gsid:" + str2);
        m11706f("json:" + jSONObject.toString());
        Log.i("authErrLog", "                                                                               ");
        Log.i("authErrLog", str6);
        Log.i("authErrLog", f13258a);
    }

    /* renamed from: a */
    public static void m11727a(ByteArrayOutputStream byteArrayOutputStream, byte b, byte[] bArr) {
        try {
            byteArrayOutputStream.write(new byte[]{b});
            int i = b & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD;
            if (i < 255 && i > 0) {
                byteArrayOutputStream.write(bArr);
            } else if (i == 255) {
                byteArrayOutputStream.write(bArr, 0, TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
            }
        } catch (IOException e) {
            C2660h.m11693a(e, "ut", "wFie");
        }
    }

    /* renamed from: a */
    public static void m11726a(ByteArrayOutputStream byteArrayOutputStream, String str) {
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
            m11727a(byteArrayOutputStream, (byte) length, m11724a(str));
        }
    }

    /* renamed from: a */
    public static boolean m11730a(Context context) {
        return C2672n.m11639a(context);
    }

    /* renamed from: a */
    public static boolean m11729a(Context context, String str) {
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
    public static boolean m11721a(JSONObject jSONObject, String str) {
        return jSONObject != null && jSONObject.has(str);
    }

    /* renamed from: a */
    public static byte[] m11724a(String str) {
        if (TextUtils.isEmpty(str)) {
            return new byte[0];
        }
        try {
            return str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return str.getBytes();
        }
    }

    /* renamed from: b */
    public static C2651dn m11719b() throws C2626dc {
        return new C2651dn.C2652a("collection", "1.0", "AMap_collection_1.0").m11740a(new String[]{"com.amap.api.collection"}).m11743a();
    }

    /* renamed from: b */
    public static String m11718b(String str) {
        if (str == null) {
            return null;
        }
        String c = C2643di.m11786c(m11724a(str));
        try {
            return ((char) ((c.length() % 26) + 65)) + c;
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* renamed from: b */
    public static String m11717b(Map<String, String> map) {
        String str;
        if (map != null) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (sb.length() > 0) {
                    sb.append(ContainerUtils.FIELD_DELIMITER);
                }
                sb.append(entry.getKey());
                sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
                sb.append(entry.getValue());
            }
            str = sb.toString();
        } else {
            str = null;
        }
        return m11708e(str);
    }

    /* renamed from: b */
    public static byte[] m11716b(byte[] bArr) {
        try {
            return m11703h(bArr);
        } catch (Throwable th) {
            C2660h.m11693a(th, "ut", "gZp");
            return new byte[0];
        }
    }

    /* renamed from: c */
    public static C2651dn m11715c() throws C2626dc {
        return new C2651dn.C2652a("co", "1.0.0", "AMap_co_1.0.0").m11740a(new String[]{"com.amap.co", "com.amap.opensdk.co", "com.amap.location"}).m11743a();
    }

    /* renamed from: c */
    public static String m11714c(String str) {
        return str.length() < 2 ? "" : C2643di.m11794a(str.substring(1));
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:16:0x0044
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: c */
    public static byte[] m11713c(byte[] r5) {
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
            com.p232b.C2660h.m11693a(r5, r2, r3)
        L_0x0035:
            r1.close()     // Catch: Throwable -> 0x0039
            goto L_0x006b
        L_0x0039:
            r5 = move-exception
            java.lang.String r1 = "ut"
            java.lang.String r2 = "zp2"
            com.p232b.C2660h.m11693a(r5, r1, r2)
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
            com.p232b.C2660h.m11693a(r5, r3, r4)     // Catch: all -> 0x006c
            if (r2 == 0) goto L_0x0066
            r2.close()     // Catch: Throwable -> 0x005e
            goto L_0x0066
        L_0x005e:
            r5 = move-exception
            java.lang.String r2 = "ut"
            java.lang.String r3 = "zp1"
            com.p232b.C2660h.m11693a(r5, r2, r3)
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
            com.p232b.C2660h.m11693a(r0, r2, r3)
        L_0x007b:
            if (r1 == 0) goto L_0x0089
            r1.close()     // Catch: Throwable -> 0x0081
            goto L_0x0089
        L_0x0081:
            r0 = move-exception
            java.lang.String r1 = "ut"
            java.lang.String r2 = "zp2"
            com.p232b.C2660h.m11693a(r0, r1, r2)
        L_0x0089:
            throw r5
        L_0x008a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.C2653do.m11713c(byte[]):byte[]");
    }

    /* renamed from: d */
    public static byte[] m11712d() {
        try {
            String[] split = new StringBuffer("16,16,18,77,15,911,121,77,121,911,38,77,911,99,86,67,611,96,48,77,84,911,38,67,021,301,86,67,611,98,48,77,511,77,48,97,511,58,48,97,511,84,501,87,511,96,48,77,221,911,38,77,121,37,86,67,25,301,86,67,021,96,86,67,021,701,86,67,35,56,86,67,611,37,221,87").reverse().toString().split(",");
            byte[] bArr = new byte[split.length];
            for (int i = 0; i < split.length; i++) {
                bArr[i] = Byte.parseByte(split[i]);
            }
            String[] split2 = new StringBuffer(new String(C2643di.m11789b(new String(bArr)))).reverse().toString().split(",");
            byte[] bArr2 = new byte[split2.length];
            for (int i2 = 0; i2 < split2.length; i2++) {
                bArr2[i2] = Byte.parseByte(split2[i2]);
            }
            return bArr2;
        } catch (Throwable th) {
            C2660h.m11693a(th, "ut", "gIV");
            return new byte[16];
        }
    }

    /* renamed from: d */
    public static byte[] m11711d(String str) {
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

    /* renamed from: d */
    public static byte[] m11710d(byte[] bArr) {
        try {
            return m11703h(bArr);
        } catch (Throwable th) {
            th.printStackTrace();
            return new byte[0];
        }
    }

    /* renamed from: e */
    private static String m11708e(String str) {
        try {
        } catch (Throwable th) {
            C2660h.m11693a(th, "ut", "sPa");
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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static String m11707e(byte[] bArr) {
        try {
            return m11704g(bArr);
        } catch (Throwable th) {
            C2660h.m11693a(th, "ut", "h2s");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static PublicKey m11709e() throws CertificateException, InvalidKeySpecException, NoSuchAlgorithmException, NullPointerException, IOException {
        Certificate certificate;
        Throwable th;
        try {
            certificate = new ByteArrayInputStream(C2643di.m11789b("MIICnjCCAgegAwIBAgIJAJ0Pdzos7ZfYMA0GCSqGSIb3DQEBBQUAMGgxCzAJBgNVBAYTAkNOMRMwEQYDVQQIDApTb21lLVN0YXRlMRAwDgYDVQQHDAdCZWlqaW5nMREwDwYDVQQKDAhBdXRvbmF2aTEfMB0GA1UEAwwWY29tLmF1dG9uYXZpLmFwaXNlcnZlcjAeFw0xMzA4MTUwNzU2NTVaFw0yMzA4MTMwNzU2NTVaMGgxCzAJBgNVBAYTAkNOMRMwEQYDVQQIDApTb21lLVN0YXRlMRAwDgYDVQQHDAdCZWlqaW5nMREwDwYDVQQKDAhBdXRvbmF2aTEfMB0GA1UEAwwWY29tLmF1dG9uYXZpLmFwaXNlcnZlcjCBnzANBgkqhkiG9w0BAQEFAAOBjQAwgYkCgYEA8eWAyHbFPoFPfdx5AD+D4nYFq4dbJ1p7SIKt19Oz1oivF/6H43v5Fo7s50pD1UF8+Qu4JoUQxlAgOt8OCyQ8DYdkaeB74XKb1wxkIYg/foUwN1CMHPZ9O9ehgna6K4EJXZxR7Y7XVZnbjHZIVn3VpPU/Rdr2v37LjTw+qrABJxMCAwEAAaNQME4wHQYDVR0OBBYEFOM/MLGP8xpVFuVd+3qZkw7uBvOTMB8GA1UdIwQYMBaAFOM/MLGP8xpVFuVd+3qZkw7uBvOTMAwGA1UdEwQFMAMBAf8wDQYJKoZIhvcNAQEFBQADgYEA4LY3g8aAD8JkxAOqUXDDyLuCCGOc2pTIhn0TwMNaVdH4hZlpTeC/wuRD5LJ0z3j+IQ0vLvuQA5uDjVyEOlBrvVIGwSem/1XGUo13DfzgAJ5k1161S5l+sFUo5TxpHOXr8Z5nqJMjieXmhnE/I99GFyHpQmw4cC6rhYUhdhtg+Zk="));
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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static String m11705f(byte[] bArr) {
        try {
            return m11704g(bArr);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: f */
    private static void m11706f(String str) {
        int i;
        while (true) {
            if (str.length() < 78) {
                break;
            }
            String substring = str.substring(0, 78);
            Log.i("authErrLog", "|" + substring + "|");
            str = str.substring(78);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("|");
        sb.append(str);
        for (i = 0; i < 78 - str.length(); i++) {
            sb.append(" ");
        }
        sb.append("|");
        Log.i("authErrLog", sb.toString());
    }

    /* renamed from: g */
    public static String m11704g(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        if (bArr == null) {
            return null;
        }
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD);
            if (hexString.length() == 1) {
                hexString = "0" + hexString;
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:15:0x0023
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: h */
    private static byte[] m11703h(byte[] r3) throws java.io.IOException, java.lang.Throwable {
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
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.C2653do.m11703h(byte[]):byte[]");
    }
}
