package com.slzhibo.library.ui.view.widget.pickView.timer;

import com.slzhibo.library.ui.view.widget.pickView.view.WheelView;
import java.util.TimerTask;

public final class SmoothScrollTimerTask extends TimerTask {
    private int offset;
    private int realOffset = null;
    private int realTotalOffset = Integer.MAX_VALUE;
    private final WheelView wheelView;

    public SmoothScrollTimerTask(WheelView wheelView, int i) {
        this.wheelView = wheelView;
        this.offset = i;
    }

    public final void run() {
        if (this.realTotalOffset == Integer.MAX_VALUE) {
            this.realTotalOffset = this.offset;
        }
        int i = this.realTotalOffset;
        this.realOffset = (int) (((float) i) * 0.1f);
        if (this.realOffset == 0) {
            if (i < 0) {
                this.realOffset = -1;
            } else {
                this.realOffset = 1;
            }
        }
        if (Math.abs(this.realTotalOffset) <= 1) {
            this.wheelView.cancelFuture();
            this.wheelView.getHandler().sendEmptyMessage(3000);
        } else {
            WheelView wheelView = this.wheelView;
            wheelView.setTotalScrollY(wheelView.getTotalScrollY() + ((float) this.realOffset));
            if (!this.wheelView.isLoop()) {
                float itemHeight = this.wheelView.getItemHeight();
                float itemsCount = ((float) ((this.wheelView.getItemsCount() - 1) - this.wheelView.getInitPosition())) * itemHeight;
                if (this.wheelView.getTotalScrollY() <= ((float) (-this.wheelView.getInitPosition())) * itemHeight || this.wheelView.getTotalScrollY() >= itemsCount) {
                    wheelView = this.wheelView;
                    wheelView.setTotalScrollY(wheelView.getTotalScrollY() - ((float) this.realOffset));
                    this.wheelView.cancelFuture();
                    this.wheelView.getHandler().sendEmptyMessage(3000);
                    return;
                }
            }
            this.wheelView.getHandler().sendEmptyMessage(1000);
            this.realTotalOffset -= this.realOffset;
        }
    }
}
