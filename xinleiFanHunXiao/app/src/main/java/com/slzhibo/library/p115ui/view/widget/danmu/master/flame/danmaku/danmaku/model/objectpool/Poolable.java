package com.slzhibo.library.p115ui.view.widget.danmu.master.flame.danmaku.danmaku.model.objectpool;

/* renamed from: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.objectpool.Poolable */
/* loaded from: classes11.dex */
public interface Poolable<T> {
    T getNextPoolable();

    boolean isPooled();

    void setNextPoolable(T t);

    void setPooled(boolean z);
}
