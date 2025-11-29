package com.p373ta.utdid2.device;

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
import p063c.p258p.p259a.C3207b;
import p063c.p258p.p259a.p264f.C3229e;
import p063c.p258p.p259a.p264f.C3231g;
import p063c.p258p.p259a.p264f.C3234h;
import p063c.p258p.p265b.p266a.p267a.C3236b;
import p063c.p258p.p265b.p266a.p267a.C3241d;
import p063c.p258p.p265b.p266a.p267a.C3242e;
import p063c.p258p.p265b.p266a.p267a.C3243f;
import p063c.p258p.p265b.p268b.p269a.C3250c;

/* renamed from: com.ta.utdid2.device.c */
/* loaded from: classes.dex */
public class C6695c {

    /* renamed from: a */
    private static C6695c f26346a;

    /* renamed from: a */
    private C3250c f26351a;

    /* renamed from: e */
    private String f26352e = null;
    private Context mContext;

    /* renamed from: b */
    private static Pattern f26347b = Pattern.compile("[^0-9a-zA-Z=/+]+");

    /* renamed from: d */
    private static final Object f26348d = new Object();

    /* renamed from: i */
    private static final String f26350i = ".UTSystemConfig" + File.separator + "Global";

    /* renamed from: f */
    private static int f26349f = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.ta.utdid2.device.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC6701a {
        /* renamed from: i */
        void mo4936i();
    }

    private C6695c(Context context) {
        this.mContext = null;
        this.f26351a = null;
        this.mContext = context;
        C3207b.m15875b().m15872e(context);
        this.f26351a = new C3250c(context, f26350i, "Alvin2");
    }

    /* renamed from: a */
    public static C6695c m4950a(Context context) {
        if (context != null && f26346a == null) {
            synchronized (f26348d) {
                if (f26346a == null) {
                    f26346a = new C6695c(context);
                }
            }
        }
        return f26346a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m4949a(final AbstractC6701a abstractC6701a) {
        new Thread(new Runnable() { // from class: com.ta.utdid2.device.c.5
            @Override // java.lang.Runnable
            public void run() {
                if (!C3229e.m15820a()) {
                    C3229e.m15817d();
                    return;
                }
                AbstractC6701a.this.mo4936i();
                C3229e.m15817d();
            }
        }).start();
    }

    /* renamed from: b */
    private static String m4946b(byte[] bArr) {
        Mac mac = Mac.getInstance("HmacSHA1");
        mac.init(new SecretKeySpec(C3231g.m15813c(new byte[]{69, 114, 116, -33, 125, -54, -31, 86, -11, 11, -78, -96, -17, -99, 64, 23, -95, -126, -82, -64, 113, 116, -16, -103, 49, -30, 9, -39, 33, -80, -68, -78, -117, 53, 30, -122, 64, -104, 74, -49, 106, 85, -38, -93}), mac.getAlgorithm()));
        return C3236b.m15792f(mac.doFinal(bArr), 2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static boolean m4944c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.endsWith("\n")) {
            str = str.substring(0, str.length() - 1);
        }
        if (24 != str.length()) {
            return false;
        }
        return !f26347b.matcher(str).find();
    }

    /* renamed from: c */
    private byte[] m4945c() {
        String str;
        C3234h.m15808e("UTUtdid", "generateUtdid");
        Log.d("UTUtdid", "generateUtdid");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int nextInt = new Random().nextInt();
        byte[] m15788a = C3241d.m15788a(currentTimeMillis);
        byte[] m15788a2 = C3241d.m15788a(nextInt);
        byteArrayOutputStream.write(m15788a, 0, 4);
        byteArrayOutputStream.write(m15788a2, 0, 4);
        byteArrayOutputStream.write(3);
        byteArrayOutputStream.write(0);
        try {
            str = C3242e.m15787a(this.mContext);
        } catch (Exception unused) {
            str = "" + new Random().nextInt();
        }
        byteArrayOutputStream.write(C3241d.m15788a(C3243f.m15782a(str)), 0, 4);
        byteArrayOutputStream.write(C3241d.m15788a(C3243f.m15782a(m4946b(byteArrayOutputStream.toByteArray()))));
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: f */
    private void m4943f(final String str) {
        if (m4944c(str)) {
            f26349f = 6;
            C3234h.m15808e("UTUtdid", "utdid type:", 6);
            this.f26351a.m15765d(str, f26349f);
            m4949a(new AbstractC6701a() { // from class: com.ta.utdid2.device.c.1
                @Override // com.p373ta.utdid2.device.C6695c.AbstractC6701a
                /* renamed from: i */
                public void mo4936i() {
                    C6695c.this.m4941h(str);
                    C6695c.this.f26351a.m15763f();
                }
            });
        }
    }

    /* renamed from: g */
    private void m4942g(final String str) {
        if (!m4944c(str)) {
            return;
        }
        m4949a(new AbstractC6701a() { // from class: com.ta.utdid2.device.c.2
            @Override // com.p373ta.utdid2.device.C6695c.AbstractC6701a
            /* renamed from: i */
            public void mo4936i() {
                if (!str.equals(C6695c.this.f26351a.m15761h())) {
                    C6695c.this.f26351a.m15762g(str);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m4941h(String str) {
        if (m4944c(str)) {
            try {
                Settings.System.putString(this.mContext.getContentResolver(), "mqBRboGZkQPcAkyk", str);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: s */
    private String m4940s() {
        String m4939t = m4939t();
        if (m4944c(m4939t)) {
            if (!TextUtils.isEmpty(m4939t) && m4939t.endsWith("\n")) {
                m4939t = m4939t.substring(0, m4939t.length() - 1);
            }
            this.f26352e = m4939t;
            return this.f26352e;
        }
        try {
            byte[] m4945c = m4945c();
            if (m4945c == null) {
                return null;
            }
            String m15792f = C3236b.m15792f(m4945c, 2);
            this.f26352e = m15792f;
            f26349f = 6;
            m4943f(m15792f);
            return this.f26352e;
        } catch (Exception e) {
            C3234h.m15809d("", e, new Object[0]);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void setType(int i) {
        f26349f = i;
    }

    /* renamed from: t */
    private String m4939t() {
        String m4938u = m4938u();
        if (m4944c(m4938u)) {
            f26349f = 2;
            C3234h.m15808e("UTUtdid", "utdid type", 2);
            m4942g(m4938u);
            return m4938u;
        }
        String m4937v = m4937v();
        if (m4944c(m4937v)) {
            f26349f = 2;
            C3234h.m15808e("UTUtdid", "utdid type", 2);
            m4942g(m4937v);
            return m4937v;
        }
        final String m15761h = this.f26351a.m15761h();
        if (m4944c(m15761h)) {
            int m15768a = this.f26351a.m15768a();
            if (m15768a == 0) {
                f26349f = 1;
            } else {
                f26349f = m15768a;
            }
            C3234h.m15808e("UTUtdid", "get utdid from sp. type", Integer.valueOf(f26349f));
            m4949a(new AbstractC6701a() { // from class: com.ta.utdid2.device.c.3
                @Override // com.p373ta.utdid2.device.C6695c.AbstractC6701a
                /* renamed from: i */
                public void mo4936i() {
                    C6695c.this.m4941h(m15761h);
                    if (!C6695c.m4944c(C6695c.this.f26351a.m15760i())) {
                        C6695c.this.f26351a.m15763f();
                    }
                }
            });
            return m15761h;
        }
        final String m15760i = this.f26351a.m15760i();
        if (!m4944c(m15760i)) {
            C3234h.m15808e("UTUtdid", "read utdid is null");
            Log.d("UTUtdid", "read utdid is null");
            return null;
        }
        f26349f = 3;
        C3234h.m15808e("UTUtdid", "utdid type", 3);
        this.f26351a.m15764e(f26349f);
        m4949a(new AbstractC6701a() { // from class: com.ta.utdid2.device.c.4
            @Override // com.p373ta.utdid2.device.C6695c.AbstractC6701a
            /* renamed from: i */
            public void mo4936i() {
                C6695c.this.m4941h(m15760i);
            }
        });
        return m15760i;
    }

    /* renamed from: u */
    private String m4938u() {
        try {
            return Settings.System.getString(this.mContext.getContentResolver(), "mqBRboGZkQPcAkyk");
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: v */
    private String m4937v() {
        String str;
        try {
            str = Settings.System.getString(this.mContext.getContentResolver(), "dxCRMxhQkdGePGnp");
        } catch (Exception unused) {
            str = null;
        }
        try {
            if (C3243f.m15780c(str)) {
                return "";
            }
            C6703e c6703e = new C6703e();
            String m4933h = c6703e.m4933h(str);
            if (m4944c(m4933h)) {
                C3234h.m15808e("UTUtdid", "OldSettings_1", m4933h);
                m4941h(m4933h);
                return m4933h;
            }
            String m4934g = c6703e.m4934g(str);
            if (m4944c(m4934g)) {
                C3234h.m15808e("UTUtdid", "OldSettings_2", m4934g);
                m4941h(m4934g);
                return m4934g;
            }
            String m4935g = new C6702d().m4935g(str);
            if (!m4944c(m4935g)) {
                return "";
            }
            C3234h.m15808e("UTUtdid", "OldSettings_3", m4935g);
            m4941h(m4935g);
            return m4935g;
        } catch (Throwable th) {
            C3234h.m15807f("UTUtdid", th, new Object[0]);
            return "";
        }
    }

    public synchronized String getValue() {
        String str = this.f26352e;
        if (str != null) {
            return str;
        }
        return m4940s();
    }
}
