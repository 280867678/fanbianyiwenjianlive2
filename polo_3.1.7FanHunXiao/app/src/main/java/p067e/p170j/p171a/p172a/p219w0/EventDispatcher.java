package p067e.p170j.p171a.p172a.p219w0;

import android.os.Handler;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p067e.p170j.p171a.p172a.p219w0.EventDispatcher;

/* renamed from: e.j.a.a.w0.l */
/* loaded from: classes.dex */
public final class EventDispatcher<T> {

    /* renamed from: a */
    public final CopyOnWriteArrayList<C4645b<T>> f16434a = new CopyOnWriteArrayList<>();

    /* compiled from: EventDispatcher.java */
    /* renamed from: e.j.a.a.w0.l$a */
    /* loaded from: classes.dex */
    public interface AbstractC4644a<T> {
        /* renamed from: a */
        void mo6201a(T t);
    }

    /* compiled from: EventDispatcher.java */
    /* renamed from: e.j.a.a.w0.l$b */
    /* loaded from: classes.dex */
    public static final class C4645b<T> {

        /* renamed from: a */
        public final Handler f16435a;

        /* renamed from: b */
        public final T f16436b;

        /* renamed from: c */
        public boolean f16437c;

        public C4645b(Handler handler, T t) {
            this.f16435a = handler;
            this.f16436b = t;
        }

        /* renamed from: b */
        public /* synthetic */ void m6197b(AbstractC4644a aVar) {
            if (!this.f16437c) {
                aVar.mo6201a(this.f16436b);
            }
        }

        /* renamed from: a */
        public void m6200a() {
            this.f16437c = true;
        }

        /* renamed from: a */
        public void m6199a(final AbstractC4644a<T> aVar) {
            this.f16435a.post(new Runnable() { // from class: e.j.a.a.w0.a
                @Override // java.lang.Runnable
                public final void run() {
                    EventDispatcher.C4645b.this.m6197b(aVar);
                }
            });
        }
    }

    /* renamed from: a */
    public void m6204a(Handler handler, T t) {
        Assertions.m6343a((handler == null || t == null) ? false : true);
        m6202a((EventDispatcher<T>) t);
        this.f16434a.add(new C4645b<>(handler, t));
    }

    /* renamed from: a */
    public void m6202a(T t) {
        Iterator<C4645b<T>> it = this.f16434a.iterator();
        while (it.hasNext()) {
            C4645b<T> next = it.next();
            if (next.f16436b == t) {
                next.m6200a();
                this.f16434a.remove(next);
            }
        }
    }

    /* renamed from: a */
    public void m6203a(AbstractC4644a<T> aVar) {
        Iterator<C4645b<T>> it = this.f16434a.iterator();
        while (it.hasNext()) {
            it.next().m6199a(aVar);
        }
    }
}
