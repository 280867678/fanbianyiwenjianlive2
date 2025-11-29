package d.e.d.a1;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import d.e.d.a1.g;

/* compiled from: RequestHandler.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: b  reason: collision with root package name */
    protected static final int f8245b = 0;

    /* renamed from: c  reason: collision with root package name */
    protected static final int f8246c = 1;

    /* renamed from: d  reason: collision with root package name */
    protected static final int f8247d = 2;

    /* renamed from: e  reason: collision with root package name */
    protected static final int f8248e = 3;

    /* renamed from: a  reason: collision with root package name */
    private Handler f8249a;

    /* compiled from: RequestHandler.java */
    /* loaded from: classes.dex */
    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            f.this.a(message);
        }
    }

    public f() {
        if (Looper.myLooper() != null) {
            this.f8249a = new a();
        }
    }

    public void a() {
    }

    protected void a(g.a aVar) {
        c(aVar);
    }

    public void b() {
    }

    protected void b(g.a aVar) {
        d(aVar);
    }

    protected void c() {
        b(a(3, null));
    }

    public void c(g.a aVar) {
    }

    protected void d() {
        b(a(2, null));
    }

    public void d(g.a aVar) {
    }

    protected void e(g.a aVar) {
        b(a(1, aVar));
    }

    public void f(g.a aVar) {
        if (aVar != null) {
            String a2 = aVar.a();
            if (a2 == null || (!a2.equals("0000") && !a2.equals("000000") && !a2.equals("0"))) {
                e(aVar);
            } else {
                g(aVar);
            }
        }
    }

    protected void g(g.a aVar) {
        b(a(0, aVar));
    }

    protected void a(Message message) {
        int i2 = message.what;
        if (i2 == 0) {
            b((g.a) message.obj);
        } else if (i2 == 1) {
            a((g.a) message.obj);
        } else if (i2 == 2) {
            b();
        } else if (i2 == 3) {
            a();
        }
    }

    protected void b(Message message) {
        Handler handler = this.f8249a;
        if (handler != null) {
            handler.sendMessage(message);
        } else {
            a(message);
        }
    }

    protected Message a(int i2, Object obj) {
        Handler handler = this.f8249a;
        if (handler != null) {
            return handler.obtainMessage(i2, obj);
        }
        Message obtain = Message.obtain();
        obtain.what = i2;
        obtain.obj = obj;
        return obtain;
    }
}
