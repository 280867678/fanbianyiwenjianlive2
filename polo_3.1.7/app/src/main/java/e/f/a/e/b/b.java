package e.f.a.e.b;

import android.view.View;

/* compiled from: OnDoubleClickListener.java */
/* loaded from: classes.dex */
public abstract class b implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public int f8739b = 1000;

    /* renamed from: c  reason: collision with root package name */
    public long f8740c = 0;

    public abstract void a(View view);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f8740c > this.f8739b) {
            this.f8740c = currentTimeMillis;
            a(view);
        }
    }
}
