package p067e.slzhibo.library.ui.view.widget.bgabanner;

import android.view.View;

/* renamed from: e.t.a.h.f.k.d0.a */
/* loaded from: classes2.dex */
public abstract class BGAOnNoDoubleClickListener implements View.OnClickListener {

    /* renamed from: b */
    public int f19150b = 600;

    /* renamed from: c */
    public long f19151c = 0;

    /* renamed from: a */
    public abstract void mo2727a(View view);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f19151c > this.f19150b) {
            this.f19151c = currentTimeMillis;
            mo2727a(view);
        }
    }
}
