package com.slzhibo.library.p095ui.view.widget.danmu.master.flame.danmaku.danmaku.model;

/* renamed from: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDrawingCache */
public interface IDrawingCache<T> {
    void decreaseReference();

    void destroy();

    T get();

    boolean hasReferences();

    int height();

    int size();

    int width();
}
