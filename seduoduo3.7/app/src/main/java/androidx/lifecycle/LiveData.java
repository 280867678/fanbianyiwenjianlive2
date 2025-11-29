package androidx.lifecycle;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.arch.core.internal.SafeIterableMap;
import androidx.lifecycle.Lifecycle;

/* loaded from: classes.dex */
public abstract class LiveData<T> {

    /* renamed from: a */
    public static final Object f4630a = new Object();

    /* renamed from: e */
    public boolean f4634e;

    /* renamed from: i */
    public boolean f4638i;

    /* renamed from: j */
    public boolean f4639j;

    /* renamed from: b */
    public final Object f4631b = new Object();

    /* renamed from: c */
    public SafeIterableMap<Observer<? super T>, LiveData<T>.ObserverWrapper> f4632c = new SafeIterableMap<>();

    /* renamed from: d */
    public int f4633d = 0;

    /* renamed from: g */
    public volatile Object f4636g = f4630a;

    /* renamed from: k */
    public final Runnable f4640k = new Runnable() { // from class: androidx.lifecycle.LiveData.1
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (LiveData.this.f4631b) {
                obj = LiveData.this.f4636g;
                LiveData.this.f4636g = LiveData.f4630a;
            }
            LiveData.this.mo38162b((LiveData) obj);
        }
    };

    /* renamed from: f */
    public volatile Object f4635f = f4630a;

    /* renamed from: h */
    public int f4637h = -1;

    /* loaded from: classes.dex */
    private class AlwaysActiveObserver extends LiveData<T>.ObserverWrapper {
        public AlwaysActiveObserver(Observer<? super T> observer) {
            super(observer);
        }

        @Override // androidx.lifecycle.LiveData.ObserverWrapper
        /* renamed from: b */
        public boolean mo38210b() {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public abstract class ObserverWrapper {

        /* renamed from: a */
        public final Observer<? super T> f4642a;

        /* renamed from: b */
        public boolean f4643b;

        /* renamed from: c */
        public int f4644c = -1;

        public ObserverWrapper(Observer<? super T> observer) {
            this.f4642a = observer;
        }

        /* renamed from: a */
        public void mo38213a() {
        }

        /* renamed from: a */
        public void m38211a(boolean z) {
            if (z != this.f4643b) {
                this.f4643b = z;
                LiveData.this.m38221a(this.f4643b ? 1 : -1);
                if (this.f4643b) {
                    LiveData.this.m38215b(this);
                }
            }
        }

        /* renamed from: a */
        public boolean mo38212a(LifecycleOwner lifecycleOwner) {
            return false;
        }

        /* renamed from: b */
        public abstract boolean mo38210b();
    }

    /* renamed from: a */
    public final void m38219a(LiveData<T>.ObserverWrapper observerWrapper) {
        if (observerWrapper.f4643b) {
            if (!observerWrapper.mo38210b()) {
                observerWrapper.m38211a(false);
                return;
            }
            int i = observerWrapper.f4644c;
            int i2 = this.f4637h;
            if (i < i2) {
                observerWrapper.f4644c = i2;
                observerWrapper.f4642a.mo38158a((Object) this.f4635f);
            }
        }
    }

    /* renamed from: b */
    public void m38215b(@Nullable LiveData<T>.ObserverWrapper observerWrapper) {
        if (this.f4638i) {
            this.f4639j = true;
            return;
        }
        this.f4638i = true;
        do {
            this.f4639j = false;
            if (observerWrapper == null) {
                SafeIterableMap<Observer<? super T>, LiveData<T>.ObserverWrapper>.IteratorWithAdditions e = this.f4632c.m41554e();
                while (e.hasNext()) {
                    m38219a((ObserverWrapper) ((ObserverWrapper) e.next().getValue()));
                    if (this.f4639j) {
                        break;
                    }
                }
            } else {
                m38219a((ObserverWrapper) observerWrapper);
                observerWrapper = null;
            }
        } while (this.f4639j);
        this.f4638i = false;
    }

    /* renamed from: c */
    public boolean m38214c() {
        return this.f4633d > 0;
    }

    /* renamed from: d */
    public void mo36842d() {
    }

    /* renamed from: e */
    public void mo36841e() {
    }

    /* loaded from: classes.dex */
    class LifecycleBoundObserver extends LiveData<T>.ObserverWrapper implements LifecycleEventObserver {
        @NonNull

        /* renamed from: d */
        public final LifecycleOwner f4641d;

        public LifecycleBoundObserver(@NonNull LifecycleOwner lifecycleOwner, Observer<? super T> observer) {
            super(observer);
            this.f4641d = lifecycleOwner;
        }

        @Override // androidx.lifecycle.LifecycleEventObserver
        /* renamed from: a */
        public void mo36196a(@NonNull LifecycleOwner lifecycleOwner, @NonNull Lifecycle.Event event) {
            Lifecycle.State a = this.f4641d.getLifecycle().mo38246a();
            if (a == Lifecycle.State.DESTROYED) {
                LiveData.this.mo38163b((Observer) this.f4642a);
                return;
            }
            for (Lifecycle.State state = null; state != a; state = a) {
                m38211a(mo38210b());
                a = this.f4641d.getLifecycle().mo38246a();
            }
        }

        @Override // androidx.lifecycle.LiveData.ObserverWrapper
        /* renamed from: b */
        public boolean mo38210b() {
            return this.f4641d.getLifecycle().mo38246a().m38247a(Lifecycle.State.STARTED);
        }

        @Override // androidx.lifecycle.LiveData.ObserverWrapper
        /* renamed from: a */
        public boolean mo38212a(LifecycleOwner lifecycleOwner) {
            return this.f4641d == lifecycleOwner;
        }

        @Override // androidx.lifecycle.LiveData.ObserverWrapper
        /* renamed from: a */
        public void mo38213a() {
            this.f4641d.getLifecycle().mo38237b(this);
        }
    }

    @MainThread
    /* renamed from: a */
    public void m38220a(@NonNull LifecycleOwner lifecycleOwner, @NonNull Observer<? super T> observer) {
        m38217a("observe");
        if (lifecycleOwner.getLifecycle().mo38246a() != Lifecycle.State.DESTROYED) {
            LifecycleBoundObserver lifecycleBoundObserver = new LifecycleBoundObserver(lifecycleOwner, observer);
            LiveData<T>.ObserverWrapper b = this.f4632c.mo41555b(observer, lifecycleBoundObserver);
            if (b != null && !b.mo38212a(lifecycleOwner)) {
                throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
            } else if (b == null) {
                lifecycleOwner.getLifecycle().mo38242a(lifecycleBoundObserver);
            }
        }
    }

    @MainThread
    /* renamed from: b */
    public void mo38163b(@NonNull Observer<? super T> observer) {
        m38217a("removeObserver");
        LiveData<T>.ObserverWrapper remove = this.f4632c.remove(observer);
        if (remove != null) {
            remove.mo38213a();
            remove.m38211a(false);
        }
    }

    @MainThread
    /* renamed from: a */
    public void m38218a(@NonNull Observer<? super T> observer) {
        m38217a("observeForever");
        AlwaysActiveObserver alwaysActiveObserver = new AlwaysActiveObserver(observer);
        LiveData<T>.ObserverWrapper b = this.f4632c.mo41555b(observer, alwaysActiveObserver);
        if (b instanceof LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        } else if (b == null) {
            alwaysActiveObserver.m38211a(true);
        }
    }

    @MainThread
    /* renamed from: b */
    public void mo38162b(T t) {
        m38217a("setValue");
        this.f4637h++;
        this.f4635f = t;
        m38215b((ObserverWrapper) null);
    }

    /* renamed from: a */
    public void mo38205a(T t) {
        boolean z;
        synchronized (this.f4631b) {
            z = this.f4636g == f4630a;
            this.f4636g = t;
        }
        if (z) {
            ArchTaskExecutor.m41565c().mo41560c(this.f4640k);
        }
    }

    /* renamed from: b */
    public int m38216b() {
        return this.f4637h;
    }

    @Nullable
    /* renamed from: a */
    public T m38222a() {
        T t = (T) this.f4635f;
        if (t != f4630a) {
            return t;
        }
        return null;
    }

    @MainThread
    /* renamed from: a */
    public void m38221a(int i) {
        int i2 = this.f4633d;
        this.f4633d = i + i2;
        if (!this.f4634e) {
            this.f4634e = true;
            while (true) {
                try {
                    if (i2 != this.f4633d) {
                        boolean z = i2 == 0 && this.f4633d > 0;
                        boolean z2 = i2 > 0 && this.f4633d == 0;
                        int i3 = this.f4633d;
                        if (z) {
                            mo36842d();
                        } else if (z2) {
                            mo36841e();
                        }
                        i2 = i3;
                    } else {
                        return;
                    }
                } finally {
                    this.f4634e = false;
                }
            }
        }
    }

    /* renamed from: a */
    public static void m38217a(String str) {
        if (!ArchTaskExecutor.m41565c().mo41563a()) {
            throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
        }
    }
}
