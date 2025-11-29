package e.j.a.a.w0;

import android.os.Handler;
import e.j.a.a.w0.l;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: EventDispatcher.java */
/* loaded from: classes.dex */
public final class l<T> {

    /* renamed from: a  reason: collision with root package name */
    public final CopyOnWriteArrayList<b<T>> f10870a = new CopyOnWriteArrayList<>();

    /* compiled from: EventDispatcher.java */
    /* loaded from: classes.dex */
    public interface a<T> {
        void a(T t);
    }

    /* compiled from: EventDispatcher.java */
    /* loaded from: classes.dex */
    public static final class b<T> {

        /* renamed from: a  reason: collision with root package name */
        public final Handler f10871a;

        /* renamed from: b  reason: collision with root package name */
        public final T f10872b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f10873c;

        public b(Handler handler, T t) {
            this.f10871a = handler;
            this.f10872b = t;
        }

        public /* synthetic */ void b(a aVar) {
            if (!this.f10873c) {
                aVar.a(this.f10872b);
            }
        }

        public void a() {
            this.f10873c = true;
        }

        public void a(final a<T> aVar) {
            this.f10871a.post(new Runnable() { // from class: e.j.a.a.w0.a
                @Override // java.lang.Runnable
                public final void run() {
                    l.b.this.b(aVar);
                }
            });
        }
    }

    public void a(Handler handler, T t) {
        e.a((handler == null || t == null) ? false : true);
        a((l<T>) t);
        this.f10870a.add(new b<>(handler, t));
    }

    public void a(T t) {
        Iterator<b<T>> it = this.f10870a.iterator();
        while (it.hasNext()) {
            b<T> next = it.next();
            if (next.f10872b == t) {
                next.a();
                this.f10870a.remove(next);
            }
        }
    }

    public void a(a<T> aVar) {
        Iterator<b<T>> it = this.f10870a.iterator();
        while (it.hasNext()) {
            it.next().a(aVar);
        }
    }
}
