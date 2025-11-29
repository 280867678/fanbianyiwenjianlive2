package e.a.a.c;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.yalantis.ucrop.view.CropImageView;
import e.a.a.c.h;
import e.a.a.d.b.f;
import e.a.a.d.b.k;
import e.a.a.d.b.m;
import e.a.a.d.b.n;
import e.a.a.d.b.o;
import e.a.a.d.b.s.d;
import e.a.a.d.b.s.g;
import e.a.a.d.b.s.i;
import e.a.a.d.d.a;
import tv.cjump.jni.NativeBitmapFactory;

/* compiled from: CacheManagingDrawTask.java */
/* loaded from: classes.dex */
public class a extends e {
    private static final int A = 3;
    private int v;
    private b w;
    private f x;
    private final Object y = new Object();
    private int z;

    /* compiled from: CacheManagingDrawTask.java */
    /* renamed from: e.a.a.c.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class RunnableC0310a implements Runnable {
        RunnableC0310a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f11185e.c();
        }
    }

    /* compiled from: CacheManagingDrawTask.java */
    /* loaded from: classes.dex */
    public class b implements k {
        public static final byte RESULT_FAILED = 1;
        public static final byte RESULT_FAILED_OVERSIZE = 2;
        public static final byte RESULT_SUCCESS = 0;

        /* renamed from: k  reason: collision with root package name */
        private static final String f11102k = "CacheManager";

        /* renamed from: a  reason: collision with root package name */
        public HandlerThread f11103a;

        /* renamed from: e  reason: collision with root package name */
        private int f11107e;

        /* renamed from: g  reason: collision with root package name */
        private int f11109g;

        /* renamed from: h  reason: collision with root package name */
        private f f11110h;

        /* renamed from: b  reason: collision with root package name */
        e.a.a.d.b.s.f f11104b = new e.a.a.d.b.s.f();

        /* renamed from: c  reason: collision with root package name */
        i f11105c = new i();

        /* renamed from: d  reason: collision with root package name */
        e.a.a.d.b.t.b<g> f11106d = e.a.a.d.b.t.e.a(this.f11105c, 800);

        /* renamed from: i  reason: collision with root package name */
        private boolean f11111i = false;

        /* renamed from: f  reason: collision with root package name */
        private int f11108f = 0;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: CacheManagingDrawTask.java */
        /* renamed from: e.a.a.c.a$b$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0311a extends m.c<e.a.a.d.b.d> {
            C0311a() {
            }

            public int a(e.a.a.d.b.d dVar) {
                b.this.a(true, dVar, (e.a.a.d.b.d) null);
                return 0;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: CacheManagingDrawTask.java */
        /* renamed from: e.a.a.c.a$b$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0312b extends m.c<e.a.a.d.b.d> {
            C0312b() {
            }

            public int a(e.a.a.d.b.d dVar) {
                if (!dVar.q()) {
                    return 0;
                }
                b.this.a(true, dVar, (e.a.a.d.b.d) null);
                return 2;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: CacheManagingDrawTask.java */
        /* loaded from: classes.dex */
        public class c extends m.c<e.a.a.d.b.d> {
            c() {
            }

            public int a(e.a.a.d.b.d dVar) {
                if (!dVar.t()) {
                    return 1;
                }
                o<?> oVar = dVar.y;
                if (a.this.f11181a.B.f11273c == -1 && oVar != null && !oVar.S() && oVar.size() / a.this.v < a.this.f11181a.B.f11274d) {
                    return 0;
                }
                if (!b.this.f11111i) {
                    synchronized (a.this.y) {
                        try {
                            try {
                                a.this.y.wait(30L);
                            } catch (InterruptedException e2) {
                                e2.printStackTrace();
                                return 1;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                b.this.a(false, dVar, (e.a.a.d.b.d) null);
                return 2;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: CacheManagingDrawTask.java */
        /* loaded from: classes.dex */
        public class d extends m.b<e.a.a.d.b.d, e.a.a.d.b.d> {

            /* renamed from: a  reason: collision with root package name */
            int f11116a = 0;

            /* renamed from: b  reason: collision with root package name */
            e.a.a.d.b.d f11117b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ int f11118c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ e.a.a.d.b.d f11119d;

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ boolean f11120e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ int f11121f;

            d(int i2, e.a.a.d.b.d dVar, boolean z, int i3) {
                this.f11118c = i2;
                this.f11119d = dVar;
                this.f11120e = z;
                this.f11121f = i3;
            }

            public int a(e.a.a.d.b.d dVar) {
                int i2 = this.f11116a;
                this.f11116a = i2 + 1;
                if (i2 >= this.f11118c) {
                    return 1;
                }
                o<?> d2 = dVar.d();
                if (!(d2 == null || d2.get() == null)) {
                    float f2 = dVar.p;
                    e.a.a.d.b.d dVar2 = this.f11119d;
                    if (f2 == dVar2.p && dVar.q == dVar2.q && dVar.f11219k == dVar2.f11219k && dVar.m == dVar2.m && dVar.f11215g == dVar2.f11215g && dVar.f11211c.equals(dVar2.f11211c) && dVar.f11214f == this.f11119d.f11214f) {
                        this.f11117b = dVar;
                        return 1;
                    } else if (this.f11120e) {
                        return 0;
                    } else {
                        if (!dVar.t()) {
                            return 1;
                        }
                        if (d2.S()) {
                            return 0;
                        }
                        float V = d2.V() - this.f11119d.p;
                        float U = d2.U() - this.f11119d.q;
                        if (V >= CropImageView.DEFAULT_ASPECT_RATIO) {
                            int i3 = this.f11121f;
                            if (V <= i3 && U >= CropImageView.DEFAULT_ASPECT_RATIO && U <= i3) {
                                this.f11117b = dVar;
                                return 1;
                            }
                        }
                    }
                }
                return 0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // e.a.a.d.b.m.b
            public e.a.a.d.b.d c() {
                return this.f11117b;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: CacheManagingDrawTask.java */
        /* loaded from: classes.dex */
        public class e extends m.c<e.a.a.d.b.d> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ int f11123a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ boolean f11124b;

            e(int i2, boolean z) {
                this.f11123a = i2;
                this.f11124b = z;
            }

            public int a(e.a.a.d.b.d dVar) {
                if (b.this.f11111i || b.this.f11108f + this.f11123a <= b.this.f11107e) {
                    return 1;
                }
                if (!dVar.t() && !dVar.m()) {
                    return this.f11124b ? 1 : 0;
                }
                b.this.a(false, dVar, (e.a.a.d.b.d) null);
                return 2;
            }
        }

        /* compiled from: CacheManagingDrawTask.java */
        /* loaded from: classes.dex */
        public class f extends Handler {
            public static final int ADD_DANMAKU = 2;
            public static final int BUILD_CACHES = 3;
            public static final int CLEAR_ALL_CACHES = 7;
            public static final int CLEAR_OUTSIDE_CACHES = 8;
            public static final int CLEAR_OUTSIDE_CACHES_AND_RESET = 9;
            public static final int CLEAR_TIMEOUT_CACHES = 4;
            public static final int DISABLE_CANCEL_FLAG = 18;
            public static final int DISPATCH_ACTIONS = 16;
            public static final int QUIT = 6;
            public static final int REBUILD_CACHE = 17;
            public static final int SEEK = 5;

            /* renamed from: f  reason: collision with root package name */
            private static final int f11126f = 1;

            /* renamed from: a  reason: collision with root package name */
            private boolean f11127a;

            /* renamed from: b  reason: collision with root package name */
            private boolean f11128b;

            /* renamed from: c  reason: collision with root package name */
            private boolean f11129c;

            /* renamed from: d  reason: collision with root package name */
            private boolean f11130d;

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: CacheManagingDrawTask.java */
            /* renamed from: e.a.a.c.a$b$f$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            public class C0313a extends m.c<e.a.a.d.b.d> {
                C0313a() {
                }

                public int a(e.a.a.d.b.d dVar) {
                    if (f.this.f11127a || f.this.f11130d) {
                        return 1;
                    }
                    if (!dVar.l()) {
                        e.a.a.d.b.s.d dVar2 = a.this.f11181a;
                        dVar2.z.a(dVar, 0, 0, null, true, dVar2);
                    }
                    if (dVar.m()) {
                        return 0;
                    }
                    if (!dVar.o()) {
                        dVar.a((n) a.this.f11182b, true);
                    }
                    if (!dVar.r()) {
                        dVar.b(a.this.f11182b, true);
                    }
                    return 0;
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: CacheManagingDrawTask.java */
            /* renamed from: e.a.a.c.a$b$f$b  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            public class C0314b extends m.c<e.a.a.d.b.d> {

                /* renamed from: a  reason: collision with root package name */
                int f11133a = 0;

                /* renamed from: b  reason: collision with root package name */
                int f11134b = 0;

                /* renamed from: c  reason: collision with root package name */
                final /* synthetic */ e.a.a.d.b.d f11135c;

                /* renamed from: d  reason: collision with root package name */
                final /* synthetic */ boolean f11136d;

                /* renamed from: e  reason: collision with root package name */
                final /* synthetic */ int f11137e;

                /* renamed from: f  reason: collision with root package name */
                final /* synthetic */ long f11138f;

                /* renamed from: g  reason: collision with root package name */
                final /* synthetic */ long f11139g;

                /* renamed from: h  reason: collision with root package name */
                final /* synthetic */ long f11140h;

                C0314b(e.a.a.d.b.d dVar, boolean z, int i2, long j2, long j3, long j4) {
                    this.f11135c = dVar;
                    this.f11136d = z;
                    this.f11137e = i2;
                    this.f11138f = j2;
                    this.f11139g = j3;
                    this.f11140h = j4;
                }

                public int a(e.a.a.d.b.d dVar) {
                    b bVar;
                    if (f.this.f11127a || f.this.f11130d || this.f11135c.a() < a.this.f11187g.f11220a) {
                        return 1;
                    }
                    o<?> d2 = dVar.d();
                    if (d2 != null && d2.get() != null) {
                        return 0;
                    }
                    if (!this.f11136d && (dVar.t() || !dVar.q())) {
                        return 0;
                    }
                    if (!dVar.l()) {
                        e.a.a.d.b.s.d dVar2 = a.this.f11181a;
                        dVar2.z.a(dVar, this.f11133a, this.f11137e, null, true, dVar2);
                    }
                    if (dVar.o == 0 && dVar.m()) {
                        return 0;
                    }
                    if (dVar.k() == 1) {
                        int a2 = (int) ((dVar.a() - this.f11138f) / a.this.f11181a.A.f11295f);
                        if (this.f11134b == a2) {
                            this.f11133a++;
                        } else {
                            this.f11133a = 0;
                            this.f11134b = a2;
                        }
                    }
                    if (!this.f11136d && !f.this.f11128b) {
                        try {
                            synchronized (a.this.y) {
                                a.this.y.wait(this.f11139g);
                            }
                        } catch (InterruptedException e2) {
                            e2.printStackTrace();
                            return 1;
                        }
                    }
                    f.this.a(dVar, false);
                    if (!this.f11136d) {
                        e.a.a.d.b.s.e eVar = a.this.f11181a.A;
                        if (e.a.a.d.e.c.a() - this.f11140h >= bVar.f11109g * e.a.a.d.b.s.e.COMMON_DANMAKU_DURATION) {
                            return 1;
                        }
                    }
                    return 0;
                }
            }

            public f(Looper looper) {
                super(looper);
            }

            private long f() {
                long j2 = a.this.x.f11220a;
                b bVar = b.this;
                a aVar = a.this;
                long j3 = aVar.f11187g.f11220a;
                e.a.a.d.b.s.d dVar = aVar.f11181a;
                if (j2 <= j3 - dVar.A.f11295f) {
                    if (dVar.B.f11273c != -1) {
                        bVar.m();
                    }
                    a.this.x.b(a.this.f11187g.f11220a);
                    sendEmptyMessage(3);
                    return 0L;
                }
                float d2 = bVar.d();
                e.a.a.d.b.d a2 = b.this.f11104b.a();
                long a3 = a2 != null ? a2.a() - a.this.f11187g.f11220a : 0L;
                a aVar2 = a.this;
                long j4 = aVar2.f11181a.A.f11295f;
                long j5 = 2 * j4;
                if (d2 < 0.6f && a3 > j4) {
                    aVar2.x.b(a.this.f11187g.f11220a);
                    removeMessages(3);
                    sendEmptyMessage(3);
                    return 0L;
                } else if (d2 > 0.4f && a3 < (-j5)) {
                    removeMessages(4);
                    sendEmptyMessage(4);
                    return 0L;
                } else if (d2 >= 0.9f) {
                    return 0L;
                } else {
                    long j6 = a.this.x.f11220a - a.this.f11187g.f11220a;
                    if (a2 != null && a2.t()) {
                        a aVar3 = a.this;
                        if (j6 < (-aVar3.f11181a.A.f11295f)) {
                            aVar3.x.b(a.this.f11187g.f11220a);
                            sendEmptyMessage(8);
                            sendEmptyMessage(3);
                            return 0L;
                        }
                    }
                    if (j6 > j5) {
                        return 0L;
                    }
                    removeMessages(3);
                    sendEmptyMessage(3);
                    return 0L;
                }
            }

            private void g() {
                m mVar;
                try {
                    long j2 = a.this.f11187g.f11220a;
                    mVar = a.this.f11183c.a(j2 - a.this.f11181a.A.f11295f, (a.this.f11181a.A.f11295f * 2) + j2);
                } catch (Exception unused) {
                    mVar = null;
                }
                if (mVar != null && !mVar.isEmpty()) {
                    mVar.a(new C0313a());
                }
            }

            public void d() {
                this.f11130d = true;
            }

            public void e() {
                sendEmptyMessage(18);
                this.f11127a = false;
                removeMessages(16);
                sendEmptyMessage(16);
                sendEmptyMessageDelayed(4, a.this.f11181a.A.f11295f);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i2 = message.what;
                switch (i2) {
                    case 1:
                        b.this.m();
                        for (int i3 = 0; i3 < 300; i3++) {
                            b.this.f11106d.a(new g());
                        }
                        break;
                    case 2:
                        b((e.a.a.d.b.d) message.obj);
                        return;
                    case 3:
                        removeMessages(3);
                        a aVar = a.this;
                        boolean z = (aVar.f11185e != null && !aVar.l) || this.f11129c;
                        b(z);
                        if (z) {
                            this.f11129c = false;
                        }
                        a aVar2 = a.this;
                        h.a aVar3 = aVar2.f11185e;
                        if (!(aVar3 == null || aVar2.l)) {
                            aVar3.a();
                            a.this.l = true;
                            return;
                        }
                        return;
                    case 4:
                        b.this.k();
                        return;
                    case 5:
                        Long l = (Long) message.obj;
                        if (l != null) {
                            long longValue = l.longValue();
                            long j2 = a.this.x.f11220a;
                            a.this.x.b(longValue);
                            this.f11129c = true;
                            long c2 = b.this.c();
                            if (longValue <= j2) {
                                b bVar = b.this;
                                if (c2 - longValue <= a.this.f11181a.A.f11295f) {
                                    bVar.k();
                                    b(true);
                                    e();
                                    return;
                                }
                            }
                            b.this.m();
                            b(true);
                            e();
                            return;
                        }
                        return;
                    case 6:
                        removeCallbacksAndMessages(null);
                        this.f11127a = true;
                        b.this.l();
                        b.this.j();
                        getLooper().quit();
                        return;
                    case 7:
                        b.this.l();
                        e.a.a.d.b.f fVar = a.this.x;
                        a aVar4 = a.this;
                        fVar.b(aVar4.f11187g.f11220a - aVar4.f11181a.A.f11295f);
                        this.f11129c = true;
                        return;
                    case 8:
                        b.this.m();
                        a.this.x.b(a.this.f11187g.f11220a);
                        return;
                    case 9:
                        b.this.m();
                        a.this.x.b(a.this.f11187g.f11220a);
                        a.this.f();
                        return;
                    default:
                        switch (i2) {
                            case 16:
                                break;
                            case 17:
                                e.a.a.d.b.d dVar = (e.a.a.d.b.d) message.obj;
                                if (dVar != null) {
                                    o<?> d2 = dVar.d();
                                    if (!((dVar.J & 1) != 0) && d2 != null && d2.get() != null && !d2.S()) {
                                        a aVar5 = a.this;
                                        dVar.y = e.a.a.d.e.a.a(dVar, aVar5.f11182b, (g) dVar.y, aVar5.f11181a.B.f11271a);
                                        b.this.a(dVar, 0, true);
                                        return;
                                    } else if (dVar.z) {
                                        b.this.c(dVar);
                                        a(dVar);
                                        return;
                                    } else {
                                        if (d2 != null && d2.S()) {
                                            d2.destroy();
                                        }
                                        b.this.a(true, dVar, (e.a.a.d.b.d) null);
                                        b(dVar);
                                        return;
                                    }
                                } else {
                                    return;
                                }
                            case 18:
                                this.f11130d = false;
                                return;
                            default:
                                return;
                        }
                }
                long f2 = f();
                if (f2 <= 0) {
                    f2 = a.this.f11181a.A.f11295f / 2;
                }
                sendEmptyMessageDelayed(16, f2);
            }

            /* JADX WARN: Code restructure failed: missing block: B:16:0x0069, code lost:
                r19.f11131e.f11112j.x.b(r12);
             */
            /* JADX WARN: Code restructure failed: missing block: B:17:0x0074, code lost:
                return 0;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            private long b(boolean r20) {
                /*
                    Method dump skipped, instructions count: 229
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: e.a.a.c.a.b.f.b(boolean):long");
            }

            public void c() {
                this.f11127a = true;
                sendEmptyMessage(6);
            }

            private void a(e.a.a.d.b.d dVar, g gVar) {
                if (gVar == null) {
                    gVar = (g) dVar.y;
                }
                dVar.y = null;
                if (gVar != null) {
                    gVar.destroy();
                    b.this.f11106d.a(gVar);
                }
            }

            public boolean a(e.a.a.d.b.d dVar) {
                g gVar;
                if (!dVar.o()) {
                    dVar.a((n) a.this.f11182b, true);
                }
                try {
                } catch (Exception unused) {
                    gVar = null;
                } catch (OutOfMemoryError unused2) {
                    gVar = null;
                }
                try {
                    gVar = e.a.a.d.e.a.a(dVar, a.this.f11182b, b.this.f11106d.a(), a.this.f11181a.B.f11271a);
                    dVar.y = gVar;
                    return true;
                } catch (Exception unused3) {
                    if (gVar != null) {
                        b.this.f11106d.a(gVar);
                    }
                    dVar.y = null;
                    return false;
                } catch (OutOfMemoryError unused4) {
                    if (gVar != null) {
                        b.this.f11106d.a(gVar);
                    }
                    dVar.y = null;
                    return false;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public byte a(e.a.a.d.b.d dVar, boolean z) {
                g gVar;
                if (!dVar.o()) {
                    dVar.a((n) a.this.f11182b, true);
                }
                try {
                    e.a.a.d.b.d a2 = b.this.a(dVar, true, a.this.f11181a.B.f11276f);
                    gVar = a2 != null ? (g) a2.y : null;
                } catch (Exception unused) {
                    gVar = null;
                } catch (OutOfMemoryError unused2) {
                    gVar = null;
                }
                try {
                    if (gVar != null) {
                        gVar.X();
                        dVar.y = gVar;
                        a.this.w.a(dVar, 0, z);
                        return (byte) 0;
                    }
                    e.a.a.d.b.d a3 = b.this.a(dVar, false, a.this.f11181a.B.f11277g);
                    if (a3 != null) {
                        gVar = (g) a3.y;
                    }
                    if (gVar != null) {
                        a3.y = null;
                        dVar.y = e.a.a.d.e.a.a(dVar, a.this.f11182b, gVar, a.this.f11181a.B.f11271a);
                        a.this.w.a(dVar, 0, z);
                        return (byte) 0;
                    }
                    int a4 = e.a.a.d.e.a.a((int) dVar.p, (int) dVar.q, a.this.f11181a.B.f11271a / 8);
                    if (a4 * 2 > a.this.v) {
                        return (byte) 1;
                    }
                    if (z || b.this.f11108f + a4 <= b.this.f11107e) {
                        g a5 = e.a.a.d.e.a.a(dVar, a.this.f11182b, b.this.f11106d.a(), a.this.f11181a.B.f11271a);
                        dVar.y = a5;
                        boolean a6 = a.this.w.a(dVar, b.this.b(dVar), z);
                        if (!a6) {
                            a(dVar, a5);
                        }
                        return !a6 ? 1 : 0 ? (byte) 1 : (byte) 0;
                    }
                    a.this.w.a(a4, false);
                    return (byte) 1;
                } catch (Exception unused3) {
                    a(dVar, gVar);
                    return (byte) 1;
                } catch (OutOfMemoryError unused4) {
                    a(dVar, gVar);
                    return (byte) 1;
                }
            }

            private final void b(e.a.a.d.b.d dVar) {
                if (dVar.t()) {
                    return;
                }
                if (dVar.a() > a.this.x.f11220a + a.this.f11181a.A.f11295f && !dVar.z) {
                    return;
                }
                if (dVar.o != 0 || !dVar.m()) {
                    o<?> d2 = dVar.d();
                    if (d2 == null || d2.get() == null) {
                        a(dVar, true);
                    }
                }
            }

            public boolean b() {
                return this.f11127a;
            }

            public void a() {
                sendEmptyMessage(1);
                sendEmptyMessageDelayed(4, a.this.f11181a.A.f11295f);
            }

            public void a(long j2) {
                removeMessages(3);
                this.f11129c = true;
                sendEmptyMessage(18);
                a.this.x.b(a.this.f11187g.f11220a + j2);
                sendEmptyMessage(3);
            }

            public void a(boolean z) {
                this.f11128b = !z;
            }
        }

        public b(int i2, int i3) {
            this.f11109g = 3;
            this.f11107e = i2;
            this.f11109g = i3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j() {
            while (true) {
                g a2 = this.f11106d.a();
                if (a2 != null) {
                    a2.destroy();
                } else {
                    return;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void k() {
            this.f11104b.a(new c());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void l() {
            e.a.a.d.b.s.f fVar = this.f11104b;
            if (fVar != null) {
                fVar.a(new C0311a());
                this.f11104b.clear();
            }
            this.f11108f = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void m() {
            e.a.a.d.b.s.f fVar = this.f11104b;
            if (fVar != null) {
                fVar.a(new C0312b());
            }
        }

        public void i() {
            f fVar = this.f11110h;
            if (fVar != null) {
                fVar.e();
            } else {
                a();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long c(e.a.a.d.b.d dVar) {
            o<?> oVar = dVar.y;
            if (oVar == null) {
                return 0L;
            }
            if (oVar.S()) {
                oVar.T();
                dVar.y = null;
                return 0L;
            }
            long b2 = b(dVar);
            oVar.destroy();
            dVar.y = null;
            return b2;
        }

        public void b(long j2) {
            f fVar = this.f11110h;
            if (fVar != null) {
                fVar.d();
                this.f11110h.removeMessages(3);
                this.f11110h.obtainMessage(5, Long.valueOf(j2)).sendToTarget();
            }
        }

        public float d() {
            int i2 = this.f11107e;
            return i2 == 0 ? CropImageView.DEFAULT_ASPECT_RATIO : this.f11108f / i2;
        }

        public boolean e() {
            return this.f11108f + 5120 >= this.f11107e;
        }

        public void f() {
            f fVar = this.f11110h;
            if (fVar != null) {
                fVar.removeMessages(3);
                this.f11110h.removeMessages(18);
                this.f11110h.d();
                this.f11110h.removeMessages(7);
                this.f11110h.sendEmptyMessage(7);
            }
        }

        public void g() {
            f fVar = this.f11110h;
            if (fVar != null) {
                fVar.removeMessages(4);
                this.f11110h.sendEmptyMessage(4);
            }
        }

        public void h() {
            f fVar = this.f11110h;
            if (fVar != null) {
                fVar.removeMessages(9);
                this.f11110h.sendEmptyMessage(9);
            }
        }

        @Override // e.a.a.d.b.k
        public void a(e.a.a.d.b.d dVar) {
            if (this.f11110h == null) {
                return;
            }
            if (!dVar.z || !dVar.A) {
                this.f11110h.obtainMessage(2, dVar).sendToTarget();
            } else if (!dVar.t()) {
                this.f11110h.a(dVar);
            }
        }

        public void b() {
            this.f11111i = true;
            synchronized (a.this.y) {
                a.this.y.notifyAll();
            }
            f fVar = this.f11110h;
            if (fVar != null) {
                fVar.removeCallbacksAndMessages(null);
                this.f11110h.c();
                this.f11110h = null;
            }
            HandlerThread handlerThread = this.f11103a;
            if (handlerThread != null) {
                try {
                    handlerThread.join();
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
                this.f11103a.quit();
                this.f11103a = null;
            }
        }

        public long c() {
            e.a.a.d.b.d a2;
            e.a.a.d.b.s.f fVar = this.f11104b;
            if (fVar == null || fVar.size() <= 0 || (a2 = this.f11104b.a()) == null) {
                return 0L;
            }
            return a2.a();
        }

        public void a(e.a.a.d.b.d dVar, boolean z) {
            f fVar = this.f11110h;
            if (fVar != null) {
                fVar.d();
                this.f11110h.obtainMessage(17, dVar).sendToTarget();
                this.f11110h.sendEmptyMessage(18);
                a(0L);
            }
        }

        public void a() {
            this.f11111i = false;
            if (this.f11103a == null) {
                this.f11103a = new HandlerThread("DFM Cache-Building Thread");
                this.f11103a.start();
            }
            if (this.f11110h == null) {
                this.f11110h = new f(this.f11103a.getLooper());
            }
            this.f11110h.a();
        }

        protected int b(e.a.a.d.b.d dVar) {
            o<?> oVar = dVar.y;
            if (oVar == null || oVar.S()) {
                return 0;
            }
            return dVar.y.size();
        }

        public void a(int i2) {
            f fVar = this.f11110h;
            if (fVar != null) {
                boolean z = true;
                if (i2 != 1) {
                    z = false;
                }
                fVar.a(z);
            }
        }

        protected void a(boolean z, e.a.a.d.b.d dVar, e.a.a.d.b.d dVar2) {
            o<?> d2 = dVar.d();
            if (d2 != null) {
                long c2 = c(dVar);
                if (dVar.t()) {
                    a.this.f11181a.c().k().b(dVar);
                }
                if (c2 > 0) {
                    this.f11108f = (int) (this.f11108f - c2);
                    this.f11106d.a((g) d2);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean a(e.a.a.d.b.d dVar, int i2, boolean z) {
            if (i2 > 0) {
                a(i2, z);
            }
            this.f11104b.b(dVar);
            this.f11108f += i2;
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public e.a.a.d.b.d a(e.a.a.d.b.d dVar, boolean z, int i2) {
            d dVar2 = new d(i2, dVar, z, (!z ? a.this.f11182b.b() * 2 : 0) + a.this.f11181a.B.f11275e);
            this.f11104b.a(dVar2);
            return (e.a.a.d.b.d) dVar2.c();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(int i2, boolean z) {
            this.f11104b.a(new e(i2, z));
        }

        public void a(long j2) {
            f fVar = this.f11110h;
            if (fVar != null) {
                fVar.a(j2);
            }
        }

        public void a(Runnable runnable) {
            f fVar = this.f11110h;
            if (fVar != null) {
                fVar.post(runnable);
            }
        }
    }

    public a(f fVar, d dVar, h.a aVar) {
        super(fVar, dVar, aVar);
        this.v = 2;
        NativeBitmapFactory.c();
        this.v = (int) Math.max(4194304.0f, ((float) Runtime.getRuntime().maxMemory()) * dVar.B.f11272b);
        this.w = new b(this.v, 3);
        this.f11186f.a(this.w);
    }

    @Override // e.a.a.c.e, e.a.a.c.h
    public void start() {
        super.start();
        NativeBitmapFactory.c();
        b bVar = this.w;
        if (bVar == null) {
            this.w = new b(this.v, 3);
            this.w.a();
            this.f11186f.a(this.w);
            return;
        }
        bVar.i();
    }

    @Override // e.a.a.c.e, e.a.a.c.h
    public void w() {
        e.a.a.d.c.a aVar = this.f11184d;
        if (aVar != null) {
            b(aVar);
            this.w.a();
        }
    }

    @Override // e.a.a.c.e
    protected void a(f fVar) {
        this.f11187g = fVar;
        this.x = new f();
        this.x.b(fVar.f11220a);
    }

    @Override // e.a.a.c.e
    protected void b(e.a.a.d.b.d dVar) {
        super.b(dVar);
        b bVar = this.w;
        if (bVar != null) {
            int i2 = this.z + 1;
            this.z = i2;
            if (i2 > 5) {
                bVar.g();
                this.z = 0;
                return;
            }
            return;
        }
        o<?> d2 = dVar.d();
        if (d2 != null) {
            if (d2.S()) {
                d2.T();
            } else {
                d2.destroy();
            }
            dVar.y = null;
        }
    }

    @Override // e.a.a.c.e, e.a.a.c.h
    public void c() {
        super.c();
        reset();
        this.f11186f.a((k) null);
        b bVar = this.w;
        if (bVar != null) {
            bVar.b();
            this.w = null;
        }
        NativeBitmapFactory.d();
    }

    @Override // e.a.a.c.e, e.a.a.c.h
    public void a(e.a.a.d.b.d dVar) {
        super.a(dVar);
        b bVar = this.w;
        if (bVar != null) {
            bVar.a(dVar);
        }
    }

    @Override // e.a.a.c.e, e.a.a.c.h
    public void a(e.a.a.d.b.d dVar, boolean z) {
        super.a(dVar, z);
        b bVar = this.w;
        if (bVar != null) {
            bVar.a(dVar, z);
        }
    }

    @Override // e.a.a.c.e, e.a.a.c.h
    public void a(boolean z) {
        super.a(z);
        b bVar = this.w;
        if (bVar != null) {
            bVar.f();
        }
    }

    @Override // e.a.a.c.e
    public boolean b(d dVar, d.b bVar, Object... objArr) {
        b bVar2;
        b bVar3;
        if (!super.a(dVar, bVar, objArr)) {
            if (d.b.SCROLL_SPEED_FACTOR.equals(bVar)) {
                this.f11182b.a(this.f11181a.f11280c);
                f();
            } else if (bVar.a()) {
                if (objArr != null && objArr.length > 0 && objArr[0] != null && ((!(objArr[0] instanceof Boolean) || ((Boolean) objArr[0]).booleanValue()) && (bVar3 = this.w) != null)) {
                    bVar3.a(0L);
                }
                f();
            } else if (d.b.TRANSPARENCY.equals(bVar) || d.b.SCALE_TEXTSIZE.equals(bVar) || d.b.DANMAKU_STYLE.equals(bVar)) {
                if (d.b.SCALE_TEXTSIZE.equals(bVar)) {
                    this.f11182b.a(this.f11181a.f11280c);
                }
                b bVar4 = this.w;
                if (bVar4 != null) {
                    bVar4.f();
                    this.w.a(-this.f11181a.A.f11295f);
                }
            } else {
                b bVar5 = this.w;
                if (bVar5 != null) {
                    bVar5.h();
                    this.w.a(0L);
                }
            }
        }
        if (this.f11185e == null || (bVar2 = this.w) == null) {
            return true;
        }
        bVar2.a(new RunnableC0310a());
        return true;
    }

    @Override // e.a.a.c.e, e.a.a.c.h
    public a.c a(e.a.a.d.b.b bVar) {
        b bVar2;
        a.c a2 = super.a(bVar);
        synchronized (this.y) {
            this.y.notify();
        }
        if (!(a2 == null || (bVar2 = this.w) == null || a2.f11363k - a2.l >= -20)) {
            bVar2.g();
            this.w.a(-this.f11181a.A.f11295f);
        }
        return a2;
    }

    @Override // e.a.a.c.e, e.a.a.c.h
    public void a(long j2) {
        super.a(j2);
        if (this.w == null) {
            start();
        }
        this.w.b(j2);
    }

    @Override // e.a.a.c.e, e.a.a.c.h
    public void a(int i2) {
        super.a(i2);
        b bVar = this.w;
        if (bVar != null) {
            bVar.a(i2);
        }
    }

    @Override // e.a.a.c.e, e.a.a.c.h
    public void a(long j2, long j3, long j4) {
        super.a(j2, j3, j4);
        b bVar = this.w;
        if (bVar != null) {
            bVar.b(j3);
        }
    }
}
