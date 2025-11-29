package com.seven.movie.lvideo.mvp.view.rangeseek;

/* loaded from: classes14.dex */
public abstract class AtomicShareable<T> extends AtomicRefCounted {
    protected final Recycler<T> _Recycler;

    @Override // com.seven.movie.lvideo.mvp.view.rangeseek.AtomicRefCounted
    protected abstract void onLastRef();

    public AtomicShareable(Recycler<T> recycler) {
        this._Recycler = recycler;
    }
}
