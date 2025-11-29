package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.e0.f;
import com.google.android.exoplayer2.e0.o;
import com.google.android.exoplayer2.l;
import com.google.android.exoplayer2.source.v;
import com.google.android.exoplayer2.util.q;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.ByteCompanionObject;

/* compiled from: SampleQueue.java */
/* loaded from: classes.dex */
public final class w implements o {
    public static final int p = -1;
    private static final int q = 32;

    /* renamed from: a  reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.b f5321a;

    /* renamed from: b  reason: collision with root package name */
    private final int f5322b;

    /* renamed from: c  reason: collision with root package name */
    private final v f5323c = new v();

    /* renamed from: d  reason: collision with root package name */
    private final v.a f5324d = new v.a();
    private final q e = new q(32);
    private a f;
    private a g;
    private a h;
    private Format i;
    private boolean j;
    private Format k;
    private long l;
    private long m;
    private boolean n;
    private b o;

    /* compiled from: SampleQueue.java */
    /* loaded from: classes.dex */
    public interface b {
        void a(Format format);
    }

    public w(com.google.android.exoplayer2.upstream.b bVar) {
        this.f5321a = bVar;
        this.f5322b = bVar.d();
        this.f = new a(0L, this.f5322b);
        a aVar = this.f;
        this.g = aVar;
        this.h = aVar;
    }

    public void a(boolean z) {
        this.f5323c.a(z);
        a(this.f);
        this.f = new a(0L, this.f5322b);
        a aVar = this.f;
        this.g = aVar;
        this.h = aVar;
        this.m = 0L;
        this.f5321a.b();
    }

    public void b(long j, boolean z, boolean z2) {
        c(this.f5323c.b(j, z, z2));
    }

    public void c(int i) {
        this.f5323c.c(i);
    }

    public int d() {
        return this.f5323c.d();
    }

    public long e() {
        return this.f5323c.e();
    }

    public long f() {
        return this.f5323c.f();
    }

    public int g() {
        return this.f5323c.g();
    }

    public Format h() {
        return this.f5323c.h();
    }

    public int i() {
        return this.f5323c.i();
    }

    public boolean j() {
        return this.f5323c.j();
    }

    public int k() {
        return this.f5323c.k();
    }

    public void l() {
        a(false);
    }

    public void m() {
        this.f5323c.l();
        this.g = this.f;
    }

    public void n() {
        this.n = true;
    }

    private void d(int i) {
        this.m += i;
        long j = this.m;
        a aVar = this.h;
        if (j == aVar.f5326b) {
            this.h = aVar.e;
        }
    }

    private int e(int i) {
        a aVar = this.h;
        if (!aVar.f5327c) {
            aVar.a(this.f5321a.a(), new a(this.h.f5326b, this.f5322b));
        }
        return Math.min(i, (int) (this.h.f5326b - this.m));
    }

    public void b() {
        c(this.f5323c.b());
    }

    public void c() {
        c(this.f5323c.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SampleQueue.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final long f5325a;

        /* renamed from: b  reason: collision with root package name */
        public final long f5326b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f5327c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        public com.google.android.exoplayer2.upstream.a f5328d;
        @Nullable
        public a e;

        public a(long j, int i) {
            this.f5325a = j;
            this.f5326b = j + i;
        }

        public void a(com.google.android.exoplayer2.upstream.a aVar, a aVar2) {
            this.f5328d = aVar;
            this.e = aVar2;
            this.f5327c = true;
        }

        public int a(long j) {
            return ((int) (j - this.f5325a)) + this.f5328d.f5522b;
        }

        public a a() {
            this.f5328d = null;
            a aVar = this.e;
            this.e = null;
            return aVar;
        }
    }

    private void c(long j) {
        a aVar;
        if (j != -1) {
            while (true) {
                aVar = this.f;
                if (j < aVar.f5326b) {
                    break;
                }
                this.f5321a.a(aVar.f5328d);
                this.f = this.f.a();
            }
            if (this.g.f5325a < aVar.f5325a) {
                this.g = aVar;
            }
        }
    }

    public boolean b(int i) {
        return this.f5323c.b(i);
    }

    private void b(long j) {
        while (true) {
            a aVar = this.g;
            if (j >= aVar.f5326b) {
                this.g = aVar.e;
            } else {
                return;
            }
        }
    }

    public void a(int i) {
        this.m = this.f5323c.a(i);
        long j = this.m;
        if (j != 0) {
            a aVar = this.f;
            if (j != aVar.f5325a) {
                while (this.m > aVar.f5326b) {
                    aVar = aVar.e;
                }
                a aVar2 = aVar.e;
                a(aVar2);
                aVar.e = new a(aVar.f5326b, this.f5322b);
                this.h = this.m == aVar.f5326b ? aVar.e : aVar;
                if (this.g == aVar2) {
                    this.g = aVar.e;
                    return;
                }
                return;
            }
        }
        a(this.f);
        this.f = new a(this.m, this.f5322b);
        a aVar3 = this.f;
        this.g = aVar3;
        this.h = aVar3;
    }

    public int a() {
        return this.f5323c.a();
    }

    public int a(long j, boolean z, boolean z2) {
        return this.f5323c.a(j, z, z2);
    }

    public int a(l lVar, DecoderInputBuffer decoderInputBuffer, boolean z, boolean z2, long j) {
        int a2 = this.f5323c.a(lVar, decoderInputBuffer, z, z2, this.i, this.f5324d);
        if (a2 == -5) {
            this.i = lVar.f4947a;
            return -5;
        } else if (a2 == -4) {
            if (!decoderInputBuffer.g()) {
                if (decoderInputBuffer.r0 < j) {
                    decoderInputBuffer.b(Integer.MIN_VALUE);
                }
                if (decoderInputBuffer.j()) {
                    a(decoderInputBuffer, this.f5324d);
                }
                decoderInputBuffer.f(this.f5324d.f5318a);
                v.a aVar = this.f5324d;
                a(aVar.f5319b, decoderInputBuffer.q0, aVar.f5318a);
            }
            return -4;
        } else if (a2 == -3) {
            return -3;
        } else {
            throw new IllegalStateException();
        }
    }

    private void a(DecoderInputBuffer decoderInputBuffer, v.a aVar) {
        int i;
        long j = aVar.f5319b;
        this.e.c(1);
        a(j, this.e.f5683a, 1);
        long j2 = j + 1;
        byte b2 = this.e.f5683a[0];
        boolean z = (b2 & ByteCompanionObject.MIN_VALUE) != 0;
        int i2 = b2 & ByteCompanionObject.MAX_VALUE;
        com.google.android.exoplayer2.decoder.b bVar = decoderInputBuffer.p0;
        if (bVar.f4555a == null) {
            bVar.f4555a = new byte[16];
        }
        a(j2, decoderInputBuffer.p0.f4555a, i2);
        long j3 = j2 + i2;
        if (z) {
            this.e.c(2);
            a(j3, this.e.f5683a, 2);
            j3 += 2;
            i = this.e.D();
        } else {
            i = 1;
        }
        int[] iArr = decoderInputBuffer.p0.f4558d;
        if (iArr == null || iArr.length < i) {
            iArr = new int[i];
        }
        int[] iArr2 = decoderInputBuffer.p0.e;
        if (iArr2 == null || iArr2.length < i) {
            iArr2 = new int[i];
        }
        if (z) {
            int i3 = i * 6;
            this.e.c(i3);
            a(j3, this.e.f5683a, i3);
            j3 += i3;
            this.e.e(0);
            for (int i4 = 0; i4 < i; i4++) {
                iArr[i4] = this.e.D();
                iArr2[i4] = this.e.B();
            }
        } else {
            iArr[0] = 0;
            iArr2[0] = aVar.f5318a - ((int) (j3 - aVar.f5319b));
        }
        o.a aVar2 = aVar.f5320c;
        com.google.android.exoplayer2.decoder.b bVar2 = decoderInputBuffer.p0;
        bVar2.a(i, iArr, iArr2, aVar2.f4648b, bVar2.f4555a, aVar2.f4647a, aVar2.f4649c, aVar2.f4650d);
        long j4 = aVar.f5319b;
        int i5 = (int) (j3 - j4);
        aVar.f5319b = j4 + i5;
        aVar.f5318a -= i5;
    }

    private void a(long j, ByteBuffer byteBuffer, int i) {
        b(j);
        while (i > 0) {
            int min = Math.min(i, (int) (this.g.f5326b - j));
            a aVar = this.g;
            byteBuffer.put(aVar.f5328d.f5521a, aVar.a(j), min);
            i -= min;
            j += min;
            a aVar2 = this.g;
            if (j == aVar2.f5326b) {
                this.g = aVar2.e;
            }
        }
    }

    private void a(long j, byte[] bArr, int i) {
        b(j);
        long j2 = j;
        int i2 = i;
        while (i2 > 0) {
            int min = Math.min(i2, (int) (this.g.f5326b - j2));
            a aVar = this.g;
            System.arraycopy(aVar.f5328d.f5521a, aVar.a(j2), bArr, i - i2, min);
            i2 -= min;
            j2 += min;
            a aVar2 = this.g;
            if (j2 == aVar2.f5326b) {
                this.g = aVar2.e;
            }
        }
    }

    public void a(b bVar) {
        this.o = bVar;
    }

    public void a(long j) {
        if (this.l != j) {
            this.l = j;
            this.j = true;
        }
    }

    @Override // com.google.android.exoplayer2.e0.o
    public void a(Format format) {
        Format a2 = a(format, this.l);
        boolean a3 = this.f5323c.a(a2);
        this.k = format;
        this.j = false;
        b bVar = this.o;
        if (bVar != null && a3) {
            bVar.a(a2);
        }
    }

    @Override // com.google.android.exoplayer2.e0.o
    public int a(f fVar, int i, boolean z) throws IOException, InterruptedException {
        int e = e(i);
        a aVar = this.h;
        int read = fVar.read(aVar.f5328d.f5521a, aVar.a(this.m), e);
        if (read != -1) {
            d(read);
            return read;
        } else if (z) {
            return -1;
        } else {
            throw new EOFException();
        }
    }

    @Override // com.google.android.exoplayer2.e0.o
    public void a(q qVar, int i) {
        while (i > 0) {
            int e = e(i);
            a aVar = this.h;
            qVar.a(aVar.f5328d.f5521a, aVar.a(this.m), e);
            i -= e;
            d(e);
        }
    }

    @Override // com.google.android.exoplayer2.e0.o
    public void a(long j, int i, int i2, int i3, o.a aVar) {
        if (this.j) {
            a(this.k);
        }
        if (this.n) {
            if ((i & 1) != 0 && this.f5323c.a(j)) {
                this.n = false;
            } else {
                return;
            }
        }
        this.f5323c.a(j + this.l, i, (this.m - i2) - i3, i2, aVar);
    }

    private void a(a aVar) {
        if (aVar.f5327c) {
            a aVar2 = this.h;
            com.google.android.exoplayer2.upstream.a[] aVarArr = new com.google.android.exoplayer2.upstream.a[(aVar2.f5327c ? 1 : 0) + (((int) (aVar2.f5325a - aVar.f5325a)) / this.f5322b)];
            for (int i = 0; i < aVarArr.length; i++) {
                aVarArr[i] = aVar.f5328d;
                aVar = aVar.a();
            }
            this.f5321a.a(aVarArr);
        }
    }

    private static Format a(Format format, long j) {
        if (format == null) {
            return null;
        }
        if (j == 0) {
            return format;
        }
        long j2 = format.x0;
        return j2 != Long.MAX_VALUE ? format.a(j2 + j) : format;
    }
}
