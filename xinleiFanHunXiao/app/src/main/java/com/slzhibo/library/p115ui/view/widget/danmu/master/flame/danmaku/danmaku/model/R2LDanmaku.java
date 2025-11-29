package com.slzhibo.library.p115ui.view.widget.danmu.master.flame.danmaku.danmaku.model;

/* renamed from: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.R2LDanmaku */
/* loaded from: classes11.dex */
public class R2LDanmaku extends BaseDanmaku {
    protected static final long CORDON_RENDERING_TIME = 40;
    protected static final long MAX_RENDERING_TIME = 100;
    protected int mDistance;
    protected long mLastTime;
    protected float mStepX;

    /* renamed from: x */
    protected float f3141x = 0.0f;

    /* renamed from: y */
    protected float f3142y = -1.0f;
    protected float[] RECT = null;

    @Override // com.slzhibo.library.p115ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku
    public int getType() {
        return 1;
    }

    public R2LDanmaku(Duration duration) {
        this.duration = duration;
    }

    @Override // com.slzhibo.library.p115ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku
    public void layout(IDisplayer iDisplayer, float f, float f2) {
        DanmakuTimer danmakuTimer = this.mTimer;
        if (danmakuTimer != null) {
            long j = danmakuTimer.currMillisecond;
            long actualTime = j - getActualTime();
            if (actualTime <= 0 || actualTime >= this.duration.value) {
                this.mLastTime = j;
            } else {
                this.f3141x = getAccurateLeft(iDisplayer, j);
                if (!isShown()) {
                    this.f3142y = f2;
                    setVisibility(true);
                }
                this.mLastTime = j;
                return;
            }
        }
        setVisibility(false);
    }

    protected float getAccurateLeft(IDisplayer iDisplayer, long j) {
        long actualTime = j - getActualTime();
        if (actualTime >= this.duration.value) {
            return -this.paintWidth;
        }
        return iDisplayer.getWidth() - (((float) actualTime) * this.mStepX);
    }

    @Override // com.slzhibo.library.p115ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku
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
        float f = this.f3142y;
        fArr[1] = f;
        fArr[2] = accurateLeft + this.paintWidth;
        fArr[3] = f + this.paintHeight;
        return fArr;
    }

    @Override // com.slzhibo.library.p115ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku
    public float getLeft() {
        return this.f3141x;
    }

    @Override // com.slzhibo.library.p115ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku
    public float getTop() {
        return this.f3142y;
    }

    @Override // com.slzhibo.library.p115ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku
    public float getRight() {
        return this.f3141x + this.paintWidth;
    }

    @Override // com.slzhibo.library.p115ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku
    public float getBottom() {
        return this.f3142y + this.paintHeight;
    }

    @Override // com.slzhibo.library.p115ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku
    public void measure(IDisplayer iDisplayer, boolean z) {
        super.measure(iDisplayer, z);
        this.mDistance = (int) (iDisplayer.getWidth() + this.paintWidth);
        this.mStepX = this.mDistance / ((float) this.duration.value);
    }
}
