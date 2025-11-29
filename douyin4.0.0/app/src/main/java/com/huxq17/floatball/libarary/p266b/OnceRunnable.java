package com.huxq17.floatball.libarary.p266b;

import android.view.View;

/* renamed from: com.huxq17.floatball.libarary.b.b */
/* loaded from: classes2.dex */
public abstract class OnceRunnable implements Runnable {

    /* renamed from: a */
    private boolean f26570a;

    /* renamed from: a */
    public abstract void mo14694a();

    @Override // java.lang.Runnable
    public final void run() {
        mo14694a();
        this.f26570a = false;
    }

    /* renamed from: a */
    public void m14821a(View view) {
        m14820a(view, 0);
    }

    /* renamed from: a */
    public void m14820a(View view, int i) {
        if (!this.f26570a) {
            view.postDelayed(this, i);
            this.f26570a = true;
        }
    }

    /* renamed from: b */
    public boolean m14819b() {
        return this.f26570a;
    }

    /* renamed from: b */
    public void m14818b(View view) {
        this.f26570a = false;
        view.removeCallbacks(this);
    }
}
