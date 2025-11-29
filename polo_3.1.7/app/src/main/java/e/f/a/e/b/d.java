package e.f.a.e.b;

import android.content.Context;
import android.widget.Scroller;

/* compiled from: XBannerScroller.java */
/* loaded from: classes.dex */
public class d extends Scroller {

    /* renamed from: a  reason: collision with root package name */
    public int f8741a;

    public d(Context context, int i2) {
        super(context);
        this.f8741a = 800;
        this.f8741a = i2;
    }

    @Override // android.widget.Scroller
    public void startScroll(int i2, int i3, int i4, int i5) {
        super.startScroll(i2, i3, i4, i5, this.f8741a);
    }

    @Override // android.widget.Scroller
    public void startScroll(int i2, int i3, int i4, int i5, int i6) {
        super.startScroll(i2, i3, i4, i5, this.f8741a);
    }
}
