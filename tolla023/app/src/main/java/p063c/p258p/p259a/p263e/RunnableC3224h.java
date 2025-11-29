package p063c.p258p.p259a.p263e;

import android.content.Context;
import android.text.TextUtils;
import com.p373ta.utdid2.device.C6689a;
import com.p373ta.utdid2.device.C6704f;
import p063c.p258p.p259a.p262d.C3215a;
import p063c.p258p.p259a.p262d.C3216b;
import p063c.p258p.p259a.p264f.C3230f;
import p063c.p258p.p259a.p264f.C3234h;

/* renamed from: c.p.a.e.h */
/* loaded from: classes.dex */
public class RunnableC3224h implements Runnable {

    /* renamed from: a */
    private static volatile boolean f13282a = false;

    /* renamed from: b */
    private Context f13283b;

    public RunnableC3224h(Context context) {
        this.f13283b = null;
        this.f13283b = context;
    }

    /* renamed from: a */
    private void m15839a() {
        C3234h.m15804i();
        if (C3230f.m15816a(this.f13283b) && !f13282a) {
            f13282a = true;
            try {
                m15837c();
            } catch (Throwable unused) {
            }
            f13282a = false;
        }
    }

    /* renamed from: b */
    private boolean m15838b(String str) {
        C3217a m15855a = C3218b.m15855a("https://mpush-api.aliyun.com/v2.0/a/audid/req/", str, true);
        if (m15855a == null) {
            return false;
        }
        return C6704f.m4932a(m15855a);
    }

    /* renamed from: c */
    private void m15837c() {
        C3234h.m15804i();
        String m15836d = m15836d();
        if (TextUtils.isEmpty(m15836d)) {
            C3234h.m15808e("postData is empty", new Object[0]);
        } else if (m15838b(m15836d)) {
            C3234h.m15808e("", "upload success");
        } else {
            C3234h.m15808e("", "upload fail");
        }
    }

    /* renamed from: d */
    private String m15836d() {
        String m4953r = C6689a.m4957a().m4953r();
        if (TextUtils.isEmpty(m4953r)) {
            return null;
        }
        String m15859a = C3215a.m15859a(m4953r);
        if (C3234h.m15805h()) {
            C3234h.m15806g("", m15859a);
        }
        return C3216b.m15857a(m15859a);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            m15839a();
        } catch (Throwable th) {
            C3234h.m15809d("", th, new Object[0]);
        }
    }
}
