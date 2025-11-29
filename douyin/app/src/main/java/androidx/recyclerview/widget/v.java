package androidx.recyclerview.widget;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.recyclerview.widget.h0;
import androidx.recyclerview.widget.i0;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: MessageThreadUtil.java */
/* loaded from: classes.dex */
class v<T> implements h0<T> {

    /* compiled from: MessageThreadUtil.java */
    /* loaded from: classes.dex */
    class a implements h0.b<T> {
        static final int f = 1;
        static final int g = 2;
        static final int h = 3;

        /* renamed from: a  reason: collision with root package name */
        final c f1766a = new c();

        /* renamed from: b  reason: collision with root package name */
        private final Handler f1767b = new Handler(Looper.getMainLooper());

        /* renamed from: c  reason: collision with root package name */
        private Runnable f1768c = new RunnableC0054a();

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ h0.b f1769d;

        /* compiled from: MessageThreadUtil.java */
        /* renamed from: androidx.recyclerview.widget.v$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0054a implements Runnable {
            RunnableC0054a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d a2 = a.this.f1766a.a();
                while (a2 != null) {
                    int i = a2.f1776b;
                    if (i == 1) {
                        a.this.f1769d.b(a2.f1777c, a2.f1778d);
                    } else if (i == 2) {
                        a.this.f1769d.a(a2.f1777c, (i0.a) a2.h);
                    } else if (i != 3) {
                        Log.e("ThreadUtil", "Unsupported message, what=" + a2.f1776b);
                    } else {
                        a.this.f1769d.a(a2.f1777c, a2.f1778d);
                    }
                    a2 = a.this.f1766a.a();
                }
            }
        }

        a(h0.b bVar) {
            this.f1769d = bVar;
        }

        @Override // androidx.recyclerview.widget.h0.b
        public void a(int i, i0.a<T> aVar) {
            a(d.a(2, i, aVar));
        }

        @Override // androidx.recyclerview.widget.h0.b
        public void b(int i, int i2) {
            a(d.a(1, i, i2));
        }

        @Override // androidx.recyclerview.widget.h0.b
        public void a(int i, int i2) {
            a(d.a(3, i, i2));
        }

        private void a(d dVar) {
            this.f1766a.a(dVar);
            this.f1767b.post(this.f1768c);
        }
    }

    /* compiled from: MessageThreadUtil.java */
    /* loaded from: classes.dex */
    class b implements h0.a<T> {
        static final int g = 1;
        static final int h = 2;
        static final int i = 3;
        static final int j = 4;

        /* renamed from: a  reason: collision with root package name */
        final c f1770a = new c();

        /* renamed from: b  reason: collision with root package name */
        private final Executor f1771b = AsyncTask.THREAD_POOL_EXECUTOR;

        /* renamed from: c  reason: collision with root package name */
        AtomicBoolean f1772c = new AtomicBoolean(false);

        /* renamed from: d  reason: collision with root package name */
        private Runnable f1773d = new a();
        final /* synthetic */ h0.a e;

        /* compiled from: MessageThreadUtil.java */
        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                while (true) {
                    d a2 = b.this.f1770a.a();
                    if (a2 == null) {
                        b.this.f1772c.set(false);
                        return;
                    }
                    int i = a2.f1776b;
                    if (i == 1) {
                        b.this.f1770a.a(1);
                        b.this.e.a(a2.f1777c);
                    } else if (i == 2) {
                        b.this.f1770a.a(2);
                        b.this.f1770a.a(3);
                        b.this.e.a(a2.f1777c, a2.f1778d, a2.e, a2.f, a2.g);
                    } else if (i == 3) {
                        b.this.e.a(a2.f1777c, a2.f1778d);
                    } else if (i != 4) {
                        Log.e("ThreadUtil", "Unsupported message, what=" + a2.f1776b);
                    } else {
                        b.this.e.a((i0.a) a2.h);
                    }
                }
            }
        }

        b(h0.a aVar) {
            this.e = aVar;
        }

        private void b(d dVar) {
            this.f1770a.b(dVar);
            a();
        }

        @Override // androidx.recyclerview.widget.h0.a
        public void a(int i2) {
            b(d.a(1, i2, (Object) null));
        }

        @Override // androidx.recyclerview.widget.h0.a
        public void a(int i2, int i3, int i4, int i5, int i6) {
            b(d.a(2, i2, i3, i4, i5, i6, null));
        }

        @Override // androidx.recyclerview.widget.h0.a
        public void a(int i2, int i3) {
            a(d.a(3, i2, i3));
        }

        @Override // androidx.recyclerview.widget.h0.a
        public void a(i0.a<T> aVar) {
            a(d.a(4, 0, aVar));
        }

        private void a(d dVar) {
            this.f1770a.a(dVar);
            a();
        }

        private void a() {
            if (this.f1772c.compareAndSet(false, true)) {
                this.f1771b.execute(this.f1773d);
            }
        }
    }

    @Override // androidx.recyclerview.widget.h0
    public h0.b<T> a(h0.b<T> bVar) {
        return new a(bVar);
    }

    @Override // androidx.recyclerview.widget.h0
    public h0.a<T> a(h0.a<T> aVar) {
        return new b(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessageThreadUtil.java */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        private d f1774a;

        c() {
        }

        synchronized d a() {
            if (this.f1774a == null) {
                return null;
            }
            d dVar = this.f1774a;
            this.f1774a = this.f1774a.f1775a;
            return dVar;
        }

        synchronized void b(d dVar) {
            dVar.f1775a = this.f1774a;
            this.f1774a = dVar;
        }

        synchronized void a(d dVar) {
            if (this.f1774a == null) {
                this.f1774a = dVar;
                return;
            }
            d dVar2 = this.f1774a;
            while (dVar2.f1775a != null) {
                dVar2 = dVar2.f1775a;
            }
            dVar2.f1775a = dVar;
        }

        synchronized void a(int i) {
            while (this.f1774a != null && this.f1774a.f1776b == i) {
                d dVar = this.f1774a;
                this.f1774a = this.f1774a.f1775a;
                dVar.a();
            }
            if (this.f1774a != null) {
                d dVar2 = this.f1774a;
                d dVar3 = dVar2.f1775a;
                while (dVar3 != null) {
                    d dVar4 = dVar3.f1775a;
                    if (dVar3.f1776b == i) {
                        dVar2.f1775a = dVar4;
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
        private static d i;
        private static final Object j = new Object();

        /* renamed from: a  reason: collision with root package name */
        d f1775a;

        /* renamed from: b  reason: collision with root package name */
        public int f1776b;

        /* renamed from: c  reason: collision with root package name */
        public int f1777c;

        /* renamed from: d  reason: collision with root package name */
        public int f1778d;
        public int e;
        public int f;
        public int g;
        public Object h;

        d() {
        }

        void a() {
            this.f1775a = null;
            this.g = 0;
            this.f = 0;
            this.e = 0;
            this.f1778d = 0;
            this.f1777c = 0;
            this.f1776b = 0;
            this.h = null;
            synchronized (j) {
                if (i != null) {
                    this.f1775a = i;
                }
                i = this;
            }
        }

        static d a(int i2, int i3, int i4, int i5, int i6, int i7, Object obj) {
            d dVar;
            synchronized (j) {
                if (i == null) {
                    dVar = new d();
                } else {
                    dVar = i;
                    i = i.f1775a;
                    dVar.f1775a = null;
                }
                dVar.f1776b = i2;
                dVar.f1777c = i3;
                dVar.f1778d = i4;
                dVar.e = i5;
                dVar.f = i6;
                dVar.g = i7;
                dVar.h = obj;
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
