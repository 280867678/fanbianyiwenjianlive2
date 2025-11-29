package e.e.a.a.d.c;

import android.os.Looper;
import android.os.Message;

/* loaded from: classes.dex */
public class g<T> {

    /* renamed from: a  reason: collision with root package name */
    public final String f8644a = g.class.getSimpleName();

    /* renamed from: b  reason: collision with root package name */
    public Looper f8645b;

    /* renamed from: c  reason: collision with root package name */
    public e.e.a.a.f.b<T> f8646c;

    /* renamed from: d  reason: collision with root package name */
    public int f8647d;

    /* renamed from: e  reason: collision with root package name */
    public b<T> f8648e;

    /* renamed from: f  reason: collision with root package name */
    public a<T> f8649f;

    /* renamed from: g  reason: collision with root package name */
    public g<T>.c f8650g;

    /* loaded from: classes.dex */
    public interface a<T> {
        void a(e.e.a.a.f.b<T> bVar, int i2, String str);
    }

    /* loaded from: classes.dex */
    public interface b<T> {
        void a(e.e.a.a.f.b<T> bVar);
    }

    /* loaded from: classes.dex */
    public class c extends e.e.a.a.d.b {
        public c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            boolean z = true;
            if (message.what != 1) {
                z = false;
            }
            if (z) {
                g.a(g.this, message.arg1);
                return;
            }
            throw new IllegalArgumentException();
        }
    }

    public g(Looper looper, e.e.a.a.f.b<T> bVar, b<T> bVar2, a<T> aVar) {
        this.f8645b = looper;
        this.f8646c = bVar;
        this.f8648e = bVar2;
        this.f8649f = aVar;
        this.f8650g = new c(this.f8645b);
    }

    public a<T> a() {
        return this.f8649f;
    }

    public e.e.a.a.f.b<T> b() {
        return this.f8646c;
    }

    public void a(int i2) {
        this.f8647d = i2;
        Message obtain = Message.obtain();
        obtain.what = 1;
        obtain.arg1 = this.f8647d;
        this.f8650g.sendMessage(obtain);
    }

    public static /* synthetic */ void a(g gVar, int i2) {
        e.e.a.a.c.a.c(gVar.f8644a, "errorCode ".concat(String.valueOf(i2)));
        if (i2 != 0) {
            a<T> aVar = gVar.f8649f;
            if (aVar != null) {
                aVar.a(gVar.f8646c, i2, e.e.a.a.d.e.a.a(i2));
            }
        } else if (gVar.f8648e != null) {
            e.e.a.a.c.a.b(gVar.f8644a, "notifier is not null ");
            gVar.f8648e.a(gVar.f8646c);
        }
    }
}
