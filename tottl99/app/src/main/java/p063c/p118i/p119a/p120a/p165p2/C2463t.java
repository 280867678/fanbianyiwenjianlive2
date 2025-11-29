package p063c.p118i.p119a.p120a.p165p2;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import javax.annotation.Nonnull;
import p063c.p118i.p119a.p120a.p165p2.C2473y;
import p063c.p118i.p182b.p183a.AbstractC2635k;

/* renamed from: c.i.a.a.p2.t */
/* loaded from: classes.dex */
public final class C2463t<T, E extends C2473y> {

    /* renamed from: a */
    private final AbstractC2434h f10486a;

    /* renamed from: b */
    private final AbstractC2461r f10487b;

    /* renamed from: c */
    private final AbstractC2635k<E> f10488c;

    /* renamed from: d */
    private final AbstractC2465b<T, E> f10489d;

    /* renamed from: e */
    private final CopyOnWriteArraySet<C2466c<T, E>> f10490e;

    /* renamed from: f */
    private final ArrayDeque<Runnable> f10491f;

    /* renamed from: g */
    private final ArrayDeque<Runnable> f10492g;

    /* renamed from: h */
    private boolean f10493h;

    /* renamed from: c.i.a.a.p2.t$a */
    /* loaded from: classes.dex */
    public interface AbstractC2464a<T> {
        /* renamed from: a */
        void mo6960a(T t);
    }

    /* renamed from: c.i.a.a.p2.t$b */
    /* loaded from: classes.dex */
    public interface AbstractC2465b<T, E extends C2473y> {
        /* renamed from: a */
        void mo6990a(T t, E e);
    }

    /* renamed from: c.i.a.a.p2.t$c */
    /* loaded from: classes.dex */
    public static final class C2466c<T, E extends C2473y> {
        @Nonnull

        /* renamed from: a */
        public final T f10494a;

        /* renamed from: b */
        private E f10495b;

        /* renamed from: c */
        private boolean f10496c;

        /* renamed from: d */
        private boolean f10497d;

        public C2466c(@Nonnull T t, AbstractC2635k<E> abstractC2635k) {
            this.f10494a = t;
            this.f10495b = abstractC2635k.get();
        }

        /* renamed from: a */
        public void mo8982a(int i, AbstractC2464a<T> abstractC2464a) {
            if (!this.f10497d) {
                if (i != -1) {
                    this.f10495b.mo8991a(i);
                }
                this.f10496c = true;
                abstractC2464a.mo6960a(this.f10494a);
            }
        }

        /* renamed from: b */
        public void mo8983b(AbstractC2635k<E> abstractC2635k, AbstractC2465b<T, E> abstractC2465b) {
            if (this.f10497d || !this.f10496c) {
                return;
            }
            E e = this.f10495b;
            this.f10495b = abstractC2635k.get();
            this.f10496c = false;
            abstractC2465b.mo6990a(this.f10494a, e);
        }

        /* renamed from: c */
        public void mo8984c(AbstractC2465b<T, E> abstractC2465b) {
            this.f10497d = true;
            if (this.f10496c) {
                abstractC2465b.mo6990a(this.f10494a, this.f10495b);
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && C2466c.class == obj.getClass()) {
                return this.f10494a.equals(((C2466c) obj).f10494a);
            }
            return false;
        }

        public int hashCode() {
            return this.f10494a.hashCode();
        }
    }

    public C2463t(Looper looper, AbstractC2434h abstractC2434h, AbstractC2635k<E> abstractC2635k, AbstractC2465b<T, E> abstractC2465b) {
        this(new CopyOnWriteArraySet(), looper, abstractC2434h, abstractC2635k, abstractC2465b);
    }

    private C2463t(CopyOnWriteArraySet<C2466c<T, E>> copyOnWriteArraySet, Looper looper, AbstractC2434h abstractC2434h, AbstractC2635k<E> abstractC2635k, AbstractC2465b<T, E> abstractC2465b) {
        this.f10486a = abstractC2434h;
        this.f10490e = copyOnWriteArraySet;
        this.f10488c = abstractC2635k;
        this.f10489d = abstractC2465b;
        this.f10491f = new ArrayDeque<>();
        this.f10492g = new ArrayDeque<>();
        this.f10487b = abstractC2434h.mo8924b(looper, new Handler.Callback() { // from class: c.i.a.a.p2.b
            {
                C2463t.this = this;
            }

            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                boolean m12031d;
                m12031d = C2463t.this.m12031d(message);
                return m12031d;
            }
        });
    }

    /* renamed from: d */
    public boolean m12031d(Message message) {
        int i = message.what;
        if (i == 0) {
            Iterator<C2466c<T, E>> it = this.f10490e.iterator();
            while (it.hasNext()) {
                it.next().mo8983b(this.f10488c, this.f10489d);
                if (this.f10487b.mo8938d(0)) {
                    break;
                }
            }
        } else if (i == 1) {
            mo8981k(message.arg1, (AbstractC2464a) message.obj);
            mo8979i();
        }
        return true;
    }

    /* renamed from: f */
    public static /* synthetic */ void m12033f(CopyOnWriteArraySet copyOnWriteArraySet, int i, AbstractC2464a abstractC2464a) {
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((C2466c) it.next()).mo8982a(i, abstractC2464a);
        }
    }

    /* renamed from: a */
    public void mo8974a(T t) {
        if (this.f10493h) {
            return;
        }
        C2427f.m11766e(t);
        this.f10490e.add(new C2466c<>(t, this.f10488c));
    }

    /* renamed from: b */
    public C2463t<T, E> mo8975b(Looper looper, AbstractC2465b<T, E> abstractC2465b) {
        return new C2463t<>(this.f10490e, looper, this.f10486a, this.f10488c, abstractC2465b);
    }

    /* renamed from: c */
    public void mo8976c() {
        if (this.f10492g.isEmpty()) {
            return;
        }
        if (!this.f10487b.mo8938d(0)) {
            this.f10487b.mo8937c(0).sendToTarget();
        }
        boolean z = !this.f10491f.isEmpty();
        this.f10491f.addAll(this.f10492g);
        this.f10492g.clear();
        if (z) {
            return;
        }
        while (!this.f10491f.isEmpty()) {
            this.f10491f.peekFirst().run();
            this.f10491f.removeFirst();
        }
    }

    /* renamed from: g */
    public void mo8977g(int i, AbstractC2464a<T> abstractC2464a) {
        this.f10487b.mo8940f(1, i, 0, abstractC2464a).sendToTarget();
    }

    /* renamed from: h */
    public void mo8978h(final int i, final AbstractC2464a<T> abstractC2464a) {
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.f10490e);
        this.f10492g.add(new Runnable() { // from class: c.i.a.a.p2.a
            @Override // java.lang.Runnable
            public final void run() {
                C2463t.m12033f(copyOnWriteArraySet, i, abstractC2464a);
            }
        });
    }

    /* renamed from: i */
    public void mo8979i() {
        Iterator<C2466c<T, E>> it = this.f10490e.iterator();
        while (it.hasNext()) {
            it.next().mo8984c(this.f10489d);
        }
        this.f10490e.clear();
        this.f10493h = true;
    }

    /* renamed from: j */
    public void mo8980j(T t) {
        Iterator<C2466c<T, E>> it = this.f10490e.iterator();
        while (it.hasNext()) {
            C2466c<T, E> next = it.next();
            if (next.f10494a.equals(t)) {
                next.mo8984c(this.f10489d);
                this.f10490e.remove(next);
            }
        }
    }

    /* renamed from: k */
    public void mo8981k(int i, AbstractC2464a<T> abstractC2464a) {
        mo8978h(i, abstractC2464a);
        mo8976c();
    }
}
