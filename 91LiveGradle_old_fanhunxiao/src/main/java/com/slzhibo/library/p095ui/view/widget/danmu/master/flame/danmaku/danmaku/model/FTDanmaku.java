package com.slzhibo.library.p095ui.view.widget.danmu.master.flame.danmaku.danmaku.model;

/* renamed from: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.FTDanmaku */
public class FTDanmaku extends BaseDanmaku {
    private float[] RECT = null;
    private int mLastDispWidth;
    private float mLastLeft;
    private float mLastPaintWidth;

    /* renamed from: x */
    private float f1915x = 0.0f;

    /* renamed from: y */
    protected float f1916y = -1.0f;

    @Override // com.slzhibo.library.p095ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku
    public int getType() {
        return 5;
    }

    public FTDanmaku(Duration duration) {
        this.duration = duration;
    }

    @Override // com.slzhibo.library.p095ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku
    public void layout(IDisplayer iDisplayer, float f, float f2) {
        DanmakuTimer danmakuTimer = this.mTimer;
        if (danmakuTimer != null) {
            long actualTime = danmakuTimer.currMillisecond - getActualTime();
            if (actualTime <= 0 || actualTime >= this.duration.value) {
                setVisibility(false);
                this.f1916y = -1.0f;
                this.f1915x = (float) iDisplayer.getWidth();
            } else if (!isShown()) {
                this.f1915x = getLeft(iDisplayer);
                this.f1916y = f2;
                setVisibility(true);
            }
        }
    }

    /* access modifiers changed from: protected */
    public float getLeft(IDisplayer iDisplayer) {
        if (this.mLastDispWidth == iDisplayer.getWidth() && this.mLastPaintWidth == this.paintWidth) {
            return this.mLastLeft;
        }
        float width = (((float) iDisplayer.getWidth()) - this.paintWidth) / 2.0f;
        this.mLastDispWidth = iDisplayer.getWidth();
        this.mLastPaintWidth = this.paintWidth;
        this.mLastLeft = width;
        return width;
    }

    @Override // com.slzhibo.library.p095ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku
    public float[] getRectAtTime(IDisplayer iDisplayer, long j) {
        if (!isMeasured()) {
            return null;
        }
        float left = getLeft(iDisplayer);
        if (this.RECT == null) {
            this.RECT = new float[4];
        }
        float[] fArr = this.RECT;
        fArr[0] = left;
        float f = this.f1916y;
        fArr[1] = f;
        fArr[2] = left + this.paintWidth;
        fArr[3] = f + this.paintHeight;
        return fArr;
    }

    @Override // com.slzhibo.library.p095ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku
    public float getLeft() {
        return this.f1915x;
    }

    @Override // com.slzhibo.library.p095ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku
    public float getTop() {
        return this.f1916y;
    }

    @Override // com.slzhibo.library.p095ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku
    public float getRight() {
        return this.f1915x + this.paintWidth;
    }

    @Override // com.slzhibo.library.p095ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku
    public float getBottom() {
        return this.f1916y + this.paintHeight;
    }
}
