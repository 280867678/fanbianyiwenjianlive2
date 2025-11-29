package com.p369ta.utdid2.device;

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
import p063c.p254o.p255a.C3160b;
import p063c.p254o.p255a.p260f.C3182e;
import p063c.p254o.p255a.p260f.C3184g;
import p063c.p254o.p255a.p260f.C3187h;
import p063c.p254o.p261b.p262a.p263a.C3189b;
import p063c.p254o.p261b.p262a.p263a.C3194d;
import p063c.p254o.p261b.p262a.p263a.C3195e;
import p063c.p254o.p261b.p262a.p263a.C3196f;
import p063c.p254o.p261b.p264b.p265a.C3203c;

/* renamed from: com.ta.utdid2.device.c */
/* loaded from: classes.dex */
public class C6326c {

    /* renamed from: a */
    private static C6326c f23431a;

    /* renamed from: a */
    private C3203c f23436a;

    /* renamed from: e */
    private String f23437e = null;
    private Context mContext;

    /* renamed from: b */
    private static Pattern f23432b = Pattern.compile("[^0-9a-zA-Z=/+]+");

    /* renamed from: d */
    private static final Object f23433d = new Object();

    /* renamed from: i */
    private static final String f23435i = ".UTSystemConfig" + File.separator + "Global";

    /* renamed from: f */
    private static int f23434f = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.ta.utdid2.device.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC6332a {
        /* renamed from: i */
        void mo23246i();
    }

    private C6326c(Context context) {
        this.mContext = null;
        this.f23436a = null;
        this.mContext = context;
        C3160b.m14889b().mo10643e(context);
        this.f23436a = new C3203c(context, f23435i, "Alvin2");
    }

    /* renamed from: a */
    public static C6326c m27267a(Context context) {
        if (context != null && f23431a == null) {
            synchronized (f23433d) {
                if (f23431a == null) {
                    f23431a = new C6326c(context);
                }
            }
        }
        return f23431a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m27268a(final AbstractC6332a abstractC6332a) {
        new Thread(new Runnable() { // from class: com.ta.utdid2.device.c.5
            @Override // java.lang.Runnable
            public void run() {
                if (!C3182e.m14947a()) {
                    C3182e.m14950d();
                    return;
                }
                AbstractC6332a.this.mo23246i();
                C3182e.m14950d();
            }
        }).start();
    }

    /* renamed from: b */
    private static String m27270b(byte[] bArr) {
        Mac mac = Mac.getInstance("HmacSHA1");
        mac.init(new SecretKeySpec(C3184g.m14954c(new byte[]{69, 114, 116, -33, 125, -54, -31, 86, -11, 11, -78, -96, -17, -99, 64, 23, -95, -126, -82, -64, 113, 116, -16, -103, 49, -30, 9, -39, 33, -80, -68, -78, -117, 53, 30, -122, 64, -104, 74, -49, 106, 85, -38, -93}), mac.getAlgorithm()));
        return C3189b.m14975f(mac.doFinal(bArr), 2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static boolean m27271c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.endsWith("\n")) {
            str = str.substring(0, str.length() - 1);
        }
        if (24 != str.length()) {
            return false;
        }
        return !f23432b.matcher(str).find();
    }

    /* renamed from: c */
    private byte[] m27272c() {
        String str;
        C3187h.m14959e("UTUtdid", "generateUtdid");
        Log.d("UTUtdid", "generateUtdid");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int nextInt = new Random().nextInt();
        byte[] m14979a = C3194d.m14979a(currentTimeMillis);
        byte[] m14979a2 = C3194d.m14979a(nextInt);
        byteArrayOutputStream.write(m14979a, 0, 4);
        byteArrayOutputStream.write(m14979a2, 0, 4);
        byteArrayOutputStream.write(3);
        byteArrayOutputStream.write(0);
        try {
            str = C3195e.m14980a(this.mContext);
        } catch (Exception unused) {
            str = "" + new Random().nextInt();
        }
        byteArrayOutputStream.write(C3194d.m14979a(C3196f.m14985a(str)), 0, 4);
        byteArrayOutputStream.write(C3194d.m14979a(C3196f.m14985a(m27270b(byteArrayOutputStream.toByteArray()))));
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: f */
    private void m27273f(final String str) {
        if (m27271c(str)) {
            f23434f = 6;
            C3187h.m14959e("UTUtdid", "utdid type:", 6);
            this.f23436a.mo10707d(str, f23434f);
            m27268a(new AbstractC6332a() { // from class: com.ta.utdid2.device.c.1
                @Override // com.p369ta.utdid2.device.C6326c.AbstractC6332a
                /* renamed from: i */
                public void mo23246i() {
                    C6326c.this.m27275h(str);
                    C6326c.this.f23436a.mo10709f();
                }
            });
        }
    }

    /* renamed from: g */
    private void m27274g(final String str) {
        if (!m27271c(str)) {
            return;
        }
        m27268a(new AbstractC6332a() { // from class: com.ta.utdid2.device.c.2
            @Override // com.p369ta.utdid2.device.C6326c.AbstractC6332a
            /* renamed from: i */
            public void mo23246i() {
                if (!str.equals(C6326c.this.f23436a.mo10711h())) {
                    C6326c.this.f23436a.mo10710g(str);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m27275h(String str) {
        if (m27271c(str)) {
            try {
                Settings.System.putString(this.mContext.getContentResolver(), "mqBRboGZkQPcAkyk", str);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: s */
    private String m27276s() {
        String m27277t = m27277t();
        if (m27271c(m27277t)) {
            if (!TextUtils.isEmpty(m27277t) && m27277t.endsWith("\n")) {
                m27277t = m27277t.substring(0, m27277t.length() - 1);
            }
            this.f23437e = m27277t;
            return this.f23437e;
        }
        try {
            byte[] m27272c = m27272c();
            if (m27272c == null) {
                return null;
            }
            String m14975f = C3189b.m14975f(m27272c, 2);
            this.f23437e = m14975f;
            f23434f = 6;
            m27273f(m14975f);
            return this.f23437e;
        } catch (Exception e) {
            C3187h.m14958d("", e, new Object[0]);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void setType(int i) {
        f23434f = i;
    }

    /* renamed from: t */
    private String m27277t() {
        String m27278u = m27278u();
        if (m27271c(m27278u)) {
            f23434f = 2;
            C3187h.m14959e("UTUtdid", "utdid type", 2);
            m27274g(m27278u);
            return m27278u;
        }
        String m27279v = m27279v();
        if (m27271c(m27279v)) {
            f23434f = 2;
            C3187h.m14959e("UTUtdid", "utdid type", 2);
            m27274g(m27279v);
            return m27279v;
        }
        final String mo10711h = this.f23436a.mo10711h();
        if (m27271c(mo10711h)) {
            int mo10706a = this.f23436a.mo10706a();
            if (mo10706a == 0) {
                f23434f = 1;
            } else {
                f23434f = mo10706a;
            }
            C3187h.m14959e("UTUtdid", "get utdid from sp. type", Integer.valueOf(f23434f));
            m27268a(new AbstractC6332a() { // from class: com.ta.utdid2.device.c.3
                @Override // com.p369ta.utdid2.device.C6326c.AbstractC6332a
                /* renamed from: i */
                public void mo23246i() {
                    C6326c.this.m27275h(mo10711h);
                    if (!C6326c.m27271c(C6326c.this.f23436a.mo10712i())) {
                        C6326c.this.f23436a.mo10709f();
                    }
                }
            });
            return mo10711h;
        }
        final String mo10712i = this.f23436a.mo10712i();
        if (!m27271c(mo10712i)) {
            C3187h.m14959e("UTUtdid", "read utdid is null");
            Log.d("UTUtdid", "read utdid is null");
            return null;
        }
        f23434f = 3;
        C3187h.m14959e("UTUtdid", "utdid type", 3);
        this.f23436a.mo10708e(f23434f);
        m27268a(new AbstractC6332a() { // from class: com.ta.utdid2.device.c.4
            @Override // com.p369ta.utdid2.device.C6326c.AbstractC6332a
            /* renamed from: i */
            public void mo23246i() {
                C6326c.this.m27275h(mo10712i);
            }
        });
        return mo10712i;
    }

    /* renamed from: u */
    private String m27278u() {
        try {
            return Settings.System.getString(this.mContext.getContentResolver(), "mqBRboGZkQPcAkyk");
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: v */
    private String m27279v() {
        String str;
        try {
            str = Settings.System.getString(this.mContext.getContentResolver(), "dxCRMxhQkdGePGnp");
        } catch (Exception unused) {
            str = null;
        }
        try {
            if (C3196f.m14987c(str)) {
                return "";
            }
            C6334e c6334e = new C6334e();
            String mo23252h = c6334e.mo23252h(str);
            if (m27271c(mo23252h)) {
                C3187h.m14959e("UTUtdid", "OldSettings_1", mo23252h);
                m27275h(mo23252h);
                return mo23252h;
            }
            String mo23251g = c6334e.mo23251g(str);
            if (m27271c(mo23251g)) {
                C3187h.m14959e("UTUtdid", "OldSettings_2", mo23251g);
                m27275h(mo23251g);
                return mo23251g;
            }
            String mo23250g = new C6333d().mo23250g(str);
            if (!m27271c(mo23250g)) {
                return "";
            }
            C3187h.m14959e("UTUtdid", "OldSettings_3", mo23250g);
            m27275h(mo23250g);
            return mo23250g;
        } catch (Throwable th) {
            C3187h.m14960f("UTUtdid", th, new Object[0]);
            return "";
        }
    }

    public synchronized String getValue() {
        String str = this.f23437e;
        if (str != null) {
            return str;
        }
        return m27276s();
    }
}
