package tencent.p774y6;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import javax.annotation.Nonnull;
import tencent.p681v6.C5817h0;
import tencent.p774y6.ExoFlags;
import tencent.p774y6.ListenerSet;
import tencent.p774y6.SystemHandlerWrapper;

/* renamed from: tencent.y6.t */
/* loaded from: classes.dex */
public final class ListenerSet<T> {

    /* renamed from: a */
    public final AbstractC6953h f26380a;

    /* renamed from: b */
    public final HandlerWrapper f26381b;

    /* renamed from: c */
    public final AbstractC6965b<T> f26382c;

    /* renamed from: d */
    public final CopyOnWriteArraySet<C6966c<T>> f26383d;

    /* renamed from: e */
    public final ArrayDeque<Runnable> f26384e = new ArrayDeque<>();

    /* renamed from: f */
    public final ArrayDeque<Runnable> f26385f = new ArrayDeque<>();

    /* renamed from: g */
    public boolean f26386g;

    /* compiled from: ListenerSet.java */
    /* renamed from: tencent.y6.t$a */
    /* loaded from: classes.dex */
    public interface AbstractC6964a<T> {
        /* renamed from: a */
        void mo588a(T t);
    }

    /* compiled from: ListenerSet.java */
    /* renamed from: tencent.y6.t$b */
    /* loaded from: classes.dex */
    public interface AbstractC6965b<T> {
        /* renamed from: a */
        void mo587a(T t, ExoFlags qVar);
    }

    /* compiled from: ListenerSet.java */
    /* renamed from: tencent.y6.t$c */
    /* loaded from: classes.dex */
    public static final class C6966c<T> {
        @Nonnull

        /* renamed from: a */
        public final T f26387a;

        /* renamed from: b */
        public ExoFlags.C6962b f26388b = new ExoFlags.C6962b();

        /* renamed from: c */
        public boolean f26389c;

        /* renamed from: d */
        public boolean f26390d;

        public C6966c(@Nonnull T t) {
            this.f26387a = t;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C6966c.class != obj.getClass()) {
                return false;
            }
            return this.f26387a.equals(((C6966c) obj).f26387a);
        }

        public int hashCode() {
            return this.f26387a.hashCode();
        }
    }

    public ListenerSet(CopyOnWriteArraySet<C6966c<T>> copyOnWriteArraySet, Looper looper, AbstractC6953h hVar, AbstractC6965b<T> bVar) {
        this.f26380a = hVar;
        this.f26383d = copyOnWriteArraySet;
        this.f26382c = bVar;
        this.f26381b = hVar.mo677b(looper, new Handler.Callback() { // from class: tencent.y6.b
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                ListenerSet tVar = ListenerSet.this;
                Objects.requireNonNull(tVar);
                int i = message.what;
                if (i == 0) {
                    Iterator it = tVar.f26383d.iterator();
                    while (it.hasNext()) {
                        ListenerSet.C6966c cVar = (ListenerSet.C6966c) it.next();
                        ListenerSet.AbstractC6965b<T> bVar2 = tVar.f26382c;
                        if (!cVar.f26390d && cVar.f26389c) {
                            ExoFlags b = cVar.f26388b.m594b();
                            cVar.f26388b = new ExoFlags.C6962b();
                            cVar.f26389c = false;
                            bVar2.mo587a(cVar.f26387a, b);
                        }
                        if (((SystemHandlerWrapper) tVar.f26381b).f26329a.hasMessages(0)) {
                            break;
                        }
                    }
                } else if (i == 1) {
                    tVar.m590b(message.arg1, (ListenerSet.AbstractC6964a) message.obj);
                    tVar.m591a();
                    tVar.m589c();
                }
                return true;
            }
        });
    }

    /* renamed from: a */
    public void m591a() {
        if (!this.f26385f.isEmpty()) {
            if (!((SystemHandlerWrapper) this.f26381b).f26329a.hasMessages(0)) {
                ((SystemHandlerWrapper.C6956b) ((SystemHandlerWrapper) this.f26381b).m673a(0)).m667b();
            }
            boolean z = !this.f26384e.isEmpty();
            this.f26384e.addAll(this.f26385f);
            this.f26385f.clear();
            if (!z) {
                while (!this.f26384e.isEmpty()) {
                    this.f26384e.peekFirst().run();
                    this.f26384e.removeFirst();
                }
            }
        }
    }

    /* renamed from: b */
    public void m590b(final int i, final AbstractC6964a<T> aVar) {
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.f26383d);
        this.f26385f.add(new Runnable() { // from class: tencent.y6.a
            @Override // java.lang.Runnable
            public final void run() {
                CopyOnWriteArraySet copyOnWriteArraySet2 = copyOnWriteArraySet;
                int i2 = i;
                ListenerSet.AbstractC6964a aVar2 = aVar;
                Iterator it = copyOnWriteArraySet2.iterator();
                while (it.hasNext()) {
                    ListenerSet.C6966c cVar = (ListenerSet.C6966c) it.next();
                    if (!cVar.f26390d) {
                        if (i2 != -1) {
                            ExoFlags.C6962b bVar = cVar.f26388b;
                            C5817h0.m2426r(!bVar.f26374b);
                            bVar.f26373a.append(i2, true);
                        }
                        cVar.f26389c = true;
                        aVar2.mo588a(cVar.f26387a);
                    }
                }
            }
        });
    }

    /* renamed from: c */
    public void m589c() {
        Iterator<C6966c<T>> it = this.f26383d.iterator();
        while (it.hasNext()) {
            C6966c<T> next = it.next();
            AbstractC6965b<T> bVar = this.f26382c;
            next.f26390d = true;
            if (next.f26389c) {
                bVar.mo587a(next.f26387a, next.f26388b.m594b());
            }
        }
        this.f26383d.clear();
        this.f26386g = true;
    }
}
