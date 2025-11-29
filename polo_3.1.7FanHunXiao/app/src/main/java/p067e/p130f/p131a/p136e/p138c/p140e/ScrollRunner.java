package p067e.p130f.p131a.p136e.p138c.p140e;

import android.view.animation.LinearInterpolator;
import android.widget.Scroller;

/* renamed from: e.f.a.e.c.e.c */
/* loaded from: classes.dex */
public class ScrollRunner implements Runnable {

    /* renamed from: b */
    public Scroller f13234b;

    /* renamed from: c */
    public ICarrier f13235c;

    /* renamed from: d */
    public int f13236d;

    /* renamed from: e */
    public int f13237e;

    public ScrollRunner(ICarrier aVar) {
        this.f13235c = aVar;
        this.f13234b = new Scroller(aVar.getContext(), new LinearInterpolator());
    }

    /* renamed from: a */
    public void m9031a(int i, int i2, int i3) {
        m9030a(0, 0, i, i2, i3);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f13234b.computeScrollOffset()) {
            int currX = this.f13234b.getCurrX();
            int currY = this.f13234b.getCurrY();
            this.f13235c.mo9036a(this.f13236d, this.f13237e, currX, currY);
            this.f13235c.post(this);
            this.f13236d = currX;
            this.f13237e = currY;
            return;
        }
        this.f13235c.removeCallbacks(this);
        this.f13235c.mo9037a();
    }

    /* renamed from: a */
    public void m9030a(int i, int i2, int i3, int i4, int i5) {
        this.f13234b.startScroll(i, i2, i3, i4, i5);
        this.f13235c.removeCallbacks(this);
        this.f13235c.post(this);
        this.f13236d = i;
        this.f13237e = i2;
    }

    /* renamed from: a */
    public boolean m9032a() {
        return !this.f13234b.isFinished();
    }
}
