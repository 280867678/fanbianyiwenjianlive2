package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model;

public class R2LDanmaku extends BaseDanmaku {
    protected static final long CORDON_RENDERING_TIME = 40;
    protected static final long MAX_RENDERING_TIME = 100;
    protected float[] RECT = null;
    protected int mDistance;
    protected long mLastTime;
    protected float mStepX;
    protected float x = 0.0f;
    protected float y = -1.0f;

    public int getType() {
        return 1;
    }

    public R2LDanmaku(Duration duration) {
        this.duration = duration;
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

    protected float getAccurateLeft(IDisplayer iDisplayer, long j) {
        j -= getActualTime();
        if (j >= this.duration.value) {
            return -this.paintWidth;
        }
        return ((float) iDisplayer.getWidth()) - (((float) j) * this.mStepX);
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

    public void measure(IDisplayer iDisplayer, boolean z) {
        super.measure(iDisplayer, z);
        this.mDistance = (int) (((float) iDisplayer.getWidth()) + this.paintWidth);
        this.mStepX = ((float) this.mDistance) / ((float) this.duration.value);
    }
}
