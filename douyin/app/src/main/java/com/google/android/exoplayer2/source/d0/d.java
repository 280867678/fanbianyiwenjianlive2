package com.google.android.exoplayer2.source.d0;

import android.util.SparseArray;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.e0.e;
import com.google.android.exoplayer2.e0.f;
import com.google.android.exoplayer2.e0.g;
import com.google.android.exoplayer2.e0.m;
import com.google.android.exoplayer2.e0.o;
import com.google.android.exoplayer2.util.q;
import java.io.IOException;

/* compiled from: ChunkExtractorWrapper.java */
/* loaded from: classes.dex */
public final class d implements g {
    public final e o0;
    private final int p0;
    private final Format q0;
    private final SparseArray<a> r0 = new SparseArray<>();
    private boolean s0;
    private b t0;
    private m u0;
    private Format[] v0;

    /* compiled from: ChunkExtractorWrapper.java */
    /* loaded from: classes.dex */
    public interface b {
        o a(int i, int i2);
    }

    public d(e eVar, int i, Format format) {
        this.o0 = eVar;
        this.p0 = i;
        this.q0 = format;
    }

    public void a(b bVar, long j) {
        this.t0 = bVar;
        if (!this.s0) {
            this.o0.a(this);
            if (j != C.f4435b) {
                this.o0.a(0L, j);
            }
            this.s0 = true;
            return;
        }
        e eVar = this.o0;
        if (j == C.f4435b) {
            j = 0;
        }
        eVar.a(0L, j);
        for (int i = 0; i < this.r0.size(); i++) {
            this.r0.valueAt(i).a(bVar);
        }
    }

    public Format[] b() {
        return this.v0;
    }

    public m c() {
        return this.u0;
    }

    /* compiled from: ChunkExtractorWrapper.java */
    /* loaded from: classes.dex */
    private static final class a implements o {

        /* renamed from: a  reason: collision with root package name */
        private final int f5098a;

        /* renamed from: b  reason: collision with root package name */
        private final int f5099b;

        /* renamed from: c  reason: collision with root package name */
        private final Format f5100c;

        /* renamed from: d  reason: collision with root package name */
        public Format f5101d;
        private o e;

        public a(int i, int i2, Format format) {
            this.f5098a = i;
            this.f5099b = i2;
            this.f5100c = format;
        }

        public void a(b bVar) {
            if (bVar == null) {
                this.e = new com.google.android.exoplayer2.e0.d();
                return;
            }
            this.e = bVar.a(this.f5098a, this.f5099b);
            Format format = this.f5101d;
            if (format != null) {
                this.e.a(format);
            }
        }

        @Override // com.google.android.exoplayer2.e0.o
        public void a(Format format) {
            Format format2 = this.f5100c;
            if (format2 != null) {
                format = format.a(format2);
            }
            this.f5101d = format;
            this.e.a(this.f5101d);
        }

        @Override // com.google.android.exoplayer2.e0.o
        public int a(f fVar, int i, boolean z) throws IOException, InterruptedException {
            return this.e.a(fVar, i, z);
        }

        @Override // com.google.android.exoplayer2.e0.o
        public void a(q qVar, int i) {
            this.e.a(qVar, i);
        }

        @Override // com.google.android.exoplayer2.e0.o
        public void a(long j, int i, int i2, int i3, o.a aVar) {
            this.e.a(j, i, i2, i3, aVar);
        }
    }

    @Override // com.google.android.exoplayer2.e0.g
    public o a(int i, int i2) {
        a aVar = this.r0.get(i);
        if (aVar == null) {
            com.google.android.exoplayer2.util.a.b(this.v0 == null);
            aVar = new a(i, i2, i2 == this.p0 ? this.q0 : null);
            aVar.a(this.t0);
            this.r0.put(i, aVar);
        }
        return aVar;
    }

    @Override // com.google.android.exoplayer2.e0.g
    public void a() {
        Format[] formatArr = new Format[this.r0.size()];
        for (int i = 0; i < this.r0.size(); i++) {
            formatArr[i] = this.r0.valueAt(i).f5101d;
        }
        this.v0 = formatArr;
    }

    @Override // com.google.android.exoplayer2.e0.g
    public void a(m mVar) {
        this.u0 = mVar;
    }
}
