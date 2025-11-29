package com.google.android.exoplayer2.source.e0;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.k;
import com.google.android.exoplayer2.source.a0;
import com.google.android.exoplayer2.source.ads.AdsMediaSource;
import com.google.android.exoplayer2.source.c;
import com.google.android.exoplayer2.source.e0.d;
import com.google.android.exoplayer2.source.g;
import com.google.android.exoplayer2.source.i;
import com.google.android.exoplayer2.source.s;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.a;
import com.google.android.exoplayer2.source.t;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.h;
import com.google.android.exoplayer2.upstream.r;
import com.google.android.exoplayer2.upstream.s;
import java.io.IOException;
import java.util.ArrayList;

/* compiled from: SsMediaSource.java */
/* loaded from: classes.dex */
public final class f extends c implements Loader.a<s<com.google.android.exoplayer2.source.smoothstreaming.manifest.a>> {
    public static final int K0 = 3;
    public static final long L0 = 30000;
    private static final int M0 = 5000;
    private static final long N0 = 5000000;
    private final t.a A0;
    private final s.a<? extends com.google.android.exoplayer2.source.smoothstreaming.manifest.a> B0;
    private final ArrayList<e> C0;
    @Nullable
    private final Object D0;
    private h E0;
    private Loader F0;
    private r G0;
    private long H0;
    private com.google.android.exoplayer2.source.smoothstreaming.manifest.a I0;
    private Handler J0;
    private final boolean t0;
    private final Uri u0;
    private final h.a v0;
    private final d.a w0;
    private final g x0;
    private final int y0;
    private final long z0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SsMediaSource.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f.this.o();
        }
    }

    /* compiled from: SsMediaSource.java */
    /* loaded from: classes.dex */
    public static final class b implements AdsMediaSource.f {

        /* renamed from: a  reason: collision with root package name */
        private final d.a f5209a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final h.a f5210b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private s.a<? extends com.google.android.exoplayer2.source.smoothstreaming.manifest.a> f5211c;
        private boolean g;
        @Nullable
        private Object h;
        private int e = 3;
        private long f = 30000;

        /* renamed from: d  reason: collision with root package name */
        private g f5212d = new i();

        public b(d.a aVar, @Nullable h.a aVar2) {
            this.f5209a = (d.a) com.google.android.exoplayer2.util.a.a(aVar);
            this.f5210b = aVar2;
        }

        @Override // com.google.android.exoplayer2.source.ads.AdsMediaSource.f
        public int[] a() {
            return new int[]{1};
        }

        public b a(Object obj) {
            com.google.android.exoplayer2.util.a.b(!this.g);
            this.h = obj;
            return this;
        }

        public b a(int i) {
            com.google.android.exoplayer2.util.a.b(!this.g);
            this.e = i;
            return this;
        }

        public b a(long j) {
            com.google.android.exoplayer2.util.a.b(!this.g);
            this.f = j;
            return this;
        }

        public b a(s.a<? extends com.google.android.exoplayer2.source.smoothstreaming.manifest.a> aVar) {
            com.google.android.exoplayer2.util.a.b(!this.g);
            this.f5211c = (s.a) com.google.android.exoplayer2.util.a.a(aVar);
            return this;
        }

        public b a(g gVar) {
            com.google.android.exoplayer2.util.a.b(!this.g);
            this.f5212d = (g) com.google.android.exoplayer2.util.a.a(gVar);
            return this;
        }

        public f a(com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar) {
            com.google.android.exoplayer2.util.a.a(!aVar.f5293d);
            this.g = true;
            return new f(aVar, null, null, null, this.f5209a, this.f5212d, this.e, this.f, this.h, null);
        }

        @Deprecated
        public f a(com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar, @Nullable Handler handler, @Nullable t tVar) {
            f a2 = a(aVar);
            if (!(handler == null || tVar == null)) {
                a2.a(handler, tVar);
            }
            return a2;
        }

        @Override // com.google.android.exoplayer2.source.ads.AdsMediaSource.f
        public f a(Uri uri) {
            this.g = true;
            if (this.f5211c == null) {
                this.f5211c = new SsManifestParser();
            }
            return new f(null, (Uri) com.google.android.exoplayer2.util.a.a(uri), this.f5210b, this.f5211c, this.f5209a, this.f5212d, this.e, this.f, this.h, null);
        }

        @Deprecated
        public f a(Uri uri, @Nullable Handler handler, @Nullable t tVar) {
            f a2 = a(uri);
            if (!(handler == null || tVar == null)) {
                a2.a(handler, tVar);
            }
            return a2;
        }
    }

    static {
        k.a("goog.exo.smoothstreaming");
    }

    /* synthetic */ f(com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar, Uri uri, h.a aVar2, s.a aVar3, d.a aVar4, g gVar, int i, long j, Object obj, a aVar5) {
        this(aVar, uri, aVar2, aVar3, aVar4, gVar, i, j, obj);
    }

    private void m() {
        a.b[] bVarArr;
        a0 a0Var;
        for (int i = 0; i < this.C0.size(); i++) {
            this.C0.get(i).a(this.I0);
        }
        long j = Long.MIN_VALUE;
        long j2 = Long.MAX_VALUE;
        for (a.b bVar : this.I0.f) {
            if (bVar.k > 0) {
                j2 = Math.min(j2, bVar.b(0));
                j = Math.max(j, bVar.b(bVar.k - 1) + bVar.a(bVar.k - 1));
            }
        }
        if (j2 == Long.MAX_VALUE) {
            a0Var = new a0(this.I0.f5293d ? -9223372036854775807L : 0L, 0L, 0L, 0L, true, this.I0.f5293d, this.D0);
        } else {
            com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar = this.I0;
            if (aVar.f5293d) {
                long j3 = aVar.h;
                if (j3 != C.f4435b && j3 > 0) {
                    j2 = Math.max(j2, j - j3);
                }
                long j4 = j - j2;
                long a2 = j4 - C.a(this.z0);
                if (a2 < N0) {
                    a2 = Math.min((long) N0, j4 / 2);
                }
                a0Var = new a0(C.f4435b, j4, j2, a2, true, true, this.D0);
            } else {
                long j5 = aVar.g;
                long j6 = j5 != C.f4435b ? j5 : j - j2;
                a0Var = new a0(j2 + j6, j6, j2, 0L, true, false, this.D0);
            }
        }
        a(a0Var, this.I0);
    }

    private void n() {
        if (this.I0.f5293d) {
            this.J0.postDelayed(new a(), Math.max(0L, (this.H0 + DefaultRenderersFactory.e) - SystemClock.elapsedRealtime()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        s sVar = new s(this.E0, this.u0, 4, this.B0);
        this.A0.a(sVar.f5596a, sVar.f5597b, this.F0.a(sVar, this, this.y0));
    }

    @Override // com.google.android.exoplayer2.source.c
    public void c() {
        this.I0 = this.t0 ? this.I0 : null;
        this.E0 = null;
        this.H0 = 0L;
        Loader loader = this.F0;
        if (loader != null) {
            loader.d();
            this.F0 = null;
        }
        Handler handler = this.J0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.J0 = null;
        }
    }

    @Deprecated
    public f(com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar, d.a aVar2, Handler handler, t tVar) {
        this(aVar, aVar2, 3, handler, tVar);
    }

    @Deprecated
    public f(com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar, d.a aVar2, int i, Handler handler, t tVar) {
        this(aVar, null, null, null, aVar2, new i(), i, 30000L, null);
        if (handler != null && tVar != null) {
            a(handler, tVar);
        }
    }

    @Deprecated
    public f(Uri uri, h.a aVar, d.a aVar2, Handler handler, t tVar) {
        this(uri, aVar, aVar2, 3, 30000L, handler, tVar);
    }

    @Override // com.google.android.exoplayer2.source.c
    public void a(com.google.android.exoplayer2.g gVar, boolean z) {
        if (this.t0) {
            this.G0 = new r.a();
            m();
            return;
        }
        this.E0 = this.v0.b();
        this.F0 = new Loader("Loader:Manifest");
        this.G0 = this.F0;
        this.J0 = new Handler();
        o();
    }

    @Deprecated
    public f(Uri uri, h.a aVar, d.a aVar2, int i, long j, Handler handler, t tVar) {
        this(uri, aVar, new SsManifestParser(), aVar2, i, j, handler, tVar);
    }

    @Deprecated
    public f(Uri uri, h.a aVar, s.a<? extends com.google.android.exoplayer2.source.smoothstreaming.manifest.a> aVar2, d.a aVar3, int i, long j, Handler handler, t tVar) {
        this(null, uri, aVar, aVar2, aVar3, new i(), i, j, null);
        if (handler != null && tVar != null) {
            a(handler, tVar);
        }
    }

    private f(com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar, Uri uri, h.a aVar2, s.a<? extends com.google.android.exoplayer2.source.smoothstreaming.manifest.a> aVar3, d.a aVar4, g gVar, int i, long j, @Nullable Object obj) {
        boolean z = false;
        com.google.android.exoplayer2.util.a.b(aVar == null || !aVar.f5293d);
        this.I0 = aVar;
        this.u0 = uri == null ? null : com.google.android.exoplayer2.source.smoothstreaming.manifest.b.a(uri);
        this.v0 = aVar2;
        this.B0 = aVar3;
        this.w0 = aVar4;
        this.x0 = gVar;
        this.y0 = i;
        this.z0 = j;
        this.A0 = a((s.a) null);
        this.D0 = obj;
        this.t0 = aVar != null ? true : z;
        this.C0 = new ArrayList<>();
    }

    @Override // com.google.android.exoplayer2.source.s
    public void a() throws IOException {
        this.G0.a();
    }

    @Override // com.google.android.exoplayer2.source.s
    public com.google.android.exoplayer2.source.r a(s.a aVar, com.google.android.exoplayer2.upstream.b bVar) {
        com.google.android.exoplayer2.util.a.a(aVar.f5281a == 0);
        e eVar = new e(this.I0, this.w0, this.x0, this.y0, a(aVar), this.G0, bVar);
        this.C0.add(eVar);
        return eVar;
    }

    @Override // com.google.android.exoplayer2.source.s
    public void a(com.google.android.exoplayer2.source.r rVar) {
        ((e) rVar).g();
        this.C0.remove(rVar);
    }

    public void a(com.google.android.exoplayer2.upstream.s<com.google.android.exoplayer2.source.smoothstreaming.manifest.a> sVar, long j, long j2) {
        this.A0.b(sVar.f5596a, sVar.f5597b, j, j2, sVar.c());
        this.I0 = sVar.d();
        this.H0 = j - j2;
        m();
        n();
    }

    public void a(com.google.android.exoplayer2.upstream.s<com.google.android.exoplayer2.source.smoothstreaming.manifest.a> sVar, long j, long j2, boolean z) {
        this.A0.a(sVar.f5596a, sVar.f5597b, j, j2, sVar.c());
    }

    public int a(com.google.android.exoplayer2.upstream.s<com.google.android.exoplayer2.source.smoothstreaming.manifest.a> sVar, long j, long j2, IOException iOException) {
        boolean z = iOException instanceof ParserException;
        this.A0.a(sVar.f5596a, sVar.f5597b, j, j2, sVar.c(), iOException, z);
        return z ? 3 : 0;
    }
}
