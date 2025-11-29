package com.slzhibo.library.p095ui.view.widget.danmu.master.flame.danmaku.controller;

import com.slzhibo.library.p095ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDanmakus;

/* renamed from: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.IDanmakuView */
public interface IDanmakuView {

    /* renamed from: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.IDanmakuView$OnDanmakuClickListener */
    public interface OnDanmakuClickListener {
        boolean onDanmakuClick(IDanmakus iDanmakus);

        boolean onDanmakuLongClick(IDanmakus iDanmakus);

        boolean onViewClick(IDanmakuView iDanmakuView);
    }

    IDanmakus getCurrentVisibleDanmakus();

    OnDanmakuClickListener getOnDanmakuClickListener();

    float getXOff();

    float getYOff();

    void setOnDanmakuClickListener(OnDanmakuClickListener onDanmakuClickListener);
}
