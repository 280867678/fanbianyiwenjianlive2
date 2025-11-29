package com.slzhibo.library.p095ui.view.widget.danmu.master.flame.danmaku.danmaku.model.objectpool;

import com.slzhibo.library.p095ui.view.widget.danmu.master.flame.danmaku.danmaku.model.objectpool.Poolable;

/* renamed from: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.objectpool.Pool */
public interface Pool<T extends Poolable<T>> {
    T acquire();

    void release(T t);
}
