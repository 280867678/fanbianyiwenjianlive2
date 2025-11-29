package com.slzhibo.library.p095ui.view.widget.danmu.master.flame.danmaku.danmaku.model;

/* renamed from: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.AbsDanmakuSync */
public abstract class AbsDanmakuSync {
    public abstract int getSyncState();

    public abstract long getThresholdTimeMills();

    public abstract long getUptimeMillis();

    public abstract boolean isSyncPlayingState();
}
