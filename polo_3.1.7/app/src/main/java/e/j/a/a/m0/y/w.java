package e.j.a.a.m0.y;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseArray;
import com.flurry.android.Constants;
import com.google.android.exoplayer2.ParserException;
import com.tencent.smtt.sdk.TbsListener;
import e.j.a.a.m0.a;
import e.j.a.a.m0.g;
import e.j.a.a.m0.h;
import e.j.a.a.m0.i;
import e.j.a.a.m0.n;
import e.j.a.a.m0.o;
import e.j.a.a.m0.y.e0;
import e.j.a.a.w0.f0;
import e.j.a.a.w0.u;
import e.j.a.a.w0.v;
import java.io.IOException;

/* compiled from: PsExtractor.java */
/* loaded from: classes.dex */
public final class w implements g {

    /* renamed from: a  reason: collision with root package name */
    public final f0 f9745a;

    /* renamed from: b  reason: collision with root package name */
    public final SparseArray<a> f9746b;

    /* renamed from: c  reason: collision with root package name */
    public final v f9747c;

    /* renamed from: d  reason: collision with root package name */
    public final v f9748d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f9749e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f9750f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f9751g;

    /* renamed from: h  reason: collision with root package name */
    public long f9752h;

    /* renamed from: i  reason: collision with root package name */
    public u f9753i;
    public i j;
    public boolean k;

    static {
        c cVar = c.f9550a;
    }

    public w() {
        this(new f0(0L));
    }

    public static /* synthetic */ g[] a() {
        return new g[]{new w()};
    }

    @Override // e.j.a.a.m0.g
    public void release() {
    }

    public w(f0 f0Var) {
        this.f9745a = f0Var;
        this.f9747c = new v(4096);
        this.f9746b = new SparseArray<>();
        this.f9748d = new v();
    }

    @Override // e.j.a.a.m0.g
    public boolean a(h hVar) throws IOException, InterruptedException {
        byte[] bArr = new byte[14];
        hVar.a(bArr, 0, 14);
        if (442 != (((bArr[0] & Constants.UNKNOWN) << 24) | ((bArr[1] & Constants.UNKNOWN) << 16) | ((bArr[2] & Constants.UNKNOWN) << 8) | (bArr[3] & Constants.UNKNOWN)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        hVar.a(bArr[13] & 7);
        hVar.a(bArr, 0, 3);
        return 1 == ((((bArr[0] & Constants.UNKNOWN) << 16) | ((bArr[1] & Constants.UNKNOWN) << 8)) | (bArr[2] & Constants.UNKNOWN));
    }

    /* compiled from: PsExtractor.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final l f9754a;

        /* renamed from: b  reason: collision with root package name */
        public final f0 f9755b;

        /* renamed from: c  reason: collision with root package name */
        public final u f9756c = new u(new byte[64]);

        /* renamed from: d  reason: collision with root package name */
        public boolean f9757d;

        /* renamed from: e  reason: collision with root package name */
        public boolean f9758e;

        /* renamed from: f  reason: collision with root package name */
        public boolean f9759f;

        /* renamed from: g  reason: collision with root package name */
        public int f9760g;

        /* renamed from: h  reason: collision with root package name */
        public long f9761h;

        public a(l lVar, f0 f0Var) {
            this.f9754a = lVar;
            this.f9755b = f0Var;
        }

        public void a(v vVar) throws ParserException {
            vVar.a(this.f9756c.f10902a, 0, 3);
            this.f9756c.b(0);
            a();
            vVar.a(this.f9756c.f10902a, 0, this.f9760g);
            this.f9756c.b(0);
            b();
            this.f9754a.a(this.f9761h, 4);
            this.f9754a.a(vVar);
            this.f9754a.b();
        }

        public final void b() {
            this.f9761h = 0L;
            if (this.f9757d) {
                this.f9756c.c(4);
                this.f9756c.c(1);
                this.f9756c.c(1);
                long a2 = (this.f9756c.a(3) << 30) | (this.f9756c.a(15) << 15) | this.f9756c.a(15);
                this.f9756c.c(1);
                if (!this.f9759f && this.f9758e) {
                    this.f9756c.c(4);
                    this.f9756c.c(1);
                    this.f9756c.c(1);
                    this.f9756c.c(1);
                    this.f9755b.b((this.f9756c.a(3) << 30) | (this.f9756c.a(15) << 15) | this.f9756c.a(15));
                    this.f9759f = true;
                }
                this.f9761h = this.f9755b.b(a2);
            }
        }

        public void c() {
            this.f9759f = false;
            this.f9754a.a();
        }

        public final void a() {
            this.f9756c.c(8);
            this.f9757d = this.f9756c.f();
            this.f9758e = this.f9756c.f();
            this.f9756c.c(6);
            this.f9760g = this.f9756c.a(8);
        }
    }

    @Override // e.j.a.a.m0.g
    public void a(i iVar) {
        this.j = iVar;
    }

    @Override // e.j.a.a.m0.g
    public void a(long j, long j2) {
        if ((this.f9745a.c() == -9223372036854775807L) || !(this.f9745a.a() == 0 || this.f9745a.a() == j2)) {
            this.f9745a.d();
            this.f9745a.c(j2);
        }
        u uVar = this.f9753i;
        if (uVar != null) {
            uVar.b(j2);
        }
        for (int i2 = 0; i2 < this.f9746b.size(); i2++) {
            this.f9746b.valueAt(i2).c();
        }
    }

    @Override // e.j.a.a.m0.g
    public int a(h hVar, n nVar) throws IOException, InterruptedException {
        long a2 = hVar.a();
        if ((a2 != -1) && !this.f9748d.c()) {
            return this.f9748d.a(hVar, nVar);
        }
        a(a2);
        u uVar = this.f9753i;
        l lVar = null;
        if (uVar != null && uVar.b()) {
            return this.f9753i.a(hVar, nVar, (a.c) null);
        }
        hVar.c();
        long b2 = a2 != -1 ? a2 - hVar.b() : -1L;
        if ((b2 != -1 && b2 < 4) || !hVar.b(this.f9747c.f10906a, 0, 4, true)) {
            return -1;
        }
        this.f9747c.e(0);
        int i2 = this.f9747c.i();
        if (i2 == 441) {
            return -1;
        }
        if (i2 == 442) {
            hVar.a(this.f9747c.f10906a, 0, 10);
            this.f9747c.e(9);
            hVar.c((this.f9747c.u() & 7) + 14);
            return 0;
        } else if (i2 == 443) {
            hVar.a(this.f9747c.f10906a, 0, 2);
            this.f9747c.e(0);
            hVar.c(this.f9747c.A() + 6);
            return 0;
        } else if (((i2 & (-256)) >> 8) != 1) {
            hVar.c(1);
            return 0;
        } else {
            int i3 = i2 & 255;
            a aVar = this.f9746b.get(i3);
            if (!this.f9749e) {
                if (aVar == null) {
                    if (i3 == 189) {
                        lVar = new f();
                        this.f9750f = true;
                        this.f9752h = hVar.getPosition();
                    } else if ((i3 & TbsListener.ErrorCode.EXCEED_INCR_UPDATE) == 192) {
                        lVar = new r();
                        this.f9750f = true;
                        this.f9752h = hVar.getPosition();
                    } else if ((i3 & 240) == 224) {
                        lVar = new m();
                        this.f9751g = true;
                        this.f9752h = hVar.getPosition();
                    }
                    if (lVar != null) {
                        lVar.a(this.j, new e0.d(i3, 256));
                        aVar = new a(lVar, this.f9745a);
                        this.f9746b.put(i3, aVar);
                    }
                }
                if (hVar.getPosition() > ((!this.f9750f || !this.f9751g) ? PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED : this.f9752h + 8192)) {
                    this.f9749e = true;
                    this.j.a();
                }
            }
            hVar.a(this.f9747c.f10906a, 0, 2);
            this.f9747c.e(0);
            int A = this.f9747c.A() + 6;
            if (aVar == null) {
                hVar.c(A);
            } else {
                this.f9747c.c(A);
                hVar.readFully(this.f9747c.f10906a, 0, A);
                this.f9747c.e(6);
                aVar.a(this.f9747c);
                v vVar = this.f9747c;
                vVar.d(vVar.b());
            }
            return 0;
        }
    }

    public final void a(long j) {
        if (!this.k) {
            this.k = true;
            if (this.f9748d.a() != -9223372036854775807L) {
                this.f9753i = new u(this.f9748d.b(), this.f9748d.a(), j);
                this.j.a(this.f9753i.a());
                return;
            }
            this.j.a(new o.b(this.f9748d.a()));
        }
    }
}
