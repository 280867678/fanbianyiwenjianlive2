package com.seven.movie.lvideo.mvp.view.rangeseek;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes14.dex */
public abstract class AtomicRefCounted implements Releasable {
    private final AtomicInteger _RefCount = new AtomicInteger();

    protected abstract void onLastRef();

    public AtomicRefCounted() {
        this._RefCount.set(1);
    }

    public void reset() {
        Assert.assertEquals(0, this._RefCount.get());
        this._RefCount.set(1);
    }

    public final void ref() {
        Assert.assertGreaterThan(this._RefCount.incrementAndGet(), 1);
    }

    @Override // com.seven.movie.lvideo.mvp.view.rangeseek.Releasable
    public final void release() {
        int decrementAndGet = this._RefCount.decrementAndGet();
        if (decrementAndGet == 0) {
            onLastRef();
        } else {
            Assert.assertGreaterThan(decrementAndGet, 0);
        }
    }
}
