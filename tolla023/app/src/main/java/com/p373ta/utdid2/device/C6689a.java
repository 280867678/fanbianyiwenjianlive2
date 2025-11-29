package com.p373ta.utdid2.device;

import android.content.Context;
import android.text.TextUtils;
import com.p373ta.utdid2.device.C6695c;
import p063c.p258p.p259a.C3207b;
import p063c.p258p.p259a.p260a.C3205a;
import p063c.p258p.p259a.p260a.C3206b;
import p063c.p258p.p259a.p263e.C3221e;
import p063c.p258p.p259a.p263e.RunnableC3224h;
import p063c.p258p.p259a.p264f.C3225a;
import p063c.p258p.p259a.p264f.C3229e;
import p063c.p258p.p259a.p264f.C3234h;

/* renamed from: com.ta.utdid2.device.a */
/* loaded from: classes.dex */
public class C6689a {

    /* renamed from: a */
    private static final C6689a f26332a = new C6689a();

    /* renamed from: c */
    private static long f26333c = 3000;

    /* renamed from: e */
    private String f26334e = "";

    private C6689a() {
    }

    /* renamed from: a */
    public static C6689a m4957a() {
        return f26332a;
    }

    /* renamed from: h */
    private void m4955h() {
        C3234h.m15804i();
        if (TextUtils.isEmpty(this.f26334e)) {
            return;
        }
        try {
            final Context m15871f = C3207b.m15875b().m15871f();
            if (!C3225a.m15831e(m15871f)) {
                return;
            }
            new Thread(new Runnable() { // from class: com.ta.utdid2.device.a.4
                {
                    C6689a.this = this;
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Thread.sleep(C6689a.f26333c);
                    } catch (Exception unused) {
                    }
                    if (!C3221e.m15846h(m15871f)) {
                        C3234h.m15808e("", "unable upload!");
                    } else {
                        new RunnableC3224h(m15871f).run();
                    }
                }
            }).start();
        } catch (Throwable th) {
            C3234h.m15808e("", th);
        }
    }

    /* renamed from: q */
    private String m4954q() {
        final Context m15871f = C3207b.m15875b().m15871f();
        if (m15871f == null) {
            return "";
        }
        final String m15844j = C3221e.m15844j();
        if (C6695c.m4944c(m15844j)) {
            C3234h.m15808e("AppUtdid", "read utdid from V5AppFile");
            C6695c.setType(7);
            C6695c.m4949a(new C6695c.AbstractC6701a() { // from class: com.ta.utdid2.device.a.1
                {
                    C6689a.this = this;
                }

                /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
                    if (r1.m15880b() >= r0.m15880b()) goto L7;
                 */
                @Override // com.p373ta.utdid2.device.C6695c.AbstractC6701a
                /* renamed from: i */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void mo4936i() {
                    C3206b m15882a = C3205a.m15882a(m15844j);
                    String m15849e = C3221e.m15849e(m15871f);
                    if (!TextUtils.isEmpty(m15849e)) {
                        C3206b m15882a2 = C3205a.m15882a(m15849e);
                        if (m15882a2.m15879c()) {
                        }
                    }
                    C3221e.m15852b(m15871f, m15844j);
                    String m15842l = C3221e.m15842l();
                    if (!TextUtils.isEmpty(m15842l)) {
                        C3206b m15882a3 = C3205a.m15882a(m15842l);
                        if (m15882a3.m15879c() && m15882a3.m15880b() >= m15882a.m15880b()) {
                            return;
                        }
                    }
                    C3221e.m15848f(m15844j);
                }
            });
            return m15844j;
        }
        final String m15849e = C3221e.m15849e(m15871f);
        if (C6695c.m4944c(m15849e)) {
            C3234h.m15808e("AppUtdid", "read utdid from V5Settings");
            C6695c.setType(8);
            C6695c.m4949a(new C6695c.AbstractC6701a() { // from class: com.ta.utdid2.device.a.2
                {
                    C6689a.this = this;
                }

                @Override // com.p373ta.utdid2.device.C6695c.AbstractC6701a
                /* renamed from: i */
                public void mo4936i() {
                    C3221e.m15851c(m15849e);
                    String m15842l = C3221e.m15842l();
                    if (!TextUtils.isEmpty(m15842l)) {
                        C3206b m15882a = C3205a.m15882a(m15849e);
                        C3206b m15882a2 = C3205a.m15882a(m15842l);
                        if (m15882a2.m15879c() && m15882a2.m15880b() >= m15882a.m15880b()) {
                            return;
                        }
                    }
                    C3221e.m15848f(m15849e);
                }
            });
            return m15849e;
        }
        final String m15842l = C3221e.m15842l();
        if (!C6695c.m4944c(m15842l)) {
            return null;
        }
        C3234h.m15808e("AppUtdid", "read utdid from V5Sdcard");
        C6695c.setType(9);
        C6695c.m4949a(new C6695c.AbstractC6701a() { // from class: com.ta.utdid2.device.a.3
            {
                C6689a.this = this;
            }

            @Override // com.p373ta.utdid2.device.C6695c.AbstractC6701a
            /* renamed from: i */
            public void mo4936i() {
                C3221e.m15851c(m15842l);
                C3221e.m15852b(m15871f, m15842l);
            }
        });
        return m15842l;
    }

    public synchronized String getUtdid(Context context) {
        if (!TextUtils.isEmpty(this.f26334e)) {
            return this.f26334e;
        }
        C3229e.m15819b();
        String m4954q = m4954q();
        if (TextUtils.isEmpty(m4954q)) {
            m4954q = C6695c.m4950a(context).getValue();
        }
        if (TextUtils.isEmpty(m4954q)) {
            C3229e.m15818c();
            return "ffffffffffffffffffffffff";
        }
        this.f26334e = m4954q;
        m4955h();
        String str = this.f26334e;
        C3229e.m15818c();
        return str;
    }

    /* renamed from: r */
    public synchronized String m4953r() {
        return this.f26334e;
    }
}
