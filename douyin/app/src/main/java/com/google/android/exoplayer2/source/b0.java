package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.l;
import com.google.android.exoplayer2.source.r;
import com.google.android.exoplayer2.source.t;
import com.google.android.exoplayer2.trackselection.f;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.h;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.y;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SingleSampleMediaPeriod.java */
/* loaded from: classes.dex */
public final class b0 implements r, Loader.a<c> {
    private static final int E0 = 1024;
    boolean A0;
    byte[] B0;
    int C0;
    private int D0;
    private final DataSpec o0;
    private final h.a p0;
    private final int q0;
    private final t.a r0;
    private final TrackGroupArray s0;
    private final long u0;
    final Format w0;
    final boolean x0;
    boolean y0;
    boolean z0;
    private final ArrayList<b> t0 = new ArrayList<>();
    final Loader v0 = new Loader("Loader:SingleSampleMediaPeriod");

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SingleSampleMediaPeriod.java */
    /* loaded from: classes.dex */
    public static final class c implements Loader.c {

        /* renamed from: a  reason: collision with root package name */
        public final DataSpec f5083a;

        /* renamed from: b  reason: collision with root package name */
        private final h f5084b;

        /* renamed from: c  reason: collision with root package name */
        private int f5085c;

        /* renamed from: d  reason: collision with root package name */
        private byte[] f5086d;

        public c(DataSpec dataSpec, h hVar) {
            this.f5083a = dataSpec;
            this.f5084b = hVar;
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.c
        public void b() {
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.c
        public void a() throws IOException, InterruptedException {
            int i = 0;
            this.f5085c = 0;
            try {
                this.f5084b.a(this.f5083a);
                while (i != -1) {
                    this.f5085c += i;
                    if (this.f5086d == null) {
                        this.f5086d = new byte[1024];
                    } else if (this.f5085c == this.f5086d.length) {
                        this.f5086d = Arrays.copyOf(this.f5086d, this.f5086d.length * 2);
                    }
                    i = this.f5084b.read(this.f5086d, this.f5085c, this.f5086d.length - this.f5085c);
                }
            } finally {
                com.google.android.exoplayer2.util.b0.a(this.f5084b);
            }
        }
    }

    public b0(DataSpec dataSpec, h.a aVar, Format format, long j, int i, t.a aVar2, boolean z) {
        this.o0 = dataSpec;
        this.p0 = aVar;
        this.w0 = format;
        this.u0 = j;
        this.q0 = i;
        this.r0 = aVar2;
        this.x0 = z;
        this.s0 = new TrackGroupArray(new TrackGroup(format));
        aVar2.a();
    }

    @Override // com.google.android.exoplayer2.source.r
    public long a(long j, y yVar) {
        return j;
    }

    @Override // com.google.android.exoplayer2.source.r
    public void a(long j, boolean z) {
    }

    @Override // com.google.android.exoplayer2.source.r, com.google.android.exoplayer2.source.y
    public boolean b(long j) {
        if (this.z0 || this.v0.c()) {
            return false;
        }
        this.r0.a(this.o0, 1, -1, this.w0, 0, null, 0L, this.u0, this.v0.a(new c(this.o0, this.p0.b()), this, this.q0));
        return true;
    }

    @Override // com.google.android.exoplayer2.source.r
    public void c() throws IOException {
    }

    @Override // com.google.android.exoplayer2.source.r, com.google.android.exoplayer2.source.y
    public void c(long j) {
    }

    @Override // com.google.android.exoplayer2.source.r
    public long d() {
        if (this.y0) {
            return C.f4435b;
        }
        this.r0.c();
        this.y0 = true;
        return C.f4435b;
    }

    @Override // com.google.android.exoplayer2.source.r
    public TrackGroupArray e() {
        return this.s0;
    }

    @Override // com.google.android.exoplayer2.source.r, com.google.android.exoplayer2.source.y
    public long f() {
        return this.z0 ? Long.MIN_VALUE : 0L;
    }

    /* compiled from: SingleSampleMediaPeriod.java */
    /* loaded from: classes.dex */
    private final class b implements x {
        private static final int r0 = 0;
        private static final int s0 = 1;
        private static final int t0 = 2;
        private int o0;
        private boolean p0;

        private b() {
        }

        private void c() {
            if (!this.p0) {
                b0.this.r0.a(n.f(b0.this.w0.t0), b0.this.w0, 0, (Object) null, 0L);
                this.p0 = true;
            }
        }

        @Override // com.google.android.exoplayer2.source.x
        public void a() throws IOException {
            b0 b0Var = b0.this;
            if (!b0Var.x0) {
                b0Var.v0.a();
            }
        }

        public void b() {
            if (this.o0 == 2) {
                this.o0 = 1;
            }
        }

        @Override // com.google.android.exoplayer2.source.x
        public int d(long j) {
            if (j <= 0 || this.o0 == 2) {
                return 0;
            }
            this.o0 = 2;
            c();
            return 1;
        }

        @Override // com.google.android.exoplayer2.source.x
        public boolean isReady() {
            return b0.this.z0;
        }

        @Override // com.google.android.exoplayer2.source.x
        public int a(l lVar, DecoderInputBuffer decoderInputBuffer, boolean z) {
            int i = this.o0;
            if (i == 2) {
                decoderInputBuffer.b(4);
                return -4;
            } else if (z || i == 0) {
                lVar.f4947a = b0.this.w0;
                this.o0 = 1;
                return -5;
            } else {
                b0 b0Var = b0.this;
                if (!b0Var.z0) {
                    return -3;
                }
                if (b0Var.A0) {
                    decoderInputBuffer.r0 = 0L;
                    decoderInputBuffer.b(1);
                    decoderInputBuffer.f(b0.this.C0);
                    ByteBuffer byteBuffer = decoderInputBuffer.q0;
                    b0 b0Var2 = b0.this;
                    byteBuffer.put(b0Var2.B0, 0, b0Var2.C0);
                    c();
                } else {
                    decoderInputBuffer.b(4);
                }
                this.o0 = 2;
                return -4;
            }
        }
    }

    public void a() {
        this.v0.d();
        this.r0.b();
    }

    @Override // com.google.android.exoplayer2.source.r, com.google.android.exoplayer2.source.y
    public long b() {
        return (this.z0 || this.v0.c()) ? Long.MIN_VALUE : 0L;
    }

    @Override // com.google.android.exoplayer2.source.r
    public void a(r.a aVar, long j) {
        aVar.a((r) this);
    }

    @Override // com.google.android.exoplayer2.source.r
    public long a(f[] fVarArr, boolean[] zArr, x[] xVarArr, boolean[] zArr2, long j) {
        for (int i = 0; i < fVarArr.length; i++) {
            if (xVarArr[i] != null && (fVarArr[i] == null || !zArr[i])) {
                this.t0.remove(xVarArr[i]);
                xVarArr[i] = null;
            }
            if (xVarArr[i] == null && fVarArr[i] != null) {
                b bVar = new b();
                this.t0.add(bVar);
                xVarArr[i] = bVar;
                zArr2[i] = true;
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.r
    public long a(long j) {
        for (int i = 0; i < this.t0.size(); i++) {
            this.t0.get(i).b();
        }
        return j;
    }

    public void a(c cVar, long j, long j2) {
        this.r0.b(cVar.f5083a, 1, -1, this.w0, 0, null, 0L, this.u0, j, j2, cVar.f5085c);
        this.C0 = cVar.f5085c;
        this.B0 = cVar.f5086d;
        this.z0 = true;
        this.A0 = true;
    }

    public void a(c cVar, long j, long j2, boolean z) {
        this.r0.a(cVar.f5083a, 1, -1, null, 0, null, 0L, this.u0, j, j2, cVar.f5085c);
    }

    public int a(c cVar, long j, long j2, IOException iOException) {
        this.D0++;
        boolean z = this.x0 && this.D0 >= this.q0;
        this.r0.a(cVar.f5083a, 1, -1, this.w0, 0, null, 0L, this.u0, j, j2, cVar.f5085c, iOException, z);
        if (!z) {
            return 0;
        }
        this.z0 = true;
        return 2;
    }
}
