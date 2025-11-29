package e.t.a.h.f.k.x.f;

import com.slzhibo.library.ui.view.widget.pickView.view.WheelView;
import java.util.TimerTask;

/* compiled from: SmoothScrollTimerTask.java */
/* loaded from: classes2.dex */
public final class c extends TimerTask {

    /* renamed from: b  reason: collision with root package name */
    public int f13683b = Integer.MAX_VALUE;

    /* renamed from: c  reason: collision with root package name */
    public int f13684c = 0;

    /* renamed from: d  reason: collision with root package name */
    public int f13685d;

    /* renamed from: e  reason: collision with root package name */
    public final WheelView f13686e;

    public c(WheelView wheelView, int i2) {
        this.f13686e = wheelView;
        this.f13685d = i2;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        if (this.f13683b == Integer.MAX_VALUE) {
            this.f13683b = this.f13685d;
        }
        int i2 = this.f13683b;
        this.f13684c = (int) (i2 * 0.1f);
        if (this.f13684c == 0) {
            if (i2 < 0) {
                this.f13684c = -1;
            } else {
                this.f13684c = 1;
            }
        }
        if (Math.abs(this.f13683b) <= 1) {
            this.f13686e.a();
            this.f13686e.getHandler().sendEmptyMessage(3000);
            return;
        }
        WheelView wheelView = this.f13686e;
        wheelView.setTotalScrollY(wheelView.getTotalScrollY() + this.f13684c);
        if (!this.f13686e.c()) {
            float itemHeight = this.f13686e.getItemHeight();
            float itemsCount = ((this.f13686e.getItemsCount() - 1) - this.f13686e.getInitPosition()) * itemHeight;
            if (this.f13686e.getTotalScrollY() <= (-this.f13686e.getInitPosition()) * itemHeight || this.f13686e.getTotalScrollY() >= itemsCount) {
                WheelView wheelView2 = this.f13686e;
                wheelView2.setTotalScrollY(wheelView2.getTotalScrollY() - this.f13684c);
                this.f13686e.a();
                this.f13686e.getHandler().sendEmptyMessage(3000);
                return;
            }
        }
        this.f13686e.getHandler().sendEmptyMessage(1000);
        this.f13683b -= this.f13684c;
    }
}
