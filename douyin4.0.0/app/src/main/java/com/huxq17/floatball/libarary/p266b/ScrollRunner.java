package com.huxq17.floatball.libarary.p266b;

import android.view.animation.LinearInterpolator;
import android.widget.Scroller;
import androidx.recyclerview.widget.ItemTouchHelper;

/* renamed from: com.huxq17.floatball.libarary.b.c */
/* loaded from: classes2.dex */
public class ScrollRunner implements Runnable {

    /* renamed from: a */
    private Scroller f26571a;

    /* renamed from: b */
    private ICarrier f26572b;

    /* renamed from: c */
    private int f26573c = ItemTouchHelper.AbstractC1034a.f7994b;

    /* renamed from: d */
    private int f26574d;

    /* renamed from: e */
    private int f26575e;

    public ScrollRunner(ICarrier aVar) {
        this.f26572b = aVar;
        this.f26571a = new Scroller(aVar.getContext(), new LinearInterpolator());
    }

    /* renamed from: a */
    public void m14816a(int i, int i2) {
        m14815a(i, i2, this.f26573c);
    }

    /* renamed from: a */
    public void m14815a(int i, int i2, int i3) {
        m14813a(0, 0, i, i2, i3);
    }

    /* renamed from: a */
    public void m14814a(int i, int i2, int i3, int i4) {
        m14813a(i, i2, i3, i4, this.f26573c);
    }

    /* renamed from: a */
    public void m14813a(int i, int i2, int i3, int i4, int i5) {
        this.f26573c = i5;
        this.f26571a.startScroll(i, i2, i3, i4, i5);
        this.f26572b.removeCallbacks(this);
        this.f26572b.post(this);
        this.f26574d = i;
        this.f26575e = i2;
    }

    /* renamed from: a */
    public boolean m14817a() {
        return !this.f26571a.isFinished();
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f26571a.computeScrollOffset()) {
            int currX = this.f26571a.getCurrX();
            int currY = this.f26571a.getCurrY();
            this.f26572b.mo14663a(this.f26574d, this.f26575e, currX, currY);
            this.f26572b.post(this);
            this.f26574d = currX;
            this.f26575e = currY;
            return;
        }
        this.f26572b.removeCallbacks(this);
        this.f26572b.mo14662b();
    }
}
