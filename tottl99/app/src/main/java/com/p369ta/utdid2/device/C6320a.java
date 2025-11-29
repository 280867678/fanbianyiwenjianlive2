package com.p369ta.utdid2.device;

import android.content.Context;
import android.text.TextUtils;
import com.p369ta.utdid2.device.C6326c;
import p063c.p254o.p255a.C3160b;
import p063c.p254o.p255a.p256a.C3158a;
import p063c.p254o.p255a.p256a.C3159b;
import p063c.p254o.p255a.p259e.C3174e;
import p063c.p254o.p255a.p259e.RunnableC3177h;
import p063c.p254o.p255a.p260f.C3178a;
import p063c.p254o.p255a.p260f.C3182e;
import p063c.p254o.p255a.p260f.C3187h;

/* renamed from: com.ta.utdid2.device.a */
/* loaded from: classes.dex */
public class C6320a {

    /* renamed from: a */
    private static final C6320a f23417a = new C6320a();

    /* renamed from: c */
    private static long f23418c = 3000;

    /* renamed from: e */
    private String f23419e = "";

    private C6320a() {
    }

    /* renamed from: a */
    public static C6320a m27256a() {
        return f23417a;
    }

    /* renamed from: h */
    private void m27258h() {
        C3187h.m14963i();
        if (TextUtils.isEmpty(this.f23419e)) {
            return;
        }
        try {
            final Context mo10644f = C3160b.m14889b().mo10644f();
            if (!C3178a.m14936e(mo10644f)) {
                return;
            }
            new Thread(new Runnable() { // from class: com.ta.utdid2.device.a.4
                {
                    C6320a.this = this;
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Thread.sleep(C6320a.f23418c);
                    } catch (Exception unused) {
                    }
                    if (!C3174e.m14921h(mo10644f)) {
                        C3187h.m14959e("", "unable upload!");
                    } else {
                        new RunnableC3177h(mo10644f).run();
                    }
                }
            }).start();
        } catch (Throwable th) {
            C3187h.m14959e("", th);
        }
    }

    /* renamed from: q */
    private String m27259q() {
        final Context mo10644f = C3160b.m14889b().mo10644f();
        if (mo10644f == null) {
            return "";
        }
        final String m14923j = C3174e.m14923j();
        if (C6326c.m27271c(m14923j)) {
            C3187h.m14959e("AppUtdid", "read utdid from V5AppFile");
            C6326c.setType(7);
            C6326c.m27268a(new C6326c.AbstractC6332a() { // from class: com.ta.utdid2.device.a.1
                {
                    C6320a.this = this;
                }

                /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
                    if (r1.mo10636b() >= r0.mo10636b()) goto L7;
                 */
                @Override // com.p369ta.utdid2.device.C6326c.AbstractC6332a
                /* renamed from: i */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void mo23246i() {
                    C3159b m14883a = C3158a.m14883a(m14923j);
                    String m14918e = C3174e.m14918e(mo10644f);
                    if (!TextUtils.isEmpty(m14918e)) {
                        C3159b m14883a2 = C3158a.m14883a(m14918e);
                        if (m14883a2.mo10637c()) {
                        }
                    }
                    C3174e.m14915b(mo10644f, m14923j);
                    String m14925l = C3174e.m14925l();
                    if (!TextUtils.isEmpty(m14925l)) {
                        C3159b m14883a3 = C3158a.m14883a(m14925l);
                        if (m14883a3.mo10637c() && m14883a3.mo10636b() >= m14883a.mo10636b()) {
                            return;
                        }
                    }
                    C3174e.m14919f(m14923j);
                }
            });
            return m14923j;
        }
        final String m14918e = C3174e.m14918e(mo10644f);
        if (C6326c.m27271c(m14918e)) {
            C3187h.m14959e("AppUtdid", "read utdid from V5Settings");
            C6326c.setType(8);
            C6326c.m27268a(new C6326c.AbstractC6332a() { // from class: com.ta.utdid2.device.a.2
                {
                    C6320a.this = this;
                }

                @Override // com.p369ta.utdid2.device.C6326c.AbstractC6332a
                /* renamed from: i */
                public void mo23246i() {
                    C3174e.m14916c(m14918e);
                    String m14925l = C3174e.m14925l();
                    if (!TextUtils.isEmpty(m14925l)) {
                        C3159b m14883a = C3158a.m14883a(m14918e);
                        C3159b m14883a2 = C3158a.m14883a(m14925l);
                        if (m14883a2.mo10637c() && m14883a2.mo10636b() >= m14883a.mo10636b()) {
                            return;
                        }
                    }
                    C3174e.m14919f(m14918e);
                }
            });
            return m14918e;
        }
        final String m14925l = C3174e.m14925l();
        if (!C6326c.m27271c(m14925l)) {
            return null;
        }
        C3187h.m14959e("AppUtdid", "read utdid from V5Sdcard");
        C6326c.setType(9);
        C6326c.m27268a(new C6326c.AbstractC6332a() { // from class: com.ta.utdid2.device.a.3
            {
                C6320a.this = this;
            }

            @Override // com.p369ta.utdid2.device.C6326c.AbstractC6332a
            /* renamed from: i */
            public void mo23246i() {
                C3174e.m14916c(m14925l);
                C3174e.m14915b(mo10644f, m14925l);
            }
        });
        return m14925l;
    }

    public synchronized String getUtdid(Context context) {
        if (!TextUtils.isEmpty(this.f23419e)) {
            return this.f23419e;
        }
        C3182e.m14948b();
        String m27259q = m27259q();
        if (TextUtils.isEmpty(m27259q)) {
            m27259q = C6326c.m27267a(context).getValue();
        }
        if (TextUtils.isEmpty(m27259q)) {
            C3182e.m14949c();
            return "ffffffffffffffffffffffff";
        }
        this.f23419e = m27259q;
        m27258h();
        String str = this.f23419e;
        C3182e.m14949c();
        return str;
    }

    /* renamed from: r */
    public synchronized String mo23245r() {
        return this.f23419e;
    }
}
