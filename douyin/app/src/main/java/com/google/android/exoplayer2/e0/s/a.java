package com.google.android.exoplayer2.e0.s;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.e0.e;
import com.google.android.exoplayer2.e0.f;
import com.google.android.exoplayer2.e0.g;
import com.google.android.exoplayer2.e0.h;
import com.google.android.exoplayer2.e0.l;
import com.google.android.exoplayer2.e0.o;
import com.google.android.exoplayer2.util.n;
import java.io.IOException;
import java.util.List;

/* compiled from: WavExtractor.java */
/* loaded from: classes.dex */
public final class a implements e {
    public static final h i = new C0187a();
    private static final int j = 32768;

    /* renamed from: d  reason: collision with root package name */
    private g f4695d;
    private o e;
    private b f;
    private int g;
    private int h;

    /* compiled from: WavExtractor.java */
    /* renamed from: com.google.android.exoplayer2.e0.s.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0187a implements h {
        C0187a() {
        }

        @Override // com.google.android.exoplayer2.e0.h
        public e[] a() {
            return new e[]{new a()};
        }
    }

    @Override // com.google.android.exoplayer2.e0.e
    public boolean a(f fVar) throws IOException, InterruptedException {
        return c.a(fVar) != null;
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void release() {
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void a(g gVar) {
        this.f4695d = gVar;
        this.e = gVar.a(0, 1);
        this.f = null;
        gVar.a();
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void a(long j2, long j3) {
        this.h = 0;
    }

    @Override // com.google.android.exoplayer2.e0.e
    public int a(f fVar, l lVar) throws IOException, InterruptedException {
        if (this.f == null) {
            this.f = c.a(fVar);
            b bVar = this.f;
            if (bVar != null) {
                this.e.a(Format.a((String) null, n.w, (String) null, bVar.c(), 32768, this.f.f(), this.f.g(), this.f.e(), (List<byte[]>) null, (DrmInitData) null, 0, (String) null));
                this.g = this.f.d();
            } else {
                throw new ParserException("Unsupported or unrecognized wav header.");
            }
        }
        if (!this.f.h()) {
            c.a(fVar, this.f);
            this.f4695d.a(this.f);
        }
        int a2 = this.e.a(fVar, 32768 - this.h, true);
        if (a2 != -1) {
            this.h += a2;
        }
        int i2 = this.h / this.g;
        if (i2 > 0) {
            long a3 = this.f.a(fVar.getPosition() - this.h);
            int i3 = i2 * this.g;
            this.h -= i3;
            this.e.a(a3, 1, i3, this.h, null);
        }
        return a2 == -1 ? -1 : 0;
    }
}
