package p063c.p120j.p121a.p122a.p167p2;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import javax.annotation.Nonnull;
import p063c.p120j.p121a.p122a.p167p2.C2515y;
import p063c.p120j.p184b.p185a.AbstractC2677k;

/* renamed from: c.j.a.a.p2.t */
/* loaded from: classes.dex */
public final class C2505t<T, E extends C2515y> {

    /* renamed from: a */
    private final AbstractC2476h f10520a;

    /* renamed from: b */
    private final AbstractC2503r f10521b;

    /* renamed from: c */
    private final AbstractC2677k<E> f10522c;

    /* renamed from: d */
    private final AbstractC2507b<T, E> f10523d;

    /* renamed from: e */
    private final CopyOnWriteArraySet<C2508c<T, E>> f10524e;

    /* renamed from: f */
    private final ArrayDeque<Runnable> f10525f;

    /* renamed from: g */
    private final ArrayDeque<Runnable> f10526g;

    /* renamed from: h */
    private boolean f10527h;

    /* renamed from: c.j.a.a.p2.t$a */
    /* loaded from: classes.dex */
    public interface AbstractC2506a<T> {
        /* renamed from: a */
        void mo17986a(T t);
    }

    /* renamed from: c.j.a.a.p2.t$b */
    /* loaded from: classes.dex */
    public interface AbstractC2507b<T, E extends C2515y> {
        /* renamed from: a */
        void mo18314a(T t, E e);
    }

    /* renamed from: c.j.a.a.p2.t$c */
    /* loaded from: classes.dex */
    public static final class C2508c<T, E extends C2515y> {
        @Nonnull

        /* renamed from: a */
        public final T f10528a;

        /* renamed from: b */
        private E f10529b;

        /* renamed from: c */
        private boolean f10530c;

        /* renamed from: d */
        private boolean f10531d;

        public C2508c(@Nonnull T t, AbstractC2677k<E> abstractC2677k) {
            this.f10528a = t;
            this.f10529b = abstractC2677k.get();
        }

        /* renamed from: a */
        public void m18313a(int i, AbstractC2506a<T> abstractC2506a) {
            if (!this.f10531d) {
                if (i != -1) {
                    this.f10529b.m18274a(i);
                }
                this.f10530c = true;
                abstractC2506a.mo17986a(this.f10528a);
            }
        }

        /* renamed from: b */
        public void m18312b(AbstractC2677k<E> abstractC2677k, AbstractC2507b<T, E> abstractC2507b) {
            if (this.f10531d || !this.f10530c) {
                return;
            }
            E e = this.f10529b;
            this.f10529b = abstractC2677k.get();
            this.f10530c = false;
            abstractC2507b.mo18314a(this.f10528a, e);
        }

        /* renamed from: c */
        public void m18311c(AbstractC2507b<T, E> abstractC2507b) {
            this.f10531d = true;
            if (this.f10530c) {
                abstractC2507b.mo18314a(this.f10528a, this.f10529b);
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && C2508c.class == obj.getClass()) {
                return this.f10528a.equals(((C2508c) obj).f10528a);
            }
            return false;
        }

        public int hashCode() {
            return this.f10528a.hashCode();
        }
    }

    public C2505t(Looper looper, AbstractC2476h abstractC2476h, AbstractC2677k<E> abstractC2677k, AbstractC2507b<T, E> abstractC2507b) {
        this(new CopyOnWriteArraySet(), looper, abstractC2476h, abstractC2677k, abstractC2507b);
    }

    private C2505t(CopyOnWriteArraySet<C2508c<T, E>> copyOnWriteArraySet, Looper looper, AbstractC2476h abstractC2476h, AbstractC2677k<E> abstractC2677k, AbstractC2507b<T, E> abstractC2507b) {
        this.f10520a = abstractC2476h;
        this.f10524e = copyOnWriteArraySet;
        this.f10522c = abstractC2677k;
        this.f10523d = abstractC2507b;
        this.f10525f = new ArrayDeque<>();
        this.f10526g = new ArrayDeque<>();
        this.f10521b = abstractC2476h.mo18517b(looper, new Handler.Callback() { // from class: c.j.a.a.p2.b
            {
                C2505t.this = this;
            }

            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                boolean m18322d;
                m18322d = C2505t.this.m18322d(message);
                return m18322d;
            }
        });
    }

    /* renamed from: d */
    public boolean m18322d(Message message) {
        int i = message.what;
        if (i == 0) {
            Iterator<C2508c<T, E>> it = this.f10524e.iterator();
            while (it.hasNext()) {
                it.next().m18312b(this.f10522c, this.f10523d);
                if (this.f10521b.mo18337d(0)) {
                    break;
                }
            }
        } else if (i == 1) {
            m18315k(message.arg1, (AbstractC2506a) message.obj);
            m18317i();
        }
        return true;
    }

    /* renamed from: f */
    public static /* synthetic */ void m18320f(CopyOnWriteArraySet copyOnWriteArraySet, int i, AbstractC2506a abstractC2506a) {
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((C2508c) it.next()).m18313a(i, abstractC2506a);
        }
    }

    /* renamed from: a */
    public void m18325a(T t) {
        if (this.f10527h) {
            return;
        }
        C2469f.m18567e(t);
        this.f10524e.add(new C2508c<>(t, this.f10522c));
    }

    /* renamed from: b */
    public C2505t<T, E> m18324b(Looper looper, AbstractC2507b<T, E> abstractC2507b) {
        return new C2505t<>(this.f10524e, looper, this.f10520a, this.f10522c, abstractC2507b);
    }

    /* renamed from: c */
    public void m18323c() {
        if (this.f10526g.isEmpty()) {
            return;
        }
        if (!this.f10521b.mo18337d(0)) {
            this.f10521b.mo18338c(0).sendToTarget();
        }
        boolean z = !this.f10525f.isEmpty();
        this.f10525f.addAll(this.f10526g);
        this.f10526g.clear();
        if (z) {
            return;
        }
        while (!this.f10525f.isEmpty()) {
            this.f10525f.peekFirst().run();
            this.f10525f.removeFirst();
        }
    }

    /* renamed from: g */
    public void m18319g(int i, AbstractC2506a<T> abstractC2506a) {
        this.f10521b.mo18335f(1, i, 0, abstractC2506a).sendToTarget();
    }

    /* renamed from: h */
    public void m18318h(final int i, final AbstractC2506a<T> abstractC2506a) {
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.f10524e);
        this.f10526g.add(new Runnable() { // from class: c.j.a.a.p2.a
            @Override // java.lang.Runnable
            public final void run() {
                C2505t.m18320f(copyOnWriteArraySet, i, abstractC2506a);
            }
        });
    }

    /* renamed from: i */
    public void m18317i() {
        Iterator<C2508c<T, E>> it = this.f10524e.iterator();
        while (it.hasNext()) {
            it.next().m18311c(this.f10523d);
        }
        this.f10524e.clear();
        this.f10527h = true;
    }

    /* renamed from: j */
    public void m18316j(T t) {
        Iterator<C2508c<T, E>> it = this.f10524e.iterator();
        while (it.hasNext()) {
            C2508c<T, E> next = it.next();
            if (next.f10528a.equals(t)) {
                next.m18311c(this.f10523d);
                this.f10524e.remove(next);
            }
        }
    }

    /* renamed from: k */
    public void m18315k(int i, AbstractC2506a<T> abstractC2506a) {
        m18318h(i, abstractC2506a);
        m18323c();
    }
}
