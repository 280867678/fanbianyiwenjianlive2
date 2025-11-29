package com.google.android.exoplayer2.extractor.p165b;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.p165b.StreamReader;
import com.google.android.exoplayer2.extractor.p165b.VorbisUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;
import java.util.ArrayList;

/* renamed from: com.google.android.exoplayer2.extractor.b.j */
/* loaded from: classes.dex */
final class VorbisReader extends StreamReader {

    /* renamed from: a */
    private C2149a f13940a;

    /* renamed from: b */
    private int f13941b;

    /* renamed from: c */
    private boolean f13942c;

    /* renamed from: d */
    private VorbisUtil.C2153d f13943d;

    /* renamed from: e */
    private VorbisUtil.C2151b f13944e;

    /* renamed from: a */
    static int m23180a(byte b, int i, int i2) {
        return (b >> i2) & (255 >>> (8 - i));
    }

    /* renamed from: a */
    public static boolean m23178a(ParsableByteArray qVar) {
        try {
            return VorbisUtil.m23169a(1, qVar, true);
        } catch (ParserException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.extractor.p165b.StreamReader
    /* renamed from: a */
    public void mo23175a(boolean z) {
        super.mo23175a(z);
        if (z) {
            this.f13940a = null;
            this.f13943d = null;
            this.f13944e = null;
        }
        this.f13941b = 0;
        this.f13942c = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.extractor.p165b.StreamReader
    /* renamed from: c */
    public void mo23173c(long j) {
        super.mo23173c(j);
        int i = 0;
        this.f13942c = j != 0;
        VorbisUtil.C2153d dVar = this.f13943d;
        if (dVar != null) {
            i = dVar.f13969g;
        }
        this.f13941b = i;
    }

    @Override // com.google.android.exoplayer2.extractor.p165b.StreamReader
    /* renamed from: b */
    protected long mo23174b(ParsableByteArray qVar) {
        int i = 0;
        if ((qVar.f18482a[0] & 1) == 1) {
            return -1L;
        }
        int a = m23179a(qVar.f18482a[0], this.f13940a);
        if (this.f13942c) {
            i = (this.f13941b + a) / 4;
        }
        long j = i;
        m23177a(qVar, j);
        this.f13942c = true;
        this.f13941b = a;
        return j;
    }

    @Override // com.google.android.exoplayer2.extractor.p165b.StreamReader
    /* renamed from: a */
    protected boolean mo23176a(ParsableByteArray qVar, long j, StreamReader.C2147a aVar) throws IOException, InterruptedException {
        if (this.f13940a != null) {
            return false;
        }
        this.f13940a = m23172c(qVar);
        if (this.f13940a == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f13940a.f13945a.f13972j);
        arrayList.add(this.f13940a.f13947c);
        aVar.f13934a = Format.m23780a(null, MimeTypes.f18395G, null, this.f13940a.f13945a.f13967e, -1, this.f13940a.f13945a.f13964b, (int) this.f13940a.f13945a.f13965c, arrayList, null, 0, null);
        return true;
    }

    /* renamed from: c */
    C2149a m23172c(ParsableByteArray qVar) throws IOException {
        if (this.f13943d == null) {
            this.f13943d = VorbisUtil.m23166a(qVar);
            return null;
        } else if (this.f13944e == null) {
            this.f13944e = VorbisUtil.m23163b(qVar);
            return null;
        } else {
            byte[] bArr = new byte[qVar.m20191c()];
            System.arraycopy(qVar.f18482a, 0, bArr, 0, qVar.m20191c());
            VorbisUtil.C2152c[] a = VorbisUtil.m23165a(qVar, this.f13943d.f13964b);
            return new C2149a(this.f13943d, this.f13944e, bArr, a, VorbisUtil.m23171a(a.length - 1));
        }
    }

    /* renamed from: a */
    static void m23177a(ParsableByteArray qVar, long j) {
        qVar.m20192b(qVar.m20191c() + 4);
        qVar.f18482a[qVar.m20191c() - 4] = (byte) (j & 255);
        qVar.f18482a[qVar.m20191c() - 3] = (byte) ((j >>> 8) & 255);
        qVar.f18482a[qVar.m20191c() - 2] = (byte) ((j >>> 16) & 255);
        qVar.f18482a[qVar.m20191c() - 1] = (byte) ((j >>> 24) & 255);
    }

    /* renamed from: a */
    private static int m23179a(byte b, C2149a aVar) {
        if (!aVar.f13948d[m23180a(b, aVar.f13949e, 1)].f13959a) {
            return aVar.f13945a.f13969g;
        }
        return aVar.f13945a.f13970h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VorbisReader.java */
    /* renamed from: com.google.android.exoplayer2.extractor.b.j$a */
    /* loaded from: classes.dex */
    public static final class C2149a {

        /* renamed from: a */
        public final VorbisUtil.C2153d f13945a;

        /* renamed from: b */
        public final VorbisUtil.C2151b f13946b;

        /* renamed from: c */
        public final byte[] f13947c;

        /* renamed from: d */
        public final VorbisUtil.C2152c[] f13948d;

        /* renamed from: e */
        public final int f13949e;

        public C2149a(VorbisUtil.C2153d dVar, VorbisUtil.C2151b bVar, byte[] bArr, VorbisUtil.C2152c[] cVarArr, int i) {
            this.f13945a = dVar;
            this.f13946b = bVar;
            this.f13947c = bArr;
            this.f13948d = cVarArr;
            this.f13949e = i;
        }
    }
}
