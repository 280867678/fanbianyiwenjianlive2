package android.arch.lifecycle;

import android.arch.lifecycle.Lifecycle;
import android.arch.p001a.p002a.C0002a;
import android.arch.p001a.p003b.C0008b;
import android.support.annotation.AbstractC0205ac;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public abstract class LiveData<T> {
    private static final Object NOT_SET = new Object();
    static final int START_VERSION = -1;
    private volatile Object mData;
    private boolean mDispatchInvalidated;
    private boolean mDispatchingValue;
    private volatile Object mPendingData;
    private final Object mDataLock = new Object();
    private C0008b<AbstractC0044l<T>, LiveData<T>.AbstractC0020b> mObservers = new C0008b<>();
    private int mActiveCount = 0;
    private int mVersion = -1;
    private final Runnable mPostValueRunnable = new Runnable() { // from class: android.arch.lifecycle.LiveData.1
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (LiveData.this.mDataLock) {
                obj = LiveData.this.mPendingData;
                LiveData.this.mPendingData = LiveData.NOT_SET;
            }
            LiveData.this.setValue(obj);
        }
    };

    /* JADX INFO: Access modifiers changed from: protected */
    public void onActive() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onInactive() {
    }

    public LiveData() {
        Object obj = NOT_SET;
        this.mData = obj;
        this.mPendingData = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void considerNotify(LiveData<T>.AbstractC0020b bVar) {
        if (bVar.f51d) {
            if (!bVar.mo72559a()) {
                bVar.m72557a(false);
                return;
            }
            int i = bVar.f52e;
            int i2 = this.mVersion;
            if (i < i2) {
                bVar.f52e = i2;
                bVar.f50c.onChanged(this.mData);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchingValue(@AbstractC0209ag LiveData<T>.AbstractC0020b bVar) {
        if (this.mDispatchingValue) {
            this.mDispatchInvalidated = true;
            return;
        }
        this.mDispatchingValue = true;
        do {
            this.mDispatchInvalidated = false;
            if (bVar == null) {
                C0008b<AbstractC0044l<T>, LiveData<T>.AbstractC0020b>.C0013d c = this.mObservers.m72576c();
                while (c.hasNext()) {
                    considerNotify((AbstractC0020b) c.next().getValue());
                    if (this.mDispatchInvalidated) {
                        break;
                    }
                }
            } else {
                considerNotify(bVar);
                bVar = null;
            }
        } while (this.mDispatchInvalidated);
        this.mDispatchingValue = false;
    }

    @AbstractC0205ac
    public void observe(@AbstractC0208af AbstractC0034e eVar, @AbstractC0208af AbstractC0044l<T> lVar) {
        if (eVar.getLifecycle().mo72528a() != Lifecycle.State.DESTROYED) {
            LifecycleBoundObserver lifecycleBoundObserver = new LifecycleBoundObserver(eVar, lVar);
            LiveData<T>.AbstractC0020b a = this.mObservers.mo72580a(lVar, lifecycleBoundObserver);
            if (a != null && !a.mo72558a(eVar)) {
                throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
            } else if (a == null) {
                eVar.getLifecycle().mo72524a(lifecycleBoundObserver);
            }
        }
    }

    @AbstractC0205ac
    public void observeForever(@AbstractC0208af AbstractC0044l<T> lVar) {
        C0019a aVar = new C0019a(lVar);
        LiveData<T>.AbstractC0020b a = this.mObservers.mo72580a(lVar, aVar);
        if (a != null && (a instanceof LifecycleBoundObserver)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        } else if (a == null) {
            aVar.m72557a(true);
        }
    }

    @AbstractC0205ac
    public void removeObserver(@AbstractC0208af AbstractC0044l<T> lVar) {
        assertMainThread("removeObserver");
        LiveData<T>.AbstractC0020b b = this.mObservers.mo72578b(lVar);
        if (b != null) {
            b.mo72556b();
            b.m72557a(false);
        }
    }

    @AbstractC0205ac
    public void removeObservers(@AbstractC0208af AbstractC0034e eVar) {
        assertMainThread("removeObservers");
        Iterator<Map.Entry<AbstractC0044l<T>, LiveData<T>.AbstractC0020b>> it2 = this.mObservers.iterator();
        while (it2.hasNext()) {
            Map.Entry<AbstractC0044l<T>, LiveData<T>.AbstractC0020b> next = it2.next();
            if (next.getValue().mo72558a(eVar)) {
                removeObserver(next.getKey());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void postValue(T t) {
        boolean z;
        synchronized (this.mDataLock) {
            z = this.mPendingData == NOT_SET;
            this.mPendingData = t;
        }
        if (z) {
            C0002a.m72593a().mo72588b(this.mPostValueRunnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @AbstractC0205ac
    public void setValue(T t) {
        assertMainThread("setValue");
        this.mVersion++;
        this.mData = t;
        dispatchingValue(null);
    }

    @AbstractC0209ag
    public T getValue() {
        T t = (T) this.mData;
        if (t != NOT_SET) {
            return t;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getVersion() {
        return this.mVersion;
    }

    public boolean hasObservers() {
        return this.mObservers.m72583a() > 0;
    }

    public boolean hasActiveObservers() {
        return this.mActiveCount > 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class LifecycleBoundObserver extends LiveData<T>.AbstractC0020b implements GenericLifecycleObserver {
        @AbstractC0208af

        /* renamed from: a */
        final AbstractC0034e f47a;

        LifecycleBoundObserver(AbstractC0034e eVar, @AbstractC0208af AbstractC0044l<T> lVar) {
            super(lVar);
            this.f47a = eVar;
        }

        @Override // android.arch.lifecycle.LiveData.AbstractC0020b
        /* renamed from: a */
        boolean mo72559a() {
            return this.f47a.getLifecycle().mo72528a().isAtLeast(Lifecycle.State.STARTED);
        }

        @Override // android.arch.lifecycle.GenericLifecycleObserver
        /* renamed from: a */
        public void mo72545a(AbstractC0034e eVar, Lifecycle.Event event) {
            if (this.f47a.getLifecycle().mo72528a() == Lifecycle.State.DESTROYED) {
                LiveData.this.removeObserver(this.f50c);
            } else {
                m72557a(mo72559a());
            }
        }

        @Override // android.arch.lifecycle.LiveData.AbstractC0020b
        /* renamed from: a */
        boolean mo72558a(AbstractC0034e eVar) {
            return this.f47a == eVar;
        }

        @Override // android.arch.lifecycle.LiveData.AbstractC0020b
        /* renamed from: b */
        void mo72556b() {
            this.f47a.getLifecycle().mo72519b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.arch.lifecycle.LiveData$b */
    /* loaded from: classes3.dex */
    public abstract class AbstractC0020b {

        /* renamed from: c */
        final AbstractC0044l<T> f50c;

        /* renamed from: d */
        boolean f51d;

        /* renamed from: e */
        int f52e = -1;

        /* renamed from: a */
        abstract boolean mo72559a();

        /* renamed from: a */
        boolean mo72558a(AbstractC0034e eVar) {
            return false;
        }

        /* renamed from: b */
        void mo72556b() {
        }

        AbstractC0020b(AbstractC0044l<T> lVar) {
            this.f50c = lVar;
        }

        /* renamed from: a */
        void m72557a(boolean z) {
            if (z != this.f51d) {
                this.f51d = z;
                int i = 1;
                boolean z2 = LiveData.this.mActiveCount == 0;
                LiveData liveData = LiveData.this;
                int i2 = liveData.mActiveCount;
                if (!this.f51d) {
                    i = -1;
                }
                liveData.mActiveCount = i2 + i;
                if (z2 && this.f51d) {
                    LiveData.this.onActive();
                }
                if (LiveData.this.mActiveCount == 0 && !this.f51d) {
                    LiveData.this.onInactive();
                }
                if (this.f51d) {
                    LiveData.this.dispatchingValue(this);
                }
            }
        }
    }

    /* renamed from: android.arch.lifecycle.LiveData$a */
    /* loaded from: classes3.dex */
    private class C0019a extends LiveData<T>.AbstractC0020b {
        @Override // android.arch.lifecycle.LiveData.AbstractC0020b
        /* renamed from: a */
        boolean mo72559a() {
            return true;
        }

        C0019a(AbstractC0044l<T> lVar) {
            super(lVar);
        }
    }

    private static void assertMainThread(String str) {
        if (!C0002a.m72593a().mo72586d()) {
            throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
        }
    }
}
