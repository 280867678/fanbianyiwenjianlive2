package androidx.recyclerview.widget;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.recyclerview.widget.ThreadUtil;
import androidx.recyclerview.widget.TileList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: androidx.recyclerview.widget.v */
/* loaded from: classes.dex */
class MessageThreadUtil<T> implements ThreadUtil<T> {

    /* compiled from: MessageThreadUtil.java */
    /* renamed from: androidx.recyclerview.widget.v$1 */
    /* loaded from: classes.dex */
    class C10441 implements ThreadUtil.AbstractC0982b<T> {

        /* renamed from: b */
        static final int f8052b = 1;

        /* renamed from: c */
        static final int f8053c = 2;

        /* renamed from: d */
        static final int f8054d = 3;

        /* renamed from: e */
        final /* synthetic */ ThreadUtil.AbstractC0982b f8056e;

        /* renamed from: a */
        final C1048a f8055a = new C1048a();

        /* renamed from: g */
        private final Handler f8058g = new Handler(Looper.getMainLooper());

        /* renamed from: h */
        private Runnable f8059h = new Runnable() { // from class: androidx.recyclerview.widget.v.1.1
            @Override // java.lang.Runnable
            public void run() {
                C1049b a = C10441.this.f8055a.m36049a();
                while (a != null) {
                    switch (a.f8076b) {
                        case 1:
                            C10441.this.f8056e.mo36060a(a.f8077c, a.f8078d);
                            break;
                        case 2:
                            C10441.this.f8056e.mo36059a(a.f8077c, (TileList.C0983a) a.f8082h);
                            break;
                        case 3:
                            C10441.this.f8056e.mo36057b(a.f8077c, a.f8078d);
                            break;
                        default:
                            Log.e("ThreadUtil", "Unsupported message, what=" + a.f8076b);
                            break;
                    }
                    a = C10441.this.f8055a.m36049a();
                }
            }
        };

        C10441(ThreadUtil.AbstractC0982b bVar) {
            this.f8056e = bVar;
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.AbstractC0982b
        /* renamed from: a */
        public void mo36060a(int i, int i2) {
            m36058a(C1049b.m36044a(1, i, i2));
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.AbstractC0982b
        /* renamed from: a */
        public void mo36059a(int i, TileList.C0983a<T> aVar) {
            m36058a(C1049b.m36042a(2, i, aVar));
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.AbstractC0982b
        /* renamed from: b */
        public void mo36057b(int i, int i2) {
            m36058a(C1049b.m36044a(3, i, i2));
        }

        /* renamed from: a */
        private void m36058a(C1049b bVar) {
            this.f8055a.m36046b(bVar);
            this.f8058g.post(this.f8059h);
        }
    }

    @Override // androidx.recyclerview.widget.ThreadUtil
    /* renamed from: a */
    public ThreadUtil.AbstractC0982b<T> mo36061a(ThreadUtil.AbstractC0982b<T> bVar) {
        return new C10441(bVar);
    }

    /* compiled from: MessageThreadUtil.java */
    /* renamed from: androidx.recyclerview.widget.v$2 */
    /* loaded from: classes.dex */
    class C10462 implements ThreadUtil.AbstractC0981a<T> {

        /* renamed from: c */
        static final int f8061c = 1;

        /* renamed from: d */
        static final int f8062d = 2;

        /* renamed from: e */
        static final int f8063e = 3;

        /* renamed from: f */
        static final int f8064f = 4;

        /* renamed from: g */
        final /* synthetic */ ThreadUtil.AbstractC0981a f8067g;

        /* renamed from: a */
        final C1048a f8065a = new C1048a();

        /* renamed from: i */
        private final Executor f8069i = AsyncTask.THREAD_POOL_EXECUTOR;

        /* renamed from: b */
        AtomicBoolean f8066b = new AtomicBoolean(false);

        /* renamed from: j */
        private Runnable f8070j = new Runnable() { // from class: androidx.recyclerview.widget.v.2.1
            @Override // java.lang.Runnable
            public void run() {
                while (true) {
                    C1049b a = C10462.this.f8065a.m36049a();
                    if (a != null) {
                        switch (a.f8076b) {
                            case 1:
                                C10462.this.f8065a.m36048a(1);
                                C10462.this.f8067g.mo36055a(a.f8077c);
                                break;
                            case 2:
                                C10462.this.f8065a.m36048a(2);
                                C10462.this.f8065a.m36048a(3);
                                C10462.this.f8067g.mo36053a(a.f8077c, a.f8078d, a.f8079e, a.f8080f, a.f8081g);
                                break;
                            case 3:
                                C10462.this.f8067g.mo36054a(a.f8077c, a.f8078d);
                                break;
                            case 4:
                                C10462.this.f8067g.mo36052a((TileList.C0983a) a.f8082h);
                                break;
                            default:
                                Log.e("ThreadUtil", "Unsupported message, what=" + a.f8076b);
                                break;
                        }
                    } else {
                        C10462.this.f8066b.set(false);
                        return;
                    }
                }
            }
        };

        C10462(ThreadUtil.AbstractC0981a aVar) {
            this.f8067g = aVar;
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.AbstractC0981a
        /* renamed from: a */
        public void mo36055a(int i) {
            m36050b(C1049b.m36042a(1, i, (Object) null));
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.AbstractC0981a
        /* renamed from: a */
        public void mo36053a(int i, int i2, int i3, int i4, int i5) {
            m36050b(C1049b.m36043a(2, i, i2, i3, i4, i5, null));
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.AbstractC0981a
        /* renamed from: a */
        public void mo36054a(int i, int i2) {
            m36051a(C1049b.m36044a(3, i, i2));
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.AbstractC0981a
        /* renamed from: a */
        public void mo36052a(TileList.C0983a<T> aVar) {
            m36051a(C1049b.m36042a(4, 0, aVar));
        }

        /* renamed from: a */
        private void m36051a(C1049b bVar) {
            this.f8065a.m36046b(bVar);
            m36056a();
        }

        /* renamed from: b */
        private void m36050b(C1049b bVar) {
            this.f8065a.m36047a(bVar);
            m36056a();
        }

        /* renamed from: a */
        private void m36056a() {
            if (this.f8066b.compareAndSet(false, true)) {
                this.f8069i.execute(this.f8070j);
            }
        }
    }

    @Override // androidx.recyclerview.widget.ThreadUtil
    /* renamed from: a */
    public ThreadUtil.AbstractC0981a<T> mo36062a(ThreadUtil.AbstractC0981a<T> aVar) {
        return new C10462(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessageThreadUtil.java */
    /* renamed from: androidx.recyclerview.widget.v$b */
    /* loaded from: classes.dex */
    public static class C1049b {

        /* renamed from: i */
        private static C1049b f8073i;

        /* renamed from: j */
        private static final Object f8074j = new Object();

        /* renamed from: a */
        C1049b f8075a;

        /* renamed from: b */
        public int f8076b;

        /* renamed from: c */
        public int f8077c;

        /* renamed from: d */
        public int f8078d;

        /* renamed from: e */
        public int f8079e;

        /* renamed from: f */
        public int f8080f;

        /* renamed from: g */
        public int f8081g;

        /* renamed from: h */
        public Object f8082h;

        C1049b() {
        }

        /* renamed from: a */
        void m36045a() {
            this.f8075a = null;
            this.f8081g = 0;
            this.f8080f = 0;
            this.f8079e = 0;
            this.f8078d = 0;
            this.f8077c = 0;
            this.f8076b = 0;
            this.f8082h = null;
            synchronized (f8074j) {
                if (f8073i != null) {
                    this.f8075a = f8073i;
                }
                f8073i = this;
            }
        }

        /* renamed from: a */
        static C1049b m36043a(int i, int i2, int i3, int i4, int i5, int i6, Object obj) {
            C1049b bVar;
            synchronized (f8074j) {
                if (f8073i == null) {
                    bVar = new C1049b();
                } else {
                    bVar = f8073i;
                    f8073i = f8073i.f8075a;
                    bVar.f8075a = null;
                }
                bVar.f8076b = i;
                bVar.f8077c = i2;
                bVar.f8078d = i3;
                bVar.f8079e = i4;
                bVar.f8080f = i5;
                bVar.f8081g = i6;
                bVar.f8082h = obj;
            }
            return bVar;
        }

        /* renamed from: a */
        static C1049b m36044a(int i, int i2, int i3) {
            return m36043a(i, i2, i3, 0, 0, 0, null);
        }

        /* renamed from: a */
        static C1049b m36042a(int i, int i2, Object obj) {
            return m36043a(i, i2, 0, 0, 0, 0, obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessageThreadUtil.java */
    /* renamed from: androidx.recyclerview.widget.v$a */
    /* loaded from: classes.dex */
    public static class C1048a {

        /* renamed from: a */
        private C1049b f8072a;

        C1048a() {
        }

        /* renamed from: a */
        synchronized C1049b m36049a() {
            if (this.f8072a == null) {
                return null;
            }
            C1049b bVar = this.f8072a;
            this.f8072a = this.f8072a.f8075a;
            return bVar;
        }

        /* renamed from: a */
        synchronized void m36047a(C1049b bVar) {
            bVar.f8075a = this.f8072a;
            this.f8072a = bVar;
        }

        /* renamed from: b */
        synchronized void m36046b(C1049b bVar) {
            if (this.f8072a == null) {
                this.f8072a = bVar;
                return;
            }
            C1049b bVar2 = this.f8072a;
            while (bVar2.f8075a != null) {
                bVar2 = bVar2.f8075a;
            }
            bVar2.f8075a = bVar;
        }

        /* renamed from: a */
        synchronized void m36048a(int i) {
            while (this.f8072a != null && this.f8072a.f8076b == i) {
                C1049b bVar = this.f8072a;
                this.f8072a = this.f8072a.f8075a;
                bVar.m36045a();
            }
            if (this.f8072a != null) {
                C1049b bVar2 = this.f8072a;
                C1049b bVar3 = bVar2.f8075a;
                while (bVar3 != null) {
                    C1049b bVar4 = bVar3.f8075a;
                    if (bVar3.f8076b == i) {
                        bVar2.f8075a = bVar4;
                        bVar3.m36045a();
                    } else {
                        bVar2 = bVar3;
                    }
                    bVar3 = bVar4;
                }
            }
        }
    }
}
