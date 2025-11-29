package p477jc.glide.load.engine;

import android.support.annotation.AbstractC0208af;
import android.support.p019v4.util.Pools;
import p477jc.glide.util.Preconditions;
import p477jc.glide.util.pool.FactoryPools;
import p477jc.glide.util.pool.StateVerifier;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: jc.glide.load.engine.LockedResource */
/* loaded from: classes.dex */
public final class LockedResource<Z> implements Resource<Z>, FactoryPools.Poolable {
    private static final Pools.Pool<LockedResource<?>> POOL = FactoryPools.threadSafe(20, new FactoryPools.Factory<LockedResource<?>>() { // from class: jc.glide.load.engine.LockedResource.1
        @Override // p477jc.glide.util.pool.FactoryPools.Factory
        public LockedResource<?> create() {
            return new LockedResource<>();
        }
    });
    private boolean isLocked;
    private boolean isRecycled;
    private final StateVerifier stateVerifier = StateVerifier.newInstance();
    private Resource<Z> toWrap;

    /* JADX INFO: Access modifiers changed from: package-private */
    @AbstractC0208af
    public static <Z> LockedResource<Z> obtain(Resource<Z> resource) {
        LockedResource<Z> lockedResource = (LockedResource) Preconditions.checkNotNull(POOL.acquire());
        lockedResource.init(resource);
        return lockedResource;
    }

    LockedResource() {
    }

    private void init(Resource<Z> resource) {
        this.isRecycled = false;
        this.isLocked = true;
        this.toWrap = resource;
    }

    private void release() {
        this.toWrap = null;
        POOL.release(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void unlock() {
        this.stateVerifier.throwIfRecycled();
        if (this.isLocked) {
            this.isLocked = false;
            if (this.isRecycled) {
                recycle();
            }
        } else {
            throw new IllegalStateException("Already unlocked");
        }
    }

    @Override // p477jc.glide.load.engine.Resource
    @AbstractC0208af
    public Class<Z> getResourceClass() {
        return this.toWrap.getResourceClass();
    }

    @Override // p477jc.glide.load.engine.Resource
    @AbstractC0208af
    public Z get() {
        return this.toWrap.get();
    }

    @Override // p477jc.glide.load.engine.Resource
    public int getSize() {
        return this.toWrap.getSize();
    }

    @Override // p477jc.glide.load.engine.Resource
    public synchronized void recycle() {
        this.stateVerifier.throwIfRecycled();
        this.isRecycled = true;
        if (!this.isLocked) {
            this.toWrap.recycle();
            release();
        }
    }

    @Override // p477jc.glide.util.pool.FactoryPools.Poolable
    @AbstractC0208af
    public StateVerifier getVerifier() {
        return this.stateVerifier;
    }
}
