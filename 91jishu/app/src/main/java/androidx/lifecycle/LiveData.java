package androidx.lifecycle;

import androidx.lifecycle.AbstractC0618e;
import p006b.p015b.p016a.p017a.C0907a;
import p006b.p015b.p016a.p018b.C0914b;

/* loaded from: classes.dex */
public abstract class LiveData<T> {

    /* renamed from: a */
    static final Object f3294a = new Object();

    /* renamed from: e */
    private volatile Object f3298e;

    /* renamed from: f */
    volatile Object f3299f;

    /* renamed from: h */
    private boolean f3301h;

    /* renamed from: i */
    private boolean f3302i;

    /* renamed from: b */
    final Object f3295b = new Object();

    /* renamed from: c */
    private C0914b<AbstractC0631n<? super T>, LiveData<T>.AbstractC0608b> f3296c = new C0914b<>();

    /* renamed from: d */
    int f3297d = 0;

    /* renamed from: j */
    private final Runnable f3303j = new RunnableC0607a();

    /* renamed from: g */
    private int f3300g = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class LifecycleBoundObserver extends LiveData<T>.AbstractC0608b implements AbstractC0621f {

        /* renamed from: e */
        final AbstractC0623h f3304e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        LifecycleBoundObserver(AbstractC0623h abstractC0623h, AbstractC0631n<? super T> abstractC0631n) {
            super(abstractC0631n);
            LiveData.this = r1;
            this.f3304e = abstractC0623h;
        }

        @Override // androidx.lifecycle.AbstractC0621f
        /* renamed from: c */
        public void mo22826c(AbstractC0623h abstractC0623h, AbstractC0618e.EnumC0619a enumC0619a) {
            if (this.f3304e.getLifecycle().mo23961b() == AbstractC0618e.EnumC0620b.DESTROYED) {
                LiveData.this.mo21214k(this.f3307a);
            } else {
                m23987h(mo23984k());
            }
        }

        @Override // androidx.lifecycle.LiveData.AbstractC0608b
        /* renamed from: i */
        void mo23986i() {
            this.f3304e.getLifecycle().mo23960c(this);
        }

        @Override // androidx.lifecycle.LiveData.AbstractC0608b
        /* renamed from: j */
        boolean mo23985j(AbstractC0623h abstractC0623h) {
            return this.f3304e == abstractC0623h;
        }

        @Override // androidx.lifecycle.LiveData.AbstractC0608b
        /* renamed from: k */
        boolean mo23984k() {
            return this.f3304e.getLifecycle().mo23961b().isAtLeast(AbstractC0618e.EnumC0620b.STARTED);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.lifecycle.LiveData$a */
    /* loaded from: classes.dex */
    public class RunnableC0607a implements Runnable {
        RunnableC0607a() {
            LiveData.this = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (LiveData.this.f3295b) {
                obj = LiveData.this.f3299f;
                LiveData.this.f3299f = LiveData.f3294a;
            }
            LiveData.this.mo21213l(obj);
        }
    }

    /* renamed from: androidx.lifecycle.LiveData$b */
    /* loaded from: classes.dex */
    public abstract class AbstractC0608b {

        /* renamed from: a */
        final AbstractC0631n<? super T> f3307a;

        /* renamed from: b */
        boolean f3308b;

        /* renamed from: c */
        int f3309c = -1;

        AbstractC0608b(AbstractC0631n<? super T> abstractC0631n) {
            LiveData.this = r1;
            this.f3307a = abstractC0631n;
        }

        /* renamed from: h */
        void m23987h(boolean z) {
            if (z == this.f3308b) {
                return;
            }
            this.f3308b = z;
            LiveData liveData = LiveData.this;
            int i = liveData.f3297d;
            int i2 = 1;
            boolean z2 = i == 0;
            if (!z) {
                i2 = -1;
            }
            liveData.f3297d = i + i2;
            if (z2 && z) {
                liveData.mo21216h();
            }
            LiveData liveData2 = LiveData.this;
            if (liveData2.f3297d == 0 && !this.f3308b) {
                liveData2.mo21215i();
            }
            if (!this.f3308b) {
                return;
            }
            LiveData.this.m23991d(this);
        }

        /* renamed from: i */
        void mo23986i() {
        }

        /* renamed from: j */
        boolean mo23985j(AbstractC0623h abstractC0623h) {
            return false;
        }

        /* renamed from: k */
        abstract boolean mo23984k();
    }

    public LiveData() {
        Object obj = f3294a;
        this.f3299f = obj;
        this.f3298e = obj;
    }

    /* renamed from: b */
    static void m23993b(String str) {
        if (C0907a.m22611d().mo22608b()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    /* renamed from: c */
    private void m23992c(LiveData<T>.AbstractC0608b abstractC0608b) {
        if (!abstractC0608b.f3308b) {
            return;
        }
        if (!abstractC0608b.mo23984k()) {
            abstractC0608b.m23987h(false);
            return;
        }
        int i = abstractC0608b.f3309c;
        int i2 = this.f3300g;
        if (i >= i2) {
            return;
        }
        abstractC0608b.f3309c = i2;
        abstractC0608b.f3307a.m23935a((Object) this.f3298e);
    }

    /* renamed from: d */
    void m23991d(LiveData<T>.AbstractC0608b abstractC0608b) {
        if (this.f3301h) {
            this.f3302i = true;
            return;
        }
        this.f3301h = true;
        do {
            this.f3302i = false;
            if (abstractC0608b == null) {
                C0914b<AbstractC0631n<? super T>, LiveData<T>.AbstractC0608b>.C0918d m22603d = this.f3296c.m22603d();
                while (m22603d.hasNext()) {
                    m23992c((AbstractC0608b) m22603d.next().getValue());
                    if (this.f3302i) {
                        break;
                    }
                }
            } else {
                m23992c(abstractC0608b);
                abstractC0608b = null;
            }
        } while (this.f3302i);
        this.f3301h = false;
    }

    /* renamed from: e */
    public T m23990e() {
        T t = (T) this.f3298e;
        if (t != f3294a) {
            return t;
        }
        return null;
    }

    /* renamed from: f */
    public boolean m23989f() {
        return this.f3297d > 0;
    }

    /* renamed from: g */
    public void m23988g(AbstractC0623h abstractC0623h, AbstractC0631n<? super T> abstractC0631n) {
        m23993b("observe");
        if (abstractC0623h.getLifecycle().mo23961b() == AbstractC0618e.EnumC0620b.DESTROYED) {
            return;
        }
        LifecycleBoundObserver lifecycleBoundObserver = new LifecycleBoundObserver(abstractC0623h, abstractC0631n);
        LiveData<T>.AbstractC0608b mo22600g = this.f3296c.mo22600g(abstractC0631n, lifecycleBoundObserver);
        if (mo22600g != null && !mo22600g.mo23985j(abstractC0623h)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (mo22600g != null) {
            return;
        }
        abstractC0623h.getLifecycle().mo23962a(lifecycleBoundObserver);
    }

    /* renamed from: h */
    protected void mo21216h() {
    }

    /* renamed from: i */
    protected void mo21215i() {
    }

    /* renamed from: j */
    public void mo23936j(T t) {
        boolean z;
        synchronized (this.f3295b) {
            z = this.f3299f == f3294a;
            this.f3299f = t;
        }
        if (!z) {
            return;
        }
        C0907a.m22611d().mo22607c(this.f3303j);
    }

    /* renamed from: k */
    public void mo21214k(AbstractC0631n<? super T> abstractC0631n) {
        m23993b("removeObserver");
        LiveData<T>.AbstractC0608b mo22599h = this.f3296c.mo22599h(abstractC0631n);
        if (mo22599h == null) {
            return;
        }
        mo22599h.mo23986i();
        mo22599h.m23987h(false);
    }

    /* renamed from: l */
    public void mo21213l(T t) {
        m23993b("setValue");
        this.f3300g++;
        this.f3298e = t;
        m23991d(null);
    }
}
