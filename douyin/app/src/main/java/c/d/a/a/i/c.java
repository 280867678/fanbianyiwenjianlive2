package c.d.a.a.i;

import android.view.animation.LinearInterpolator;
import android.widget.Scroller;
import androidx.recyclerview.widget.m;

/* compiled from: ScrollRunner.java */
/* loaded from: classes2.dex */
public class c implements Runnable {
    private Scroller o0;
    private a p0;
    private int q0 = m.f.f1745c;
    private int r0;
    private int s0;

    public c(a aVar) {
        this.p0 = aVar;
        this.o0 = new Scroller(aVar.getContext(), new LinearInterpolator());
    }

    public void a(int i, int i2) {
        a(i, i2, this.q0);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.o0.computeScrollOffset()) {
            int currX = this.o0.getCurrX();
            int currY = this.o0.getCurrY();
            this.p0.a(this.r0, this.s0, currX, currY);
            this.p0.post(this);
            this.r0 = currX;
            this.s0 = currY;
            return;
        }
        this.p0.removeCallbacks(this);
        this.p0.a();
    }

    public void a(int i, int i2, int i3) {
        a(0, 0, i, i2, i3);
    }

    public void a(int i, int i2, int i3, int i4) {
        a(i, i2, i3, i4, this.q0);
    }

    public void a(int i, int i2, int i3, int i4, int i5) {
        this.q0 = i5;
        this.o0.startScroll(i, i2, i3, i4, i5);
        this.p0.removeCallbacks(this);
        this.p0.post(this);
        this.r0 = i;
        this.s0 = i2;
    }

    public boolean a() {
        return !this.o0.isFinished();
    }
}
