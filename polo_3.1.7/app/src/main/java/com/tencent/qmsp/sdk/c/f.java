package com.tencent.qmsp.sdk.c;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tencent.qmsp.sdk.c.a;
import com.tencent.qmsp.sdk.c.j;
import com.tencent.qmsp.sdk.f.g;
import com.tencent.qmsp.sdk.f.k;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class f {
    public static boolean j = false;

    /* renamed from: d  reason: collision with root package name */
    public Handler f6495d;

    /* renamed from: e  reason: collision with root package name */
    public k f6496e;

    /* renamed from: f  reason: collision with root package name */
    public j f6497f;

    /* renamed from: h  reason: collision with root package name */
    public com.tencent.qmsp.sdk.c.e f6499h;

    /* renamed from: i  reason: collision with root package name */
    public static final byte[][] f6491i = {new byte[]{52, 125, -93}, new byte[]{41, 121, -79, 113, 35, 43, 57, -18, 42}};
    public static ConcurrentHashMap<Long, AbstractC0047f> k = new ConcurrentHashMap<>();
    public static Handler l = null;
    public static volatile f m = null;

    /* renamed from: a  reason: collision with root package name */
    public int f6492a = -1;

    /* renamed from: b  reason: collision with root package name */
    public boolean f6493b = false;

    /* renamed from: c  reason: collision with root package name */
    public boolean f6494c = false;

    /* renamed from: g  reason: collision with root package name */
    public com.tencent.qmsp.sdk.d.c f6498g = null;

    /* loaded from: classes2.dex */
    public class a implements a.AbstractC0046a {
        public a(f fVar) {
        }

        @Override // com.tencent.qmsp.sdk.c.a.AbstractC0046a
        public void a() {
            g.a("Qp.QFW", 1, "Something wrong when load native so.");
        }

        @Override // com.tencent.qmsp.sdk.c.a.AbstractC0046a
        public void run() {
            if (!f.j) {
                try {
                    if (!f.k()) {
                        System.loadLibrary(f.c(0));
                    }
                    boolean unused = f.j = true;
                } catch (UnsatisfiedLinkError e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements a.AbstractC0046a {
        public b() {
        }

        @Override // com.tencent.qmsp.sdk.c.a.AbstractC0046a
        public void a() {
            g.a("Qp.QFW", 1, "Something wrong when init native.");
        }

        @Override // com.tencent.qmsp.sdk.c.a.AbstractC0046a
        public void run() {
            Context context;
            if (f.j && !f.this.f6493b) {
                try {
                    Object[] objArr = new Object[1];
                    long f2 = com.tencent.qmsp.sdk.a.c.f();
                    k kVar = f.this.f6496e;
                    context = e.u.d.a.a.a.getContext();
                    if (f.a(1L, 512L, f2, 0L, kVar, context, null, objArr) == 0 && objArr[0] != null && (objArr[0] instanceof Integer)) {
                        f.this.f6492a = ((Integer) objArr[0]).intValue();
                        int unused = f.this.f6492a;
                        f.this.f6493b = true;
                    }
                    g.a("Qp.QFW", 1, String.format("Native ver: %d(%s)", Integer.valueOf(f.this.f6492a), com.tencent.qmsp.sdk.a.c.a(f.this.f6492a)));
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public class c extends Handler {
        public c(f fVar, Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                long parseLong = Long.parseLong((String) message.obj);
                if (message.what == 1 && parseLong != 0) {
                    g.a("Qp.QFW", 1, String.format("handle native msg for cookie: %08X", Long.valueOf(parseLong)));
                    f.a(6L, parseLong, 0L, 0L, null, null, null, null);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class d implements AbstractC0047f {
        public d() {
        }

        @Override // com.tencent.qmsp.sdk.c.f.AbstractC0047f
        public int a(long j, long j2, long j3, Object obj, Object obj2, Object[] objArr, Object[] objArr2) {
            if (j != 0) {
                g.a("Qp.QFW", 1, String.format("Native msg, cookie: %08X, delay: %d", Long.valueOf(j), Long.valueOf(j2)));
                String valueOf = String.valueOf(j);
                if (j2 != 0) {
                    f.this.f6495d.sendMessageDelayed(f.this.f6495d.obtainMessage(1, valueOf), j2 * 1000);
                } else {
                    f.this.f6495d.sendMessage(f.this.f6495d.obtainMessage(1, valueOf));
                }
            }
            return 0;
        }
    }

    /* loaded from: classes2.dex */
    public class e implements j.e {
        public e() {
        }

        @Override // com.tencent.qmsp.sdk.c.j.e
        public void a(int i2, int i3) {
            f.this.f6497f.b(this);
        }
    }

    /* renamed from: com.tencent.qmsp.sdk.c.f$f  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface AbstractC0047f {
        int a(long j, long j2, long j3, Object obj, Object obj2, Object[] objArr, Object[] objArr2);
    }

    public f() {
        Context context;
        this.f6495d = null;
        this.f6496e = null;
        this.f6497f = null;
        this.f6499h = null;
        context = e.u.d.a.a.a.getContext();
        if (context != null) {
            j();
            this.f6496e = new k();
            this.f6496e.a(m.b());
            new com.tencent.qmsp.sdk.c.a(c(0), 86400000L).a(new b());
            this.f6499h = com.tencent.qmsp.sdk.c.e.d();
            this.f6497f = j.e();
            this.f6497f.a(this.f6499h);
            this.f6495d = new c(this, com.tencent.qmsp.sdk.app.b.e().c());
            a(2L, new d());
        }
    }

    public static int a(long j2, long j3, long j4, long j5, Object obj, Object obj2, Object[] objArr, Object[] objArr2) {
        if (!j) {
            return 27;
        }
        try {
            return goingDownInternal(j2, j3, j4, j5, obj, obj2, objArr, objArr2);
        } catch (UnsatisfiedLinkError e2) {
            e2.printStackTrace();
            return 29;
        }
    }

    public static String a(int i2, int i3, int i4, int i5, Object obj, Object obj2) {
        if ((obj instanceof String) && obj != null && j) {
            try {
                return goingDownInternal(i2, i3, i4, i5, obj, obj2);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    public static void a(long j2, AbstractC0047f fVar) {
        if (fVar != null) {
            k.put(Long.valueOf(j2), fVar);
        }
    }

    public static String c(int i2) {
        return k.a(f6491i[i2]);
    }

    public static native int goingDownInternal(long j2, long j3, long j4, long j5, Object obj, Object obj2, Object[] objArr, Object[] objArr2);

    public static native String goingDownInternal(long j2, long j3, long j4, long j5, Object obj, Object obj2);

    public static int goingUp(long j2, long j3, long j4, long j5, Object obj, Object obj2, Object[] objArr, Object[] objArr2) {
        AbstractC0047f fVar = k.get(Long.valueOf(j2));
        if (fVar != null) {
            return fVar.a(j3, j4, j5, obj, obj2, objArr, objArr2);
        }
        return 30;
    }

    public static f i() {
        if (m == null) {
            synchronized (f.class) {
                if (m == null) {
                    m = new f();
                }
            }
        }
        return m;
    }

    private void j() {
        new com.tencent.qmsp.sdk.c.a(c(0), 86400000L).a(new a(this));
        l = new Handler(com.tencent.qmsp.sdk.app.b.e().c());
    }

    public static boolean k() {
        if (j) {
            return true;
        }
        String str = com.tencent.qmsp.sdk.a.b.b() + File.separator + c(1);
        File file = new File(str);
        if (!file.exists() || !com.tencent.qmsp.sdk.d.e.b(file, null)) {
            return false;
        }
        try {
            System.load(str);
            return true;
        } catch (UnsatisfiedLinkError e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public int a(int i2, int i3, int i4, Object[] objArr, Object[] objArr2) {
        return this.f6497f.a(i2, i3, i4, objArr, objArr2);
    }

    public Boolean a(int i2) {
        com.tencent.qmsp.sdk.c.e eVar = this.f6499h;
        int a2 = eVar != null ? eVar.a(i2) : -1;
        boolean z = true;
        if (1 != a2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public void a() {
        com.tencent.qmsp.sdk.c.e eVar = this.f6499h;
        if (eVar != null) {
            eVar.a();
        }
        j jVar = this.f6497f;
        if (jVar != null) {
            jVar.a();
        }
        if (m != null) {
            m = null;
        }
    }

    public void a(com.tencent.qmsp.sdk.d.c cVar) {
        this.f6498g = cVar;
    }

    public com.tencent.qmsp.sdk.c.e b() {
        return this.f6499h;
    }

    public Handler c() {
        return l;
    }

    public com.tencent.qmsp.sdk.d.c d() {
        return this.f6498g;
    }

    public void e() {
        this.f6497f.b();
    }

    public void f() {
        if (!this.f6494c) {
            this.f6494c = true;
        }
        com.tencent.qmsp.sdk.e.a.a();
        com.tencent.qmsp.sdk.e.c.a();
        com.tencent.qmsp.sdk.e.b.a();
        this.f6497f.a(new e());
        this.f6497f.c();
    }
}
