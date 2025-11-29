package com.tencent.qmsp.sdk.p042c;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tencent.qmsp.sdk.app.C3488b;
import com.tencent.qmsp.sdk.p040a.C3480b;
import com.tencent.qmsp.sdk.p040a.C3481c;
import com.tencent.qmsp.sdk.p042c.C3508a;
import com.tencent.qmsp.sdk.p042c.C3530j;
import com.tencent.qmsp.sdk.p043d.C3547c;
import com.tencent.qmsp.sdk.p043d.C3554e;
import com.tencent.qmsp.sdk.p044e.C3557a;
import com.tencent.qmsp.sdk.p044e.C3559b;
import com.tencent.qmsp.sdk.p044e.C3561c;
import com.tencent.qmsp.sdk.p045f.C3569g;
import com.tencent.qmsp.sdk.p045f.C3573k;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import p067e.p452u.p467d.p468a.p469a.AbstractC6080a;

/* renamed from: com.tencent.qmsp.sdk.c.f */
/* loaded from: classes2.dex */
public final class C3517f {

    /* renamed from: j */
    public static boolean f10488j = false;

    /* renamed from: d */
    public Handler f10495d;

    /* renamed from: e */
    public C3540k f10496e;

    /* renamed from: f */
    public C3530j f10497f;

    /* renamed from: h */
    public C3513e f10499h;

    /* renamed from: i */
    public static final byte[][] f10487i = {new byte[]{52, 125, -93}, new byte[]{41, 121, -79, 113, 35, 43, 57, -18, 42}};

    /* renamed from: k */
    public static ConcurrentHashMap<Long, AbstractC3523f> f10489k = new ConcurrentHashMap<>();

    /* renamed from: l */
    public static Handler f10490l = null;

    /* renamed from: m */
    public static volatile C3517f f10491m = null;

    /* renamed from: a */
    public int f10492a = -1;

    /* renamed from: b */
    public boolean f10493b = false;

    /* renamed from: c */
    public boolean f10494c = false;

    /* renamed from: g */
    public C3547c f10498g = null;

    /* renamed from: com.tencent.qmsp.sdk.c.f$a */
    /* loaded from: classes2.dex */
    public class C3518a implements C3508a.AbstractC3509a {
        public C3518a(C3517f fVar) {
        }

        @Override // com.tencent.qmsp.sdk.p042c.C3508a.AbstractC3509a
        /* renamed from: a */
        public void mo12212a() {
            C3569g.m12123a("Qp.QFW", 1, "Something wrong when load native so.");
        }

        @Override // com.tencent.qmsp.sdk.p042c.C3508a.AbstractC3509a
        public void run() {
            if (!C3517f.f10488j) {
                try {
                    if (!C3517f.m12273k()) {
                        System.loadLibrary(C3517f.m12284c(0));
                    }
                    boolean unused = C3517f.f10488j = true;
                } catch (UnsatisfiedLinkError e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* renamed from: com.tencent.qmsp.sdk.c.f$b */
    /* loaded from: classes2.dex */
    public class C3519b implements C3508a.AbstractC3509a {
        public C3519b() {
        }

        @Override // com.tencent.qmsp.sdk.p042c.C3508a.AbstractC3509a
        /* renamed from: a */
        public void mo12212a() {
            C3569g.m12123a("Qp.QFW", 1, "Something wrong when init native.");
        }

        @Override // com.tencent.qmsp.sdk.p042c.C3508a.AbstractC3509a
        public void run() {
            Context context;
            if (C3517f.f10488j && !C3517f.this.f10493b) {
                try {
                    Object[] objArr = new Object[1];
                    long f = C3481c.m12382f();
                    C3540k kVar = C3517f.this.f10496e;
                    context = AbstractC6080a.getContext();
                    if (C3517f.m12295a(1L, 512L, f, 0L, kVar, context, null, objArr) == 0 && objArr[0] != null && (objArr[0] instanceof Integer)) {
                        C3517f.this.f10492a = ((Integer) objArr[0]).intValue();
                        int unused = C3517f.this.f10492a;
                        C3517f.this.f10493b = true;
                    }
                    C3569g.m12123a("Qp.QFW", 1, String.format("Native ver: %d(%s)", Integer.valueOf(C3517f.this.f10492a), C3481c.m12388a(C3517f.this.f10492a)));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* renamed from: com.tencent.qmsp.sdk.c.f$c */
    /* loaded from: classes2.dex */
    public class HandlerC3520c extends Handler {
        public HandlerC3520c(C3517f fVar, Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                long parseLong = Long.parseLong((String) message.obj);
                if (message.what == 1 && parseLong != 0) {
                    C3569g.m12123a("Qp.QFW", 1, String.format("handle native msg for cookie: %08X", Long.valueOf(parseLong)));
                    C3517f.m12295a(6L, parseLong, 0L, 0L, null, null, null, null);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: com.tencent.qmsp.sdk.c.f$d */
    /* loaded from: classes2.dex */
    public class C3521d implements AbstractC3523f {
        public C3521d() {
        }

        @Override // com.tencent.qmsp.sdk.p042c.C3517f.AbstractC3523f
        /* renamed from: a */
        public int mo12200a(long j, long j2, long j3, Object obj, Object obj2, Object[] objArr, Object[] objArr2) {
            if (j != 0) {
                C3569g.m12123a("Qp.QFW", 1, String.format("Native msg, cookie: %08X, delay: %d", Long.valueOf(j), Long.valueOf(j2)));
                String valueOf = String.valueOf(j);
                if (j2 != 0) {
                    C3517f.this.f10495d.sendMessageDelayed(C3517f.this.f10495d.obtainMessage(1, valueOf), j2 * 1000);
                } else {
                    C3517f.this.f10495d.sendMessage(C3517f.this.f10495d.obtainMessage(1, valueOf));
                }
            }
            return 0;
        }
    }

    /* renamed from: com.tencent.qmsp.sdk.c.f$e */
    /* loaded from: classes2.dex */
    public class C3522e implements C3530j.AbstractC3535e {
        public C3522e() {
        }

        @Override // com.tencent.qmsp.sdk.p042c.C3530j.AbstractC3535e
        /* renamed from: a */
        public void mo12211a(int i, int i2) {
            C3517f.this.f10497f.m12234b(this);
        }
    }

    /* renamed from: com.tencent.qmsp.sdk.c.f$f */
    /* loaded from: classes2.dex */
    public interface AbstractC3523f {
        /* renamed from: a */
        int mo12200a(long j, long j2, long j3, Object obj, Object obj2, Object[] objArr, Object[] objArr2);
    }

    public C3517f() {
        Context context;
        this.f10495d = null;
        this.f10496e = null;
        this.f10497f = null;
        this.f10499h = null;
        context = AbstractC6080a.getContext();
        if (context != null) {
            m12274j();
            this.f10496e = new C3540k();
            this.f10496e.m12207a(C3542m.m12201b());
            new C3508a(m12284c(0), 86400000L).m12324a(new C3519b());
            this.f10499h = C3513e.m12305d();
            this.f10497f = C3530j.m12223e();
            this.f10497f.m12248a(this.f10499h);
            this.f10495d = new HandlerC3520c(this, C3488b.m12362e().m12364c());
            m12294a(2L, new C3521d());
        }
    }

    /* renamed from: a */
    public static int m12295a(long j, long j2, long j3, long j4, Object obj, Object obj2, Object[] objArr, Object[] objArr2) {
        if (!f10488j) {
            return 27;
        }
        try {
            return goingDownInternal(j, j2, j3, j4, obj, obj2, objArr, objArr2);
        } catch (UnsatisfiedLinkError e) {
            e.printStackTrace();
            return 29;
        }
    }

    /* renamed from: a */
    public static String m12297a(int i, int i2, int i3, int i4, Object obj, Object obj2) {
        if ((obj instanceof String) && obj != null && f10488j) {
            try {
                return goingDownInternal(i, i2, i3, i4, obj, obj2);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: a */
    public static void m12294a(long j, AbstractC3523f fVar) {
        if (fVar != null) {
            f10489k.put(Long.valueOf(j), fVar);
        }
    }

    /* renamed from: c */
    public static String m12284c(int i) {
        return C3573k.m12111a(f10487i[i]);
    }

    public static native int goingDownInternal(long j, long j2, long j3, long j4, Object obj, Object obj2, Object[] objArr, Object[] objArr2);

    public static native String goingDownInternal(long j, long j2, long j3, long j4, Object obj, Object obj2);

    public static int goingUp(long j, long j2, long j3, long j4, Object obj, Object obj2, Object[] objArr, Object[] objArr2) {
        AbstractC3523f fVar = f10489k.get(Long.valueOf(j));
        if (fVar != null) {
            return fVar.mo12200a(j2, j3, j4, obj, obj2, objArr, objArr2);
        }
        return 30;
    }

    /* renamed from: i */
    public static C3517f m12275i() {
        if (f10491m == null) {
            synchronized (C3517f.class) {
                if (f10491m == null) {
                    f10491m = new C3517f();
                }
            }
        }
        return f10491m;
    }

    /* renamed from: j */
    private void m12274j() {
        new C3508a(m12284c(0), 86400000L).m12324a(new C3518a(this));
        f10490l = new Handler(C3488b.m12362e().m12364c());
    }

    /* renamed from: k */
    public static boolean m12273k() {
        if (f10488j) {
            return true;
        }
        String str = C3480b.m12391b() + File.separator + m12284c(1);
        File file = new File(str);
        if (!file.exists() || !C3554e.m12138b(file, null)) {
            return false;
        }
        try {
            System.load(str);
            return true;
        } catch (UnsatisfiedLinkError e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    public int m12296a(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        return this.f10497f.m12249a(i, i2, i3, objArr, objArr2);
    }

    /* renamed from: a */
    public Boolean m12298a(int i) {
        C3513e eVar = this.f10499h;
        int a = eVar != null ? eVar.m12320a(i) : -1;
        boolean z = true;
        if (1 != a) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* renamed from: a */
    public void m12299a() {
        C3513e eVar = this.f10499h;
        if (eVar != null) {
            eVar.m12321a();
        }
        C3530j jVar = this.f10497f;
        if (jVar != null) {
            jVar.m12252a();
        }
        if (f10491m != null) {
            f10491m = null;
        }
    }

    /* renamed from: a */
    public void m12290a(C3547c cVar) {
        this.f10498g = cVar;
    }

    /* renamed from: b */
    public C3513e m12288b() {
        return this.f10499h;
    }

    /* renamed from: c */
    public Handler m12285c() {
        return f10490l;
    }

    /* renamed from: d */
    public C3547c m12282d() {
        return this.f10498g;
    }

    /* renamed from: e */
    public void m12280e() {
        this.f10497f.m12236b();
    }

    /* renamed from: f */
    public void m12278f() {
        if (!this.f10494c) {
            this.f10494c = true;
        }
        C3557a.m12137a();
        C3561c.m12135a();
        C3559b.m12136a();
        this.f10497f.m12246a(new C3522e());
        this.f10497f.m12230c();
    }
}
