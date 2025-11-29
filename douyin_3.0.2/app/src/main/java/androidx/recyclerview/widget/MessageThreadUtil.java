package androidx.recyclerview.widget;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.recyclerview.widget.ThreadUtil;
import androidx.recyclerview.widget.TileList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: androidx.recyclerview.widget.u */
/* loaded from: classes.dex */
class MessageThreadUtil<T> implements ThreadUtil<T> {

    /* compiled from: MessageThreadUtil.java */
    /* renamed from: androidx.recyclerview.widget.u$1 */
    /* loaded from: classes.dex */
    class C08991 implements ThreadUtil.AbstractC0847b<T> {

        /* renamed from: b */
        static final int f6765b = 1;

        /* renamed from: c */
        static final int f6766c = 2;

        /* renamed from: d */
        static final int f6767d = 3;

        /* renamed from: e */
        final /* synthetic */ ThreadUtil.AbstractC0847b f6769e;

        /* renamed from: a */
        final C0903a f6768a = new C0903a();

        /* renamed from: g */
        private final Handler f6771g = new Handler(Looper.getMainLooper());

        /* renamed from: h */
        private Runnable f6772h = new Runnable() { // from class: androidx.recyclerview.widget.u.1.1
            @Override // java.lang.Runnable
            public void run() {
                C0904b a = C08991.this.f6768a.m32000a();
                while (a != null) {
                    switch (a.f6789b) {
                        case 1:
                            C08991.this.f6769e.mo32011a(a.f6790c, a.f6791d);
                            break;
                        case 2:
                            C08991.this.f6769e.mo32010a(a.f6790c, (TileList.C0848a) a.f6795h);
                            break;
                        case 3:
                            C08991.this.f6769e.mo32008b(a.f6790c, a.f6791d);
                            break;
                        default:
                            Log.e("ThreadUtil", "Unsupported message, what=" + a.f6789b);
                            break;
                    }
                    a = C08991.this.f6768a.m32000a();
                }
            }
        };

        C08991(ThreadUtil.AbstractC0847b bVar) {
            this.f6769e = bVar;
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.AbstractC0847b
        /* renamed from: a */
        public void mo32011a(int i, int i2) {
            m32009a(C0904b.m31995a(1, i, i2));
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.AbstractC0847b
        /* renamed from: a */
        public void mo32010a(int i, TileList.C0848a<T> aVar) {
            m32009a(C0904b.m31993a(2, i, aVar));
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.AbstractC0847b
        /* renamed from: b */
        public void mo32008b(int i, int i2) {
            m32009a(C0904b.m31995a(3, i, i2));
        }

        /* renamed from: a */
        private void m32009a(C0904b bVar) {
            this.f6768a.m31997b(bVar);
            this.f6771g.post(this.f6772h);
        }
    }

    @Override // androidx.recyclerview.widget.ThreadUtil
    /* renamed from: a */
    public ThreadUtil.AbstractC0847b<T> mo32012a(ThreadUtil.AbstractC0847b<T> bVar) {
        return new C08991(bVar);
    }

    /* compiled from: MessageThreadUtil.java */
    /* renamed from: androidx.recyclerview.widget.u$2 */
    /* loaded from: classes.dex */
    class C09012 implements ThreadUtil.AbstractC0846a<T> {

        /* renamed from: c */
        static final int f6774c = 1;

        /* renamed from: d */
        static final int f6775d = 2;

        /* renamed from: e */
        static final int f6776e = 3;

        /* renamed from: f */
        static final int f6777f = 4;

        /* renamed from: g */
        final /* synthetic */ ThreadUtil.AbstractC0846a f6780g;

        /* renamed from: a */
        final C0903a f6778a = new C0903a();

        /* renamed from: i */
        private final Executor f6782i = AsyncTask.THREAD_POOL_EXECUTOR;

        /* renamed from: b */
        AtomicBoolean f6779b = new AtomicBoolean(false);

        /* renamed from: j */
        private Runnable f6783j = new Runnable() { // from class: androidx.recyclerview.widget.u.2.1
            @Override // java.lang.Runnable
            public void run() {
                while (true) {
                    C0904b a = C09012.this.f6778a.m32000a();
                    if (a != null) {
                        switch (a.f6789b) {
                            case 1:
                                C09012.this.f6778a.m31999a(1);
                                C09012.this.f6780g.mo32006a(a.f6790c);
                                break;
                            case 2:
                                C09012.this.f6778a.m31999a(2);
                                C09012.this.f6778a.m31999a(3);
                                C09012.this.f6780g.mo32004a(a.f6790c, a.f6791d, a.f6792e, a.f6793f, a.f6794g);
                                break;
                            case 3:
                                C09012.this.f6780g.mo32005a(a.f6790c, a.f6791d);
                                break;
                            case 4:
                                C09012.this.f6780g.mo32003a((TileList.C0848a) a.f6795h);
                                break;
                            default:
                                Log.e("ThreadUtil", "Unsupported message, what=" + a.f6789b);
                                break;
                        }
                    } else {
                        C09012.this.f6779b.set(false);
                        return;
                    }
                }
            }
        };

        C09012(ThreadUtil.AbstractC0846a aVar) {
            this.f6780g = aVar;
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.AbstractC0846a
        /* renamed from: a */
        public void mo32006a(int i) {
            m32001b(C0904b.m31993a(1, i, (Object) null));
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.AbstractC0846a
        /* renamed from: a */
        public void mo32004a(int i, int i2, int i3, int i4, int i5) {
            m32001b(C0904b.m31994a(2, i, i2, i3, i4, i5, null));
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.AbstractC0846a
        /* renamed from: a */
        public void mo32005a(int i, int i2) {
            m32002a(C0904b.m31995a(3, i, i2));
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.AbstractC0846a
        /* renamed from: a */
        public void mo32003a(TileList.C0848a<T> aVar) {
            m32002a(C0904b.m31993a(4, 0, aVar));
        }

        /* renamed from: a */
        private void m32002a(C0904b bVar) {
            this.f6778a.m31997b(bVar);
            m32007a();
        }

        /* renamed from: b */
        private void m32001b(C0904b bVar) {
            this.f6778a.m31998a(bVar);
            m32007a();
        }

        /* renamed from: a */
        private void m32007a() {
            if (this.f6779b.compareAndSet(false, true)) {
                this.f6782i.execute(this.f6783j);
            }
        }
    }

    @Override // androidx.recyclerview.widget.ThreadUtil
    /* renamed from: a */
    public ThreadUtil.AbstractC0846a<T> mo32013a(ThreadUtil.AbstractC0846a<T> aVar) {
        return new C09012(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessageThreadUtil.java */
    /* renamed from: androidx.recyclerview.widget.u$b */
    /* loaded from: classes.dex */
    public static class C0904b {

        /* renamed from: i */
        private static C0904b f6786i;

        /* renamed from: j */
        private static final Object f6787j = new Object();

        /* renamed from: a */
        C0904b f6788a;

        /* renamed from: b */
        public int f6789b;

        /* renamed from: c */
        public int f6790c;

        /* renamed from: d */
        public int f6791d;

        /* renamed from: e */
        public int f6792e;

        /* renamed from: f */
        public int f6793f;

        /* renamed from: g */
        public int f6794g;

        /* renamed from: h */
        public Object f6795h;

        C0904b() {
        }

        /* renamed from: a */
        void m31996a() {
            this.f6788a = null;
            this.f6794g = 0;
            this.f6793f = 0;
            this.f6792e = 0;
            this.f6791d = 0;
            this.f6790c = 0;
            this.f6789b = 0;
            this.f6795h = null;
            synchronized (f6787j) {
                if (f6786i != null) {
                    this.f6788a = f6786i;
                }
                f6786i = this;
            }
        }

        /* renamed from: a */
        static C0904b m31994a(int i, int i2, int i3, int i4, int i5, int i6, Object obj) {
            C0904b bVar;
            synchronized (f6787j) {
                if (f6786i == null) {
                    bVar = new C0904b();
                } else {
                    bVar = f6786i;
                    f6786i = f6786i.f6788a;
                    bVar.f6788a = null;
                }
                bVar.f6789b = i;
                bVar.f6790c = i2;
                bVar.f6791d = i3;
                bVar.f6792e = i4;
                bVar.f6793f = i5;
                bVar.f6794g = i6;
                bVar.f6795h = obj;
            }
            return bVar;
        }

        /* renamed from: a */
        static C0904b m31995a(int i, int i2, int i3) {
            return m31994a(i, i2, i3, 0, 0, 0, null);
        }

        /* renamed from: a */
        static C0904b m31993a(int i, int i2, Object obj) {
            return m31994a(i, i2, 0, 0, 0, 0, obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessageThreadUtil.java */
    /* renamed from: androidx.recyclerview.widget.u$a */
    /* loaded from: classes.dex */
    public static class C0903a {

        /* renamed from: a */
        private C0904b f6785a;

        C0903a() {
        }

        /* renamed from: a */
        synchronized C0904b m32000a() {
            if (this.f6785a == null) {
                return null;
            }
            C0904b bVar = this.f6785a;
            this.f6785a = this.f6785a.f6788a;
            return bVar;
        }

        /* renamed from: a */
        synchronized void m31998a(C0904b bVar) {
            bVar.f6788a = this.f6785a;
            this.f6785a = bVar;
        }

        /* renamed from: b */
        synchronized void m31997b(C0904b bVar) {
            if (this.f6785a == null) {
                this.f6785a = bVar;
                return;
            }
            C0904b bVar2 = this.f6785a;
            while (bVar2.f6788a != null) {
                bVar2 = bVar2.f6788a;
            }
            bVar2.f6788a = bVar;
        }

        /* renamed from: a */
        synchronized void m31999a(int i) {
            while (this.f6785a != null && this.f6785a.f6789b == i) {
                C0904b bVar = this.f6785a;
                this.f6785a = this.f6785a.f6788a;
                bVar.m31996a();
            }
            if (this.f6785a != null) {
                C0904b bVar2 = this.f6785a;
                C0904b bVar3 = bVar2.f6788a;
                while (bVar3 != null) {
                    C0904b bVar4 = bVar3.f6788a;
                    if (bVar3.f6789b == i) {
                        bVar2.f6788a = bVar4;
                        bVar3.m31996a();
                    } else {
                        bVar2 = bVar3;
                    }
                    bVar3 = bVar4;
                }
            }
        }
    }
}
