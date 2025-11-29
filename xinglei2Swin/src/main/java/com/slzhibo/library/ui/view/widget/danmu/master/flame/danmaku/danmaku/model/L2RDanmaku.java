package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model;

public class L2RDanmaku extends R2LDanmaku {
    public int getType() {
        return 6;
    }

    public L2RDanmaku(Duration duration) {
        super(duration);
    }

    public void layout(IDisplayer iDisplayer, float f, float f2) {
        f = this.mTimer;
        if (f != null) {
            long j = f.currMillisecond;
            long actualTime = j - getActualTime();
            if (actualTime <= 0 || actualTime >= this.duration.value) {
                this.mLastTime = j;
            } else {
                this.x = getAccurateLeft(iDisplayer, j);
                if (isShown() == null) {
                    this.y = f2;
                    setVisibility(true);
                }
                this.mLastTime = j;
                return;
            }
        }
        setVisibility(null);
    }

    public float[] getRectAtTime(IDisplayer iDisplayer, long j) {
        if (!isMeasured()) {
            return null;
        }
        iDisplayer = getAccurateLeft(iDisplayer, j);
        if (this.RECT == null) {
            this.RECT = new float[4];
        }
        j = this.RECT;
        j[0] = iDisplayer;
        float f = this.y;
        j[1] = f;
        j[2] = iDisplayer + this.paintWidth;
        j[3] = f + this.paintHeight;
        return j;
    }

    protected float getAccurateLeft(IDisplayer iDisplayer, long j) {
        j -= getActualTime();
        if (j >= this.duration.value) {
            return (float) iDisplayer.getWidth();
        }
        return (this.mStepX * ((float) j)) - this.paintWidth;
    }

    public float getLeft() {
        return this.x;
    }

    public float getTop() {
        return this.y;
    }

    public float getRight() {
        return this.x + this.paintWidth;
    }

    public float getBottom() {
        return this.y + this.paintHeight;
    }
}
