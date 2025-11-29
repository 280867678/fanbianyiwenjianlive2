package com.seven.movie.lvideo.mvp.view.rangeseek;

public abstract class AtomicShareable<T> extends AtomicRefCounted {
    protected final Recycler<T> _Recycler;

    protected abstract void onLastRef();

    public AtomicShareable(Recycler<T> recycler) {
        this._Recycler = recycler;
    }
}
