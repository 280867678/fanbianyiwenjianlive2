package com.google.android.exoplayer2.extractor.p185b;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.p185b.StreamReader;
import com.google.android.exoplayer2.extractor.p185b.VorbisUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;
import java.util.ArrayList;

/* renamed from: com.google.android.exoplayer2.extractor.b.j */
/* loaded from: classes.dex */
final class VorbisReader extends StreamReader {

    /* renamed from: a */
    private C2511a f15966a;

    /* renamed from: b */
    private int f15967b;

    /* renamed from: c */
    private boolean f15968c;

    /* renamed from: d */
    private VorbisUtil.C2515d f15969d;

    /* renamed from: e */
    private VorbisUtil.C2513b f15970e;

    /* renamed from: a */
    static int m25765a(byte b, int i, int i2) {
        return (b >> i2) & (255 >>> (8 - i));
    }

    /* renamed from: a */
    public static boolean m25763a(ParsableByteArray qVar) {
        try {
            return VorbisUtil.m25754a(1, qVar, true);
        } catch (ParserException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.extractor.p185b.StreamReader
    /* renamed from: a */
    public void mo25760a(boolean z) {
        super.mo25760a(z);
        if (z) {
            this.f15966a = null;
            this.f15969d = null;
            this.f15970e = null;
        }
        this.f15967b = 0;
        this.f15968c = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.extractor.p185b.StreamReader
    /* renamed from: c */
    public void mo25758c(long j) {
        super.mo25758c(j);
        int i = 0;
        this.f15968c = j != 0;
        VorbisUtil.C2515d dVar = this.f15969d;
        if (dVar != null) {
            i = dVar.f15995g;
        }
        this.f15967b = i;
    }

    @Override // com.google.android.exoplayer2.extractor.p185b.StreamReader
    /* renamed from: b */
    protected long mo25759b(ParsableByteArray qVar) {
        int i = 0;
        if ((qVar.f20508a[0] & 1) == 1) {
            return -1L;
        }
        int a = m25764a(qVar.f20508a[0], this.f15966a);
        if (this.f15968c) {
            i = (this.f15967b + a) / 4;
        }
        long j = i;
        m25762a(qVar, j);
        this.f15968c = true;
        this.f15967b = a;
        return j;
    }

    @Override // com.google.android.exoplayer2.extractor.p185b.StreamReader
    /* renamed from: a */
    protected boolean mo25761a(ParsableByteArray qVar, long j, StreamReader.C2509a aVar) throws IOException, InterruptedException {
        if (this.f15966a != null) {
            return false;
        }
        this.f15966a = m25757c(qVar);
        if (this.f15966a == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f15966a.f15971a.f15998j);
        arrayList.add(this.f15966a.f15973c);
        aVar.f15960a = Format.m26365a(null, MimeTypes.f20421G, null, this.f15966a.f15971a.f15993e, -1, this.f15966a.f15971a.f15990b, (int) this.f15966a.f15971a.f15991c, arrayList, null, 0, null);
        return true;
    }

    /* renamed from: c */
    C2511a m25757c(ParsableByteArray qVar) throws IOException {
        if (this.f15969d == null) {
            this.f15969d = VorbisUtil.m25751a(qVar);
            return null;
        } else if (this.f15970e == null) {
            this.f15970e = VorbisUtil.m25748b(qVar);
            return null;
        } else {
            byte[] bArr = new byte[qVar.m22776c()];
            System.arraycopy(qVar.f20508a, 0, bArr, 0, qVar.m22776c());
            VorbisUtil.C2514c[] a = VorbisUtil.m25750a(qVar, this.f15969d.f15990b);
            return new C2511a(this.f15969d, this.f15970e, bArr, a, VorbisUtil.m25756a(a.length - 1));
        }
    }

    /* renamed from: a */
    static void m25762a(ParsableByteArray qVar, long j) {
        qVar.m22777b(qVar.m22776c() + 4);
        qVar.f20508a[qVar.m22776c() - 4] = (byte) (j & 255);
        qVar.f20508a[qVar.m22776c() - 3] = (byte) ((j >>> 8) & 255);
        qVar.f20508a[qVar.m22776c() - 2] = (byte) ((j >>> 16) & 255);
        qVar.f20508a[qVar.m22776c() - 1] = (byte) ((j >>> 24) & 255);
    }

    /* renamed from: a */
    private static int m25764a(byte b, C2511a aVar) {
        if (!aVar.f15974d[m25765a(b, aVar.f15975e, 1)].f15985a) {
            return aVar.f15971a.f15995g;
        }
        return aVar.f15971a.f15996h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VorbisReader.java */
    /* renamed from: com.google.android.exoplayer2.extractor.b.j$a */
    /* loaded from: classes.dex */
    public static final class C2511a {

        /* renamed from: a */
        public final VorbisUtil.C2515d f15971a;

        /* renamed from: b */
        public final VorbisUtil.C2513b f15972b;

        /* renamed from: c */
        public final byte[] f15973c;

        /* renamed from: d */
        public final VorbisUtil.C2514c[] f15974d;

        /* renamed from: e */
        public final int f15975e;

        public C2511a(VorbisUtil.C2515d dVar, VorbisUtil.C2513b bVar, byte[] bArr, VorbisUtil.C2514c[] cVarArr, int i) {
            this.f15971a = dVar;
            this.f15972b = bVar;
            this.f15973c = bArr;
            this.f15974d = cVarArr;
            this.f15975e = i;
        }
    }
}
