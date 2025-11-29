package p477jc.glide.util.pool;

import android.support.annotation.AbstractC0208af;
import android.support.p019v4.util.Pools;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* renamed from: jc.glide.util.pool.FactoryPools */
/* loaded from: classes.dex */
public final class FactoryPools {
    private static final int DEFAULT_POOL_SIZE = 20;
    private static final Resetter<Object> EMPTY_RESETTER = new Resetter<Object>() { // from class: jc.glide.util.pool.FactoryPools.1
        @Override // p477jc.glide.util.pool.FactoryPools.Resetter
        public void reset(@AbstractC0208af Object obj) {
        }
    };
    private static final String TAG = "FactoryPools";

    /* renamed from: jc.glide.util.pool.FactoryPools$Factory */
    /* loaded from: classes.dex */
    public interface Factory<T> {
        T create();
    }

    /* renamed from: jc.glide.util.pool.FactoryPools$Poolable */
    /* loaded from: classes.dex */
    public interface Poolable {
        @AbstractC0208af
        StateVerifier getVerifier();
    }

    /* renamed from: jc.glide.util.pool.FactoryPools$Resetter */
    /* loaded from: classes.dex */
    public interface Resetter<T> {
        void reset(@AbstractC0208af T t);
    }

    private FactoryPools() {
    }

    @AbstractC0208af
    public static <T extends Poolable> Pools.Pool<T> simple(int i, @AbstractC0208af Factory<T> factory) {
        return build(new Pools.SimplePool(i), factory);
    }

    @AbstractC0208af
    public static <T extends Poolable> Pools.Pool<T> threadSafe(int i, @AbstractC0208af Factory<T> factory) {
        return build(new Pools.SynchronizedPool(i), factory);
    }

    @AbstractC0208af
    public static <T> Pools.Pool<List<T>> threadSafeList() {
        return threadSafeList(20);
    }

    @AbstractC0208af
    public static <T> Pools.Pool<List<T>> threadSafeList(int i) {
        return build(new Pools.SynchronizedPool(i), new Factory<List<T>>() { // from class: jc.glide.util.pool.FactoryPools.2
            @Override // p477jc.glide.util.pool.FactoryPools.Factory
            @AbstractC0208af
            public List<T> create() {
                return new ArrayList();
            }
        }, new Resetter<List<T>>() { // from class: jc.glide.util.pool.FactoryPools.3
            public void reset(@AbstractC0208af List<T> list) {
                list.clear();
            }
        });
    }

    @AbstractC0208af
    private static <T extends Poolable> Pools.Pool<T> build(@AbstractC0208af Pools.Pool<T> pool, @AbstractC0208af Factory<T> factory) {
        return build(pool, factory, emptyResetter());
    }

    @AbstractC0208af
    private static <T> Pools.Pool<T> build(@AbstractC0208af Pools.Pool<T> pool, @AbstractC0208af Factory<T> factory, @AbstractC0208af Resetter<T> resetter) {
        return new FactoryPool(pool, factory, resetter);
    }

    @AbstractC0208af
    private static <T> Resetter<T> emptyResetter() {
        return (Resetter<T>) EMPTY_RESETTER;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: jc.glide.util.pool.FactoryPools$FactoryPool */
    /* loaded from: classes.dex */
    public static final class FactoryPool<T> implements Pools.Pool<T> {
        private final Factory<T> factory;
        private final Pools.Pool<T> pool;
        private final Resetter<T> resetter;

        FactoryPool(@AbstractC0208af Pools.Pool<T> pool, @AbstractC0208af Factory<T> factory, @AbstractC0208af Resetter<T> resetter) {
            this.pool = pool;
            this.factory = factory;
            this.resetter = resetter;
        }

        @Override // android.support.p019v4.util.Pools.Pool
        public T acquire() {
            T acquire = this.pool.acquire();
            if (acquire == null) {
                acquire = this.factory.create();
                if (Log.isLoggable(FactoryPools.TAG, 2)) {
                    Log.v(FactoryPools.TAG, "Created new " + acquire.getClass());
                }
            }
            if (acquire instanceof Poolable) {
                ((Poolable) acquire).getVerifier().setRecycled(false);
            }
            return acquire;
        }

        @Override // android.support.p019v4.util.Pools.Pool
        public boolean release(@AbstractC0208af T t) {
            if (t instanceof Poolable) {
                ((Poolable) t).getVerifier().setRecycled(true);
            }
            this.resetter.reset(t);
            return this.pool.release(t);
        }
    }
}
