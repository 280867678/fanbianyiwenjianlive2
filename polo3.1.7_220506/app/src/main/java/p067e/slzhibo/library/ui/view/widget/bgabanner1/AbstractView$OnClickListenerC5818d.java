package p067e.slzhibo.library.ui.view.widget.bgabanner1;

import android.view.View;

/* compiled from: BGAOnNoDoubleClickListener.java */
/* renamed from: e.t.a.h.f.k.l.d */
/* loaded from: classes2.dex */
public abstract class AbstractView$OnClickListenerC5818d implements View.OnClickListener {

    /* renamed from: b */
    public int f19174b = 1000;

    /* renamed from: c */
    public long f19175c = 0;

    /* renamed from: a */
    public abstract void mo2692a(View view);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f19175c > this.f19174b) {
            this.f19175c = currentTimeMillis;
            mo2692a(view);
        }
    }
}
