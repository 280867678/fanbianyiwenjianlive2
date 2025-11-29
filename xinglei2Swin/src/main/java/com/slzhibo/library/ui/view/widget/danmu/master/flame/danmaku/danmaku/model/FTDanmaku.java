package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model;

public class FTDanmaku extends BaseDanmaku {
    private float[] RECT = null;
    private int mLastDispWidth;
    private float mLastLeft;
    private float mLastPaintWidth;
    private float x = 0.0f;
    protected float y = -1.0f;

    public int getType() {
        return 5;
    }

    public FTDanmaku(Duration duration) {
        this.duration = duration;
    }

    public void layout(IDisplayer iDisplayer, float f, float f2) {
        f = this.mTimer;
        if (f != null) {
            long actualTime = f.currMillisecond - getActualTime();
            if (actualTime <= 0 || actualTime >= this.duration.value) {
                setVisibility(0.0f);
                this.y = -1.0f;
                this.x = (float) iDisplayer.getWidth();
            } else {
                if (isShown() == null) {
                    this.x = getLeft(iDisplayer);
                    this.y = f2;
                    setVisibility(true);
                }
            }
        }
    }

    protected float getLeft(IDisplayer iDisplayer) {
        if (this.mLastDispWidth == iDisplayer.getWidth() && this.mLastPaintWidth == this.paintWidth) {
            return this.mLastLeft;
        }
        float width = (((float) iDisplayer.getWidth()) - this.paintWidth) / 2.0f;
        this.mLastDispWidth = iDisplayer.getWidth();
        this.mLastPaintWidth = this.paintWidth;
        this.mLastLeft = width;
        return width;
    }

    public float[] getRectAtTime(IDisplayer iDisplayer, long j) {
        if (isMeasured() == null) {
            return null;
        }
        iDisplayer = getLeft(iDisplayer);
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
}
