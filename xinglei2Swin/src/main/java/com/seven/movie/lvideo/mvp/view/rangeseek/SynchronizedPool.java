package com.seven.movie.lvideo.mvp.view.rangeseek;

import java.util.ArrayList;
import java.util.Iterator;

public class SynchronizedPool<T> implements Recycler<T>, Releasable {
    private final Allocator<T> mAllocator;
    private final ArrayList<T> mCache;
    private int mLimit;
    private final SynchronizedPool$OnBufferAvailableListener onBufferAvailableListener;

    public SynchronizedPool(Allocator<T> allocator, SynchronizedPool$OnBufferAvailableListener synchronizedPool$OnBufferAvailableListener, int i) {
        this.mCache = new ArrayList();
        this.mAllocator = allocator;
        this.onBufferAvailableListener = synchronizedPool$OnBufferAvailableListener;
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

    public void recycle(T t) {
        synchronized (this) {
            Object obj = (this.mLimit == 0 && this.mCache.isEmpty()) ? 1 : null;
            this.mCache.add(t);
        }
        if (obj != null) {
            t = this.onBufferAvailableListener;
            if (t != null) {
                t.onBufferAvailable(this);
            }
        }
    }

    public synchronized void release() {
        Iterator it = this.mCache.iterator();
        while (it.hasNext()) {
            this.mAllocator.release(it.next());
        }
    }
}
