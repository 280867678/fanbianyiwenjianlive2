package com.slzhibo.library.p095ui.view.widget.danmu.master.flame.danmaku.danmaku.model;

/* renamed from: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.R2LDanmaku */
public class R2LDanmaku extends BaseDanmaku {
    protected float[] RECT = null;
    protected int mDistance;
    protected float mStepX;

    /* renamed from: x */
    protected float f1917x = 0.0f;

    /* renamed from: y */
    protected float f1918y = -1.0f;

    @Override // com.slzhibo.library.p095ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku
    public int getType() {
        return 1;
    }

    public R2LDanmaku(Duration duration) {
        this.duration = duration;
    }

    @Override // com.slzhibo.library.p095ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku
    public void layout(IDisplayer iDisplayer, float f, float f2) {
        DanmakuTimer danmakuTimer = this.mTimer;
        if (danmakuTimer != null) {
            long j = danmakuTimer.currMillisecond;
            long actualTime = j - getActualTime();
            if (actualTime > 0 && actualTime < this.duration.value) {
                this.f1917x = getAccurateLeft(iDisplayer, j);
                if (!isShown()) {
                    this.f1918y = f2;
                    setVisibility(true);
                    return;
                }
                return;
            }
        }
        setVisibility(false);
    }

    /* access modifiers changed from: protected */
    public float getAccurateLeft(IDisplayer iDisplayer, long j) {
        long actualTime = j - getActualTime();
        if (actualTime >= this.duration.value) {
            return -this.paintWidth;
        }
        return ((float) iDisplayer.getWidth()) - (((float) actualTime) * this.mStepX);
    }

    @Override // com.slzhibo.library.p095ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku
    public float[] getRectAtTime(IDisplayer iDisplayer, long j) {
        if (!isMeasured()) {
            return null;
        }
        float accurateLeft = getAccurateLeft(iDisplayer, j);
        if (this.RECT == null) {
            this.RECT = new float[4];
        }
        float[] fArr = this.RECT;
        fArr[0] = accurateLeft;
        float f = this.f1918y;
        fArr[1] = f;
        fArr[2] = accurateLeft + this.paintWidth;
        fArr[3] = f + this.paintHeight;
        return fArr;
    }

    @Override // com.slzhibo.library.p095ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku
    public float getLeft() {
        return this.f1917x;
    }

    @Override // com.slzhibo.library.p095ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku
    public float getTop() {
        return this.f1918y;
    }

    @Override // com.slzhibo.library.p095ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku
    public float getRight() {
        return this.f1917x + this.paintWidth;
    }

    @Override // com.slzhibo.library.p095ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku
    public float getBottom() {
        return this.f1918y + this.paintHeight;
    }

    @Override // com.slzhibo.library.p095ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku
    public void measure(IDisplayer iDisplayer, boolean z) {
        super.measure(iDisplayer, z);
        this.mDistance = (int) (((float) iDisplayer.getWidth()) + this.paintWidth);
        this.mStepX = ((float) this.mDistance) / ((float) this.duration.value);
    }
}
