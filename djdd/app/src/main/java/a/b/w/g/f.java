package a.b.w.g;

import a.b.w.g.h;
import a.b.w.g.i;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: MessageThreadUtil.java */
/* loaded from: classes.dex */
class f<T> implements h<T> {

    /* compiled from: MessageThreadUtil.java */
    /* loaded from: classes.dex */
    class a implements h.b<T> {

        /* renamed from: f  reason: collision with root package name */
        static final int f798f = 1;

        /* renamed from: g  reason: collision with root package name */
        static final int f799g = 2;

        /* renamed from: h  reason: collision with root package name */
        static final int f800h = 3;

        /* renamed from: a  reason: collision with root package name */
        final c f801a = new c();

        /* renamed from: b  reason: collision with root package name */
        private final Handler f802b = new Handler(Looper.getMainLooper());

        /* renamed from: c  reason: collision with root package name */
        private Runnable f803c = new RunnableC0047a();

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ h.b f804d;

        /* compiled from: MessageThreadUtil.java */
        /* renamed from: a.b.w.g.f$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0047a implements Runnable {
            RunnableC0047a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d a2 = a.this.f801a.a();
                while (a2 != null) {
                    int i2 = a2.f822b;
                    if (i2 == 1) {
                        a.this.f804d.b(a2.f823c, a2.f824d);
                    } else if (i2 == 2) {
                        a.this.f804d.a(a2.f823c, (i.a) a2.f828h);
                    } else if (i2 != 3) {
                        Log.e("ThreadUtil", "Unsupported message, what=" + a2.f822b);
                    } else {
                        a.this.f804d.a(a2.f823c, a2.f824d);
                    }
                    a2 = a.this.f801a.a();
                }
            }
        }

        a(h.b bVar) {
            this.f804d = bVar;
        }

        @Override // a.b.w.g.h.b
        public void a(int i2, i.a<T> aVar) {
            a(d.a(2, i2, aVar));
        }

        @Override // a.b.w.g.h.b
        public void b(int i2, int i3) {
            a(d.a(1, i2, i3));
        }

        @Override // a.b.w.g.h.b
        public void a(int i2, int i3) {
            a(d.a(3, i2, i3));
        }

        private void a(d dVar) {
            this.f801a.a(dVar);
            this.f802b.post(this.f803c);
        }
    }

    /* compiled from: MessageThreadUtil.java */
    /* loaded from: classes.dex */
    class b implements h.a<T> {

        /* renamed from: g  reason: collision with root package name */
        static final int f807g = 1;

        /* renamed from: h  reason: collision with root package name */
        static final int f808h = 2;

        /* renamed from: i  reason: collision with root package name */
        static final int f809i = 3;

        /* renamed from: j  reason: collision with root package name */
        static final int f810j = 4;

        /* renamed from: a  reason: collision with root package name */
        final c f811a = new c();

        /* renamed from: b  reason: collision with root package name */
        private final Executor f812b = AsyncTask.THREAD_POOL_EXECUTOR;

        /* renamed from: c  reason: collision with root package name */
        AtomicBoolean f813c = new AtomicBoolean(false);

        /* renamed from: d  reason: collision with root package name */
        private Runnable f814d = new a();

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ h.a f815e;

        /* compiled from: MessageThreadUtil.java */
        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                while (true) {
                    d a2 = b.this.f811a.a();
                    if (a2 == null) {
                        b.this.f813c.set(false);
                        return;
                    }
                    int i2 = a2.f822b;
                    if (i2 == 1) {
                        b.this.f811a.a(1);
                        b.this.f815e.a(a2.f823c);
                    } else if (i2 == 2) {
                        b.this.f811a.a(2);
                        b.this.f811a.a(3);
                        b.this.f815e.a(a2.f823c, a2.f824d, a2.f825e, a2.f826f, a2.f827g);
                    } else if (i2 == 3) {
                        b.this.f815e.a(a2.f823c, a2.f824d);
                    } else if (i2 != 4) {
                        Log.e("ThreadUtil", "Unsupported message, what=" + a2.f822b);
                    } else {
                        b.this.f815e.a((i.a) a2.f828h);
                    }
                }
            }
        }

        b(h.a aVar) {
            this.f815e = aVar;
        }

        private void b(d dVar) {
            this.f811a.b(dVar);
            a();
        }

        @Override // a.b.w.g.h.a
        public void a(int i2) {
            b(d.a(1, i2, (Object) null));
        }

        @Override // a.b.w.g.h.a
        public void a(int i2, int i3, int i4, int i5, int i6) {
            b(d.a(2, i2, i3, i4, i5, i6, null));
        }

        @Override // a.b.w.g.h.a
        public void a(int i2, int i3) {
            a(d.a(3, i2, i3));
        }

        @Override // a.b.w.g.h.a
        public void a(i.a<T> aVar) {
            a(d.a(4, 0, aVar));
        }

        private void a(d dVar) {
            this.f811a.a(dVar);
            a();
        }

        private void a() {
            if (this.f813c.compareAndSet(false, true)) {
                this.f812b.execute(this.f814d);
            }
        }
    }

    @Override // a.b.w.g.h
    public h.b<T> a(h.b<T> bVar) {
        return new a(bVar);
    }

    @Override // a.b.w.g.h
    public h.a<T> a(h.a<T> aVar) {
        return new b(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessageThreadUtil.java */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        private d f818a;

        c() {
        }

        synchronized d a() {
            if (this.f818a == null) {
                return null;
            }
            d dVar = this.f818a;
            this.f818a = this.f818a.f821a;
            return dVar;
        }

        synchronized void b(d dVar) {
            dVar.f821a = this.f818a;
            this.f818a = dVar;
        }

        synchronized void a(d dVar) {
            if (this.f818a == null) {
                this.f818a = dVar;
                return;
            }
            d dVar2 = this.f818a;
            while (dVar2.f821a != null) {
                dVar2 = dVar2.f821a;
            }
            dVar2.f821a = dVar;
        }

        synchronized void a(int i2) {
            while (this.f818a != null && this.f818a.f822b == i2) {
                d dVar = this.f818a;
                this.f818a = this.f818a.f821a;
                dVar.a();
            }
            if (this.f818a != null) {
                d dVar2 = this.f818a;
                d dVar3 = dVar2.f821a;
                while (dVar3 != null) {
                    d dVar4 = dVar3.f821a;
                    if (dVar3.f822b == i2) {
                        dVar2.f821a = dVar4;
                        dVar3.a();
                    } else {
                        dVar2 = dVar3;
                    }
                    dVar3 = dVar4;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessageThreadUtil.java */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: i  reason: collision with root package name */
        private static d f819i;

        /* renamed from: j  reason: collision with root package name */
        private static final Object f820j = new Object();

        /* renamed from: a  reason: collision with root package name */
        d f821a;

        /* renamed from: b  reason: collision with root package name */
        public int f822b;

        /* renamed from: c  reason: collision with root package name */
        public int f823c;

        /* renamed from: d  reason: collision with root package name */
        public int f824d;

        /* renamed from: e  reason: collision with root package name */
        public int f825e;

        /* renamed from: f  reason: collision with root package name */
        public int f826f;

        /* renamed from: g  reason: collision with root package name */
        public int f827g;

        /* renamed from: h  reason: collision with root package name */
        public Object f828h;

        d() {
        }

        void a() {
            this.f821a = null;
            this.f827g = 0;
            this.f826f = 0;
            this.f825e = 0;
            this.f824d = 0;
            this.f823c = 0;
            this.f822b = 0;
            this.f828h = null;
            synchronized (f820j) {
                if (f819i != null) {
                    this.f821a = f819i;
                }
                f819i = this;
            }
        }

        static d a(int i2, int i3, int i4, int i5, int i6, int i7, Object obj) {
            d dVar;
            synchronized (f820j) {
                if (f819i == null) {
                    dVar = new d();
                } else {
                    dVar = f819i;
                    f819i = f819i.f821a;
                    dVar.f821a = null;
                }
                dVar.f822b = i2;
                dVar.f823c = i3;
                dVar.f824d = i4;
                dVar.f825e = i5;
                dVar.f826f = i6;
                dVar.f827g = i7;
                dVar.f828h = obj;
            }
            return dVar;
        }

        static d a(int i2, int i3, int i4) {
            return a(i2, i3, i4, 0, 0, 0, null);
        }

        static d a(int i2, int i3, Object obj) {
            return a(i2, i3, 0, 0, 0, 0, obj);
        }
    }
}
