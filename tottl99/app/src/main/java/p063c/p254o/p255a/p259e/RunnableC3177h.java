package p063c.p254o.p255a.p259e;

import android.content.Context;
import android.text.TextUtils;
import com.p369ta.utdid2.device.C6320a;
import com.p369ta.utdid2.device.C6335f;
import p063c.p254o.p255a.p258d.C3168a;
import p063c.p254o.p255a.p258d.C3169b;
import p063c.p254o.p255a.p260f.C3183f;
import p063c.p254o.p255a.p260f.C3187h;

/* renamed from: c.o.a.e.h */
/* loaded from: classes.dex */
public class RunnableC3177h implements Runnable {

    /* renamed from: a */
    private static volatile boolean f13221a = false;

    /* renamed from: b */
    private Context f13222b;

    public RunnableC3177h(Context context) {
        this.f13222b = null;
        this.f13222b = context;
    }

    /* renamed from: a */
    private void m14928a() {
        C3187h.m14963i();
        if (C3183f.m14951a(this.f13222b) && !f13221a) {
            f13221a = true;
            try {
                m14930c();
            } catch (Throwable unused) {
            }
            f13221a = false;
        }
    }

    /* renamed from: b */
    private boolean m14929b(String str) {
        C3170a m14912a = C3171b.m14912a("https://mpush-api.aliyun.com/v2.0/a/audid/req/", str, true);
        if (m14912a == null) {
            return false;
        }
        return C6335f.m27288a(m14912a);
    }

    /* renamed from: c */
    private void m14930c() {
        C3187h.m14963i();
        String m14931d = m14931d();
        if (TextUtils.isEmpty(m14931d)) {
            C3187h.m14959e("postData is empty", new Object[0]);
        } else if (m14929b(m14931d)) {
            C3187h.m14959e("", "upload success");
        } else {
            C3187h.m14959e("", "upload fail");
        }
    }

    /* renamed from: d */
    private String m14931d() {
        String mo23245r = C6320a.m27256a().mo23245r();
        if (TextUtils.isEmpty(mo23245r)) {
            return null;
        }
        String m14908a = C3168a.m14908a(mo23245r);
        if (C3187h.m14962h()) {
            C3187h.m14961g("", m14908a);
        }
        return C3169b.m14910a(m14908a);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            m14928a();
        } catch (Throwable th) {
            C3187h.m14958d("", th, new Object[0]);
        }
    }
}
