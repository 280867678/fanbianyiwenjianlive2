package com.p368ta.utdid2.device;

import android.content.Context;
import android.text.TextUtils;
import com.p368ta.utdid2.device.C6353c;
import p063c.p254o.p255a.C3178b;
import p063c.p254o.p255a.p256a.C3176a;
import p063c.p254o.p255a.p256a.C3177b;
import p063c.p254o.p255a.p259e.C3192e;
import p063c.p254o.p255a.p259e.RunnableC3195h;
import p063c.p254o.p255a.p260f.C3196a;
import p063c.p254o.p255a.p260f.C3200e;
import p063c.p254o.p255a.p260f.C3205h;

/* renamed from: com.ta.utdid2.device.a */
/* loaded from: classes.dex */
public class C6347a {

    /* renamed from: a */
    private static final C6347a f25574a = new C6347a();

    /* renamed from: c */
    private static long f25575c = 3000;

    /* renamed from: e */
    private String f25576e = "";

    private C6347a() {
    }

    /* renamed from: a */
    public static C6347a m4828a() {
        return f25574a;
    }

    /* renamed from: h */
    private void m4826h() {
        C3205h.m14817i();
        if (TextUtils.isEmpty(this.f25576e)) {
            return;
        }
        try {
            final Context m14884f = C3178b.m14888b().m14884f();
            if (!C3196a.m14844e(m14884f)) {
                return;
            }
            new Thread(new Runnable() { // from class: com.ta.utdid2.device.a.4
                {
                    C6347a.this = this;
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Thread.sleep(C6347a.f25575c);
                    } catch (Exception unused) {
                    }
                    if (!C3192e.m14859h(m14884f)) {
                        C3205h.m14821e("", "unable upload!");
                    } else {
                        new RunnableC3195h(m14884f).run();
                    }
                }
            }).start();
        } catch (Throwable th) {
            C3205h.m14821e("", th);
        }
    }

    /* renamed from: q */
    private String m4825q() {
        final Context m14884f = C3178b.m14888b().m14884f();
        if (m14884f == null) {
            return "";
        }
        final String m14857j = C3192e.m14857j();
        if (C6353c.m4815c(m14857j)) {
            C3205h.m14821e("AppUtdid", "read utdid from V5AppFile");
            C6353c.setType(7);
            C6353c.m4820a(new C6353c.AbstractC6359a() { // from class: com.ta.utdid2.device.a.1
                {
                    C6347a.this = this;
                }

                /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
                    if (r1.m14893b() >= r0.m14893b()) goto L7;
                 */
                @Override // com.p368ta.utdid2.device.C6353c.AbstractC6359a
                /* renamed from: i */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void mo4807i() {
                    C3177b m14895a = C3176a.m14895a(m14857j);
                    String m14862e = C3192e.m14862e(m14884f);
                    if (!TextUtils.isEmpty(m14862e)) {
                        C3177b m14895a2 = C3176a.m14895a(m14862e);
                        if (m14895a2.m14892c()) {
                        }
                    }
                    C3192e.m14865b(m14884f, m14857j);
                    String m14855l = C3192e.m14855l();
                    if (!TextUtils.isEmpty(m14855l)) {
                        C3177b m14895a3 = C3176a.m14895a(m14855l);
                        if (m14895a3.m14892c() && m14895a3.m14893b() >= m14895a.m14893b()) {
                            return;
                        }
                    }
                    C3192e.m14861f(m14857j);
                }
            });
            return m14857j;
        }
        final String m14862e = C3192e.m14862e(m14884f);
        if (C6353c.m4815c(m14862e)) {
            C3205h.m14821e("AppUtdid", "read utdid from V5Settings");
            C6353c.setType(8);
            C6353c.m4820a(new C6353c.AbstractC6359a() { // from class: com.ta.utdid2.device.a.2
                {
                    C6347a.this = this;
                }

                @Override // com.p368ta.utdid2.device.C6353c.AbstractC6359a
                /* renamed from: i */
                public void mo4807i() {
                    C3192e.m14864c(m14862e);
                    String m14855l = C3192e.m14855l();
                    if (!TextUtils.isEmpty(m14855l)) {
                        C3177b m14895a = C3176a.m14895a(m14862e);
                        C3177b m14895a2 = C3176a.m14895a(m14855l);
                        if (m14895a2.m14892c() && m14895a2.m14893b() >= m14895a.m14893b()) {
                            return;
                        }
                    }
                    C3192e.m14861f(m14862e);
                }
            });
            return m14862e;
        }
        final String m14855l = C3192e.m14855l();
        if (!C6353c.m4815c(m14855l)) {
            return null;
        }
        C3205h.m14821e("AppUtdid", "read utdid from V5Sdcard");
        C6353c.setType(9);
        C6353c.m4820a(new C6353c.AbstractC6359a() { // from class: com.ta.utdid2.device.a.3
            {
                C6347a.this = this;
            }

            @Override // com.p368ta.utdid2.device.C6353c.AbstractC6359a
            /* renamed from: i */
            public void mo4807i() {
                C3192e.m14864c(m14855l);
                C3192e.m14865b(m14884f, m14855l);
            }
        });
        return m14855l;
    }

    public synchronized String getUtdid(Context context) {
        if (!TextUtils.isEmpty(this.f25576e)) {
            return this.f25576e;
        }
        C3200e.m14832b();
        String m4825q = m4825q();
        if (TextUtils.isEmpty(m4825q)) {
            m4825q = C6353c.m4821a(context).getValue();
        }
        if (TextUtils.isEmpty(m4825q)) {
            C3200e.m14831c();
            return "ffffffffffffffffffffffff";
        }
        this.f25576e = m4825q;
        m4826h();
        String str = this.f25576e;
        C3200e.m14831c();
        return str;
    }

    /* renamed from: r */
    public synchronized String m4824r() {
        return this.f25576e;
    }
}
