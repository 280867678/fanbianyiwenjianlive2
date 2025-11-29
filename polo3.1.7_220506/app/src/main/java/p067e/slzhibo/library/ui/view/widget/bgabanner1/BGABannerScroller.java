package p067e.slzhibo.library.ui.view.widget.bgabanner1;

import android.content.Context;
import android.widget.Scroller;

/* renamed from: e.t.a.h.f.k.l.a */
/* loaded from: classes2.dex */
public class BGABannerScroller extends Scroller {

    /* renamed from: a */
    public int f19169a;

    public BGABannerScroller(Context context, int i) {
        super(context);
        this.f19169a = 1000;
        this.f19169a = i;
    }

    @Override // android.widget.Scroller
    public void startScroll(int i, int i2, int i3, int i4) {
        super.startScroll(i, i2, i3, i4, this.f19169a);
    }

    @Override // android.widget.Scroller
    public void startScroll(int i, int i2, int i3, int i4, int i5) {
        super.startScroll(i, i2, i3, i4, this.f19169a);
    }
}
