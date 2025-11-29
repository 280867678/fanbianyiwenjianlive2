package p063c.p118i.p119a.p120a.p165p2;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import javax.annotation.Nonnull;
import p063c.p118i.p119a.p120a.p165p2.C2491y;
import p063c.p118i.p182b.p183a.AbstractC2653k;

/* renamed from: c.i.a.a.p2.t */
/* loaded from: classes.dex */
public final class C2481t<T, E extends C2491y> {

    /* renamed from: a */
    private final AbstractC2452h f10492a;

    /* renamed from: b */
    private final AbstractC2479r f10493b;

    /* renamed from: c */
    private final AbstractC2653k<E> f10494c;

    /* renamed from: d */
    private final AbstractC2483b<T, E> f10495d;

    /* renamed from: e */
    private final CopyOnWriteArraySet<C2484c<T, E>> f10496e;

    /* renamed from: f */
    private final ArrayDeque<Runnable> f10497f;

    /* renamed from: g */
    private final ArrayDeque<Runnable> f10498g;

    /* renamed from: h */
    private boolean f10499h;

    /* renamed from: c.i.a.a.p2.t$a */
    /* loaded from: classes.dex */
    public interface AbstractC2482a<T> {
        /* renamed from: a */
        void mo16979a(T t);
    }

    /* renamed from: c.i.a.a.p2.t$b */
    /* loaded from: classes.dex */
    public interface AbstractC2483b<T, E extends C2491y> {
        /* renamed from: a */
        void mo17307a(T t, E e);
    }

    /* renamed from: c.i.a.a.p2.t$c */
    /* loaded from: classes.dex */
    public static final class C2484c<T, E extends C2491y> {
        @Nonnull

        /* renamed from: a */
        public final T f10500a;

        /* renamed from: b */
        private E f10501b;

        /* renamed from: c */
        private boolean f10502c;

        /* renamed from: d */
        private boolean f10503d;

        public C2484c(@Nonnull T t, AbstractC2653k<E> abstractC2653k) {
            this.f10500a = t;
            this.f10501b = abstractC2653k.get();
        }

        /* renamed from: a */
        public void m17306a(int i, AbstractC2482a<T> abstractC2482a) {
            if (!this.f10503d) {
                if (i != -1) {
                    this.f10501b.m17267a(i);
                }
                this.f10502c = true;
                abstractC2482a.mo16979a(this.f10500a);
            }
        }

        /* renamed from: b */
        public void m17305b(AbstractC2653k<E> abstractC2653k, AbstractC2483b<T, E> abstractC2483b) {
            if (this.f10503d || !this.f10502c) {
                return;
            }
            E e = this.f10501b;
            this.f10501b = abstractC2653k.get();
            this.f10502c = false;
            abstractC2483b.mo17307a(this.f10500a, e);
        }

        /* renamed from: c */
        public void m17304c(AbstractC2483b<T, E> abstractC2483b) {
            this.f10503d = true;
            if (this.f10502c) {
                abstractC2483b.mo17307a(this.f10500a, this.f10501b);
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && C2484c.class == obj.getClass()) {
                return this.f10500a.equals(((C2484c) obj).f10500a);
            }
            return false;
        }

        public int hashCode() {
            return this.f10500a.hashCode();
        }
    }

    public C2481t(Looper looper, AbstractC2452h abstractC2452h, AbstractC2653k<E> abstractC2653k, AbstractC2483b<T, E> abstractC2483b) {
        this(new CopyOnWriteArraySet(), looper, abstractC2452h, abstractC2653k, abstractC2483b);
    }

    private C2481t(CopyOnWriteArraySet<C2484c<T, E>> copyOnWriteArraySet, Looper looper, AbstractC2452h abstractC2452h, AbstractC2653k<E> abstractC2653k, AbstractC2483b<T, E> abstractC2483b) {
        this.f10492a = abstractC2452h;
        this.f10496e = copyOnWriteArraySet;
        this.f10494c = abstractC2653k;
        this.f10495d = abstractC2483b;
        this.f10497f = new ArrayDeque<>();
        this.f10498g = new ArrayDeque<>();
        this.f10493b = abstractC2452h.mo17510b(looper, new Handler.Callback() { // from class: c.i.a.a.p2.b
            {
                C2481t.this = this;
            }

            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                boolean m17315d;
                m17315d = C2481t.this.m17315d(message);
                return m17315d;
            }
        });
    }

    /* renamed from: d */
    public boolean m17315d(Message message) {
        int i = message.what;
        if (i == 0) {
            Iterator<C2484c<T, E>> it = this.f10496e.iterator();
            while (it.hasNext()) {
                it.next().m17305b(this.f10494c, this.f10495d);
                if (this.f10493b.mo17330d(0)) {
                    break;
                }
            }
        } else if (i == 1) {
            m17308k(message.arg1, (AbstractC2482a) message.obj);
            m17310i();
        }
        return true;
    }

    /* renamed from: f */
    public static /* synthetic */ void m17313f(CopyOnWriteArraySet copyOnWriteArraySet, int i, AbstractC2482a abstractC2482a) {
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((C2484c) it.next()).m17306a(i, abstractC2482a);
        }
    }

    /* renamed from: a */
    public void m17318a(T t) {
        if (this.f10499h) {
            return;
        }
        C2445f.m17560e(t);
        this.f10496e.add(new C2484c<>(t, this.f10494c));
    }

    /* renamed from: b */
    public C2481t<T, E> m17317b(Looper looper, AbstractC2483b<T, E> abstractC2483b) {
        return new C2481t<>(this.f10496e, looper, this.f10492a, this.f10494c, abstractC2483b);
    }

    /* renamed from: c */
    public void m17316c() {
        if (this.f10498g.isEmpty()) {
            return;
        }
        if (!this.f10493b.mo17330d(0)) {
            this.f10493b.mo17331c(0).sendToTarget();
        }
        boolean z = !this.f10497f.isEmpty();
        this.f10497f.addAll(this.f10498g);
        this.f10498g.clear();
        if (z) {
            return;
        }
        while (!this.f10497f.isEmpty()) {
            this.f10497f.peekFirst().run();
            this.f10497f.removeFirst();
        }
    }

    /* renamed from: g */
    public void m17312g(int i, AbstractC2482a<T> abstractC2482a) {
        this.f10493b.mo17328f(1, i, 0, abstractC2482a).sendToTarget();
    }

    /* renamed from: h */
    public void m17311h(final int i, final AbstractC2482a<T> abstractC2482a) {
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.f10496e);
        this.f10498g.add(new Runnable() { // from class: c.i.a.a.p2.a
            @Override // java.lang.Runnable
            public final void run() {
                C2481t.m17313f(copyOnWriteArraySet, i, abstractC2482a);
            }
        });
    }

    /* renamed from: i */
    public void m17310i() {
        Iterator<C2484c<T, E>> it = this.f10496e.iterator();
        while (it.hasNext()) {
            it.next().m17304c(this.f10495d);
        }
        this.f10496e.clear();
        this.f10499h = true;
    }

    /* renamed from: j */
    public void m17309j(T t) {
        Iterator<C2484c<T, E>> it = this.f10496e.iterator();
        while (it.hasNext()) {
            C2484c<T, E> next = it.next();
            if (next.f10500a.equals(t)) {
                next.m17304c(this.f10495d);
                this.f10496e.remove(next);
            }
        }
    }

    /* renamed from: k */
    public void m17308k(int i, AbstractC2482a<T> abstractC2482a) {
        m17311h(i, abstractC2482a);
        m17316c();
    }
}
