package p067e.p130f.p131a.p136e.p138c.p140e;

import android.view.View;

/* renamed from: e.f.a.e.c.e.b */
/* loaded from: classes.dex */
public abstract class OnceRunnable implements Runnable {

    /* renamed from: b */
    public boolean f13233b;

    /* renamed from: a */
    public abstract void mo9035a();

    /* renamed from: a */
    public void m9033a(View view, int i) {
        if (!this.f13233b) {
            view.postDelayed(this, i);
            this.f13233b = true;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        mo9035a();
        this.f13233b = false;
    }

    /* renamed from: a */
    public void m9034a(View view) {
        this.f13233b = false;
        view.removeCallbacks(this);
    }
}
