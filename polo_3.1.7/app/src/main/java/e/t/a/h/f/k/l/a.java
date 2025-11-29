package e.t.a.h.f.k.l;

import android.content.Context;
import android.widget.Scroller;

/* compiled from: BGABannerScroller.java */
/* loaded from: classes2.dex */
public class a extends Scroller {

    /* renamed from: a  reason: collision with root package name */
    public int f13244a;

    public a(Context context, int i2) {
        super(context);
        this.f13244a = 1000;
        this.f13244a = i2;
    }

    @Override // android.widget.Scroller
    public void startScroll(int i2, int i3, int i4, int i5) {
        super.startScroll(i2, i3, i4, i5, this.f13244a);
    }

    @Override // android.widget.Scroller
    public void startScroll(int i2, int i3, int i4, int i5, int i6) {
        super.startScroll(i2, i3, i4, i5, this.f13244a);
    }
}
