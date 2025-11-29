package e.t.a.h.f.k.n.a.a.a.a;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuContext;
import com.slzhibo.library.ui.view.widget.danmu.tv.cjump.jni.NativeBitmapFactory;
import e.t.a.h.f.k.n.a.a.a.a.h;
import e.t.a.h.f.k.n.a.a.a.b.a.d;
import e.t.a.h.f.k.n.a.a.a.b.a.f;
import e.t.a.h.f.k.n.a.a.a.b.a.k;
import e.t.a.h.f.k.n.a.a.a.b.a.l;
import e.t.a.h.f.k.n.a.a.a.b.a.m;
import e.t.a.h.f.k.n.a.a.a.b.a.n;
import e.t.a.h.f.k.n.a.a.a.b.a.r.h;
import e.t.a.h.f.k.n.a.a.a.b.c.a;

/* compiled from: CacheManagingDrawTask.java */
/* loaded from: classes2.dex */
public class a extends e {
    public int u;
    public b v;
    public f w;
    public final Object x = new Object();
    public int y;

    /* compiled from: CacheManagingDrawTask.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class RunnableC0140a implements Runnable {
        public RunnableC0140a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f13336e.c();
        }
    }

    /* compiled from: CacheManagingDrawTask.java */
    /* loaded from: classes2.dex */
    public class b implements k {

        /* renamed from: a  reason: collision with root package name */
        public HandlerThread f13257a;

        /* renamed from: e  reason: collision with root package name */
        public int f13261e;

        /* renamed from: g  reason: collision with root package name */
        public int f13263g;

        /* renamed from: h  reason: collision with root package name */
        public f f13264h;

        /* renamed from: b  reason: collision with root package name */
        public e.t.a.h.f.k.n.a.a.a.b.a.r.e f13258b = new e.t.a.h.f.k.n.a.a.a.b.a.r.e();

        /* renamed from: c  reason: collision with root package name */
        public h f13259c = new h();

        /* renamed from: d  reason: collision with root package name */
        public e.t.a.h.f.k.n.a.a.a.b.a.s.b<e.t.a.h.f.k.n.a.a.a.b.a.r.f> f13260d = e.t.a.h.f.k.n.a.a.a.b.a.s.e.a(this.f13259c, 800);

        /* renamed from: i  reason: collision with root package name */
        public boolean f13265i = false;

        /* renamed from: f  reason: collision with root package name */
        public int f13262f = 0;

        /* compiled from: CacheManagingDrawTask.java */
        /* renamed from: e.t.a.h.f.k.n.a.a.a.a.a$b$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class C0141a extends l.c<e.t.a.h.f.k.n.a.a.a.b.a.d> {
            public C0141a() {
            }

            public int a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar) {
                b.this.a(true, dVar, (e.t.a.h.f.k.n.a.a.a.b.a.d) null);
                return 0;
            }
        }

        /* compiled from: CacheManagingDrawTask.java */
        /* renamed from: e.t.a.h.f.k.n.a.a.a.a.a$b$b  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class C0142b extends l.c<e.t.a.h.f.k.n.a.a.a.b.a.d> {
            public C0142b() {
            }

            public int a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar) {
                if (!dVar.q()) {
                    return 0;
                }
                b.this.a(true, dVar, (e.t.a.h.f.k.n.a.a.a.b.a.d) null);
                return 2;
            }
        }

        /* compiled from: CacheManagingDrawTask.java */
        /* loaded from: classes2.dex */
        public class c extends l.c<e.t.a.h.f.k.n.a.a.a.b.a.d> {
            public c() {
            }

            public int a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar) {
                if (!dVar.t()) {
                    return 1;
                }
                n<?> nVar = dVar.x;
                if (a.this.f13332a.p.f13409c == -1 && nVar != null && !nVar.d() && nVar.size() / a.this.u < a.this.f13332a.p.f13410d) {
                    return 0;
                }
                if (!b.this.f13265i) {
                    synchronized (a.this.x) {
                        try {
                            try {
                                a.this.x.wait(30L);
                            } catch (InterruptedException e2) {
                                e2.printStackTrace();
                                return 1;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                b.this.a(false, dVar, (e.t.a.h.f.k.n.a.a.a.b.a.d) null);
                return 2;
            }
        }

        /* compiled from: CacheManagingDrawTask.java */
        /* loaded from: classes2.dex */
        public class d extends l.b<e.t.a.h.f.k.n.a.a.a.b.a.d, e.t.a.h.f.k.n.a.a.a.b.a.d> {

            /* renamed from: a  reason: collision with root package name */
            public int f13269a = 0;

            /* renamed from: b  reason: collision with root package name */
            public e.t.a.h.f.k.n.a.a.a.b.a.d f13270b;

            /* renamed from: c  reason: collision with root package name */
            public final /* synthetic */ int f13271c;

            /* renamed from: d  reason: collision with root package name */
            public final /* synthetic */ e.t.a.h.f.k.n.a.a.a.b.a.d f13272d;

            /* renamed from: e  reason: collision with root package name */
            public final /* synthetic */ boolean f13273e;

            /* renamed from: f  reason: collision with root package name */
            public final /* synthetic */ int f13274f;

            public d(b bVar, int i2, e.t.a.h.f.k.n.a.a.a.b.a.d dVar, boolean z, int i3) {
                this.f13271c = i2;
                this.f13272d = dVar;
                this.f13273e = z;
                this.f13274f = i3;
            }

            public int a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar) {
                int i2 = this.f13269a;
                this.f13269a = i2 + 1;
                if (i2 >= this.f13271c) {
                    return 1;
                }
                n<?> d2 = dVar.d();
                if (!(d2 == null || d2.get() == null)) {
                    float f2 = dVar.o;
                    e.t.a.h.f.k.n.a.a.a.b.a.d dVar2 = this.f13272d;
                    if (f2 == dVar2.o && dVar.p == dVar2.p && dVar.j == dVar2.j && dVar.l == dVar2.l && dVar.f13356f == dVar2.f13356f && dVar.f13353c.equals(dVar2.f13353c) && dVar.f13355e == this.f13272d.f13355e) {
                        this.f13270b = dVar;
                        return 1;
                    } else if (this.f13273e) {
                        return 0;
                    } else {
                        if (!dVar.t()) {
                            return 1;
                        }
                        if (d2.d()) {
                            return 0;
                        }
                        float e2 = d2.e() - this.f13272d.o;
                        float c2 = d2.c() - this.f13272d.p;
                        if (e2 >= 0.0f) {
                            int i3 = this.f13274f;
                            if (e2 <= i3 && c2 >= 0.0f && c2 <= i3) {
                                this.f13270b = dVar;
                                return 1;
                            }
                        }
                    }
                }
                return 0;
            }

            public e.t.a.h.f.k.n.a.a.a.b.a.d c() {
                return this.f13270b;
            }
        }

        /* compiled from: CacheManagingDrawTask.java */
        /* loaded from: classes2.dex */
        public class e extends l.c<e.t.a.h.f.k.n.a.a.a.b.a.d> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ int f13275a;

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ boolean f13276b;

            public e(int i2, boolean z) {
                this.f13275a = i2;
                this.f13276b = z;
            }

            public int a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar) {
                if (b.this.f13265i || b.this.f13262f + this.f13275a <= b.this.f13261e) {
                    return 1;
                }
                if (!dVar.t() && !dVar.m()) {
                    return this.f13276b ? 1 : 0;
                }
                b.this.a(false, dVar, (e.t.a.h.f.k.n.a.a.a.b.a.d) null);
                return 2;
            }
        }

        /* compiled from: CacheManagingDrawTask.java */
        /* loaded from: classes2.dex */
        public class f extends Handler {

            /* renamed from: a  reason: collision with root package name */
            public boolean f13278a;

            /* renamed from: b  reason: collision with root package name */
            public boolean f13279b;

            /* renamed from: c  reason: collision with root package name */
            public boolean f13280c;

            /* renamed from: d  reason: collision with root package name */
            public boolean f13281d;

            /* compiled from: CacheManagingDrawTask.java */
            /* renamed from: e.t.a.h.f.k.n.a.a.a.a.a$b$f$a  reason: collision with other inner class name */
            /* loaded from: classes2.dex */
            public class C0143a extends l.c<e.t.a.h.f.k.n.a.a.a.b.a.d> {
                public C0143a() {
                }

                public int a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar) {
                    if (f.this.f13278a || f.this.f13281d) {
                        return 1;
                    }
                    if (!dVar.l()) {
                        DanmakuContext danmakuContext = a.this.f13332a;
                        danmakuContext.n.a(dVar, 0, 0, null, true, danmakuContext);
                    }
                    if (dVar.m()) {
                        return 0;
                    }
                    if (!dVar.o()) {
                        dVar.a((m) a.this.f13333b, true);
                    }
                    if (!dVar.r()) {
                        dVar.b(a.this.f13333b, true);
                    }
                    return 0;
                }
            }

            /* compiled from: CacheManagingDrawTask.java */
            /* renamed from: e.t.a.h.f.k.n.a.a.a.a.a$b$f$b  reason: collision with other inner class name */
            /* loaded from: classes2.dex */
            public class C0144b extends l.c<e.t.a.h.f.k.n.a.a.a.b.a.d> {

                /* renamed from: a  reason: collision with root package name */
                public int f13284a = 0;

                /* renamed from: b  reason: collision with root package name */
                public int f13285b = 0;

                /* renamed from: c  reason: collision with root package name */
                public final /* synthetic */ e.t.a.h.f.k.n.a.a.a.b.a.d f13286c;

                /* renamed from: d  reason: collision with root package name */
                public final /* synthetic */ boolean f13287d;

                /* renamed from: e  reason: collision with root package name */
                public final /* synthetic */ int f13288e;

                /* renamed from: f  reason: collision with root package name */
                public final /* synthetic */ long f13289f;

                /* renamed from: g  reason: collision with root package name */
                public final /* synthetic */ long f13290g;

                /* renamed from: h  reason: collision with root package name */
                public final /* synthetic */ long f13291h;

                public C0144b(e.t.a.h.f.k.n.a.a.a.b.a.d dVar, boolean z, int i2, long j, long j2, long j3) {
                    this.f13286c = dVar;
                    this.f13287d = z;
                    this.f13288e = i2;
                    this.f13289f = j;
                    this.f13290g = j2;
                    this.f13291h = j3;
                }

                public int a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar) {
                    b bVar;
                    if (f.this.f13278a || f.this.f13281d || this.f13286c.a() < a.this.f13338g.f13360a) {
                        return 1;
                    }
                    n<?> d2 = dVar.d();
                    if (d2 != null && d2.get() != null) {
                        return 0;
                    }
                    if (!this.f13287d && (dVar.t() || !dVar.q())) {
                        return 0;
                    }
                    if (!dVar.l()) {
                        DanmakuContext danmakuContext = a.this.f13332a;
                        danmakuContext.n.a(dVar, this.f13284a, this.f13288e, null, true, danmakuContext);
                    }
                    if (dVar.n == 0 && dVar.m()) {
                        return 0;
                    }
                    if (dVar.k() == 1) {
                        int a2 = (int) ((dVar.a() - this.f13289f) / a.this.f13332a.o.f13419f);
                        if (this.f13285b == a2) {
                            this.f13284a++;
                        } else {
                            this.f13284a = 0;
                            this.f13285b = a2;
                        }
                    }
                    if (!this.f13287d && !f.this.f13279b) {
                        try {
                            synchronized (a.this.x) {
                                a.this.x.wait(this.f13290g);
                            }
                        } catch (InterruptedException e2) {
                            e2.printStackTrace();
                            return 1;
                        }
                    }
                    f.this.a(dVar, false);
                    if (!this.f13287d) {
                        e.t.a.h.f.k.n.a.a.a.b.a.r.d dVar2 = a.this.f13332a.o;
                        if (e.t.a.h.f.k.n.a.a.a.b.d.b.a() - this.f13291h >= bVar.f13263g * 3800) {
                            return 1;
                        }
                    }
                    return 0;
                }
            }

            public f(Looper looper) {
                super(looper);
            }

            public final void d() {
                l lVar;
                try {
                    long j = a.this.f13338g.f13360a;
                    lVar = a.this.f13334c.a(j - a.this.f13332a.o.f13419f, (a.this.f13332a.o.f13419f * 2) + j);
                } catch (Exception unused) {
                    lVar = null;
                }
                if (lVar != null && !lVar.isEmpty()) {
                    lVar.a(new C0143a());
                }
            }

            public void e() {
                this.f13281d = true;
            }

            public void f() {
                sendEmptyMessage(18);
                this.f13278a = false;
                removeMessages(16);
                sendEmptyMessage(16);
                sendEmptyMessageDelayed(4, a.this.f13332a.o.f13419f);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i2 = message.what;
                switch (i2) {
                    case 1:
                        b.this.f();
                        for (int i3 = 0; i3 < 300; i3++) {
                            b.this.f13260d.a(new e.t.a.h.f.k.n.a.a.a.b.a.r.f());
                        }
                        break;
                    case 2:
                        a((e.t.a.h.f.k.n.a.a.a.b.a.d) message.obj);
                        return;
                    case 3:
                        removeMessages(3);
                        a aVar = a.this;
                        boolean z = (aVar.f13336e != null && !aVar.l) || this.f13280c;
                        b(z);
                        if (z) {
                            this.f13280c = false;
                        }
                        a aVar2 = a.this;
                        h.a aVar3 = aVar2.f13336e;
                        if (!(aVar3 == null || aVar2.l)) {
                            aVar3.a();
                            a.this.l = true;
                            return;
                        }
                        return;
                    case 4:
                        b.this.c();
                        return;
                    case 5:
                        Long l = (Long) message.obj;
                        if (l != null) {
                            long longValue = l.longValue();
                            long j = a.this.w.f13360a;
                            a.this.w.b(longValue);
                            this.f13280c = true;
                            long g2 = b.this.g();
                            if (longValue <= j) {
                                b bVar = b.this;
                                if (g2 - longValue <= a.this.f13332a.o.f13419f) {
                                    bVar.c();
                                    b(true);
                                    f();
                                    return;
                                }
                            }
                            b.this.f();
                            b(true);
                            f();
                            return;
                        }
                        return;
                    case 6:
                        removeCallbacksAndMessages(null);
                        this.f13278a = true;
                        b.this.e();
                        b.this.b();
                        getLooper().quit();
                        return;
                    case 7:
                        b.this.e();
                        e.t.a.h.f.k.n.a.a.a.b.a.f fVar = a.this.w;
                        a aVar4 = a.this;
                        fVar.b(aVar4.f13338g.f13360a - aVar4.f13332a.o.f13419f);
                        this.f13280c = true;
                        return;
                    case 8:
                        b.this.f();
                        a.this.w.b(a.this.f13338g.f13360a);
                        return;
                    case 9:
                        b.this.f();
                        a.this.w.b(a.this.f13338g.f13360a);
                        a.this.e();
                        return;
                    default:
                        switch (i2) {
                            case 16:
                                break;
                            case 17:
                                e.t.a.h.f.k.n.a.a.a.b.a.d dVar = (e.t.a.h.f.k.n.a.a.a.b.a.d) message.obj;
                                if (dVar != null) {
                                    n<?> d2 = dVar.d();
                                    if (!((dVar.I & 1) != 0) && d2 != null && d2.get() != null && !d2.d()) {
                                        a aVar5 = a.this;
                                        dVar.x = e.t.a.h.f.k.n.a.a.a.b.d.a.a(dVar, aVar5.f13333b, (e.t.a.h.f.k.n.a.a.a.b.a.r.f) dVar.x, aVar5.f13332a.p.f13407a);
                                        b.this.a(dVar, 0, true);
                                        return;
                                    } else if (dVar.y) {
                                        b.this.b(dVar);
                                        b(dVar);
                                        return;
                                    } else {
                                        if (d2 != null && d2.d()) {
                                            d2.destroy();
                                        }
                                        b.this.a(true, dVar, (e.t.a.h.f.k.n.a.a.a.b.a.d) null);
                                        a(dVar);
                                        return;
                                    }
                                } else {
                                    return;
                                }
                            case 18:
                                this.f13281d = false;
                                return;
                            default:
                                return;
                        }
                }
                long b2 = b();
                if (b2 <= 0) {
                    b2 = a.this.f13332a.o.f13419f / 2;
                }
                sendEmptyMessageDelayed(16, b2);
            }

            public final long b() {
                long j = a.this.w.f13360a;
                b bVar = b.this;
                a aVar = a.this;
                long j2 = aVar.f13338g.f13360a;
                DanmakuContext danmakuContext = aVar.f13332a;
                if (j <= j2 - danmakuContext.o.f13419f) {
                    if (danmakuContext.p.f13409c != -1) {
                        bVar.f();
                    }
                    a.this.w.b(a.this.f13338g.f13360a);
                    sendEmptyMessage(3);
                    return 0L;
                }
                float h2 = bVar.h();
                e.t.a.h.f.k.n.a.a.a.b.a.d a2 = b.this.f13258b.a();
                long a3 = a2 != null ? a2.a() - a.this.f13338g.f13360a : 0L;
                a aVar2 = a.this;
                long j3 = aVar2.f13332a.o.f13419f;
                long j4 = 2 * j3;
                if (h2 < 0.6f && a3 > j3) {
                    aVar2.w.b(a.this.f13338g.f13360a);
                    removeMessages(3);
                    sendEmptyMessage(3);
                    return 0L;
                } else if (h2 > 0.4f && a3 < (-j4)) {
                    removeMessages(4);
                    sendEmptyMessage(4);
                    return 0L;
                } else if (h2 >= 0.9f) {
                    return 0L;
                } else {
                    long j5 = a.this.w.f13360a - a.this.f13338g.f13360a;
                    if (a2 != null && a2.t()) {
                        a aVar3 = a.this;
                        if (j5 < (-aVar3.f13332a.o.f13419f)) {
                            aVar3.w.b(a.this.f13338g.f13360a);
                            sendEmptyMessage(8);
                            sendEmptyMessage(3);
                            return 0L;
                        }
                    }
                    if (j5 > j4) {
                        return 0L;
                    }
                    removeMessages(3);
                    sendEmptyMessage(3);
                    return 0L;
                }
            }

            public void c() {
                this.f13278a = true;
                sendEmptyMessage(6);
            }

            public final void a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar, e.t.a.h.f.k.n.a.a.a.b.a.r.f fVar) {
                if (fVar == null) {
                    fVar = (e.t.a.h.f.k.n.a.a.a.b.a.r.f) dVar.x;
                }
                dVar.x = null;
                if (fVar != null) {
                    fVar.destroy();
                    b.this.f13260d.a(fVar);
                }
            }

            public final byte a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar, boolean z) {
                e.t.a.h.f.k.n.a.a.a.b.a.r.f fVar;
                if (!dVar.o()) {
                    dVar.a((m) a.this.f13333b, true);
                }
                try {
                    e.t.a.h.f.k.n.a.a.a.b.a.d a2 = b.this.a(dVar, true, a.this.f13332a.p.f13412f);
                    fVar = a2 != null ? (e.t.a.h.f.k.n.a.a.a.b.a.r.f) a2.x : null;
                } catch (Exception unused) {
                    fVar = null;
                } catch (OutOfMemoryError unused2) {
                    fVar = null;
                }
                try {
                    if (fVar != null) {
                        fVar.g();
                        dVar.x = fVar;
                        a.this.v.a(dVar, 0, z);
                        return (byte) 0;
                    }
                    e.t.a.h.f.k.n.a.a.a.b.a.d a3 = b.this.a(dVar, false, a.this.f13332a.p.f13413g);
                    if (a3 != null) {
                        fVar = (e.t.a.h.f.k.n.a.a.a.b.a.r.f) a3.x;
                    }
                    if (fVar != null) {
                        a3.x = null;
                        dVar.x = e.t.a.h.f.k.n.a.a.a.b.d.a.a(dVar, a.this.f13333b, fVar, a.this.f13332a.p.f13407a);
                        a.this.v.a(dVar, 0, z);
                        return (byte) 0;
                    }
                    int a4 = e.t.a.h.f.k.n.a.a.a.b.d.a.a((int) dVar.o, (int) dVar.p, a.this.f13332a.p.f13407a / 8);
                    if (a4 * 2 > a.this.u) {
                        return (byte) 1;
                    }
                    if (z || b.this.f13262f + a4 <= b.this.f13261e) {
                        e.t.a.h.f.k.n.a.a.a.b.a.r.f a5 = e.t.a.h.f.k.n.a.a.a.b.d.a.a(dVar, a.this.f13333b, b.this.f13260d.acquire(), a.this.f13332a.p.f13407a);
                        dVar.x = a5;
                        boolean a6 = a.this.v.a(dVar, b.this.c(dVar), z);
                        if (!a6) {
                            a(dVar, a5);
                        }
                        return !a6 ? 1 : 0 ? (byte) 1 : (byte) 0;
                    }
                    a.this.v.a(a4, false);
                    return (byte) 1;
                } catch (Exception unused3) {
                    a(dVar, fVar);
                    return (byte) 1;
                } catch (OutOfMemoryError unused4) {
                    a(dVar, fVar);
                    return (byte) 1;
                }
            }

            /* JADX WARN: Code restructure failed: missing block: B:16:0x0069, code lost:
                r19.f13282e.j.w.b(r12);
             */
            /* JADX WARN: Code restructure failed: missing block: B:17:0x0074, code lost:
                return 0;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final long b(boolean r20) {
                /*
                    Method dump skipped, instructions count: 229
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: e.t.a.h.f.k.n.a.a.a.a.a.b.f.b(boolean):long");
            }

            public final void a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar) {
                if (dVar.t()) {
                    return;
                }
                if (dVar.a() > a.this.w.f13360a + a.this.f13332a.o.f13419f && !dVar.y) {
                    return;
                }
                if (dVar.n != 0 || !dVar.m()) {
                    n<?> d2 = dVar.d();
                    if (d2 == null || d2.get() == null) {
                        a(dVar, true);
                    }
                }
            }

            public void a() {
                sendEmptyMessage(1);
                sendEmptyMessageDelayed(4, a.this.f13332a.o.f13419f);
            }

            public void a(long j) {
                removeMessages(3);
                this.f13280c = true;
                sendEmptyMessage(18);
                a.this.w.b(a.this.f13338g.f13360a + j);
                sendEmptyMessage(3);
            }

            public boolean b(e.t.a.h.f.k.n.a.a.a.b.a.d dVar) {
                e.t.a.h.f.k.n.a.a.a.b.a.r.f fVar;
                if (!dVar.o()) {
                    dVar.a((m) a.this.f13333b, true);
                }
                try {
                } catch (Exception unused) {
                    fVar = null;
                } catch (OutOfMemoryError unused2) {
                    fVar = null;
                }
                try {
                    fVar = e.t.a.h.f.k.n.a.a.a.b.d.a.a(dVar, a.this.f13333b, b.this.f13260d.acquire(), a.this.f13332a.p.f13407a);
                    dVar.x = fVar;
                    return true;
                } catch (Exception unused3) {
                    if (fVar != null) {
                        b.this.f13260d.a(fVar);
                    }
                    dVar.x = null;
                    return false;
                } catch (OutOfMemoryError unused4) {
                    if (fVar != null) {
                        b.this.f13260d.a(fVar);
                    }
                    dVar.x = null;
                    return false;
                }
            }

            public void a(boolean z) {
                this.f13279b = !z;
            }
        }

        public b(int i2, int i3) {
            this.f13263g = 3;
            this.f13261e = i2;
            this.f13263g = i3;
        }

        public void i() {
            f fVar = this.f13264h;
            if (fVar != null) {
                fVar.removeMessages(3);
                this.f13264h.removeMessages(18);
                this.f13264h.e();
                this.f13264h.removeMessages(7);
                this.f13264h.sendEmptyMessage(7);
            }
        }

        public void j() {
            f fVar = this.f13264h;
            if (fVar != null) {
                fVar.removeMessages(4);
                this.f13264h.sendEmptyMessage(4);
            }
        }

        public void k() {
            f fVar = this.f13264h;
            if (fVar != null) {
                fVar.removeMessages(9);
                this.f13264h.sendEmptyMessage(9);
            }
        }

        public void l() {
            f fVar = this.f13264h;
            if (fVar != null) {
                fVar.f();
            } else {
                a();
            }
        }

        public void b(long j) {
            f fVar = this.f13264h;
            if (fVar != null) {
                fVar.e();
                this.f13264h.removeMessages(3);
                this.f13264h.obtainMessage(5, Long.valueOf(j)).sendToTarget();
            }
        }

        public int c(e.t.a.h.f.k.n.a.a.a.b.a.d dVar) {
            n<?> nVar = dVar.x;
            if (nVar == null || nVar.d()) {
                return 0;
            }
            return dVar.x.size();
        }

        public void d() {
            this.f13265i = true;
            synchronized (a.this.x) {
                a.this.x.notifyAll();
            }
            f fVar = this.f13264h;
            if (fVar != null) {
                fVar.removeCallbacksAndMessages(null);
                this.f13264h.c();
                this.f13264h = null;
            }
            HandlerThread handlerThread = this.f13257a;
            if (handlerThread != null) {
                try {
                    handlerThread.join();
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
                this.f13257a.quit();
                this.f13257a = null;
            }
        }

        public final void e() {
            e.t.a.h.f.k.n.a.a.a.b.a.r.e eVar = this.f13258b;
            if (eVar != null) {
                eVar.a(new C0141a());
                this.f13258b.clear();
            }
            this.f13262f = 0;
        }

        public final void f() {
            e.t.a.h.f.k.n.a.a.a.b.a.r.e eVar = this.f13258b;
            if (eVar != null) {
                eVar.a(new C0142b());
            }
        }

        public long g() {
            e.t.a.h.f.k.n.a.a.a.b.a.d a2;
            e.t.a.h.f.k.n.a.a.a.b.a.r.e eVar = this.f13258b;
            if (eVar == null || eVar.size() <= 0 || (a2 = this.f13258b.a()) == null) {
                return 0L;
            }
            return a2.a();
        }

        public float h() {
            int i2 = this.f13261e;
            if (i2 == 0) {
                return 0.0f;
            }
            return this.f13262f / i2;
        }

        public final void c() {
            this.f13258b.a(new c());
        }

        @Override // e.t.a.h.f.k.n.a.a.a.b.a.k
        public void a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar) {
            if (this.f13264h == null) {
                return;
            }
            if (!dVar.y || !dVar.z) {
                this.f13264h.obtainMessage(2, dVar).sendToTarget();
            } else if (!dVar.t()) {
                this.f13264h.b(dVar);
            }
        }

        public final long b(e.t.a.h.f.k.n.a.a.a.b.a.d dVar) {
            n<?> nVar = dVar.x;
            if (nVar == null) {
                return 0L;
            }
            if (nVar.d()) {
                nVar.b();
                dVar.x = null;
                return 0L;
            }
            long c2 = c(dVar);
            nVar.destroy();
            dVar.x = null;
            return c2;
        }

        public void a() {
            this.f13265i = false;
            if (this.f13257a == null) {
                this.f13257a = new HandlerThread("DFM Cache-Building Thread");
                this.f13257a.start();
            }
            if (this.f13264h == null) {
                this.f13264h = new f(this.f13257a.getLooper());
            }
            this.f13264h.a();
        }

        public final void b() {
            while (true) {
                e.t.a.h.f.k.n.a.a.a.b.a.r.f acquire = this.f13260d.acquire();
                if (acquire != null) {
                    acquire.destroy();
                } else {
                    return;
                }
            }
        }

        public void a(int i2) {
            f fVar = this.f13264h;
            if (fVar != null) {
                boolean z = true;
                if (i2 != 1) {
                    z = false;
                }
                fVar.a(z);
            }
        }

        public void a(boolean z, e.t.a.h.f.k.n.a.a.a.b.a.d dVar, e.t.a.h.f.k.n.a.a.a.b.a.d dVar2) {
            n<?> d2 = dVar.d();
            if (d2 != null) {
                long b2 = b(dVar);
                if (dVar.t()) {
                    a.this.f13332a.a().j().a(dVar);
                }
                if (b2 > 0) {
                    this.f13262f = (int) (this.f13262f - b2);
                    this.f13260d.a((e.t.a.h.f.k.n.a.a.a.b.a.r.f) d2);
                }
            }
        }

        public final boolean a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar, int i2, boolean z) {
            if (i2 > 0) {
                a(i2, z);
            }
            this.f13258b.c(dVar);
            this.f13262f += i2;
            return true;
        }

        public final e.t.a.h.f.k.n.a.a.a.b.a.d a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar, boolean z, int i2) {
            d dVar2 = new d(this, i2, dVar, z, (!z ? a.this.f13333b.b() * 2 : 0) + a.this.f13332a.p.f13411e);
            this.f13258b.a(dVar2);
            return (e.t.a.h.f.k.n.a.a.a.b.a.d) dVar2.c();
        }

        public final void a(int i2, boolean z) {
            this.f13258b.a(new e(i2, z));
        }

        public void a(long j) {
            f fVar = this.f13264h;
            if (fVar != null) {
                fVar.a(j);
            }
        }

        public void a(Runnable runnable) {
            f fVar = this.f13264h;
            if (fVar != null) {
                fVar.post(runnable);
            }
        }
    }

    public a(f fVar, DanmakuContext danmakuContext, h.a aVar) {
        super(fVar, danmakuContext, aVar);
        this.u = 2;
        NativeBitmapFactory.b();
        this.u = (int) Math.max(4194304.0f, ((float) Runtime.getRuntime().maxMemory()) * danmakuContext.p.f13408b);
        this.v = new b(this.u, 3);
        this.f13337f.a(this.v);
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.e, e.t.a.h.f.k.n.a.a.a.a.h
    public void prepare() {
        e.t.a.h.f.k.n.a.a.a.b.b.a aVar = this.f13335d;
        if (aVar != null) {
            b(aVar);
            this.v.a();
        }
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.e, e.t.a.h.f.k.n.a.a.a.a.h
    public void start() {
        super.start();
        NativeBitmapFactory.b();
        b bVar = this.v;
        if (bVar == null) {
            this.v = new b(this.u, 3);
            this.v.a();
            this.f13337f.a(this.v);
            return;
        }
        bVar.l();
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.e
    public void a(f fVar) {
        this.f13338g = fVar;
        this.w = new f();
        this.w.b(fVar.f13360a);
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.e
    public void b(d dVar) {
        super.b(dVar);
        b bVar = this.v;
        if (bVar != null) {
            int i2 = this.y + 1;
            this.y = i2;
            if (i2 > 5) {
                bVar.j();
                this.y = 0;
                return;
            }
            return;
        }
        n<?> d2 = dVar.d();
        if (d2 != null) {
            if (d2.d()) {
                d2.b();
            } else {
                d2.destroy();
            }
            dVar.x = null;
        }
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.e, e.t.a.h.f.k.n.a.a.a.a.h
    public void c() {
        super.c();
        f();
        this.f13337f.a((k) null);
        b bVar = this.v;
        if (bVar != null) {
            bVar.d();
            this.v = null;
        }
        NativeBitmapFactory.c();
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.e, e.t.a.h.f.k.n.a.a.a.a.h
    public void a(d dVar) {
        super.a(dVar);
        b bVar = this.v;
        if (bVar != null) {
            bVar.a(dVar);
        }
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.e, e.t.a.h.f.k.n.a.a.a.a.h
    public a.b a(e.t.a.h.f.k.n.a.a.a.b.a.b bVar) {
        b bVar2;
        a.b a2 = super.a(bVar);
        synchronized (this.x) {
            this.x.notify();
        }
        if (!(a2 == null || (bVar2 = this.v) == null || a2.k - a2.l >= -20)) {
            bVar2.j();
            this.v.a(-this.f13332a.o.f13419f);
        }
        return a2;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.e
    public boolean b(DanmakuContext danmakuContext, DanmakuContext.DanmakuConfigTag danmakuConfigTag, Object... objArr) {
        b bVar;
        b bVar2;
        if (!super.a(danmakuContext, danmakuConfigTag, objArr)) {
            if (DanmakuContext.DanmakuConfigTag.SCROLL_SPEED_FACTOR.equals(danmakuConfigTag)) {
                this.f13333b.a(this.f13332a.f5084c);
                e();
            } else if (danmakuConfigTag.isVisibilityRelatedTag()) {
                if (objArr != null && objArr.length > 0 && objArr[0] != null && ((!(objArr[0] instanceof Boolean) || ((Boolean) objArr[0]).booleanValue()) && (bVar2 = this.v) != null)) {
                    bVar2.a(0L);
                }
                e();
            } else if (DanmakuContext.DanmakuConfigTag.TRANSPARENCY.equals(danmakuConfigTag) || DanmakuContext.DanmakuConfigTag.SCALE_TEXTSIZE.equals(danmakuConfigTag) || DanmakuContext.DanmakuConfigTag.DANMAKU_STYLE.equals(danmakuConfigTag)) {
                if (DanmakuContext.DanmakuConfigTag.SCALE_TEXTSIZE.equals(danmakuConfigTag)) {
                    this.f13333b.a(this.f13332a.f5084c);
                }
                b bVar3 = this.v;
                if (bVar3 != null) {
                    bVar3.i();
                    this.v.a(-this.f13332a.o.f13419f);
                }
            } else {
                b bVar4 = this.v;
                if (bVar4 != null) {
                    bVar4.k();
                    this.v.a(0L);
                }
            }
        }
        if (this.f13336e == null || (bVar = this.v) == null) {
            return true;
        }
        bVar.a(new RunnableC0140a());
        return true;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.e, e.t.a.h.f.k.n.a.a.a.a.h
    public void a(long j) {
        super.a(j);
        if (this.v == null) {
            start();
        }
        this.v.b(j);
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.e, e.t.a.h.f.k.n.a.a.a.a.h
    public void a(int i2) {
        super.a(i2);
        b bVar = this.v;
        if (bVar != null) {
            bVar.a(i2);
        }
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.e, e.t.a.h.f.k.n.a.a.a.a.h
    public void a(long j, long j2, long j3) {
        super.a(j, j2, j3);
        b bVar = this.v;
        if (bVar != null) {
            bVar.b(j2);
        }
    }
}
