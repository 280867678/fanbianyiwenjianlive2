package com.seven.movie.lvideo.mvp.view.rangeseek;

/* loaded from: classes14.dex */
public interface Allocator<T> {
    T allocate(Recycler<T> recycler, T t);

    void recycle(T t);

    void release(T t);
}
