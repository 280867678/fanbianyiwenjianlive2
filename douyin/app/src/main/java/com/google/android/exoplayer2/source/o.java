package com.google.android.exoplayer2.source;

import android.net.Uri;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.source.ads.AdsMediaSource;
import com.google.android.exoplayer2.source.n;
import com.google.android.exoplayer2.source.s;
import com.google.android.exoplayer2.source.t;
import com.google.android.exoplayer2.upstream.h;
import java.io.IOException;

/* compiled from: ExtractorMediaSource.java */
/* loaded from: classes.dex */
public final class o extends com.google.android.exoplayer2.source.c implements n.e {
    public static final int C0 = 3;
    public static final int D0 = 6;
    public static final int E0 = -1;
    public static final int F0 = 1048576;
    private long A0;
    private boolean B0;
    private final Uri t0;
    private final h.a u0;
    private final com.google.android.exoplayer2.e0.h v0;
    private final int w0;
    private final String x0;
    private final int y0;
    @Nullable
    private final Object z0;

    /* compiled from: ExtractorMediaSource.java */
    @Deprecated
    /* loaded from: classes.dex */
    public interface b {
        void a(IOException iOException);
    }

    /* compiled from: ExtractorMediaSource.java */
    /* loaded from: classes.dex */
    private static final class c extends j {
        private final b o0;

        public c(b bVar) {
            this.o0 = (b) com.google.android.exoplayer2.util.a.a(bVar);
        }

        @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.t
        public void a(int i, @Nullable s.a aVar, t.b bVar, t.c cVar, IOException iOException, boolean z) {
            this.o0.a(iOException);
        }
    }

    /* compiled from: ExtractorMediaSource.java */
    /* loaded from: classes.dex */
    public static final class d implements AdsMediaSource.f {

        /* renamed from: a  reason: collision with root package name */
        private final h.a f5276a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private com.google.android.exoplayer2.e0.h f5277b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private String f5278c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private Object f5279d;
        private int e = -1;
        private int f = 1048576;
        private boolean g;

        public d(h.a aVar) {
            this.f5276a = aVar;
        }

        @Override // com.google.android.exoplayer2.source.ads.AdsMediaSource.f
        public int[] a() {
            return new int[]{3};
        }

        public d b(int i) {
            com.google.android.exoplayer2.util.a.b(!this.g);
            this.e = i;
            return this;
        }

        public d a(com.google.android.exoplayer2.e0.h hVar) {
            com.google.android.exoplayer2.util.a.b(!this.g);
            this.f5277b = hVar;
            return this;
        }

        public d a(String str) {
            com.google.android.exoplayer2.util.a.b(!this.g);
            this.f5278c = str;
            return this;
        }

        public d a(Object obj) {
            com.google.android.exoplayer2.util.a.b(!this.g);
            this.f5279d = obj;
            return this;
        }

        public d a(int i) {
            com.google.android.exoplayer2.util.a.b(!this.g);
            this.f = i;
            return this;
        }

        @Override // com.google.android.exoplayer2.source.ads.AdsMediaSource.f
        public o a(Uri uri) {
            this.g = true;
            if (this.f5277b == null) {
                this.f5277b = new com.google.android.exoplayer2.e0.c();
            }
            return new o(uri, this.f5276a, this.f5277b, this.e, this.f5278c, this.f, this.f5279d);
        }

        @Deprecated
        public o a(Uri uri, @Nullable Handler handler, @Nullable t tVar) {
            o a2 = a(uri);
            if (!(handler == null || tVar == null)) {
                a2.a(handler, tVar);
            }
            return a2;
        }
    }

    private void b(long j, boolean z) {
        this.A0 = j;
        this.B0 = z;
        a(new a0(this.A0, this.B0, false, this.z0), (Object) null);
    }

    @Override // com.google.android.exoplayer2.source.s
    public void a() throws IOException {
    }

    @Override // com.google.android.exoplayer2.source.c
    public void a(g gVar, boolean z) {
        b(this.A0, false);
    }

    @Override // com.google.android.exoplayer2.source.c
    public void c() {
    }

    @Deprecated
    public o(Uri uri, h.a aVar, com.google.android.exoplayer2.e0.h hVar, Handler handler, b bVar) {
        this(uri, aVar, hVar, handler, bVar, null);
    }

    @Override // com.google.android.exoplayer2.source.s
    public r a(s.a aVar, com.google.android.exoplayer2.upstream.b bVar) {
        com.google.android.exoplayer2.util.a.a(aVar.f5281a == 0);
        return new n(this.t0, this.u0.b(), this.v0.a(), this.w0, a(aVar), this, bVar, this.x0, this.y0);
    }

    @Deprecated
    public o(Uri uri, h.a aVar, com.google.android.exoplayer2.e0.h hVar, Handler handler, b bVar, String str) {
        this(uri, aVar, hVar, -1, handler, bVar, str, 1048576);
    }

    @Deprecated
    public o(Uri uri, h.a aVar, com.google.android.exoplayer2.e0.h hVar, int i, Handler handler, b bVar, String str, int i2) {
        this(uri, aVar, hVar, i, str, i2, null);
        if (bVar != null && handler != null) {
            a(handler, new c(bVar));
        }
    }

    private o(Uri uri, h.a aVar, com.google.android.exoplayer2.e0.h hVar, int i, @Nullable String str, int i2, @Nullable Object obj) {
        this.t0 = uri;
        this.u0 = aVar;
        this.v0 = hVar;
        this.w0 = i;
        this.x0 = str;
        this.y0 = i2;
        this.A0 = C.f4435b;
        this.z0 = obj;
    }

    @Override // com.google.android.exoplayer2.source.s
    public void a(r rVar) {
        ((n) rVar).i();
    }

    @Override // com.google.android.exoplayer2.source.n.e
    public void a(long j, boolean z) {
        if (j == C.f4435b) {
            j = this.A0;
        }
        if (this.A0 != j || this.B0 != z) {
            b(j, z);
        }
    }
}
