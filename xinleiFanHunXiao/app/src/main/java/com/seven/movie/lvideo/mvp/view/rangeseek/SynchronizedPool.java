package com.seven.movie.lvideo.mvp.view.rangeseek;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes14.dex */
public class SynchronizedPool<T> implements Recycler<T>, Releasable {
    private final Allocator<T> mAllocator;
    private final ArrayList<T> mCache;
    private int mLimit;
    private final OnBufferAvailableListener onBufferAvailableListener;

    /* loaded from: classes13.dex */
    public interface OnBufferAvailableListener {
        void onBufferAvailable(SynchronizedPool<?> synchronizedPool);
    }

    public SynchronizedPool(Allocator<T> allocator, OnBufferAvailableListener onBufferAvailableListener, int i) {
        this.mCache = new ArrayList<>();
        this.mAllocator = allocator;
        this.onBufferAvailableListener = onBufferAvailableListener;
        this.mLimit = i;
    }

    public SynchronizedPool(Allocator<T> allocator) {
        this(allocator, null, -1);
    }

    public Allocator<T> getAllocator() {
        return this.mAllocator;
    }

    public synchronized T allocate() {
        if (!this.mCache.isEmpty()) {
            return this.mAllocator.allocate(this, this.mCache.remove(this.mCache.size() - 1));
        } else if (this.mLimit == 0) {
            return null;
        } else {
            if (this.mLimit > 0) {
                this.mLimit--;
            }
            return this.mAllocator.allocate(this, null);
        }
    }

    @Override // com.seven.movie.lvideo.mvp.view.rangeseek.Recycler
    public void recycle(T t) {
        boolean z;
        OnBufferAvailableListener onBufferAvailableListener;
        synchronized (this) {
            z = this.mLimit == 0 && this.mCache.isEmpty();
            this.mCache.add(t);
        }
        if (z && (onBufferAvailableListener = this.onBufferAvailableListener) != null) {
            onBufferAvailableListener.onBufferAvailable(this);
        }
    }

    @Override // com.seven.movie.lvideo.mvp.view.rangeseek.Releasable
    public synchronized void release() {
        Iterator<T> it2 = this.mCache.iterator();
        while (it2.hasNext()) {
            this.mAllocator.release(it2.next());
        }
    }
}
