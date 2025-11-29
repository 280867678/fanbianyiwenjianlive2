package com.google.android.exoplayer2.e0.q;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.e0.e;
import com.google.android.exoplayer2.e0.f;
import com.google.android.exoplayer2.e0.g;
import com.google.android.exoplayer2.e0.h;
import com.google.android.exoplayer2.e0.l;
import com.google.android.exoplayer2.e0.o;
import com.google.android.exoplayer2.util.q;
import java.io.IOException;

/* compiled from: OggExtractor.java */
/* loaded from: classes.dex */
public class c implements e {
    public static final h g = new a();
    private static final int h = 8;

    /* renamed from: d  reason: collision with root package name */
    private g f4655d;
    private h e;
    private boolean f;

    /* compiled from: OggExtractor.java */
    /* loaded from: classes.dex */
    static class a implements h {
        a() {
        }

        @Override // com.google.android.exoplayer2.e0.h
        public e[] a() {
            return new e[]{new c()};
        }
    }

    private boolean b(f fVar) throws IOException, InterruptedException {
        e eVar = new e();
        if (eVar.a(fVar, true) && (eVar.f4661b & 2) == 2) {
            int min = Math.min(eVar.i, 8);
            q qVar = new q(min);
            fVar.a(qVar.f5683a, 0, min);
            if (b.c(a(qVar))) {
                this.e = new b();
            } else if (j.c(a(qVar))) {
                this.e = new j();
            } else if (g.b(a(qVar))) {
                this.e = new g();
            }
            return true;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.e0.e
    public boolean a(f fVar) throws IOException, InterruptedException {
        try {
            return b(fVar);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void release() {
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void a(g gVar) {
        this.f4655d = gVar;
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void a(long j, long j2) {
        h hVar = this.e;
        if (hVar != null) {
            hVar.a(j, j2);
        }
    }

    @Override // com.google.android.exoplayer2.e0.e
    public int a(f fVar, l lVar) throws IOException, InterruptedException {
        if (this.e == null) {
            if (b(fVar)) {
                fVar.c();
            } else {
                throw new ParserException("Failed to determine bitstream type");
            }
        }
        if (!this.f) {
            o a2 = this.f4655d.a(0, 1);
            this.f4655d.a();
            this.e.a(this.f4655d, a2);
            this.f = true;
        }
        return this.e.a(fVar, lVar);
    }

    private static q a(q qVar) {
        qVar.e(0);
        return qVar;
    }
}
