package p067e.p119e.p120a.p121a.p123d.p124c;

import android.os.Looper;
import android.os.Message;
import p067e.p119e.p120a.p121a.p122c.C4263a;
import p067e.p119e.p120a.p121a.p123d.HandlerC4268b;
import p067e.p119e.p120a.p121a.p123d.p125e.C4297a;
import p067e.p119e.p120a.p121a.p128f.C4301b;

/* renamed from: e.e.a.a.d.c.g */
/* loaded from: classes.dex */
public class C4285g<T> {

    /* renamed from: a */
    public final String f13113a = C4285g.class.getSimpleName();

    /* renamed from: b */
    public Looper f13114b;

    /* renamed from: c */
    public C4301b<T> f13115c;

    /* renamed from: d */
    public int f13116d;

    /* renamed from: e */
    public AbstractC4287b<T> f13117e;

    /* renamed from: f */
    public AbstractC4286a<T> f13118f;

    /* renamed from: g */
    public C4285g<T>.HandlerC4288c f13119g;

    /* renamed from: e.e.a.a.d.c.g$a */
    /* loaded from: classes.dex */
    public interface AbstractC4286a<T> {
        /* renamed from: a */
        void mo9247a(C4301b<T> bVar, int i, String str);
    }

    /* renamed from: e.e.a.a.d.c.g$b */
    /* loaded from: classes.dex */
    public interface AbstractC4287b<T> {
        /* renamed from: a */
        void mo9248a(C4301b<T> bVar);
    }

    /* renamed from: e.e.a.a.d.c.g$c */
    /* loaded from: classes.dex */
    public class HandlerC4288c extends HandlerC4268b {
        public HandlerC4288c(Looper looper) {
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
                C4285g.m9290a(C4285g.this, message.arg1);
                return;
            }
            throw new IllegalArgumentException();
        }
    }

    public C4285g(Looper looper, C4301b<T> bVar, AbstractC4287b<T> bVar2, AbstractC4286a<T> aVar) {
        this.f13114b = looper;
        this.f13115c = bVar;
        this.f13117e = bVar2;
        this.f13118f = aVar;
        this.f13119g = new HandlerC4288c(this.f13114b);
    }

    /* renamed from: a */
    public AbstractC4286a<T> m9292a() {
        return this.f13118f;
    }

    /* renamed from: b */
    public C4301b<T> m9289b() {
        return this.f13115c;
    }

    /* renamed from: a */
    public void m9291a(int i) {
        this.f13116d = i;
        Message obtain = Message.obtain();
        obtain.what = 1;
        obtain.arg1 = this.f13116d;
        this.f13119g.sendMessage(obtain);
    }

    /* renamed from: a */
    public static /* synthetic */ void m9290a(C4285g gVar, int i) {
        C4263a.m9334c(gVar.f13113a, "errorCode ".concat(String.valueOf(i)));
        if (i != 0) {
            AbstractC4286a<T> aVar = gVar.f13118f;
            if (aVar != null) {
                aVar.mo9247a(gVar.f13115c, i, C4297a.m9273a(i));
            }
        } else if (gVar.f13117e != null) {
            C4263a.m9335b(gVar.f13113a, "notifier is not null ");
            gVar.f13117e.mo9248a(gVar.f13115c);
        }
    }
}
