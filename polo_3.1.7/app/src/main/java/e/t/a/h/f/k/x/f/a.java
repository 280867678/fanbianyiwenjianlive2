package e.t.a.h.f.k.x.f;

import com.slzhibo.library.ui.view.widget.pickView.view.WheelView;
import java.util.TimerTask;

/* compiled from: InertiaTimerTask.java */
/* loaded from: classes2.dex */
public final class a extends TimerTask {

    /* renamed from: b  reason: collision with root package name */
    public float f13679b = 2.14748365E9f;

    /* renamed from: c  reason: collision with root package name */
    public final float f13680c;

    /* renamed from: d  reason: collision with root package name */
    public final WheelView f13681d;

    public a(WheelView wheelView, float f2) {
        this.f13681d = wheelView;
        this.f13680c = f2;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        if (this.f13679b == 2.14748365E9f) {
            float f2 = 2000.0f;
            if (Math.abs(this.f13680c) > 2000.0f) {
                if (this.f13680c <= 0.0f) {
                    f2 = -2000.0f;
                }
                this.f13679b = f2;
            } else {
                this.f13679b = this.f13680c;
            }
        }
        if (Math.abs(this.f13679b) < 0.0f || Math.abs(this.f13679b) > 20.0f) {
            WheelView wheelView = this.f13681d;
            float f3 = (int) (this.f13679b / 100.0f);
            wheelView.setTotalScrollY(wheelView.getTotalScrollY() - f3);
            if (!this.f13681d.c()) {
                float itemHeight = this.f13681d.getItemHeight();
                float f4 = (-this.f13681d.getInitPosition()) * itemHeight;
                float itemsCount = ((this.f13681d.getItemsCount() - 1) - this.f13681d.getInitPosition()) * itemHeight;
                double totalScrollY = this.f13681d.getTotalScrollY();
                double d2 = itemHeight;
                Double.isNaN(d2);
                double d3 = d2 * 0.25d;
                Double.isNaN(totalScrollY);
                if (totalScrollY - d3 < f4) {
                    f4 = this.f13681d.getTotalScrollY() + f3;
                } else {
                    double totalScrollY2 = this.f13681d.getTotalScrollY();
                    Double.isNaN(totalScrollY2);
                    if (totalScrollY2 + d3 > itemsCount) {
                        itemsCount = this.f13681d.getTotalScrollY() + f3;
                    }
                }
                if (this.f13681d.getTotalScrollY() <= f4) {
                    this.f13679b = 40.0f;
                    this.f13681d.setTotalScrollY((int) f4);
                } else if (this.f13681d.getTotalScrollY() >= itemsCount) {
                    this.f13681d.setTotalScrollY((int) itemsCount);
                    this.f13679b = -40.0f;
                }
            }
            float f5 = this.f13679b;
            if (f5 < 0.0f) {
                this.f13679b = f5 + 20.0f;
            } else {
                this.f13679b = f5 - 20.0f;
            }
            this.f13681d.getHandler().sendEmptyMessage(1000);
            return;
        }
        this.f13681d.a();
        this.f13681d.getHandler().sendEmptyMessage(2000);
    }
}
