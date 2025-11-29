package e.f.a.e.c.e;

import android.view.View;

/* compiled from: OnceRunnable.java */
/* loaded from: classes.dex */
public abstract class b implements Runnable {

    /* renamed from: b  reason: collision with root package name */
    public boolean f8754b;

    public abstract void a();

    public void a(View view, int i2) {
        if (!this.f8754b) {
            view.postDelayed(this, i2);
            this.f8754b = true;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        a();
        this.f8754b = false;
    }

    public void a(View view) {
        this.f8754b = false;
        view.removeCallbacks(this);
    }
}
