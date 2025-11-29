package com.gyf.immersionbar;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Build;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.gyf.immersionbar.j */
/* loaded from: classes.dex */
public class RunnableC5164j implements Runnable {

    /* renamed from: a */
    private C5160h f19937a;

    /* renamed from: b */
    private C5154d f19938b;

    /* renamed from: c */
    private AbstractC5170n f19939c;

    /* renamed from: d */
    private int f19940d;

    public RunnableC5164j(Object obj) {
        C5160h c5160h;
        if (obj instanceof Activity) {
            if (this.f19937a != null) {
                return;
            }
            c5160h = new C5160h((Activity) obj);
        } else if (obj instanceof Fragment) {
            if (this.f19937a != null) {
                return;
            }
            c5160h = obj instanceof DialogFragment ? new C5160h((DialogFragment) obj) : new C5160h((Fragment) obj);
        } else if (!(obj instanceof android.app.Fragment) || this.f19937a != null) {
            return;
        } else {
            c5160h = obj instanceof android.app.DialogFragment ? new C5160h((android.app.DialogFragment) obj) : new C5160h((android.app.Fragment) obj);
        }
        this.f19937a = c5160h;
    }

    /* renamed from: a */
    private void m9289a(Configuration configuration) {
        C5160h c5160h = this.f19937a;
        if (c5160h == null || !c5160h.m9351I() || Build.VERSION.SDK_INT < 19) {
            return;
        }
        AbstractC5170n abstractC5170n = this.f19937a.m9300r().f19851P;
        this.f19939c = abstractC5170n;
        if (abstractC5170n == null) {
            return;
        }
        Activity m9304p = this.f19937a.m9304p();
        if (this.f19938b == null) {
            this.f19938b = new C5154d();
        }
        this.f19938b.m9369k(configuration.orientation == 1);
        int rotation = m9304p.getWindowManager().getDefaultDisplay().getRotation();
        if (rotation == 1) {
            this.f19938b.m9376d(true);
        } else if (rotation == 3) {
            this.f19938b.m9376d(false);
            this.f19938b.m9375e(true);
            m9304p.getWindow().getDecorView().post(this);
        } else {
            this.f19938b.m9376d(false);
        }
        this.f19938b.m9375e(false);
        m9304p.getWindow().getDecorView().post(this);
    }

    /* renamed from: b */
    public C5160h m9288b() {
        return this.f19937a;
    }

    /* renamed from: c */
    public void m9287c(Configuration configuration) {
        m9289a(configuration);
    }

    /* renamed from: d */
    public void m9286d(Configuration configuration) {
        C5160h c5160h = this.f19937a;
        if (c5160h != null) {
            c5160h.m9341S(configuration);
            m9289a(configuration);
        }
    }

    /* renamed from: e */
    public void m9285e() {
        this.f19938b = null;
        C5160h c5160h = this.f19937a;
        if (c5160h != null) {
            c5160h.m9340T();
            this.f19937a = null;
        }
    }

    /* renamed from: f */
    public void m9284f() {
        C5160h c5160h = this.f19937a;
        if (c5160h != null) {
            c5160h.m9339U();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        C5160h c5160h = this.f19937a;
        if (c5160h == null || c5160h.m9304p() == null) {
            return;
        }
        Activity m9304p = this.f19937a.m9304p();
        C5151a c5151a = new C5151a(m9304p);
        this.f19938b.m9368l(c5151a.m9384i());
        this.f19938b.m9374f(c5151a.m9382k());
        this.f19938b.m9373g(c5151a.m9389d());
        this.f19938b.m9372h(c5151a.m9387f());
        this.f19938b.m9377c(c5151a.m9392a());
        boolean m9269k = C5168l.m9269k(m9304p);
        this.f19938b.m9370j(m9269k);
        if (m9269k && this.f19940d == 0) {
            int m9276d = C5168l.m9276d(m9304p);
            this.f19940d = m9276d;
            this.f19938b.m9371i(m9276d);
        }
        this.f19939c.mo6166a(this.f19938b);
    }
}
