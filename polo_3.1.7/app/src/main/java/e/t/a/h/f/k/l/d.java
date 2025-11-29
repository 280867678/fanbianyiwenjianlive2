package e.t.a.h.f.k.l;

import android.view.View;

/* compiled from: BGAOnNoDoubleClickListener.java */
/* loaded from: classes2.dex */
public abstract class d implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public int f13249b = 1000;

    /* renamed from: c  reason: collision with root package name */
    public long f13250c = 0;

    public abstract void a(View view);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f13250c > this.f13249b) {
            this.f13250c = currentTimeMillis;
            a(view);
        }
    }
}
