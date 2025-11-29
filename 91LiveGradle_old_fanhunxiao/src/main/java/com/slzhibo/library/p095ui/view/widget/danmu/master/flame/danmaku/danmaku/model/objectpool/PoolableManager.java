package com.slzhibo.library.p095ui.view.widget.danmu.master.flame.danmaku.danmaku.model.objectpool;

import com.slzhibo.library.p095ui.view.widget.danmu.master.flame.danmaku.danmaku.model.objectpool.Poolable;

/* renamed from: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.objectpool.PoolableManager */
public interface PoolableManager<T extends Poolable<T>> {
    T newInstance();

    void onAcquired(T t);

    void onReleased(T t);
}
