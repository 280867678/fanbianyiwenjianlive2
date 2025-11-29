package e.f.a.e.c.e;

import android.view.animation.LinearInterpolator;
import android.widget.Scroller;

/* compiled from: ScrollRunner.java */
/* loaded from: classes.dex */
public class c implements Runnable {

    /* renamed from: b  reason: collision with root package name */
    public Scroller f8755b;

    /* renamed from: c  reason: collision with root package name */
    public a f8756c;

    /* renamed from: d  reason: collision with root package name */
    public int f8757d;

    /* renamed from: e  reason: collision with root package name */
    public int f8758e;

    public c(a aVar) {
        this.f8756c = aVar;
        this.f8755b = new Scroller(aVar.getContext(), new LinearInterpolator());
    }

    public void a(int i2, int i3, int i4) {
        a(0, 0, i2, i3, i4);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f8755b.computeScrollOffset()) {
            int currX = this.f8755b.getCurrX();
            int currY = this.f8755b.getCurrY();
            this.f8756c.a(this.f8757d, this.f8758e, currX, currY);
            this.f8756c.post(this);
            this.f8757d = currX;
            this.f8758e = currY;
            return;
        }
        this.f8756c.removeCallbacks(this);
        this.f8756c.a();
    }

    public void a(int i2, int i3, int i4, int i5, int i6) {
        this.f8755b.startScroll(i2, i3, i4, i5, i6);
        this.f8756c.removeCallbacks(this);
        this.f8756c.post(this);
        this.f8757d = i2;
        this.f8758e = i3;
    }

    public boolean a() {
        return !this.f8755b.isFinished();
    }
}
