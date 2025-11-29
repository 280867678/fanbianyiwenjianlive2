package com.p368ta.utdid2.device;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.Random;
import java.util.regex.Pattern;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import p063c.p254o.p255a.C3178b;
import p063c.p254o.p255a.p260f.C3200e;
import p063c.p254o.p255a.p260f.C3202g;
import p063c.p254o.p255a.p260f.C3205h;
import p063c.p254o.p261b.p262a.p263a.C3207b;
import p063c.p254o.p261b.p262a.p263a.C3212d;
import p063c.p254o.p261b.p262a.p263a.C3213e;
import p063c.p254o.p261b.p262a.p263a.C3214f;
import p063c.p254o.p261b.p264b.p265a.C3221c;

/* renamed from: com.ta.utdid2.device.c */
/* loaded from: classes.dex */
public class C6353c {

    /* renamed from: a */
    private static C6353c f25588a;

    /* renamed from: a */
    private C3221c f25593a;

    /* renamed from: e */
    private String f25594e = null;
    private Context mContext;

    /* renamed from: b */
    private static Pattern f25589b = Pattern.compile("[^0-9a-zA-Z=/+]+");

    /* renamed from: d */
    private static final Object f25590d = new Object();

    /* renamed from: i */
    private static final String f25592i = ".UTSystemConfig" + File.separator + "Global";

    /* renamed from: f */
    private static int f25591f = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.ta.utdid2.device.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC6359a {
        /* renamed from: i */
        void mo4807i();
    }

    private C6353c(Context context) {
        this.mContext = null;
        this.f25593a = null;
        this.mContext = context;
        C3178b.m14888b().m14885e(context);
        this.f25593a = new C3221c(context, f25592i, "Alvin2");
    }

    /* renamed from: a */
    public static C6353c m4821a(Context context) {
        if (context != null && f25588a == null) {
            synchronized (f25590d) {
                if (f25588a == null) {
                    f25588a = new C6353c(context);
                }
            }
        }
        return f25588a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m4820a(final AbstractC6359a abstractC6359a) {
        new Thread(new Runnable() { // from class: com.ta.utdid2.device.c.5
            @Override // java.lang.Runnable
            public void run() {
                if (!C3200e.m14833a()) {
                    C3200e.m14830d();
                    return;
                }
                AbstractC6359a.this.mo4807i();
                C3200e.m14830d();
            }
        }).start();
    }

    /* renamed from: b */
    private static String m4817b(byte[] bArr) {
        Mac mac = Mac.getInstance("HmacSHA1");
        mac.init(new SecretKeySpec(C3202g.m14826c(new byte[]{69, 114, 116, -33, 125, -54, -31, 86, -11, 11, -78, -96, -17, -99, 64, 23, -95, -126, -82, -64, 113, 116, -16, -103, 49, -30, 9, -39, 33, -80, -68, -78, -117, 53, 30, -122, 64, -104, 74, -49, 106, 85, -38, -93}), mac.getAlgorithm()));
        return C3207b.m14805f(mac.doFinal(bArr), 2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static boolean m4815c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.endsWith("\n")) {
            str = str.substring(0, str.length() - 1);
        }
        if (24 != str.length()) {
            return false;
        }
        return !f25589b.matcher(str).find();
    }

    /* renamed from: c */
    private byte[] m4816c() {
        String str;
        C3205h.m14821e("UTUtdid", "generateUtdid");
        Log.d("UTUtdid", "generateUtdid");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int nextInt = new Random().nextInt();
        byte[] m14801a = C3212d.m14801a(currentTimeMillis);
        byte[] m14801a2 = C3212d.m14801a(nextInt);
        byteArrayOutputStream.write(m14801a, 0, 4);
        byteArrayOutputStream.write(m14801a2, 0, 4);
        byteArrayOutputStream.write(3);
        byteArrayOutputStream.write(0);
        try {
            str = C3213e.m14800a(this.mContext);
        } catch (Exception unused) {
            str = "" + new Random().nextInt();
        }
        byteArrayOutputStream.write(C3212d.m14801a(C3214f.m14795a(str)), 0, 4);
        byteArrayOutputStream.write(C3212d.m14801a(C3214f.m14795a(m4817b(byteArrayOutputStream.toByteArray()))));
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: f */
    private void m4814f(final String str) {
        if (m4815c(str)) {
            f25591f = 6;
            C3205h.m14821e("UTUtdid", "utdid type:", 6);
            this.f25593a.m14778d(str, f25591f);
            m4820a(new AbstractC6359a() { // from class: com.ta.utdid2.device.c.1
                @Override // com.p368ta.utdid2.device.C6353c.AbstractC6359a
                /* renamed from: i */
                public void mo4807i() {
                    C6353c.this.m4812h(str);
                    C6353c.this.f25593a.m14776f();
                }
            });
        }
    }

    /* renamed from: g */
    private void m4813g(final String str) {
        if (!m4815c(str)) {
            return;
        }
        m4820a(new AbstractC6359a() { // from class: com.ta.utdid2.device.c.2
            @Override // com.p368ta.utdid2.device.C6353c.AbstractC6359a
            /* renamed from: i */
            public void mo4807i() {
                if (!str.equals(C6353c.this.f25593a.m14774h())) {
                    C6353c.this.f25593a.m14775g(str);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m4812h(String str) {
        if (m4815c(str)) {
            try {
                Settings.System.putString(this.mContext.getContentResolver(), "mqBRboGZkQPcAkyk", str);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: s */
    private String m4811s() {
        String m4810t = m4810t();
        if (m4815c(m4810t)) {
            if (!TextUtils.isEmpty(m4810t) && m4810t.endsWith("\n")) {
                m4810t = m4810t.substring(0, m4810t.length() - 1);
            }
            this.f25594e = m4810t;
            return this.f25594e;
        }
        try {
            byte[] m4816c = m4816c();
            if (m4816c == null) {
                return null;
            }
            String m14805f = C3207b.m14805f(m4816c, 2);
            this.f25594e = m14805f;
            f25591f = 6;
            m4814f(m14805f);
            return this.f25594e;
        } catch (Exception e) {
            C3205h.m14822d("", e, new Object[0]);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void setType(int i) {
        f25591f = i;
    }

    /* renamed from: t */
    private String m4810t() {
        String m4809u = m4809u();
        if (m4815c(m4809u)) {
            f25591f = 2;
            C3205h.m14821e("UTUtdid", "utdid type", 2);
            m4813g(m4809u);
            return m4809u;
        }
        String m4808v = m4808v();
        if (m4815c(m4808v)) {
            f25591f = 2;
            C3205h.m14821e("UTUtdid", "utdid type", 2);
            m4813g(m4808v);
            return m4808v;
        }
        final String m14774h = this.f25593a.m14774h();
        if (m4815c(m14774h)) {
            int m14781a = this.f25593a.m14781a();
            if (m14781a == 0) {
                f25591f = 1;
            } else {
                f25591f = m14781a;
            }
            C3205h.m14821e("UTUtdid", "get utdid from sp. type", Integer.valueOf(f25591f));
            m4820a(new AbstractC6359a() { // from class: com.ta.utdid2.device.c.3
                @Override // com.p368ta.utdid2.device.C6353c.AbstractC6359a
                /* renamed from: i */
                public void mo4807i() {
                    C6353c.this.m4812h(m14774h);
                    if (!C6353c.m4815c(C6353c.this.f25593a.m14773i())) {
                        C6353c.this.f25593a.m14776f();
                    }
                }
            });
            return m14774h;
        }
        final String m14773i = this.f25593a.m14773i();
        if (!m4815c(m14773i)) {
            C3205h.m14821e("UTUtdid", "read utdid is null");
            Log.d("UTUtdid", "read utdid is null");
            return null;
        }
        f25591f = 3;
        C3205h.m14821e("UTUtdid", "utdid type", 3);
        this.f25593a.m14777e(f25591f);
        m4820a(new AbstractC6359a() { // from class: com.ta.utdid2.device.c.4
            @Override // com.p368ta.utdid2.device.C6353c.AbstractC6359a
            /* renamed from: i */
            public void mo4807i() {
                C6353c.this.m4812h(m14773i);
            }
        });
        return m14773i;
    }

    /* renamed from: u */
    private String m4809u() {
        try {
            return Settings.System.getString(this.mContext.getContentResolver(), "mqBRboGZkQPcAkyk");
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: v */
    private String m4808v() {
        String str;
        try {
            str = Settings.System.getString(this.mContext.getContentResolver(), "dxCRMxhQkdGePGnp");
        } catch (Exception unused) {
            str = null;
        }
        try {
            if (C3214f.m14793c(str)) {
                return "";
            }
            C6361e c6361e = new C6361e();
            String m4804h = c6361e.m4804h(str);
            if (m4815c(m4804h)) {
                C3205h.m14821e("UTUtdid", "OldSettings_1", m4804h);
                m4812h(m4804h);
                return m4804h;
            }
            String m4805g = c6361e.m4805g(str);
            if (m4815c(m4805g)) {
                C3205h.m14821e("UTUtdid", "OldSettings_2", m4805g);
                m4812h(m4805g);
                return m4805g;
            }
            String m4806g = new C6360d().m4806g(str);
            if (!m4815c(m4806g)) {
                return "";
            }
            C3205h.m14821e("UTUtdid", "OldSettings_3", m4806g);
            m4812h(m4806g);
            return m4806g;
        } catch (Throwable th) {
            C3205h.m14820f("UTUtdid", th, new Object[0]);
            return "";
        }
    }

    public synchronized String getValue() {
        String str = this.f25594e;
        if (str != null) {
            return str;
        }
        return m4811s();
    }
}
