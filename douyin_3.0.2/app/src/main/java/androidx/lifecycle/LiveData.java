package androidx.lifecycle;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.p004a.p005a.p006a.ArchTaskExecutor;
import androidx.p004a.p005a.p007b.SafeIterableMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class LiveData<T> {

    /* renamed from: c */
    static final int f5493c = -1;

    /* renamed from: d */
    static final Object f5494d = new Object();

    /* renamed from: f */
    volatile Object f5498f;

    /* renamed from: g */
    private volatile Object f5499g;

    /* renamed from: i */
    private boolean f5501i;

    /* renamed from: j */
    private boolean f5502j;

    /* renamed from: b */
    final Object f5496b = new Object();

    /* renamed from: a */
    private SafeIterableMap<Observer<? super T>, LiveData<T>.AbstractC0669b> f5495a = new SafeIterableMap<>();

    /* renamed from: e */
    int f5497e = 0;

    /* renamed from: h */
    private int f5500h = -1;

    /* renamed from: k */
    private final Runnable f5503k = new Runnable() { // from class: androidx.lifecycle.LiveData.1
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (LiveData.this.f5496b) {
                obj = LiveData.this.f5498f;
                LiveData.this.f5498f = LiveData.f5494d;
            }
            LiveData.this.mo33388b((LiveData) obj);
        }
    };

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo30549a() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public void mo30548d() {
    }

    public LiveData() {
        Object obj = f5494d;
        this.f5499g = obj;
        this.f5498f = obj;
    }

    /* renamed from: b */
    private void m33512b(LiveData<T>.AbstractC0669b bVar) {
        if (bVar.f5509d) {
            if (!bVar.mo33508a()) {
                bVar.m33506a(false);
                return;
            }
            int i = bVar.f5510e;
            int i2 = this.f5500h;
            if (i < i2) {
                bVar.f5510e = i2;
                bVar.f5508c.mo30559a((Object) this.f5499g);
            }
        }
    }

    /* renamed from: a */
    void m33518a(@Nullable LiveData<T>.AbstractC0669b bVar) {
        if (this.f5501i) {
            this.f5502j = true;
            return;
        }
        this.f5501i = true;
        do {
            this.f5502j = false;
            if (bVar == null) {
                SafeIterableMap<Observer<? super T>, LiveData<T>.AbstractC0669b>.C0047d c = this.f5495a.m38927c();
                while (c.hasNext()) {
                    m33512b((AbstractC0669b) ((AbstractC0669b) c.next().getValue()));
                    if (this.f5502j) {
                        break;
                    }
                }
            } else {
                m33512b((AbstractC0669b) bVar);
                bVar = null;
            }
        } while (this.f5502j);
        this.f5501i = false;
    }

    @MainThread
    /* renamed from: a */
    public void m33516a(@NonNull LifecycleOwner kVar, @NonNull Observer<? super T> rVar) {
        m33514a("observe");
        if (kVar.getLifecycle().mo33478a() != Lifecycle.State.DESTROYED) {
            LifecycleBoundObserver lifecycleBoundObserver = new LifecycleBoundObserver(kVar, rVar);
            LiveData<T>.AbstractC0669b a = this.f5495a.mo38931a(rVar, lifecycleBoundObserver);
            if (a != null && !a.mo33507a(kVar)) {
                throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
            } else if (a == null) {
                kVar.getLifecycle().mo33474a(lifecycleBoundObserver);
            }
        }
    }

    @MainThread
    /* renamed from: a */
    public void m33515a(@NonNull Observer<? super T> rVar) {
        m33514a("observeForever");
        C0668a aVar = new C0668a(rVar);
        LiveData<T>.AbstractC0669b a = this.f5495a.mo38931a(rVar, aVar);
        if (a != null && (a instanceof LifecycleBoundObserver)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        } else if (a == null) {
            aVar.m33506a(true);
        }
    }

    @MainThread
    /* renamed from: b */
    public void mo33389b(@NonNull Observer<? super T> rVar) {
        m33514a("removeObserver");
        LiveData<T>.AbstractC0669b b = this.f5495a.mo38929b(rVar);
        if (b != null) {
            b.mo33505b();
            b.m33506a(false);
        }
    }

    @MainThread
    /* renamed from: a */
    public void m33517a(@NonNull LifecycleOwner kVar) {
        m33514a("removeObservers");
        Iterator<Map.Entry<Observer<? super T>, LiveData<T>.AbstractC0669b>> it = this.f5495a.iterator();
        while (it.hasNext()) {
            Map.Entry<Observer<? super T>, LiveData<T>.AbstractC0669b> next = it.next();
            if (next.getValue().mo33507a(kVar)) {
                mo33389b((Observer) next.getKey());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo33444a(T t) {
        boolean z;
        synchronized (this.f5496b) {
            z = this.f5498f == f5494d;
            this.f5498f = t;
        }
        if (z) {
            ArchTaskExecutor.m38943a().mo38938b(this.f5503k);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @MainThread
    /* renamed from: b */
    public void mo33388b(T t) {
        m33514a("setValue");
        this.f5500h++;
        this.f5499g = t;
        m33518a((AbstractC0669b) null);
    }

    @Nullable
    /* renamed from: b */
    public T m33513b() {
        T t = (T) this.f5499g;
        if (t != f5494d) {
            return t;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m33511c() {
        return this.f5500h;
    }

    /* renamed from: e */
    public boolean m33510e() {
        return this.f5495a.m38933a() > 0;
    }

    /* renamed from: f */
    public boolean m33509f() {
        return this.f5497e > 0;
    }

    /* loaded from: classes.dex */
    class LifecycleBoundObserver extends LiveData<T>.AbstractC0669b implements GenericLifecycleObserver {
        @NonNull

        /* renamed from: a */
        final LifecycleOwner f5505a;

        LifecycleBoundObserver(LifecycleOwner kVar, @NonNull Observer<? super T> rVar) {
            super(rVar);
            this.f5505a = kVar;
        }

        @Override // androidx.lifecycle.LiveData.AbstractC0669b
        /* renamed from: a */
        boolean mo33508a() {
            return this.f5505a.getLifecycle().mo33478a().isAtLeast(Lifecycle.State.STARTED);
        }

        @Override // androidx.lifecycle.LifecycleEventObserver
        /* renamed from: a */
        public void mo31869a(LifecycleOwner kVar, Lifecycle.Event event) {
            if (this.f5505a.getLifecycle().mo33478a() == Lifecycle.State.DESTROYED) {
                LiveData.this.mo33389b((Observer) this.f5508c);
            } else {
                m33506a(mo33508a());
            }
        }

        @Override // androidx.lifecycle.LiveData.AbstractC0669b
        /* renamed from: a */
        boolean mo33507a(LifecycleOwner kVar) {
            return this.f5505a == kVar;
        }

        @Override // androidx.lifecycle.LiveData.AbstractC0669b
        /* renamed from: b */
        void mo33505b() {
            this.f5505a.getLifecycle().mo33469b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.lifecycle.LiveData$b */
    /* loaded from: classes.dex */
    public abstract class AbstractC0669b {

        /* renamed from: c */
        final Observer<? super T> f5508c;

        /* renamed from: d */
        boolean f5509d;

        /* renamed from: e */
        int f5510e = -1;

        /* renamed from: a */
        abstract boolean mo33508a();

        /* renamed from: a */
        boolean mo33507a(LifecycleOwner kVar) {
            return false;
        }

        /* renamed from: b */
        void mo33505b() {
        }

        AbstractC0669b(Observer<? super T> rVar) {
            this.f5508c = rVar;
        }

        /* renamed from: a */
        void m33506a(boolean z) {
            if (z != this.f5509d) {
                this.f5509d = z;
                int i = 1;
                boolean z2 = LiveData.this.f5497e == 0;
                LiveData liveData = LiveData.this;
                int i2 = liveData.f5497e;
                if (!this.f5509d) {
                    i = -1;
                }
                liveData.f5497e = i2 + i;
                if (z2 && this.f5509d) {
                    LiveData.this.mo30549a();
                }
                if (LiveData.this.f5497e == 0 && !this.f5509d) {
                    LiveData.this.mo30548d();
                }
                if (this.f5509d) {
                    LiveData.this.m33518a(this);
                }
            }
        }
    }

    /* renamed from: androidx.lifecycle.LiveData$a */
    /* loaded from: classes.dex */
    private class C0668a extends LiveData<T>.AbstractC0669b {
        @Override // androidx.lifecycle.LiveData.AbstractC0669b
        /* renamed from: a */
        boolean mo33508a() {
            return true;
        }

        C0668a(Observer<? super T> rVar) {
            super(rVar);
        }
    }

    /* renamed from: a */
    private static void m33514a(String str) {
        if (!ArchTaskExecutor.m38943a().mo38936d()) {
            throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
        }
    }
}
