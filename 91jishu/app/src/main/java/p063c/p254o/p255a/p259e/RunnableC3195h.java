package p063c.p254o.p255a.p259e;

import android.content.Context;
import android.text.TextUtils;
import com.p368ta.utdid2.device.C6347a;
import com.p368ta.utdid2.device.C6362f;
import p063c.p254o.p255a.p258d.C3186a;
import p063c.p254o.p255a.p258d.C3187b;
import p063c.p254o.p255a.p260f.C3201f;
import p063c.p254o.p255a.p260f.C3205h;

/* renamed from: c.o.a.e.h */
/* loaded from: classes.dex */
public class RunnableC3195h implements Runnable {

    /* renamed from: a */
    private static volatile boolean f13227a = false;

    /* renamed from: b */
    private Context f13228b;

    public RunnableC3195h(Context context) {
        this.f13228b = null;
        this.f13228b = context;
    }

    /* renamed from: a */
    private void m14852a() {
        C3205h.m14817i();
        if (C3201f.m14829a(this.f13228b) && !f13227a) {
            f13227a = true;
            try {
                m14850c();
            } catch (Throwable unused) {
            }
            f13227a = false;
        }
    }

    /* renamed from: b */
    private boolean m14851b(String str) {
        C3188a m14868a = C3189b.m14868a("https://mpush-api.aliyun.com/v2.0/a/audid/req/", str, true);
        if (m14868a == null) {
            return false;
        }
        return C6362f.m4803a(m14868a);
    }

    /* renamed from: c */
    private void m14850c() {
        C3205h.m14817i();
        String m14849d = m14849d();
        if (TextUtils.isEmpty(m14849d)) {
            C3205h.m14821e("postData is empty", new Object[0]);
        } else if (m14851b(m14849d)) {
            C3205h.m14821e("", "upload success");
        } else {
            C3205h.m14821e("", "upload fail");
        }
    }

    /* renamed from: d */
    private String m14849d() {
        String m4824r = C6347a.m4828a().m4824r();
        if (TextUtils.isEmpty(m4824r)) {
            return null;
        }
        String m14872a = C3186a.m14872a(m4824r);
        if (C3205h.m14818h()) {
            C3205h.m14819g("", m14872a);
        }
        return C3187b.m14870a(m14872a);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            m14852a();
        } catch (Throwable th) {
            C3205h.m14822d("", th, new Object[0]);
        }
    }
}
