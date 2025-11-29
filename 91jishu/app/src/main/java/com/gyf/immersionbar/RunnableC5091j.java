package com.gyf.immersionbar;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Build;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.gyf.immersionbar.j */
/* loaded from: classes.dex */
public class RunnableC5091j implements Runnable {

    /* renamed from: a */
    private C5087h f19764a;

    /* renamed from: b */
    private C5081d f19765b;

    /* renamed from: c */
    private AbstractC5097n f19766c;

    /* renamed from: d */
    private int f19767d;

    public RunnableC5091j(Object obj) {
        C5087h c5087h;
        if (obj instanceof Activity) {
            if (this.f19764a != null) {
                return;
            }
            c5087h = new C5087h((Activity) obj);
        } else if (obj instanceof Fragment) {
            if (this.f19764a != null) {
                return;
            }
            c5087h = obj instanceof DialogFragment ? new C5087h((DialogFragment) obj) : new C5087h((Fragment) obj);
        } else if (!(obj instanceof android.app.Fragment) || this.f19764a != null) {
            return;
        } else {
            c5087h = obj instanceof android.app.DialogFragment ? new C5087h((android.app.DialogFragment) obj) : new C5087h((android.app.Fragment) obj);
        }
        this.f19764a = c5087h;
    }

    /* renamed from: a */
    private void m8379a(Configuration configuration) {
        C5087h c5087h = this.f19764a;
        if (c5087h == null || !c5087h.m8441I() || Build.VERSION.SDK_INT < 19) {
            return;
        }
        AbstractC5097n abstractC5097n = this.f19764a.m8390r().f19678P;
        this.f19766c = abstractC5097n;
        if (abstractC5097n == null) {
            return;
        }
        Activity m8394p = this.f19764a.m8394p();
        if (this.f19765b == null) {
            this.f19765b = new C5081d();
        }
        this.f19765b.m8459k(configuration.orientation == 1);
        int rotation = m8394p.getWindowManager().getDefaultDisplay().getRotation();
        if (rotation == 1) {
            this.f19765b.m8466d(true);
        } else if (rotation == 3) {
            this.f19765b.m8466d(false);
            this.f19765b.m8465e(true);
            m8394p.getWindow().getDecorView().post(this);
        } else {
            this.f19765b.m8466d(false);
        }
        this.f19765b.m8465e(false);
        m8394p.getWindow().getDecorView().post(this);
    }

    /* renamed from: b */
    public C5087h m8378b() {
        return this.f19764a;
    }

    /* renamed from: c */
    public void m8377c(Configuration configuration) {
        m8379a(configuration);
    }

    /* renamed from: d */
    public void m8376d(Configuration configuration) {
        C5087h c5087h = this.f19764a;
        if (c5087h != null) {
            c5087h.m8431S(configuration);
            m8379a(configuration);
        }
    }

    /* renamed from: e */
    public void m8375e() {
        this.f19765b = null;
        C5087h c5087h = this.f19764a;
        if (c5087h != null) {
            c5087h.m8430T();
            this.f19764a = null;
        }
    }

    /* renamed from: f */
    public void m8374f() {
        C5087h c5087h = this.f19764a;
        if (c5087h != null) {
            c5087h.m8429U();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        C5087h c5087h = this.f19764a;
        if (c5087h == null || c5087h.m8394p() == null) {
            return;
        }
        Activity m8394p = this.f19764a.m8394p();
        C5078a c5078a = new C5078a(m8394p);
        this.f19765b.m8458l(c5078a.m8474i());
        this.f19765b.m8464f(c5078a.m8472k());
        this.f19765b.m8463g(c5078a.m8479d());
        this.f19765b.m8462h(c5078a.m8477f());
        this.f19765b.m8467c(c5078a.m8482a());
        boolean m8359k = C5095l.m8359k(m8394p);
        this.f19765b.m8460j(m8359k);
        if (m8359k && this.f19767d == 0) {
            int m8366d = C5095l.m8366d(m8394p);
            this.f19767d = m8366d;
            this.f19765b.m8461i(m8366d);
        }
        this.f19766c.mo5892a(this.f19765b);
    }
}
