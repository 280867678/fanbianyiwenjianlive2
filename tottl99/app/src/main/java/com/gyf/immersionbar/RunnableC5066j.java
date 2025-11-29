package com.gyf.immersionbar;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Build;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.gyf.immersionbar.j */
/* loaded from: classes.dex */
public class RunnableC5066j implements Runnable {

    /* renamed from: a */
    private C5062h f19751a;

    /* renamed from: b */
    private C5056d f19752b;

    /* renamed from: c */
    private AbstractC5072n f19753c;

    /* renamed from: d */
    private int f19754d;

    public RunnableC5066j(Object obj) {
        C5062h c5062h;
        if (obj instanceof Activity) {
            if (this.f19751a != null) {
                return;
            }
            c5062h = new C5062h((Activity) obj);
        } else if (obj instanceof Fragment) {
            if (this.f19751a != null) {
                return;
            }
            c5062h = obj instanceof DialogFragment ? new C5062h((DialogFragment) obj) : new C5062h((Fragment) obj);
        } else if (!(obj instanceof android.app.Fragment) || this.f19751a != null) {
            return;
        } else {
            c5062h = obj instanceof android.app.DialogFragment ? new C5062h((android.app.DialogFragment) obj) : new C5062h((android.app.Fragment) obj);
        }
        this.f19751a = c5062h;
    }

    /* renamed from: a */
    private void m22726a(Configuration configuration) {
        C5062h c5062h = this.f19751a;
        if (c5062h == null || !c5062h.mo18433I() || Build.VERSION.SDK_INT < 19) {
            return;
        }
        AbstractC5072n abstractC5072n = this.f19751a.mo18457r().f19665P;
        this.f19753c = abstractC5072n;
        if (abstractC5072n == null) {
            return;
        }
        Activity mo18455p = this.f19751a.mo18455p();
        if (this.f19752b == null) {
            this.f19752b = new C5056d();
        }
        this.f19752b.mo18419k(configuration.orientation == 1);
        int rotation = mo18455p.getWindowManager().getDefaultDisplay().getRotation();
        if (rotation == 1) {
            this.f19752b.mo18412d(true);
        } else if (rotation == 3) {
            this.f19752b.mo18412d(false);
            this.f19752b.mo18413e(true);
            mo18455p.getWindow().getDecorView().post(this);
        } else {
            this.f19752b.mo18412d(false);
        }
        this.f19752b.mo18413e(false);
        mo18455p.getWindow().getDecorView().post(this);
    }

    /* renamed from: b */
    public C5062h mo18465b() {
        return this.f19751a;
    }

    /* renamed from: c */
    public void mo18466c(Configuration configuration) {
        m22726a(configuration);
    }

    /* renamed from: d */
    public void mo18467d(Configuration configuration) {
        C5062h c5062h = this.f19751a;
        if (c5062h != null) {
            c5062h.mo18441S(configuration);
            m22726a(configuration);
        }
    }

    /* renamed from: e */
    public void mo18468e() {
        this.f19752b = null;
        C5062h c5062h = this.f19751a;
        if (c5062h != null) {
            c5062h.mo18442T();
            this.f19751a = null;
        }
    }

    /* renamed from: f */
    public void mo18469f() {
        C5062h c5062h = this.f19751a;
        if (c5062h != null) {
            c5062h.mo18443U();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        C5062h c5062h = this.f19751a;
        if (c5062h == null || c5062h.mo18455p() == null) {
            return;
        }
        Activity mo18455p = this.f19751a.mo18455p();
        C5053a c5053a = new C5053a(mo18455p);
        this.f19752b.mo18420l(c5053a.mo18404i());
        this.f19752b.mo18414f(c5053a.mo18405k());
        this.f19752b.mo18415g(c5053a.mo18402d());
        this.f19752b.mo18416h(c5053a.mo18403f());
        this.f19752b.mo18411c(c5053a.mo18401a());
        boolean m22746k = C5070l.m22746k(mo18455p);
        this.f19752b.mo18418j(m22746k);
        if (m22746k && this.f19754d == 0) {
            int m22739d = C5070l.m22739d(mo18455p);
            this.f19754d = m22739d;
            this.f19752b.mo18417i(m22739d);
        }
        this.f19753c.mo18474a(this.f19752b);
    }
}
