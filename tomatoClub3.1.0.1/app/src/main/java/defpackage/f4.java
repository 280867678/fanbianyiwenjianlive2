package defpackage;

import com.contrarywind.view.WheelView;
import com.tomatolive.library.http.exception.ExceptionEngine;
import java.util.TimerTask;

/* compiled from: InertiaTimerTask.java */
/* renamed from: f4  reason: default package */
/* loaded from: classes.dex */
public final class f4 extends TimerTask {
    private float a = 2.14748365E9f;
    private final float b;
    private final WheelView c;

    public f4(WheelView wheelView, float f) {
        this.c = wheelView;
        this.b = f;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        if (this.a == 2.14748365E9f) {
            float f = 2000.0f;
            if (Math.abs(this.b) > 2000.0f) {
                if (this.b <= 0.0f) {
                    f = -2000.0f;
                }
                this.a = f;
            } else {
                this.a = this.b;
            }
        }
        if (Math.abs(this.a) < 0.0f || Math.abs(this.a) > 20.0f) {
            WheelView wheelView = this.c;
            float f2 = (int) (this.a / 100.0f);
            wheelView.setTotalScrollY(wheelView.getTotalScrollY() - f2);
            if (!this.c.b()) {
                float itemHeight = this.c.getItemHeight();
                float f3 = (-this.c.getInitPosition()) * itemHeight;
                float itemsCount = ((this.c.getItemsCount() - 1) - this.c.getInitPosition()) * itemHeight;
                double d = itemHeight * 0.25d;
                if (this.c.getTotalScrollY() - d < f3) {
                    f3 = this.c.getTotalScrollY() + f2;
                } else if (this.c.getTotalScrollY() + d > itemsCount) {
                    itemsCount = this.c.getTotalScrollY() + f2;
                }
                if (this.c.getTotalScrollY() <= f3) {
                    this.a = 40.0f;
                    this.c.setTotalScrollY((int) f3);
                } else if (this.c.getTotalScrollY() >= itemsCount) {
                    this.c.setTotalScrollY((int) itemsCount);
                    this.a = -40.0f;
                }
            }
            float f4 = this.a;
            if (f4 < 0.0f) {
                this.a = f4 + 20.0f;
            } else {
                this.a = f4 - 20.0f;
            }
            this.c.getHandler().sendEmptyMessage(1000);
            return;
        }
        this.c.a();
        this.c.getHandler().sendEmptyMessage(ExceptionEngine.SERVER_ERROR);
    }
}
