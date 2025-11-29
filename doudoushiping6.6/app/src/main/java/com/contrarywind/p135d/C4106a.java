package com.contrarywind.p135d;

import com.contrarywind.view.WheelView;
import java.util.TimerTask;

/* renamed from: com.contrarywind.d.a */
/* loaded from: classes2.dex */
public final class C4106a extends TimerTask {

    /* renamed from: a */
    private float f11910a = 2.14748365E9f;

    /* renamed from: b */
    private final float f11911b;

    /* renamed from: c */
    private final WheelView f11912c;

    public C4106a(WheelView wheelView, float f) {
        this.f11912c = wheelView;
        this.f11911b = f;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        if (this.f11910a == 2.14748365E9f) {
            float f = 2000.0f;
            if (Math.abs(this.f11911b) > 2000.0f) {
                if (this.f11911b <= 0.0f) {
                    f = -2000.0f;
                }
                this.f11910a = f;
            } else {
                this.f11910a = this.f11911b;
            }
        }
        if (Math.abs(this.f11910a) < 0.0f || Math.abs(this.f11910a) > 20.0f) {
            WheelView wheelView = this.f11912c;
            float f2 = (int) (this.f11910a / 100.0f);
            wheelView.setTotalScrollY(wheelView.getTotalScrollY() - f2);
            if (!this.f11912c.m56890c()) {
                float itemHeight = this.f11912c.getItemHeight();
                float f3 = (-this.f11912c.getInitPosition()) * itemHeight;
                float itemsCount = ((this.f11912c.getItemsCount() - 1) - this.f11912c.getInitPosition()) * itemHeight;
                double totalScrollY = this.f11912c.getTotalScrollY();
                double d = itemHeight;
                Double.isNaN(d);
                double d2 = d * 0.25d;
                Double.isNaN(totalScrollY);
                if (totalScrollY - d2 < f3) {
                    f3 = this.f11912c.getTotalScrollY() + f2;
                } else {
                    double totalScrollY2 = this.f11912c.getTotalScrollY();
                    Double.isNaN(totalScrollY2);
                    if (totalScrollY2 + d2 > itemsCount) {
                        itemsCount = this.f11912c.getTotalScrollY() + f2;
                    }
                }
                if (this.f11912c.getTotalScrollY() <= f3) {
                    this.f11910a = 40.0f;
                    this.f11912c.setTotalScrollY((int) f3);
                } else if (this.f11912c.getTotalScrollY() >= itemsCount) {
                    this.f11912c.setTotalScrollY((int) itemsCount);
                    this.f11910a = -40.0f;
                }
            }
            float f4 = this.f11910a;
            if (f4 < 0.0f) {
                this.f11910a = f4 + 20.0f;
            } else {
                this.f11910a = f4 - 20.0f;
            }
            this.f11912c.getHandler().sendEmptyMessage(1000);
            return;
        }
        this.f11912c.m56904a();
        this.f11912c.getHandler().sendEmptyMessage(2000);
    }
}
