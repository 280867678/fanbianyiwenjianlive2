package p067e.p304t.p305a.p316h.p328f.p352k.p414x.p420f;

import com.slzhibo.library.p018ui.view.widget.pickView.view.WheelView;
import java.util.TimerTask;

/* renamed from: e.t.a.h.f.k.x.f.c */
/* loaded from: classes2.dex */
public final class SmoothScrollTimerTask extends TimerTask {

    /* renamed from: b */
    public int f19821b = Integer.MAX_VALUE;

    /* renamed from: c */
    public int f19822c = 0;

    /* renamed from: d */
    public int f19823d;

    /* renamed from: e */
    public final WheelView f19824e;

    public SmoothScrollTimerTask(WheelView wheelView, int i) {
        this.f19824e = wheelView;
        this.f19823d = i;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        if (this.f19821b == Integer.MAX_VALUE) {
            this.f19821b = this.f19823d;
        }
        int i = this.f19821b;
        this.f19822c = (int) (i * 0.1f);
        if (this.f19822c == 0) {
            if (i < 0) {
                this.f19822c = -1;
            } else {
                this.f19822c = 1;
            }
        }
        if (Math.abs(this.f19821b) <= 1) {
            this.f19824e.m13708a();
            this.f19824e.getHandler().sendEmptyMessage(3000);
            return;
        }
        WheelView wheelView = this.f19824e;
        wheelView.setTotalScrollY(wheelView.getTotalScrollY() + this.f19822c);
        if (!this.f19824e.m13694c()) {
            float itemHeight = this.f19824e.getItemHeight();
            float itemsCount = ((this.f19824e.getItemsCount() - 1) - this.f19824e.getInitPosition()) * itemHeight;
            if (this.f19824e.getTotalScrollY() <= (-this.f19824e.getInitPosition()) * itemHeight || this.f19824e.getTotalScrollY() >= itemsCount) {
                WheelView wheelView2 = this.f19824e;
                wheelView2.setTotalScrollY(wheelView2.getTotalScrollY() - this.f19822c);
                this.f19824e.m13708a();
                this.f19824e.getHandler().sendEmptyMessage(3000);
                return;
            }
        }
        this.f19824e.getHandler().sendEmptyMessage(1000);
        this.f19821b -= this.f19822c;
    }
}
