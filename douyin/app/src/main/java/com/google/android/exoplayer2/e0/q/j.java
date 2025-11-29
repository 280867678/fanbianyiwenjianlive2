package com.google.android.exoplayer2.e0.q;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.e0.q.h;
import com.google.android.exoplayer2.e0.q.k;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.util.q;
import java.io.IOException;
import java.util.ArrayList;

/* compiled from: VorbisReader.java */
/* loaded from: classes.dex */
final class j extends h {
    private a r;
    private int s;
    private boolean t;
    private k.d u;
    private k.b v;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VorbisReader.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final k.d f4674a;

        /* renamed from: b  reason: collision with root package name */
        public final k.b f4675b;

        /* renamed from: c  reason: collision with root package name */
        public final byte[] f4676c;

        /* renamed from: d  reason: collision with root package name */
        public final k.c[] f4677d;
        public final int e;

        public a(k.d dVar, k.b bVar, byte[] bArr, k.c[] cVarArr, int i) {
            this.f4674a = dVar;
            this.f4675b = bVar;
            this.f4676c = bArr;
            this.f4677d = cVarArr;
            this.e = i;
        }
    }

    static int a(byte b2, int i, int i2) {
        return (b2 >> i2) & (255 >>> (8 - i));
    }

    public static boolean c(q qVar) {
        try {
            return k.a(1, qVar, true);
        } catch (ParserException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.e0.q.h
    public void a(boolean z) {
        super.a(z);
        if (z) {
            this.r = null;
            this.u = null;
            this.v = null;
        }
        this.s = 0;
        this.t = false;
    }

    a b(q qVar) throws IOException {
        if (this.u == null) {
            this.u = k.b(qVar);
            return null;
        } else if (this.v == null) {
            this.v = k.a(qVar);
            return null;
        } else {
            byte[] bArr = new byte[qVar.d()];
            System.arraycopy(qVar.f5683a, 0, bArr, 0, qVar.d());
            k.c[] a2 = k.a(qVar, this.u.f4691b);
            return new a(this.u, this.v, bArr, a2, k.a(a2.length - 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.e0.q.h
    public void c(long j) {
        super.c(j);
        int i = 0;
        this.t = j != 0;
        k.d dVar = this.u;
        if (dVar != null) {
            i = dVar.g;
        }
        this.s = i;
    }

    @Override // com.google.android.exoplayer2.e0.q.h
    protected long a(q qVar) {
        byte[] bArr = qVar.f5683a;
        int i = 0;
        if ((bArr[0] & 1) == 1) {
            return -1L;
        }
        int a2 = a(bArr[0], this.r);
        if (this.t) {
            i = (this.s + a2) / 4;
        }
        long j = i;
        a(qVar, j);
        this.t = true;
        this.s = a2;
        return j;
    }

    @Override // com.google.android.exoplayer2.e0.q.h
    protected boolean a(q qVar, long j, h.b bVar) throws IOException, InterruptedException {
        if (this.r != null) {
            return false;
        }
        this.r = b(qVar);
        if (this.r == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.r.f4674a.j);
        arrayList.add(this.r.f4676c);
        k.d dVar = this.r.f4674a;
        bVar.f4668a = Format.a(null, n.G, null, dVar.e, -1, dVar.f4691b, (int) dVar.f4692c, arrayList, null, 0, null);
        return true;
    }

    static void a(q qVar, long j) {
        qVar.d(qVar.d() + 4);
        qVar.f5683a[qVar.d() - 4] = (byte) (j & 255);
        qVar.f5683a[qVar.d() - 3] = (byte) ((j >>> 8) & 255);
        qVar.f5683a[qVar.d() - 2] = (byte) ((j >>> 16) & 255);
        qVar.f5683a[qVar.d() - 1] = (byte) ((j >>> 24) & 255);
    }

    private static int a(byte b2, a aVar) {
        if (!aVar.f4677d[a(b2, aVar.e, 1)].f4686a) {
            return aVar.f4674a.g;
        }
        return aVar.f4674a.h;
    }
}
