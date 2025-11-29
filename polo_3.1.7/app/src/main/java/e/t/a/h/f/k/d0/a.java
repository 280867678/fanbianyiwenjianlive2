package e.t.a.h.f.k.d0;

import android.view.View;

/* compiled from: BGAOnNoDoubleClickListener.java */
/* loaded from: classes2.dex */
public abstract class a implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public int f13225b = 600;

    /* renamed from: c  reason: collision with root package name */
    public long f13226c = 0;

    public abstract void a(View view);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f13226c > this.f13225b) {
            this.f13226c = currentTimeMillis;
            a(view);
        }
    }
}
