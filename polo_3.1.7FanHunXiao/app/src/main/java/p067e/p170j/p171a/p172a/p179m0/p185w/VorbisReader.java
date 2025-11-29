package p067e.p170j.p171a.p172a.p179m0.p185w;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import java.io.IOException;
import java.util.ArrayList;
import p067e.p170j.p171a.p172a.p179m0.p185w.StreamReader;
import p067e.p170j.p171a.p172a.p179m0.p185w.VorbisUtil;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.w.k */
/* loaded from: classes.dex */
public final class VorbisReader extends StreamReader {

    /* renamed from: n */
    public C4448a f14444n;

    /* renamed from: o */
    public int f14445o;

    /* renamed from: p */
    public boolean f14446p;

    /* renamed from: q */
    public VorbisUtil.C4452d f14447q;

    /* renamed from: r */
    public VorbisUtil.C4450b f14448r;

    /* compiled from: VorbisReader.java */
    /* renamed from: e.j.a.a.m0.w.k$a */
    /* loaded from: classes.dex */
    public static final class C4448a {

        /* renamed from: a */
        public final VorbisUtil.C4452d f14449a;

        /* renamed from: b */
        public final byte[] f14450b;

        /* renamed from: c */
        public final VorbisUtil.C4451c[] f14451c;

        /* renamed from: d */
        public final int f14452d;

        public C4448a(VorbisUtil.C4452d dVar, VorbisUtil.C4450b bVar, byte[] bArr, VorbisUtil.C4451c[] cVarArr, int i) {
            this.f14449a = dVar;
            this.f14450b = bArr;
            this.f14451c = cVarArr;
            this.f14452d = i;
        }
    }

    /* renamed from: a */
    public static int m7999a(byte b, int i, int i2) {
        return (b >> i2) & (255 >>> (8 - i));
    }

    /* renamed from: c */
    public static boolean m7991c(ParsableByteArray vVar) {
        try {
            return VorbisUtil.m7988a(1, vVar, true);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p185w.StreamReader
    /* renamed from: a */
    public void mo7994a(boolean z) {
        super.mo7994a(z);
        if (z) {
            this.f14444n = null;
            this.f14447q = null;
            this.f14448r = null;
        }
        this.f14445o = 0;
        this.f14446p = false;
    }

    /* renamed from: b */
    public C4448a m7993b(ParsableByteArray vVar) throws IOException {
        if (this.f14447q == null) {
            this.f14447q = VorbisUtil.m7982b(vVar);
            return null;
        } else if (this.f14448r == null) {
            this.f14448r = VorbisUtil.m7985a(vVar);
            return null;
        } else {
            byte[] bArr = new byte[vVar.m6118d()];
            System.arraycopy(vVar.f16474a, 0, bArr, 0, vVar.m6118d());
            VorbisUtil.C4451c[] a = VorbisUtil.m7984a(vVar, this.f14447q.f14454a);
            return new C4448a(this.f14447q, this.f14448r, bArr, a, VorbisUtil.m7990a(a.length - 1));
        }
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p185w.StreamReader
    /* renamed from: c */
    public void mo7992c(long j) {
        super.mo7992c(j);
        int i = 0;
        this.f14446p = j != 0;
        VorbisUtil.C4452d dVar = this.f14447q;
        if (dVar != null) {
            i = dVar.f14457d;
        }
        this.f14445o = i;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p185w.StreamReader
    /* renamed from: a */
    public long mo7997a(ParsableByteArray vVar) {
        byte[] bArr = vVar.f16474a;
        int i = 0;
        if ((bArr[0] & 1) == 1) {
            return -1L;
        }
        int a = m7998a(bArr[0], this.f14444n);
        if (this.f14446p) {
            i = (this.f14445o + a) / 4;
        }
        long j = i;
        m7996a(vVar, j);
        this.f14446p = true;
        this.f14445o = a;
        return j;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p185w.StreamReader
    /* renamed from: a */
    public boolean mo7995a(ParsableByteArray vVar, long j, StreamReader.C4446b bVar) throws IOException, InterruptedException {
        if (this.f14444n != null) {
            return false;
        }
        this.f14444n = m7993b(vVar);
        if (this.f14444n == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f14444n.f14449a.f14459f);
        arrayList.add(this.f14444n.f14450b);
        VorbisUtil.C4452d dVar = this.f14444n.f14449a;
        bVar.f14438a = Format.m19261a((String) null, "audio/vorbis", (String) null, dVar.f14456c, -1, dVar.f14454a, (int) dVar.f14455b, arrayList, (DrmInitData) null, 0, (String) null);
        return true;
    }

    /* renamed from: a */
    public static void m7996a(ParsableByteArray vVar, long j) {
        vVar.m6117d(vVar.m6118d() + 4);
        vVar.f16474a[vVar.m6118d() - 4] = (byte) (j & 255);
        vVar.f16474a[vVar.m6118d() - 3] = (byte) ((j >>> 8) & 255);
        vVar.f16474a[vVar.m6118d() - 2] = (byte) ((j >>> 16) & 255);
        vVar.f16474a[vVar.m6118d() - 1] = (byte) ((j >>> 24) & 255);
    }

    /* renamed from: a */
    public static int m7998a(byte b, C4448a aVar) {
        if (!aVar.f14451c[m7999a(b, aVar.f14452d, 1)].f14453a) {
            return aVar.f14449a.f14457d;
        }
        return aVar.f14449a.f14458e;
    }
}
