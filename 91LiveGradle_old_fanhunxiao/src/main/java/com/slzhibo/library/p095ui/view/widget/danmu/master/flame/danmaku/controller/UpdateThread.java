package com.slzhibo.library.p095ui.view.widget.danmu.master.flame.danmaku.controller;

/* renamed from: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.UpdateThread */
public class UpdateThread extends Thread {
    volatile boolean mIsQuited;

    public UpdateThread(String str) {
        super(str);
    }

    public void quit() {
        this.mIsQuited = true;
    }

    public boolean isQuited() {
        return this.mIsQuited;
    }
}
