package com.contrarywind.p135d;

import com.contrarywind.view.WheelView;
import java.util.TimerTask;

/* renamed from: com.contrarywind.d.c */
/* loaded from: classes2.dex */
public final class C4108c extends TimerTask {

    /* renamed from: a */
    private int f11917a = Integer.MAX_VALUE;

    /* renamed from: b */
    private int f11918b = 0;

    /* renamed from: c */
    private int f11919c;

    /* renamed from: d */
    private final WheelView f11920d;

    public C4108c(WheelView wheelView, int i) {
        this.f11920d = wheelView;
        this.f11919c = i;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        if (this.f11917a == Integer.MAX_VALUE) {
            this.f11917a = this.f11919c;
        }
        int i = this.f11917a;
        this.f11918b = (int) (i * 0.1f);
        if (this.f11918b == 0) {
            if (i < 0) {
                this.f11918b = -1;
            } else {
                this.f11918b = 1;
            }
        }
        if (Math.abs(this.f11917a) <= 1) {
            this.f11920d.m56904a();
            this.f11920d.getHandler().sendEmptyMessage(3000);
            return;
        }
        WheelView wheelView = this.f11920d;
        wheelView.setTotalScrollY(wheelView.getTotalScrollY() + this.f11918b);
        if (!this.f11920d.m56890c()) {
            float itemHeight = this.f11920d.getItemHeight();
            float itemsCount = ((this.f11920d.getItemsCount() - 1) - this.f11920d.getInitPosition()) * itemHeight;
            if (this.f11920d.getTotalScrollY() <= (-this.f11920d.getInitPosition()) * itemHeight || this.f11920d.getTotalScrollY() >= itemsCount) {
                WheelView wheelView2 = this.f11920d;
                wheelView2.setTotalScrollY(wheelView2.getTotalScrollY() - this.f11918b);
                this.f11920d.m56904a();
                this.f11920d.getHandler().sendEmptyMessage(3000);
                return;
            }
        }
        this.f11920d.getHandler().sendEmptyMessage(1000);
        this.f11917a -= this.f11918b;
    }
}
