package com.google.android.exoplayer2.e0.r;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.e0.e;
import com.google.android.exoplayer2.e0.f;
import com.google.android.exoplayer2.e0.g;
import com.google.android.exoplayer2.e0.l;
import com.google.android.exoplayer2.e0.m;
import com.google.android.exoplayer2.e0.o;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.q;
import java.io.IOException;

/* compiled from: RawCcExtractor.java */
/* loaded from: classes.dex */
public final class a implements e {
    private static final int l = 9;
    private static final int m = 8;
    private static final int n = b0.d("RCC\u0001");
    private static final int o = 4;
    private static final int p = 8;
    private static final int q = 0;
    private static final int r = 1;
    private static final int s = 2;

    /* renamed from: d  reason: collision with root package name */
    private final Format f4694d;
    private o f;
    private int h;
    private long i;
    private int j;
    private int k;
    private final q e = new q(9);
    private int g = 0;

    public a(Format format) {
        this.f4694d = format;
    }

    private boolean b(f fVar) throws IOException, InterruptedException {
        this.e.F();
        if (!fVar.a(this.e.f5683a, 0, 8, true)) {
            return false;
        }
        if (this.e.i() == n) {
            this.h = this.e.x();
            return true;
        }
        throw new IOException("Input not RawCC");
    }

    private void c(f fVar) throws IOException, InterruptedException {
        while (this.j > 0) {
            this.e.F();
            fVar.readFully(this.e.f5683a, 0, 3);
            this.f.a(this.e, 3);
            this.k += 3;
            this.j--;
        }
        int i = this.k;
        if (i > 0) {
            this.f.a(this.i, 1, i, 0, null);
        }
    }

    private boolean d(f fVar) throws IOException, InterruptedException {
        this.e.F();
        int i = this.h;
        if (i == 0) {
            if (!fVar.a(this.e.f5683a, 0, 5, true)) {
                return false;
            }
            this.i = (this.e.z() * 1000) / 45;
        } else if (i != 1) {
            throw new ParserException("Unsupported version number: " + this.h);
        } else if (!fVar.a(this.e.f5683a, 0, 9, true)) {
            return false;
        } else {
            this.i = this.e.t();
        }
        this.j = this.e.x();
        this.k = 0;
        return true;
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void a(g gVar) {
        gVar.a(new m.b(C.f4435b));
        this.f = gVar.a(0, 3);
        gVar.a();
        this.f.a(this.f4694d);
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void release() {
    }

    @Override // com.google.android.exoplayer2.e0.e
    public boolean a(f fVar) throws IOException, InterruptedException {
        this.e.F();
        fVar.a(this.e.f5683a, 0, 8);
        return this.e.i() == n;
    }

    @Override // com.google.android.exoplayer2.e0.e
    public int a(f fVar, l lVar) throws IOException, InterruptedException {
        while (true) {
            int i = this.g;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        c(fVar);
                        this.g = 1;
                        return 0;
                    }
                    throw new IllegalStateException();
                } else if (d(fVar)) {
                    this.g = 2;
                } else {
                    this.g = 0;
                    return -1;
                }
            } else if (!b(fVar)) {
                return -1;
            } else {
                this.g = 1;
            }
        }
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void a(long j, long j2) {
        this.g = 0;
    }
}
