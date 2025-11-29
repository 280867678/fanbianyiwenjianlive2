package com.amap.api.p213a.p214a;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* renamed from: com.amap.api.a.a.gc */
/* loaded from: classes.dex */
public class ClientInfo {
    /* renamed from: a */
    public static String m15022a(Context context, String str, String str2) {
        try {
            String e = AppInfo.m15054e(context);
            return MD5.m14931b(e + ":" + str.substring(0, str.length() - 3) + ":" + str2);
        } catch (Throwable th) {
            BasicLogHandler.m14831a(th, "CI", "Sco");
            return null;
        }
    }

    /* renamed from: a */
    public static String m15026a() {
        try {
            String valueOf = String.valueOf(System.currentTimeMillis());
            String str = "1";
            if (!AppInfo.m15062a()) {
                str = "0";
            }
            int length = valueOf.length();
            return valueOf.substring(0, length - 2) + str + valueOf.substring(length - 1);
        } catch (Throwable th) {
            BasicLogHandler.m14831a(th, "CI", "TS");
            return null;
        }
    }

    /* renamed from: a */
    public static String m15025a(Context context) {
        try {
            C2098a aVar = new C2098a();
            aVar.f9879d = AppInfo.m15056c(context);
            aVar.f9884i = AppInfo.m15055d(context);
            return m15024a(context, aVar);
        } catch (Throwable th) {
            BasicLogHandler.m14831a(th, "CI", "IX");
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m15020a(Context context, byte[] bArr) throws CertificateException, InvalidKeySpecException, NoSuchAlgorithmException, NullPointerException, IOException, InvalidKeyException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException {
        return Encrypt.m14975a(bArr);
    }

    @Deprecated
    /* renamed from: a */
    public static byte[] m15021a(Context context, boolean z) {
        try {
            return m15017b(context, m15016b(context, z));
        } catch (Throwable th) {
            BasicLogHandler.m14831a(th, "CI", "gz");
            return null;
        }
    }

    /* renamed from: b */
    public static String m15018b(Context context) {
        try {
            return m15024a(context, m15016b(context, false));
        } catch (Throwable th) {
            BasicLogHandler.m14831a(th, "CI", "gCX");
            return null;
        }
    }

    /* renamed from: b */
    public static byte[] m15015b(Context context, byte[] bArr) throws CertificateException, InvalidKeySpecException, NoSuchAlgorithmException, NullPointerException, IOException, InvalidKeyException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException {
        PublicKey d = C2109gm.m14868d();
        if (bArr.length <= 117) {
            return Encrypt.m14974a(bArr, d);
        }
        byte[] bArr2 = new byte[117];
        System.arraycopy(bArr, 0, bArr2, 0, 117);
        byte[] a = Encrypt.m14974a(bArr2, d);
        byte[] bArr3 = new byte[(bArr.length + 128) - 117];
        System.arraycopy(a, 0, bArr3, 0, 128);
        System.arraycopy(bArr, 117, bArr3, 128, bArr.length - 117);
        return bArr3;
    }

    /* renamed from: a */
    private static String m15024a(Context context, C2098a aVar) {
        return Encrypt.m14970b(m15017b(context, aVar));
    }

    /* renamed from: b */
    private static byte[] m15017b(Context context, C2098a aVar) {
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                m15019a(byteArrayOutputStream, aVar.f9876a);
                m15019a(byteArrayOutputStream, aVar.f9877b);
                m15019a(byteArrayOutputStream, aVar.f9878c);
                m15019a(byteArrayOutputStream, aVar.f9879d);
                m15019a(byteArrayOutputStream, aVar.f9880e);
                m15019a(byteArrayOutputStream, aVar.f9881f);
                m15019a(byteArrayOutputStream, aVar.f9882g);
                m15019a(byteArrayOutputStream, aVar.f9883h);
                m15019a(byteArrayOutputStream, aVar.f9884i);
                m15019a(byteArrayOutputStream, aVar.f9885j);
                m15019a(byteArrayOutputStream, aVar.f9886k);
                m15019a(byteArrayOutputStream, aVar.f9887l);
                m15019a(byteArrayOutputStream, aVar.f9888m);
                m15019a(byteArrayOutputStream, aVar.f9889n);
                m15019a(byteArrayOutputStream, aVar.f9890o);
                m15019a(byteArrayOutputStream, aVar.f9891p);
                m15019a(byteArrayOutputStream, aVar.f9892q);
                m15019a(byteArrayOutputStream, aVar.f9893r);
                m15019a(byteArrayOutputStream, aVar.f9894s);
                m15019a(byteArrayOutputStream, aVar.f9895t);
                m15019a(byteArrayOutputStream, aVar.f9896u);
                m15019a(byteArrayOutputStream, aVar.f9897v);
                m15019a(byteArrayOutputStream, aVar.f9898w);
                m15019a(byteArrayOutputStream, aVar.f9899x);
                m15019a(byteArrayOutputStream, aVar.f9900y);
                byte[] a = m15023a(context, byteArrayOutputStream);
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
                return a;
            } catch (Throwable th3) {
                th = th3;
                try {
                    BasicLogHandler.m14831a(th, "CI", "gzx");
                    return null;
                } finally {
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Throwable th4) {
                            th4.printStackTrace();
                        }
                    }
                }
            }
        } catch (Throwable th5) {
            th = th5;
            byteArrayOutputStream = null;
        }
    }

    /* renamed from: a */
    private static byte[] m15023a(Context context, ByteArrayOutputStream byteArrayOutputStream) throws CertificateException, NoSuchAlgorithmException, IOException, BadPaddingException, IllegalBlockSizeException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
        return m15015b(context, C2109gm.m14873b(byteArrayOutputStream.toByteArray()));
    }

    /* renamed from: a */
    public static void m15019a(ByteArrayOutputStream byteArrayOutputStream, String str) {
        if (!TextUtils.isEmpty(str)) {
            C2109gm.m14885a(byteArrayOutputStream, str.getBytes().length > 255 ? (byte) -1 : (byte) str.getBytes().length, C2109gm.m14882a(str));
        } else {
            C2109gm.m14885a(byteArrayOutputStream, (byte) 0, new byte[0]);
        }
    }

    @Deprecated
    /* renamed from: b */
    private static C2098a m15016b(Context context, boolean z) {
        C2098a aVar = new C2098a();
        aVar.f9876a = DeviceInfo.m14981v(context);
        aVar.f9877b = DeviceInfo.m14990m(context);
        String h = DeviceInfo.m14995h(context);
        if (h == null) {
            h = "";
        }
        aVar.f9878c = h;
        aVar.f9879d = AppInfo.m15056c(context);
        aVar.f9880e = Build.MODEL;
        aVar.f9881f = Build.MANUFACTURER;
        aVar.f9882g = Build.DEVICE;
        aVar.f9883h = AppInfo.m15058b(context);
        aVar.f9884i = AppInfo.m15055d(context);
        aVar.f9885j = String.valueOf(Build.VERSION.SDK_INT);
        aVar.f9886k = DeviceInfo.m14980w(context);
        aVar.f9887l = DeviceInfo.m14982u(context);
        aVar.f9888m = DeviceInfo.m14985r(context) + "";
        aVar.f9889n = DeviceInfo.m14986q(context) + "";
        aVar.f9890o = DeviceInfo.m14979x(context);
        aVar.f9891p = DeviceInfo.m14987p(context);
        if (z) {
            aVar.f9892q = "";
        } else {
            aVar.f9892q = DeviceInfo.m14991l(context);
        }
        if (z) {
            aVar.f9893r = "";
        } else {
            aVar.f9893r = DeviceInfo.m14992k(context);
        }
        if (z) {
            aVar.f9894s = "";
            aVar.f9895t = "";
        } else {
            String[] n = DeviceInfo.m14989n(context);
            aVar.f9894s = n[0];
            aVar.f9895t = n[1];
        }
        aVar.f9898w = DeviceInfo.m15007a();
        String b = DeviceInfo.m15002b(context);
        if (!TextUtils.isEmpty(b)) {
            aVar.f9899x = b;
        } else {
            aVar.f9899x = "";
        }
        aVar.f9900y = new String(ConstConfig.m14851a(11)) + DeviceInfo.m14993j(context) + "|" + new String(ConstConfig.m14851a(12)) + DeviceInfo.m14994i(context);
        String a = DeviceInfo.m15006a(context);
        if (TextUtils.isEmpty(a)) {
            aVar.f9900y += "|adiuExtras=" + a;
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ClientInfo.java */
    /* renamed from: com.amap.api.a.a.gc$a */
    /* loaded from: classes.dex */
    public static class C2098a {

        /* renamed from: a */
        String f9876a;

        /* renamed from: b */
        String f9877b;

        /* renamed from: c */
        String f9878c;

        /* renamed from: d */
        String f9879d;

        /* renamed from: e */
        String f9880e;

        /* renamed from: f */
        String f9881f;

        /* renamed from: g */
        String f9882g;

        /* renamed from: h */
        String f9883h;

        /* renamed from: i */
        String f9884i;

        /* renamed from: j */
        String f9885j;

        /* renamed from: k */
        String f9886k;

        /* renamed from: l */
        String f9887l;

        /* renamed from: m */
        String f9888m;

        /* renamed from: n */
        String f9889n;

        /* renamed from: o */
        String f9890o;

        /* renamed from: p */
        String f9891p;

        /* renamed from: q */
        String f9892q;

        /* renamed from: r */
        String f9893r;

        /* renamed from: s */
        String f9894s;

        /* renamed from: t */
        String f9895t;

        /* renamed from: u */
        String f9896u;

        /* renamed from: v */
        String f9897v;

        /* renamed from: w */
        String f9898w;

        /* renamed from: x */
        String f9899x;

        /* renamed from: y */
        String f9900y;

        private C2098a() {
        }
    }
}
