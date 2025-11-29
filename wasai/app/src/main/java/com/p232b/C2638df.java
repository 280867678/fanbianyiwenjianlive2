package com.p232b;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.security.PublicKey;

/* compiled from: ClientInfo.java */
/* renamed from: com.b.df */
/* loaded from: classes.dex */
public final class C2638df {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ClientInfo.java */
    /* renamed from: com.b.df$a */
    /* loaded from: classes.dex */
    public static class C2639a {

        /* renamed from: a */
        String f13174a;

        /* renamed from: b */
        String f13175b;

        /* renamed from: c */
        String f13176c;

        /* renamed from: d */
        String f13177d;

        /* renamed from: e */
        String f13178e;

        /* renamed from: f */
        String f13179f;

        /* renamed from: g */
        String f13180g;

        /* renamed from: h */
        String f13181h;

        /* renamed from: i */
        String f13182i;

        /* renamed from: j */
        String f13183j;

        /* renamed from: k */
        String f13184k;

        /* renamed from: l */
        String f13185l;

        /* renamed from: m */
        String f13186m;

        /* renamed from: n */
        String f13187n;

        /* renamed from: o */
        String f13188o;

        /* renamed from: p */
        String f13189p;

        /* renamed from: q */
        String f13190q;

        /* renamed from: r */
        String f13191r;

        /* renamed from: s */
        String f13192s;

        /* renamed from: t */
        String f13193t;

        /* renamed from: u */
        String f13194u;

        /* renamed from: v */
        String f13195v;

        /* renamed from: w */
        String f13196w;

        /* renamed from: x */
        String f13197x;

        /* renamed from: y */
        String f13198y;

        private C2639a() {
        }

        /* synthetic */ C2639a(byte b) {
            this();
        }
    }

    /* renamed from: a */
    public static String m11838a() {
        try {
            String valueOf = String.valueOf(System.currentTimeMillis());
            String str = "1";
            if (!C2627dd.m11861a()) {
                str = "0";
            }
            int length = valueOf.length();
            return valueOf.substring(0, length - 2) + str + valueOf.substring(length - 1);
        } catch (Throwable th) {
            C2660h.m11693a(th, "CI", "TS");
            return null;
        }
    }

    /* renamed from: a */
    public static String m11837a(Context context, String str, String str2) {
        try {
            String e = C2627dd.m11853e(context);
            return C2647dk.m11768b(e + ":" + str.substring(0, str.length() - 3) + ":" + str2);
        } catch (Throwable th) {
            C2660h.m11693a(th, "CI", "Sco");
            return null;
        }
    }

    /* renamed from: a */
    private static void m11834a(ByteArrayOutputStream byteArrayOutputStream, String str) {
        if (!TextUtils.isEmpty(str)) {
            C2653do.m11727a(byteArrayOutputStream, str.getBytes().length > 255 ? (byte) -1 : (byte) str.getBytes().length, C2653do.m11724a(str));
        } else {
            C2653do.m11727a(byteArrayOutputStream, (byte) 0, new byte[0]);
        }
    }

    @Deprecated
    /* renamed from: a */
    public static byte[] m11836a(Context context, boolean z) {
        String str;
        try {
            C2639a aVar = new C2639a((byte) 0);
            aVar.f13174a = C2641dh.m11799v(context);
            aVar.f13175b = C2641dh.m11808m(context);
            String h = C2641dh.m11813h(context);
            if (h == null) {
                h = "";
            }
            aVar.f13176c = h;
            aVar.f13177d = C2627dd.m11855c(context);
            aVar.f13178e = Build.MODEL;
            aVar.f13179f = Build.MANUFACTURER;
            aVar.f13180g = Build.DEVICE;
            aVar.f13181h = C2627dd.m11857b(context);
            aVar.f13182i = C2627dd.m11854d(context);
            aVar.f13183j = String.valueOf(Build.VERSION.SDK_INT);
            aVar.f13184k = C2641dh.m11798w(context);
            aVar.f13185l = C2641dh.m11800u(context);
            StringBuilder sb = new StringBuilder();
            sb.append(C2641dh.m11803r(context));
            aVar.f13186m = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C2641dh.m11804q(context));
            aVar.f13187n = sb2.toString();
            aVar.f13188o = C2641dh.m11797x(context);
            aVar.f13189p = C2641dh.m11805p(context);
            aVar.f13190q = z ? "" : C2641dh.m11809l(context);
            aVar.f13191r = z ? "" : C2641dh.m11810k(context);
            if (z) {
                aVar.f13192s = "";
                str = "";
            } else {
                String[] n = C2641dh.m11807n(context);
                aVar.f13192s = n[0];
                str = n[1];
            }
            aVar.f13193t = str;
            aVar.f13196w = C2641dh.m11826a();
            String b = C2641dh.m11820b(context);
            if (TextUtils.isEmpty(b)) {
                b = "";
            }
            aVar.f13197x = b;
            aVar.f13198y = new String(C2658f.m11698a(11)) + C2641dh.m11811j(context) + "|" + new String(C2658f.m11698a(12)) + C2641dh.m11812i(context);
            String a = C2641dh.m11825a(context);
            if (TextUtils.isEmpty(a)) {
                aVar.f13198y += "|adiuExtras=" + a;
            }
            return m11835a(aVar);
        } catch (Throwable th) {
            C2660h.m11693a(th, "CI", "gz");
            return null;
        }
    }

    /* renamed from: a */
    private static byte[] m11835a(C2639a aVar) {
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                m11834a(byteArrayOutputStream, aVar.f13174a);
                m11834a(byteArrayOutputStream, aVar.f13175b);
                m11834a(byteArrayOutputStream, aVar.f13176c);
                m11834a(byteArrayOutputStream, aVar.f13177d);
                m11834a(byteArrayOutputStream, aVar.f13178e);
                m11834a(byteArrayOutputStream, aVar.f13179f);
                m11834a(byteArrayOutputStream, aVar.f13180g);
                m11834a(byteArrayOutputStream, aVar.f13181h);
                m11834a(byteArrayOutputStream, aVar.f13182i);
                m11834a(byteArrayOutputStream, aVar.f13183j);
                m11834a(byteArrayOutputStream, aVar.f13184k);
                m11834a(byteArrayOutputStream, aVar.f13185l);
                m11834a(byteArrayOutputStream, aVar.f13186m);
                m11834a(byteArrayOutputStream, aVar.f13187n);
                m11834a(byteArrayOutputStream, aVar.f13188o);
                m11834a(byteArrayOutputStream, aVar.f13189p);
                m11834a(byteArrayOutputStream, aVar.f13190q);
                m11834a(byteArrayOutputStream, aVar.f13191r);
                m11834a(byteArrayOutputStream, aVar.f13192s);
                m11834a(byteArrayOutputStream, aVar.f13193t);
                m11834a(byteArrayOutputStream, aVar.f13194u);
                m11834a(byteArrayOutputStream, aVar.f13195v);
                m11834a(byteArrayOutputStream, aVar.f13196w);
                m11834a(byteArrayOutputStream, aVar.f13197x);
                m11834a(byteArrayOutputStream, aVar.f13198y);
                byte[] b = C2653do.m11716b(byteArrayOutputStream.toByteArray());
                PublicKey e = C2653do.m11709e();
                if (b.length > 117) {
                    byte[] bArr2 = new byte[117];
                    System.arraycopy(b, 0, bArr2, 0, 117);
                    byte[] a = C2643di.m11792a(bArr2, e);
                    bArr = new byte[(b.length + 128) - 117];
                    System.arraycopy(a, 0, bArr, 0, 128);
                    System.arraycopy(b, 117, bArr, 128, b.length - 117);
                } else {
                    bArr = C2643di.m11792a(b, e);
                }
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
                return bArr;
            } catch (Throwable th3) {
                th = th3;
                try {
                    C2660h.m11693a(th, "CI", "gzx");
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
}
