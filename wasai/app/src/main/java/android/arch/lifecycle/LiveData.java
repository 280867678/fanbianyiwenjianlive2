package android.arch.lifecycle;

import android.arch.lifecycle.Lifecycle;
import android.arch.p005a.p006a.ArchTaskExecutor;
import android.arch.p005a.p007b.SafeIterableMap;

/* loaded from: classes.dex */
public abstract class LiveData<T> {

    /* renamed from: b */
    private static final Object f29b = new Object();

    /* renamed from: e */
    private volatile Object f33e;

    /* renamed from: f */
    private volatile Object f34f;

    /* renamed from: h */
    private boolean f36h;

    /* renamed from: i */
    private boolean f37i;

    /* renamed from: a */
    private final Object f30a = new Object();

    /* renamed from: c */
    private SafeIterableMap<Observer<T>, LiveData<T>.AbstractC0011a> f31c = new SafeIterableMap<>();

    /* renamed from: d */
    private int f32d = 0;

    /* renamed from: g */
    private int f35g = -1;

    /* renamed from: j */
    private final Runnable f38j = new Runnable() { // from class: android.arch.lifecycle.LiveData.1
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (LiveData.this.f30a) {
                obj = LiveData.this.f34f;
                LiveData.this.f34f = LiveData.f29b;
            }
            LiveData.this.mo24871b((LiveData) obj);
        }
    };

    /* renamed from: b */
    protected void mo24872b() {
    }

    /* renamed from: c */
    protected void mo24870c() {
    }

    public LiveData() {
        Object obj = f29b;
        this.f33e = obj;
        this.f34f = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private void m26254a(LiveData<T>.AbstractC0011a aVar) {
        if (aVar.f43d) {
            if (!aVar.mo26242a()) {
                aVar.m26240a(false);
                return;
            }
            int i = aVar.f44e;
            int i2 = this.f35g;
            if (i < i2) {
                aVar.f44e = i2;
                aVar.f42c.mo24866a(this.f33e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m26247b(LiveData<T>.AbstractC0011a aVar) {
        if (this.f36h) {
            this.f37i = true;
            return;
        }
        this.f36h = true;
        do {
            this.f37i = false;
            if (aVar == null) {
                SafeIterableMap<Observer<T>, LiveData<T>.AbstractC0011a>.C0006d c = this.f31c.m26270c();
                while (c.hasNext()) {
                    m26254a((AbstractC0011a) ((AbstractC0011a) c.next().getValue()));
                    if (this.f37i) {
                        break;
                    }
                }
            } else {
                m26254a((AbstractC0011a) aVar);
                aVar = null;
            }
        } while (this.f37i);
        this.f36h = false;
    }

    /* renamed from: a */
    public void m26249a(LifecycleOwner eVar, Observer<T> kVar) {
        if (eVar.getLifecycle().mo26219a() != Lifecycle.EnumC0016b.DESTROYED) {
            LifecycleBoundObserver lifecycleBoundObserver = new LifecycleBoundObserver(eVar, kVar);
            LiveData<T>.AbstractC0011a a = this.f31c.mo26274a(kVar, lifecycleBoundObserver);
            if (a != null && !a.mo26241a(eVar)) {
                throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
            } else if (a == null) {
                eVar.getLifecycle().mo26215a(lifecycleBoundObserver);
            }
        }
    }

    /* renamed from: a */
    public void mo24875a(Observer<T> kVar) {
        m26248a("removeObserver");
        LiveData<T>.AbstractC0011a b = this.f31c.mo26272b(kVar);
        if (b != null) {
            b.mo26239b();
            b.m26240a(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo26193a(T t) {
        boolean z;
        synchronized (this.f30a) {
            z = this.f34f == f29b;
            this.f34f = t;
        }
        if (z) {
            ArchTaskExecutor.m26283a().mo26280b(this.f38j);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void mo24871b(T t) {
        m26248a("setValue");
        this.f35g++;
        this.f33e = t;
        m26247b((AbstractC0011a) null);
    }

    /* renamed from: a */
    public T m26255a() {
        T t = (T) this.f33e;
        if (t != f29b) {
            return t;
        }
        return null;
    }

    /* renamed from: d */
    public boolean m26244d() {
        return this.f32d > 0;
    }

    /* loaded from: classes.dex */
    class LifecycleBoundObserver extends LiveData<T>.AbstractC0011a implements GenericLifecycleObserver {

        /* renamed from: a */
        final LifecycleOwner f40a;

        LifecycleBoundObserver(LifecycleOwner eVar, Observer<T> kVar) {
            super(kVar);
            this.f40a = eVar;
        }

        @Override // android.arch.lifecycle.LiveData.AbstractC0011a
        /* renamed from: a */
        boolean mo26242a() {
            return this.f40a.getLifecycle().mo26219a().m26220a(Lifecycle.EnumC0016b.STARTED);
        }

        @Override // android.arch.lifecycle.GenericLifecycleObserver
        /* renamed from: a */
        public void mo26230a(LifecycleOwner eVar, Lifecycle.EnumC0015a aVar) {
            if (this.f40a.getLifecycle().mo26219a() == Lifecycle.EnumC0016b.DESTROYED) {
                LiveData.this.mo24875a((Observer) this.f42c);
            } else {
                m26240a(mo26242a());
            }
        }

        @Override // android.arch.lifecycle.LiveData.AbstractC0011a
        /* renamed from: a */
        boolean mo26241a(LifecycleOwner eVar) {
            return this.f40a == eVar;
        }

        @Override // android.arch.lifecycle.LiveData.AbstractC0011a
        /* renamed from: b */
        void mo26239b() {
            this.f40a.getLifecycle().mo26210b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.arch.lifecycle.LiveData$a */
    /* loaded from: classes.dex */
    public abstract class AbstractC0011a {

        /* renamed from: c */
        final Observer<T> f42c;

        /* renamed from: d */
        boolean f43d;

        /* renamed from: e */
        int f44e = -1;

        /* renamed from: a */
        abstract boolean mo26242a();

        /* renamed from: a */
        boolean mo26241a(LifecycleOwner eVar) {
            return false;
        }

        /* renamed from: b */
        void mo26239b() {
        }

        AbstractC0011a(Observer<T> kVar) {
            this.f42c = kVar;
        }

        /* renamed from: a */
        void m26240a(boolean z) {
            if (z != this.f43d) {
                this.f43d = z;
                int i = 1;
                boolean z2 = LiveData.this.f32d == 0;
                LiveData liveData = LiveData.this;
                int i2 = liveData.f32d;
                if (!this.f43d) {
                    i = -1;
                }
                liveData.f32d = i2 + i;
                if (z2 && this.f43d) {
                    LiveData.this.mo24872b();
                }
                if (LiveData.this.f32d == 0 && !this.f43d) {
                    LiveData.this.mo24870c();
                }
                if (this.f43d) {
                    LiveData.this.m26247b(this);
                }
            }
        }
    }

    /* renamed from: a */
    private static void m26248a(String str) {
        if (!ArchTaskExecutor.m26283a().mo26281b()) {
            throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
        }
    }
}
