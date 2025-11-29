package androidx.lifecycle;

import androidx.lifecycle.AbstractC0605e;
import p006b.p015b.p016a.p017a.C0889a;
import p006b.p015b.p016a.p018b.C0896b;

/* loaded from: classes.dex */
public abstract class LiveData<T> {

    /* renamed from: a */
    static final Object f3293a = new Object();

    /* renamed from: e */
    private volatile Object f3297e;

    /* renamed from: f */
    volatile Object f3298f;

    /* renamed from: h */
    private boolean f3300h;

    /* renamed from: i */
    private boolean f3301i;

    /* renamed from: b */
    final Object f3294b = new Object();

    /* renamed from: c */
    private C0896b<AbstractC0618n<? super T>, LiveData<T>.AbstractC0596b> f3295c = new C0896b<>();

    /* renamed from: d */
    int f3296d = 0;

    /* renamed from: j */
    private final Runnable f3302j = new RunnableC0595a();

    /* renamed from: g */
    private int f3299g = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class LifecycleBoundObserver extends LiveData<T>.AbstractC0596b implements AbstractC0608f {

        /* renamed from: e */
        final AbstractC0610h f3303e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        LifecycleBoundObserver(AbstractC0610h abstractC0610h, AbstractC0618n<? super T> abstractC0618n) {
            super(abstractC0618n);
            LiveData.this = r1;
            this.f3303e = abstractC0610h;
        }

        @Override // androidx.lifecycle.AbstractC0608f
        /* renamed from: c */
        public void mo140c(AbstractC0610h abstractC0610h, AbstractC0605e.EnumC0606a enumC0606a) {
            if (this.f3303e.getLifecycle().mo3579b() == AbstractC0605e.EnumC0607b.DESTROYED) {
                LiveData.this.mo3554k(this.f3306a);
            } else {
                mo3560h(mo3558k());
            }
        }

        @Override // androidx.lifecycle.LiveData.AbstractC0596b
        /* renamed from: i */
        void mo3556i() {
            this.f3303e.getLifecycle().mo3580c(this);
        }

        @Override // androidx.lifecycle.LiveData.AbstractC0596b
        /* renamed from: j */
        boolean mo3557j(AbstractC0610h abstractC0610h) {
            return this.f3303e == abstractC0610h;
        }

        @Override // androidx.lifecycle.LiveData.AbstractC0596b
        /* renamed from: k */
        boolean mo3558k() {
            return this.f3303e.getLifecycle().mo3579b().isAtLeast(AbstractC0605e.EnumC0607b.STARTED);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.lifecycle.LiveData$a */
    /* loaded from: classes.dex */
    public class RunnableC0595a implements Runnable {
        RunnableC0595a() {
            LiveData.this = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (LiveData.this.f3294b) {
                obj = LiveData.this.f3298f;
                LiveData.this.f3298f = LiveData.f3293a;
            }
            LiveData.this.mo3555l(obj);
        }
    }

    /* renamed from: androidx.lifecycle.LiveData$b */
    /* loaded from: classes.dex */
    public abstract class AbstractC0596b {

        /* renamed from: a */
        final AbstractC0618n<? super T> f3306a;

        /* renamed from: b */
        boolean f3307b;

        /* renamed from: c */
        int f3308c = -1;

        AbstractC0596b(AbstractC0618n<? super T> abstractC0618n) {
            LiveData.this = r1;
            this.f3306a = abstractC0618n;
        }

        /* renamed from: h */
        void mo3560h(boolean z) {
            if (z == this.f3307b) {
                return;
            }
            this.f3307b = z;
            LiveData liveData = LiveData.this;
            int i = liveData.f3296d;
            int i2 = 1;
            boolean z2 = i == 0;
            if (!z) {
                i2 = -1;
            }
            liveData.f3296d = i + i2;
            if (z2 && z) {
                liveData.mo3551h();
            }
            LiveData liveData2 = LiveData.this;
            if (liveData2.f3296d == 0 && !this.f3307b) {
                liveData2.mo3552i();
            }
            if (!this.f3307b) {
                return;
            }
            LiveData.this.mo3547d(this);
        }

        /* renamed from: i */
        void mo3556i() {
        }

        /* renamed from: j */
        boolean mo3557j(AbstractC0610h abstractC0610h) {
            return false;
        }

        /* renamed from: k */
        abstract boolean mo3558k();
    }

    public LiveData() {
        Object obj = f3293a;
        this.f3298f = obj;
        this.f3297e = obj;
    }

    /* renamed from: b */
    static void m3225b(String str) {
        if (C0889a.m5027d().mo5220b()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    /* renamed from: c */
    private void m3226c(LiveData<T>.AbstractC0596b abstractC0596b) {
        if (!abstractC0596b.f3307b) {
            return;
        }
        if (!abstractC0596b.mo3558k()) {
            abstractC0596b.mo3560h(false);
            return;
        }
        int i = abstractC0596b.f3308c;
        int i2 = this.f3299g;
        if (i >= i2) {
            return;
        }
        abstractC0596b.f3308c = i2;
        abstractC0596b.f3306a.mo3586a((Object) this.f3297e);
    }

    /* renamed from: d */
    void mo3547d(LiveData<T>.AbstractC0596b abstractC0596b) {
        if (this.f3300h) {
            this.f3301i = true;
            return;
        }
        this.f3300h = true;
        do {
            this.f3301i = false;
            if (abstractC0596b == null) {
                C0896b<AbstractC0618n<? super T>, LiveData<T>.AbstractC0596b>.C0900d mo5231d = this.f3295c.mo5231d();
                while (mo5231d.hasNext()) {
                    m3226c((AbstractC0596b) mo5231d.next().getValue());
                    if (this.f3301i) {
                        break;
                    }
                }
            } else {
                m3226c(abstractC0596b);
                abstractC0596b = null;
            }
        } while (this.f3301i);
        this.f3300h = false;
    }

    /* renamed from: e */
    public T mo3548e() {
        T t = (T) this.f3297e;
        if (t != f3293a) {
            return t;
        }
        return null;
    }

    /* renamed from: f */
    public boolean mo3549f() {
        return this.f3296d > 0;
    }

    /* renamed from: g */
    public void mo3550g(AbstractC0610h abstractC0610h, AbstractC0618n<? super T> abstractC0618n) {
        m3225b("observe");
        if (abstractC0610h.getLifecycle().mo3579b() == AbstractC0605e.EnumC0607b.DESTROYED) {
            return;
        }
        LifecycleBoundObserver lifecycleBoundObserver = new LifecycleBoundObserver(abstractC0610h, abstractC0618n);
        LiveData<T>.AbstractC0596b mo5227g = this.f3295c.mo5227g(abstractC0618n, lifecycleBoundObserver);
        if (mo5227g != null && !mo5227g.mo3557j(abstractC0610h)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (mo5227g != null) {
            return;
        }
        abstractC0610h.getLifecycle().mo3578a(lifecycleBoundObserver);
    }

    /* renamed from: h */
    protected void mo3551h() {
    }

    /* renamed from: i */
    protected void mo3552i() {
    }

    /* renamed from: j */
    public void mo3553j(T t) {
        boolean z;
        synchronized (this.f3294b) {
            z = this.f3298f == f3293a;
            this.f3298f = t;
        }
        if (!z) {
            return;
        }
        C0889a.m5027d().mo5221c(this.f3302j);
    }

    /* renamed from: k */
    public void mo3554k(AbstractC0618n<? super T> abstractC0618n) {
        m3225b("removeObserver");
        LiveData<T>.AbstractC0596b mo5228h = this.f3295c.mo5228h(abstractC0618n);
        if (mo5228h == null) {
            return;
        }
        mo5228h.mo3556i();
        mo5228h.mo3560h(false);
    }

    /* renamed from: l */
    public void mo3555l(T t) {
        m3225b("setValue");
        this.f3299g++;
        this.f3297e = t;
        mo3547d(null);
    }
}
