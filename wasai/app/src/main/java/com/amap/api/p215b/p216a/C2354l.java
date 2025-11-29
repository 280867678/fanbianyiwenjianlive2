package com.amap.api.p215b.p216a;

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

/* compiled from: ClientInfo.java */
/* renamed from: com.amap.api.b.a.l */
/* loaded from: classes.dex */
public class C2354l {
    /* renamed from: a */
    public static String m13204a(Context context, String str, String str2) {
        try {
            String e = C2344j.m13230e(context);
            return C2364p.m13130b(e + ":" + str.substring(0, str.length() - 3) + ":" + str2);
        } catch (Throwable th) {
            C2222ab.m13687a(th, "CI", "Sco");
            return null;
        }
    }

    /* renamed from: a */
    public static String m13208a() {
        try {
            String valueOf = String.valueOf(System.currentTimeMillis());
            String str = "1";
            if (!C2344j.m13236a()) {
                str = "0";
            }
            int length = valueOf.length();
            return valueOf.substring(0, length - 2) + str + valueOf.substring(length - 1);
        } catch (Throwable th) {
            C2222ab.m13687a(th, "CI", "TS");
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m13202a(Context context, byte[] bArr) throws CertificateException, InvalidKeySpecException, NoSuchAlgorithmException, NullPointerException, IOException, InvalidKeyException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException {
        return C2359n.m13159a(bArr);
    }

    @Deprecated
    /* renamed from: a */
    public static byte[] m13203a(Context context, boolean z) {
        try {
            return m13200b(context, m13199b(context, z));
        } catch (Throwable th) {
            C2222ab.m13687a(th, "CI", "gz");
            return null;
        }
    }

    /* renamed from: a */
    public static String m13207a(Context context) {
        try {
            return m13206a(context, m13199b(context, false));
        } catch (Throwable th) {
            C2222ab.m13687a(th, "CI", "gCX");
            return null;
        }
    }

    /* renamed from: b */
    public static byte[] m13198b(Context context, byte[] bArr) throws CertificateException, InvalidKeySpecException, NoSuchAlgorithmException, NullPointerException, IOException, InvalidKeyException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException {
        PublicKey d = C2369s.m13073d();
        if (bArr.length <= 117) {
            return C2359n.m13158a(bArr, d);
        }
        byte[] bArr2 = new byte[117];
        System.arraycopy(bArr, 0, bArr2, 0, 117);
        byte[] a = C2359n.m13158a(bArr2, d);
        byte[] bArr3 = new byte[(bArr.length + 128) - 117];
        System.arraycopy(a, 0, bArr3, 0, 128);
        System.arraycopy(bArr, 117, bArr3, 128, bArr.length - 117);
        return bArr3;
    }

    /* renamed from: a */
    private static String m13206a(Context context, C2356a aVar) {
        return C2359n.m13154b(m13200b(context, aVar));
    }

    /* renamed from: b */
    private static byte[] m13200b(Context context, C2356a aVar) {
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                m13201a(byteArrayOutputStream, aVar.f11366a);
                m13201a(byteArrayOutputStream, aVar.f11367b);
                m13201a(byteArrayOutputStream, aVar.f11368c);
                m13201a(byteArrayOutputStream, aVar.f11369d);
                m13201a(byteArrayOutputStream, aVar.f11370e);
                m13201a(byteArrayOutputStream, aVar.f11371f);
                m13201a(byteArrayOutputStream, aVar.f11372g);
                m13201a(byteArrayOutputStream, aVar.f11373h);
                m13201a(byteArrayOutputStream, aVar.f11374i);
                m13201a(byteArrayOutputStream, aVar.f11375j);
                m13201a(byteArrayOutputStream, aVar.f11376k);
                m13201a(byteArrayOutputStream, aVar.f11377l);
                m13201a(byteArrayOutputStream, aVar.f11378m);
                m13201a(byteArrayOutputStream, aVar.f11379n);
                m13201a(byteArrayOutputStream, aVar.f11380o);
                m13201a(byteArrayOutputStream, aVar.f11381p);
                m13201a(byteArrayOutputStream, aVar.f11382q);
                m13201a(byteArrayOutputStream, aVar.f11383r);
                m13201a(byteArrayOutputStream, aVar.f11384s);
                m13201a(byteArrayOutputStream, aVar.f11385t);
                m13201a(byteArrayOutputStream, aVar.f11386u);
                m13201a(byteArrayOutputStream, aVar.f11387v);
                m13201a(byteArrayOutputStream, aVar.f11388w);
                m13201a(byteArrayOutputStream, aVar.f11389x);
                m13201a(byteArrayOutputStream, aVar.f11390y);
                byte[] a = m13205a(context, byteArrayOutputStream);
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
                return a;
            } catch (Throwable th3) {
                th = th3;
                try {
                    C2222ab.m13687a(th, "CI", "gzx");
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
    private static byte[] m13205a(Context context, ByteArrayOutputStream byteArrayOutputStream) throws CertificateException, NoSuchAlgorithmException, IOException, BadPaddingException, IllegalBlockSizeException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
        return m13198b(context, C2369s.m13077b(byteArrayOutputStream.toByteArray()));
    }

    /* renamed from: a */
    public static void m13201a(ByteArrayOutputStream byteArrayOutputStream, String str) {
        if (!TextUtils.isEmpty(str)) {
            C2369s.m13088a(byteArrayOutputStream, str.getBytes().length > 255 ? (byte) -1 : (byte) str.getBytes().length, C2369s.m13085a(str));
        } else {
            C2369s.m13088a(byteArrayOutputStream, (byte) 0, new byte[0]);
        }
    }

    @Deprecated
    /* renamed from: b */
    private static C2356a m13199b(Context context, boolean z) {
        C2356a aVar = new C2356a();
        aVar.f11366a = C2357m.m13165v(context);
        aVar.f11367b = C2357m.m13174m(context);
        String h = C2357m.m13179h(context);
        if (h == null) {
            h = "";
        }
        aVar.f11368c = h;
        aVar.f11369d = C2344j.m13232c(context);
        aVar.f11370e = Build.MODEL;
        aVar.f11371f = Build.MANUFACTURER;
        aVar.f11372g = Build.DEVICE;
        aVar.f11373h = C2344j.m13233b(context);
        aVar.f11374i = C2344j.m13231d(context);
        aVar.f11375j = String.valueOf(Build.VERSION.SDK_INT);
        aVar.f11376k = C2357m.m13164w(context);
        aVar.f11377l = C2357m.m13166u(context);
        aVar.f11378m = C2357m.m13169r(context) + "";
        aVar.f11379n = C2357m.m13170q(context) + "";
        aVar.f11380o = C2357m.m13163x(context);
        aVar.f11381p = C2357m.m13171p(context);
        if (z) {
            aVar.f11382q = "";
        } else {
            aVar.f11382q = C2357m.m13175l(context);
        }
        if (z) {
            aVar.f11383r = "";
        } else {
            aVar.f11383r = C2357m.m13176k(context);
        }
        if (z) {
            aVar.f11384s = "";
            aVar.f11385t = "";
        } else {
            String[] n = C2357m.m13173n(context);
            aVar.f11384s = n[0];
            aVar.f11385t = n[1];
        }
        aVar.f11388w = C2357m.m13191a();
        String b = C2357m.m13186b(context);
        if (!TextUtils.isEmpty(b)) {
            aVar.f11389x = b;
        } else {
            aVar.f11389x = "";
        }
        aVar.f11390y = new String(C2376z.m13060a(11)) + C2357m.m13177j(context) + "|" + new String(C2376z.m13060a(12)) + C2357m.m13178i(context);
        String a = C2357m.m13190a(context);
        if (TextUtils.isEmpty(a)) {
            aVar.f11390y += "|adiuExtras=" + a;
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ClientInfo.java */
    /* renamed from: com.amap.api.b.a.l$a */
    /* loaded from: classes.dex */
    public static class C2356a {

        /* renamed from: a */
        String f11366a;

        /* renamed from: b */
        String f11367b;

        /* renamed from: c */
        String f11368c;

        /* renamed from: d */
        String f11369d;

        /* renamed from: e */
        String f11370e;

        /* renamed from: f */
        String f11371f;

        /* renamed from: g */
        String f11372g;

        /* renamed from: h */
        String f11373h;

        /* renamed from: i */
        String f11374i;

        /* renamed from: j */
        String f11375j;

        /* renamed from: k */
        String f11376k;

        /* renamed from: l */
        String f11377l;

        /* renamed from: m */
        String f11378m;

        /* renamed from: n */
        String f11379n;

        /* renamed from: o */
        String f11380o;

        /* renamed from: p */
        String f11381p;

        /* renamed from: q */
        String f11382q;

        /* renamed from: r */
        String f11383r;

        /* renamed from: s */
        String f11384s;

        /* renamed from: t */
        String f11385t;

        /* renamed from: u */
        String f11386u;

        /* renamed from: v */
        String f11387v;

        /* renamed from: w */
        String f11388w;

        /* renamed from: x */
        String f11389x;

        /* renamed from: y */
        String f11390y;

        private C2356a() {
        }
    }
}
