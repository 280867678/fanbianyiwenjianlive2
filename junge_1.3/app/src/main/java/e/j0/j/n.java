package e.j0.j;

import e.j0.c;
import e.j0.j.d;
import f.e;
import f.g;
import f.h;
import f.y;
import f.z;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class n implements Closeable {

    /* renamed from: f  reason: collision with root package name */
    public static final Logger f3269f;

    /* renamed from: g  reason: collision with root package name */
    public static final n f3270g = null;

    /* renamed from: b  reason: collision with root package name */
    public final a f3271b;

    /* renamed from: c  reason: collision with root package name */
    public final d.a f3272c;

    /* renamed from: d  reason: collision with root package name */
    public final g f3273d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f3274e;

    /* loaded from: classes.dex */
    public static final class a implements y {

        /* renamed from: b  reason: collision with root package name */
        public int f3275b;

        /* renamed from: c  reason: collision with root package name */
        public int f3276c;

        /* renamed from: d  reason: collision with root package name */
        public int f3277d;

        /* renamed from: e  reason: collision with root package name */
        public int f3278e;

        /* renamed from: f  reason: collision with root package name */
        public int f3279f;

        /* renamed from: g  reason: collision with root package name */
        public final g f3280g;

        public a(g gVar) {
            d.j.b.d.d(gVar, "source");
            this.f3280g = gVar;
        }

        @Override // f.y
        public z b() {
            return this.f3280g.b();
        }

        @Override // f.y, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // f.y
        public long g(e eVar, long j) {
            int i;
            int m;
            d.j.b.d.d(eVar, "sink");
            do {
                int i2 = this.f3278e;
                if (i2 == 0) {
                    this.f3280g.j(this.f3279f);
                    this.f3279f = 0;
                    if ((this.f3276c & 4) != 0) {
                        return -1L;
                    }
                    i = this.f3277d;
                    int r = c.r(this.f3280g);
                    this.f3278e = r;
                    this.f3275b = r;
                    int w = this.f3280g.w() & 255;
                    this.f3276c = this.f3280g.w() & 255;
                    n nVar = n.f3270g;
                    Logger logger = n.f3269f;
                    if (logger.isLoggable(Level.FINE)) {
                        logger.fine(e.f3214e.b(true, this.f3277d, this.f3275b, w, this.f3276c));
                    }
                    m = this.f3280g.m() & Integer.MAX_VALUE;
                    this.f3277d = m;
                    if (w != 9) {
                        throw new IOException(w + " != TYPE_CONTINUATION");
                    }
                } else {
                    long g2 = this.f3280g.g(eVar, Math.min(j, i2));
                    if (g2 == -1) {
                        return -1L;
                    }
                    this.f3278e -= (int) g2;
                    return g2;
                }
            } while (m == i);
            throw new IOException("TYPE_CONTINUATION streamId changed");
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(boolean z, int i, int i2, List<c> list);

        void c();

        void d(int i, long j);

        void e(boolean z, t tVar);

        void f(int i, int i2, List<c> list);

        void g(boolean z, int i, g gVar, int i2);

        void h(boolean z, int i, int i2);

        void i(int i, e.j0.j.b bVar, h hVar);

        void j(int i, int i2, int i3, boolean z);

        void k(int i, e.j0.j.b bVar);
    }

    static {
        Logger logger = Logger.getLogger(e.class.getName());
        d.j.b.d.c(logger, "Logger.getLogger(Http2::class.java.name)");
        f3269f = logger;
    }

    public n(g gVar, boolean z) {
        d.j.b.d.d(gVar, "source");
        this.f3273d = gVar;
        this.f3274e = z;
        a aVar = new a(gVar);
        this.f3271b = aVar;
        this.f3272c = new d.a(aVar, 4096, 0, 4);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x004c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0040 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<e.j0.j.c> A(int r2, int r3, int r4, int r5) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j0.j.n.A(int, int, int, int):java.util.List");
    }

    public final void B(b bVar, int i) {
        int m = this.f3273d.m();
        boolean z = (m & ((int) 2147483648L)) != 0;
        byte w = this.f3273d.w();
        byte[] bArr = c.f3038a;
        bVar.j(i, m & Integer.MAX_VALUE, (w & 255) + 1, z);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f3273d.close();
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x01d7, code lost:
        throw new java.io.IOException(b.a.a.a.a.b("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: ", r11));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean y(boolean r17, e.j0.j.n.b r18) {
        /*
            Method dump skipped, instructions count: 844
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j0.j.n.y(boolean, e.j0.j.n$b):boolean");
    }

    public final void z(b bVar) {
        d.j.b.d.d(bVar, "handler");
        if (!this.f3274e) {
            g gVar = this.f3273d;
            h hVar = e.f3210a;
            h h = gVar.h(hVar.c());
            Logger logger = f3269f;
            if (logger.isLoggable(Level.FINE)) {
                StringBuilder i = b.a.a.a.a.i("<< CONNECTION ");
                i.append(h.d());
                logger.fine(c.h(i.toString(), new Object[0]));
            }
            if (!d.j.b.d.a(hVar, h)) {
                StringBuilder i2 = b.a.a.a.a.i("Expected a connection header but was ");
                i2.append(h.j());
                throw new IOException(i2.toString());
            }
        } else if (!y(true, bVar)) {
            throw new IOException("Required SETTINGS preface not received");
        }
    }
}
