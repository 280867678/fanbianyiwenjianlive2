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
    static final int f6948c = -1;

    /* renamed from: d */
    static final Object f6949d = new Object();

    /* renamed from: a */
    private SafeIterableMap<Observer<? super T>, LiveData<T>.AbstractC0804b> f6950a;

    /* renamed from: b */
    final Object f6951b;

    /* renamed from: e */
    int f6952e;

    /* renamed from: f */
    volatile Object f6953f;

    /* renamed from: g */
    private volatile Object f6954g;

    /* renamed from: h */
    private int f6955h;

    /* renamed from: i */
    private boolean f6956i;

    /* renamed from: j */
    private boolean f6957j;

    /* renamed from: k */
    private final Runnable f6958k;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo35868a() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public void mo35866d() {
    }

    public LiveData(T t) {
        this.f6951b = new Object();
        this.f6950a = new SafeIterableMap<>();
        this.f6952e = 0;
        this.f6953f = f6949d;
        this.f6958k = new Runnable() { // from class: androidx.lifecycle.LiveData.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                Object obj;
                synchronized (LiveData.this.f6951b) {
                    obj = LiveData.this.f6953f;
                    LiveData.this.f6953f = LiveData.f6949d;
                }
                LiveData.this.mo37086b((LiveData) obj);
            }
        };
        this.f6954g = t;
        this.f6955h = 0;
    }

    public LiveData() {
        this.f6951b = new Object();
        this.f6950a = new SafeIterableMap<>();
        this.f6952e = 0;
        this.f6953f = f6949d;
        this.f6958k = new Runnable() { // from class: androidx.lifecycle.LiveData.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                Object obj;
                synchronized (LiveData.this.f6951b) {
                    obj = LiveData.this.f6953f;
                    LiveData.this.f6953f = LiveData.f6949d;
                }
                LiveData.this.mo37086b((LiveData) obj);
            }
        };
        this.f6954g = f6949d;
        this.f6955h = -1;
    }

    /* renamed from: b */
    private void m37193b(LiveData<T>.AbstractC0804b bVar) {
        if (bVar.f6964d) {
            if (!bVar.mo37189a()) {
                bVar.m37187a(false);
                return;
            }
            int i = bVar.f6965e;
            int i2 = this.f6955h;
            if (i < i2) {
                bVar.f6965e = i2;
                bVar.f6963c.mo8377a((Object) this.f6954g);
            }
        }
    }

    /* renamed from: a */
    void m37199a(@Nullable LiveData<T>.AbstractC0804b bVar) {
        if (this.f6956i) {
            this.f6957j = true;
            return;
        }
        this.f6956i = true;
        do {
            this.f6957j = false;
            if (bVar == null) {
                SafeIterableMap<Observer<? super T>, LiveData<T>.AbstractC0804b>.C0047d c = this.f6950a.m43860c();
                while (c.hasNext()) {
                    m37193b((AbstractC0804b) ((AbstractC0804b) c.next().getValue()));
                    if (this.f6957j) {
                        break;
                    }
                }
            } else {
                m37193b((AbstractC0804b) bVar);
                bVar = null;
            }
        } while (this.f6957j);
        this.f6956i = false;
    }

    @MainThread
    /* renamed from: a */
    public void m37197a(@NonNull LifecycleOwner iVar, @NonNull Observer<? super T> pVar) {
        m37195a("observe");
        if (iVar.getLifecycle().mo37159a() != Lifecycle.State.DESTROYED) {
            LifecycleBoundObserver lifecycleBoundObserver = new LifecycleBoundObserver(iVar, pVar);
            LiveData<T>.AbstractC0804b a = this.f6950a.mo43864a(pVar, lifecycleBoundObserver);
            if (a != null && !a.mo37188a(iVar)) {
                throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
            } else if (a == null) {
                iVar.getLifecycle().mo37155a(lifecycleBoundObserver);
            }
        }
    }

    @MainThread
    /* renamed from: a */
    public void m37196a(@NonNull Observer<? super T> pVar) {
        m37195a("observeForever");
        C0803a aVar = new C0803a(pVar);
        LiveData<T>.AbstractC0804b a = this.f6950a.mo43864a(pVar, aVar);
        if (a instanceof LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        } else if (a == null) {
            aVar.m37187a(true);
        }
    }

    @MainThread
    /* renamed from: b */
    public void mo37087b(@NonNull Observer<? super T> pVar) {
        m37195a("removeObserver");
        LiveData<T>.AbstractC0804b b = this.f6950a.mo43862b(pVar);
        if (b != null) {
            b.mo37186b();
            b.m37187a(false);
        }
    }

    @MainThread
    /* renamed from: a */
    public void m37198a(@NonNull LifecycleOwner iVar) {
        m37195a("removeObservers");
        Iterator<Map.Entry<Observer<? super T>, LiveData<T>.AbstractC0804b>> it = this.f6950a.iterator();
        while (it.hasNext()) {
            Map.Entry<Observer<? super T>, LiveData<T>.AbstractC0804b> next = it.next();
            if (next.getValue().mo37188a(iVar)) {
                mo37087b((Observer) next.getKey());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo37125a(T t) {
        boolean z;
        synchronized (this.f6951b) {
            z = this.f6953f == f6949d;
            this.f6953f = t;
        }
        if (z) {
            ArchTaskExecutor.m43877a().mo43871b(this.f6958k);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @MainThread
    /* renamed from: b */
    public void mo37086b(T t) {
        m37195a("setValue");
        this.f6955h++;
        this.f6954g = t;
        m37199a((AbstractC0804b) null);
    }

    @Nullable
    /* renamed from: b */
    public T m37194b() {
        T t = (T) this.f6954g;
        if (t != f6949d) {
            return t;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m37192c() {
        return this.f6955h;
    }

    /* renamed from: e */
    public boolean m37191e() {
        return this.f6950a.m43866a() > 0;
    }

    /* renamed from: f */
    public boolean m37190f() {
        return this.f6952e > 0;
    }

    /* loaded from: classes.dex */
    class LifecycleBoundObserver extends LiveData<T>.AbstractC0804b implements LifecycleEventObserver {
        @NonNull

        /* renamed from: a */
        final LifecycleOwner f6960a;

        LifecycleBoundObserver(LifecycleOwner iVar, @NonNull Observer<? super T> pVar) {
            super(pVar);
            this.f6960a = iVar;
        }

        @Override // androidx.lifecycle.LiveData.AbstractC0804b
        /* renamed from: a */
        boolean mo37189a() {
            return this.f6960a.getLifecycle().mo37159a().isAtLeast(Lifecycle.State.STARTED);
        }

        @Override // androidx.lifecycle.LifecycleEventObserver
        public void onStateChanged(LifecycleOwner iVar, Lifecycle.Event event) {
            if (this.f6960a.getLifecycle().mo37159a() == Lifecycle.State.DESTROYED) {
                LiveData.this.mo37087b((Observer) this.f6963c);
            } else {
                m37187a(mo37189a());
            }
        }

        @Override // androidx.lifecycle.LiveData.AbstractC0804b
        /* renamed from: a */
        boolean mo37188a(LifecycleOwner iVar) {
            return this.f6960a == iVar;
        }

        @Override // androidx.lifecycle.LiveData.AbstractC0804b
        /* renamed from: b */
        void mo37186b() {
            this.f6960a.getLifecycle().mo37150b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.lifecycle.LiveData$b */
    /* loaded from: classes.dex */
    public abstract class AbstractC0804b {

        /* renamed from: c */
        final Observer<? super T> f6963c;

        /* renamed from: d */
        boolean f6964d;

        /* renamed from: e */
        int f6965e = -1;

        /* renamed from: a */
        abstract boolean mo37189a();

        /* renamed from: a */
        boolean mo37188a(LifecycleOwner iVar) {
            return false;
        }

        /* renamed from: b */
        void mo37186b() {
        }

        AbstractC0804b(Observer<? super T> pVar) {
            this.f6963c = pVar;
        }

        /* renamed from: a */
        void m37187a(boolean z) {
            if (z != this.f6964d) {
                this.f6964d = z;
                int i = 1;
                boolean z2 = LiveData.this.f6952e == 0;
                LiveData liveData = LiveData.this;
                int i2 = liveData.f6952e;
                if (!this.f6964d) {
                    i = -1;
                }
                liveData.f6952e = i2 + i;
                if (z2 && this.f6964d) {
                    LiveData.this.mo35868a();
                }
                if (LiveData.this.f6952e == 0 && !this.f6964d) {
                    LiveData.this.mo35866d();
                }
                if (this.f6964d) {
                    LiveData.this.m37199a(this);
                }
            }
        }
    }

    /* renamed from: androidx.lifecycle.LiveData$a */
    /* loaded from: classes.dex */
    private class C0803a extends LiveData<T>.AbstractC0804b {
        @Override // androidx.lifecycle.LiveData.AbstractC0804b
        /* renamed from: a */
        boolean mo37189a() {
            return true;
        }

        C0803a(Observer<? super T> pVar) {
            super(pVar);
        }
    }

    /* renamed from: a */
    static void m37195a(String str) {
        if (!ArchTaskExecutor.m43877a().mo43869d()) {
            throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
        }
    }
}
