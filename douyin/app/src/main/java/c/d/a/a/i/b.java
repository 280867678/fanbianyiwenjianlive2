package c.d.a.a.i;

import android.view.View;

/* compiled from: OnceRunnable.java */
/* loaded from: classes2.dex */
public abstract class b implements Runnable {
    private boolean o0;

    public void a(View view) {
        a(view, 0);
    }

    public abstract void b();

    public void b(View view) {
        this.o0 = false;
        view.removeCallbacks(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        b();
        this.o0 = false;
    }

    public void a(View view, int i) {
        if (!this.o0) {
            view.postDelayed(this, i);
            this.o0 = true;
        }
    }

    public boolean a() {
        return this.o0;
    }
}
