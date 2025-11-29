package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.objectpool;

public interface PoolableManager<T extends Poolable<T>> {
    T newInstance();

    void onAcquired(T t);

    void onReleased(T t);
}
