package d.b.a.q.r.g;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.w0;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import d.b.a.k;
import d.b.a.l;
import d.b.a.q.h;
import d.b.a.q.n;
import d.b.a.q.p.i;
import d.b.a.q.p.z.e;
import d.b.a.u.l.f;
import d.b.a.w.j;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GifFrameLoader.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    private final d.b.a.p.a f7053a;

    /* renamed from: b  reason: collision with root package name */
    private final Handler f7054b;

    /* renamed from: c  reason: collision with root package name */
    private final List<b> f7055c;

    /* renamed from: d  reason: collision with root package name */
    final l f7056d;

    /* renamed from: e  reason: collision with root package name */
    private final e f7057e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f7058f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f7059g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f7060h;

    /* renamed from: i  reason: collision with root package name */
    private k<Bitmap> f7061i;

    /* renamed from: j  reason: collision with root package name */
    private a f7062j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f7063k;
    private a l;
    private Bitmap m;
    private n<Bitmap> n;
    private a o;
    @h0
    private d p;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GifFrameLoader.java */
    @w0
    /* loaded from: classes.dex */
    public static class a extends d.b.a.u.k.l<Bitmap> {

        /* renamed from: d  reason: collision with root package name */
        private final Handler f7064d;

        /* renamed from: e  reason: collision with root package name */
        final int f7065e;

        /* renamed from: f  reason: collision with root package name */
        private final long f7066f;

        /* renamed from: g  reason: collision with root package name */
        private Bitmap f7067g;

        a(Handler handler, int i2, long j2) {
            this.f7064d = handler;
            this.f7065e = i2;
            this.f7066f = j2;
        }

        @Override // d.b.a.u.k.n
        public /* bridge */ /* synthetic */ void a(@g0 Object obj, @h0 f fVar) {
            a((Bitmap) obj, (f<? super Bitmap>) fVar);
        }

        Bitmap e() {
            return this.f7067g;
        }

        public void a(@g0 Bitmap bitmap, @h0 f<? super Bitmap> fVar) {
            this.f7067g = bitmap;
            this.f7064d.sendMessageAtTime(this.f7064d.obtainMessage(1, this), this.f7066f);
        }
    }

    /* compiled from: GifFrameLoader.java */
    /* loaded from: classes.dex */
    public interface b {
        void b();
    }

    /* compiled from: GifFrameLoader.java */
    /* loaded from: classes.dex */
    private class c implements Handler.Callback {

        /* renamed from: b  reason: collision with root package name */
        static final int f7068b = 1;

        /* renamed from: c  reason: collision with root package name */
        static final int f7069c = 2;

        c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i2 = message.what;
            if (i2 == 1) {
                g.this.a((a) message.obj);
                return true;
            } else if (i2 != 2) {
                return false;
            } else {
                g.this.f7056d.a((d.b.a.u.k.n<?>) ((a) message.obj));
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GifFrameLoader.java */
    @w0
    /* loaded from: classes.dex */
    public interface d {
        void b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(d.b.a.c cVar, d.b.a.p.a aVar, int i2, int i3, n<Bitmap> nVar, Bitmap bitmap) {
        this(cVar.d(), d.b.a.c.f(cVar.f()), aVar, null, a(d.b.a.c.f(cVar.f()), i2, i3), nVar, bitmap);
    }

    private static h m() {
        return new d.b.a.v.d(Double.valueOf(Math.random()));
    }

    private int n() {
        return d.b.a.w.l.a(c().getWidth(), c().getHeight(), c().getConfig());
    }

    private void o() {
        if (this.f7058f && !this.f7059g) {
            if (this.f7060h) {
                j.a(this.o == null, "Pending target must be null when starting from the first frame");
                this.f7053a.f();
                this.f7060h = false;
            }
            a aVar = this.o;
            if (aVar != null) {
                this.o = null;
                a(aVar);
                return;
            }
            this.f7059g = true;
            long uptimeMillis = SystemClock.uptimeMillis() + this.f7053a.d();
            this.f7053a.b();
            this.l = new a(this.f7054b, this.f7053a.g(), uptimeMillis);
            this.f7061i.a(d.b.a.u.g.b(m())).a((Object) this.f7053a).b((k<Bitmap>) this.l);
        }
    }

    private void p() {
        Bitmap bitmap = this.m;
        if (bitmap != null) {
            this.f7057e.a(bitmap);
            this.m = null;
        }
    }

    private void q() {
        if (!this.f7058f) {
            this.f7058f = true;
            this.f7063k = false;
            o();
        }
    }

    private void r() {
        this.f7058f = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(n<Bitmap> nVar, Bitmap bitmap) {
        this.n = (n) j.a(nVar);
        this.m = (Bitmap) j.a(bitmap);
        this.f7061i = this.f7061i.a(new d.b.a.u.g().b(nVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(b bVar) {
        this.f7055c.remove(bVar);
        if (this.f7055c.isEmpty()) {
            r();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Bitmap c() {
        a aVar = this.f7062j;
        return aVar != null ? aVar.e() : this.m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int d() {
        a aVar = this.f7062j;
        if (aVar != null) {
            return aVar.f7065e;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Bitmap e() {
        return this.m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int f() {
        return this.f7053a.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public n<Bitmap> g() {
        return this.n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int h() {
        return c().getHeight();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int i() {
        return this.f7053a.k();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int j() {
        return this.f7053a.j() + n();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int k() {
        return c().getWidth();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l() {
        j.a(!this.f7058f, "Can't restart a running animation");
        this.f7060h = true;
        a aVar = this.o;
        if (aVar != null) {
            this.f7056d.a((d.b.a.u.k.n<?>) aVar);
            this.o = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(b bVar) {
        if (this.f7063k) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        } else if (!this.f7055c.contains(bVar)) {
            boolean isEmpty = this.f7055c.isEmpty();
            this.f7055c.add(bVar);
            if (isEmpty) {
                q();
            }
        } else {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ByteBuffer b() {
        return this.f7053a.e().asReadOnlyBuffer();
    }

    g(e eVar, l lVar, d.b.a.p.a aVar, Handler handler, k<Bitmap> kVar, n<Bitmap> nVar, Bitmap bitmap) {
        this.f7055c = new ArrayList();
        this.f7056d = lVar;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new c()) : handler;
        this.f7057e = eVar;
        this.f7054b = handler;
        this.f7061i = kVar;
        this.f7053a = aVar;
        a(nVar, bitmap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        this.f7055c.clear();
        p();
        r();
        a aVar = this.f7062j;
        if (aVar != null) {
            this.f7056d.a((d.b.a.u.k.n<?>) aVar);
            this.f7062j = null;
        }
        a aVar2 = this.l;
        if (aVar2 != null) {
            this.f7056d.a((d.b.a.u.k.n<?>) aVar2);
            this.l = null;
        }
        a aVar3 = this.o;
        if (aVar3 != null) {
            this.f7056d.a((d.b.a.u.k.n<?>) aVar3);
            this.o = null;
        }
        this.f7053a.clear();
        this.f7063k = true;
    }

    @w0
    void a(@h0 d dVar) {
        this.p = dVar;
    }

    @w0
    void a(a aVar) {
        d dVar = this.p;
        if (dVar != null) {
            dVar.b();
        }
        this.f7059g = false;
        if (this.f7063k) {
            this.f7054b.obtainMessage(2, aVar).sendToTarget();
        } else if (!this.f7058f) {
            this.o = aVar;
        } else {
            if (aVar.e() != null) {
                p();
                a aVar2 = this.f7062j;
                this.f7062j = aVar;
                for (int size = this.f7055c.size() - 1; size >= 0; size--) {
                    this.f7055c.get(size).b();
                }
                if (aVar2 != null) {
                    this.f7054b.obtainMessage(2, aVar2).sendToTarget();
                }
            }
            o();
        }
    }

    private static k<Bitmap> a(l lVar, int i2, int i3) {
        return lVar.d().a(d.b.a.u.g.b(i.NONE).c(true).b(true).a(i2, i3));
    }
}
