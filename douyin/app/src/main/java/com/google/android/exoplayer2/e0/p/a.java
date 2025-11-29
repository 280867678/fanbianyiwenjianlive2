package com.google.android.exoplayer2.e0.p;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.e0.e;
import com.google.android.exoplayer2.e0.f;
import com.google.android.exoplayer2.e0.g;
import com.google.android.exoplayer2.e0.h;
import com.google.android.exoplayer2.e0.l;
import com.google.android.exoplayer2.e0.m;
import com.google.android.exoplayer2.e0.o;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.n;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* compiled from: AmrExtractor.java */
/* loaded from: classes.dex */
public final class a implements e {
    public static final h k = new C0185a();
    private static final int[] l = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    private static final int[] m = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    private static final byte[] n = b0.e("#!AMR\n");
    private static final byte[] o = b0.e("#!AMR-WB\n");
    private static final int p = m[8];
    private static final int q = 16000;
    private static final int r = 8000;
    private static final int s = 20000;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f4651d = new byte[1];
    private boolean e;
    private long f;
    private int g;
    private int h;
    private o i;
    private boolean j;

    /* compiled from: AmrExtractor.java */
    /* renamed from: com.google.android.exoplayer2.e0.p.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0185a implements h {
        C0185a() {
        }

        @Override // com.google.android.exoplayer2.e0.h
        public e[] a() {
            return new e[]{new a()};
        }
    }

    static int b(int i) {
        return m[i];
    }

    private void c() {
        if (!this.j) {
            this.j = true;
            this.i.a(Format.a((String) null, this.e ? n.J : n.I, (String) null, -1, p, 1, this.e ? q : 8000, -1, (List<byte[]>) null, (DrmInitData) null, 0, (String) null));
        }
    }

    private int d(f fVar) throws IOException, InterruptedException {
        if (this.h == 0) {
            try {
                this.g = c(fVar);
                this.h = this.g;
            } catch (EOFException unused) {
                return -1;
            }
        }
        int a2 = this.i.a(fVar, this.h, true);
        if (a2 == -1) {
            return -1;
        }
        this.h -= a2;
        if (this.h > 0) {
            return 0;
        }
        this.i.a(this.f, 1, this.g, 0, null);
        this.f += 20000;
        return 0;
    }

    private boolean e(int i) {
        return i >= 0 && i <= 15 && (f(i) || d(i));
    }

    private boolean f(int i) {
        return this.e && (i < 10 || i > 13);
    }

    @Override // com.google.android.exoplayer2.e0.e
    public boolean a(f fVar) throws IOException, InterruptedException {
        return b(fVar);
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void release() {
    }

    static byte[] b() {
        byte[] bArr = o;
        return Arrays.copyOf(bArr, bArr.length);
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void a(g gVar) {
        gVar.a(new m.b(C.f4435b));
        this.i = gVar.a(0, 1);
        gVar.a();
    }

    private boolean b(f fVar) throws IOException, InterruptedException {
        if (a(fVar, n)) {
            this.e = false;
            fVar.c(n.length);
            return true;
        } else if (!a(fVar, o)) {
            return false;
        } else {
            this.e = true;
            fVar.c(o.length);
            return true;
        }
    }

    @Override // com.google.android.exoplayer2.e0.e
    public int a(f fVar, l lVar) throws IOException, InterruptedException {
        if (fVar.getPosition() != 0 || b(fVar)) {
            c();
            return d(fVar);
        }
        throw new ParserException("Could not find AMR header.");
    }

    private int c(f fVar) throws IOException, InterruptedException {
        fVar.c();
        fVar.a(this.f4651d, 0, 1);
        byte b2 = this.f4651d[0];
        if ((b2 & 131) <= 0) {
            return c((b2 >> 3) & 15);
        }
        throw new ParserException("Invalid padding bits for frame header " + ((int) b2));
    }

    private boolean d(int i) {
        return !this.e && (i < 12 || i > 14);
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void a(long j, long j2) {
        this.f = 0L;
        this.g = 0;
        this.h = 0;
    }

    static int a(int i) {
        return l[i];
    }

    private int c(int i) throws ParserException {
        if (e(i)) {
            return this.e ? m[i] : l[i];
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Illegal AMR ");
        sb.append(this.e ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw new ParserException(sb.toString());
    }

    static byte[] a() {
        byte[] bArr = n;
        return Arrays.copyOf(bArr, bArr.length);
    }

    private boolean a(f fVar, byte[] bArr) throws IOException, InterruptedException {
        fVar.c();
        byte[] bArr2 = new byte[bArr.length];
        fVar.a(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }
}
