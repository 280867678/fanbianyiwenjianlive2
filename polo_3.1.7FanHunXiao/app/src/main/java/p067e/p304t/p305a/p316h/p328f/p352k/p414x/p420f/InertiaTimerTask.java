package p067e.p304t.p305a.p316h.p328f.p352k.p414x.p420f;

import com.slzhibo.library.p018ui.view.widget.pickView.view.WheelView;
import java.util.TimerTask;

/* renamed from: e.t.a.h.f.k.x.f.a */
/* loaded from: classes2.dex */
public final class InertiaTimerTask extends TimerTask {

    /* renamed from: b */
    public float f19817b = 2.14748365E9f;

    /* renamed from: c */
    public final float f19818c;

    /* renamed from: d */
    public final WheelView f19819d;

    public InertiaTimerTask(WheelView wheelView, float f) {
        this.f19819d = wheelView;
        this.f19818c = f;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        if (this.f19817b == 2.14748365E9f) {
            float f = 2000.0f;
            if (Math.abs(this.f19818c) > 2000.0f) {
                if (this.f19818c <= 0.0f) {
                    f = -2000.0f;
                }
                this.f19817b = f;
            } else {
                this.f19817b = this.f19818c;
            }
        }
        if (Math.abs(this.f19817b) < 0.0f || Math.abs(this.f19817b) > 20.0f) {
            WheelView wheelView = this.f19819d;
            float f2 = (int) (this.f19817b / 100.0f);
            wheelView.setTotalScrollY(wheelView.getTotalScrollY() - f2);
            if (!this.f19819d.m13694c()) {
                float itemHeight = this.f19819d.getItemHeight();
                float f3 = (-this.f19819d.getInitPosition()) * itemHeight;
                float itemsCount = ((this.f19819d.getItemsCount() - 1) - this.f19819d.getInitPosition()) * itemHeight;
                double totalScrollY = this.f19819d.getTotalScrollY();
                double d = itemHeight;
                Double.isNaN(d);
                double d2 = d * 0.25d;
                Double.isNaN(totalScrollY);
                if (totalScrollY - d2 < f3) {
                    f3 = this.f19819d.getTotalScrollY() + f2;
                } else {
                    double totalScrollY2 = this.f19819d.getTotalScrollY();
                    Double.isNaN(totalScrollY2);
                    if (totalScrollY2 + d2 > itemsCount) {
                        itemsCount = this.f19819d.getTotalScrollY() + f2;
                    }
                }
                if (this.f19819d.getTotalScrollY() <= f3) {
                    this.f19817b = 40.0f;
                    this.f19819d.setTotalScrollY((int) f3);
                } else if (this.f19819d.getTotalScrollY() >= itemsCount) {
                    this.f19819d.setTotalScrollY((int) itemsCount);
                    this.f19817b = -40.0f;
                }
            }
            float f4 = this.f19817b;
            if (f4 < 0.0f) {
                this.f19817b = f4 + 20.0f;
            } else {
                this.f19817b = f4 - 20.0f;
            }
            this.f19819d.getHandler().sendEmptyMessage(1000);
            return;
        }
        this.f19819d.m13708a();
        this.f19819d.getHandler().sendEmptyMessage(2000);
    }
}
