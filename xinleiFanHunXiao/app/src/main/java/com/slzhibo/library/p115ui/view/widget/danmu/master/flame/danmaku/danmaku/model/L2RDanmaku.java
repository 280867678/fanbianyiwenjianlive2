package com.slzhibo.library.p115ui.view.widget.danmu.master.flame.danmaku.danmaku.model;

/* renamed from: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.L2RDanmaku */
/* loaded from: classes11.dex */
public class L2RDanmaku extends R2LDanmaku {
    @Override // com.slzhibo.library.p115ui.view.widget.danmu.master.flame.danmaku.danmaku.model.R2LDanmaku, com.slzhibo.library.p115ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku
    public int getType() {
        return 6;
    }

    public L2RDanmaku(Duration duration) {
        super(duration);
    }

    @Override // com.slzhibo.library.p115ui.view.widget.danmu.master.flame.danmaku.danmaku.model.R2LDanmaku, com.slzhibo.library.p115ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku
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

    @Override // com.slzhibo.library.p115ui.view.widget.danmu.master.flame.danmaku.danmaku.model.R2LDanmaku, com.slzhibo.library.p115ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku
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

    @Override // com.slzhibo.library.p115ui.view.widget.danmu.master.flame.danmaku.danmaku.model.R2LDanmaku
    protected float getAccurateLeft(IDisplayer iDisplayer, long j) {
        long actualTime = j - getActualTime();
        if (actualTime >= this.duration.value) {
            return iDisplayer.getWidth();
        }
        return (this.mStepX * ((float) actualTime)) - this.paintWidth;
    }

    @Override // com.slzhibo.library.p115ui.view.widget.danmu.master.flame.danmaku.danmaku.model.R2LDanmaku, com.slzhibo.library.p115ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku
    public float getLeft() {
        return this.f3141x;
    }

    @Override // com.slzhibo.library.p115ui.view.widget.danmu.master.flame.danmaku.danmaku.model.R2LDanmaku, com.slzhibo.library.p115ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku
    public float getTop() {
        return this.f3142y;
    }

    @Override // com.slzhibo.library.p115ui.view.widget.danmu.master.flame.danmaku.danmaku.model.R2LDanmaku, com.slzhibo.library.p115ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku
    public float getRight() {
        return this.f3141x + this.paintWidth;
    }

    @Override // com.slzhibo.library.p115ui.view.widget.danmu.master.flame.danmaku.danmaku.model.R2LDanmaku, com.slzhibo.library.p115ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku
    public float getBottom() {
        return this.f3142y + this.paintHeight;
    }
}
