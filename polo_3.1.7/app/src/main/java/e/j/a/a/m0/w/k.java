package e.j.a.a.m0.w;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import e.j.a.a.m0.w.i;
import e.j.a.a.m0.w.l;
import e.j.a.a.w0.v;
import java.io.IOException;
import java.util.ArrayList;

/* compiled from: VorbisReader.java */
/* loaded from: classes.dex */
public final class k extends i {
    public a n;
    public int o;
    public boolean p;
    public l.d q;
    public l.b r;

    /* compiled from: VorbisReader.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final l.d f9522a;

        /* renamed from: b  reason: collision with root package name */
        public final byte[] f9523b;

        /* renamed from: c  reason: collision with root package name */
        public final l.c[] f9524c;

        /* renamed from: d  reason: collision with root package name */
        public final int f9525d;

        public a(l.d dVar, l.b bVar, byte[] bArr, l.c[] cVarArr, int i2) {
            this.f9522a = dVar;
            this.f9523b = bArr;
            this.f9524c = cVarArr;
            this.f9525d = i2;
        }
    }

    public static int a(byte b2, int i2, int i3) {
        return (b2 >> i3) & (255 >>> (8 - i2));
    }

    public static boolean c(v vVar) {
        try {
            return l.a(1, vVar, true);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // e.j.a.a.m0.w.i
    public void a(boolean z) {
        super.a(z);
        if (z) {
            this.n = null;
            this.q = null;
            this.r = null;
        }
        this.o = 0;
        this.p = false;
    }

    public a b(v vVar) throws IOException {
        if (this.q == null) {
            this.q = l.b(vVar);
            return null;
        } else if (this.r == null) {
            this.r = l.a(vVar);
            return null;
        } else {
            byte[] bArr = new byte[vVar.d()];
            System.arraycopy(vVar.f10906a, 0, bArr, 0, vVar.d());
            l.c[] a2 = l.a(vVar, this.q.f9527a);
            return new a(this.q, this.r, bArr, a2, l.a(a2.length - 1));
        }
    }

    @Override // e.j.a.a.m0.w.i
    public void c(long j) {
        super.c(j);
        int i2 = 0;
        this.p = j != 0;
        l.d dVar = this.q;
        if (dVar != null) {
            i2 = dVar.f9530d;
        }
        this.o = i2;
    }

    @Override // e.j.a.a.m0.w.i
    public long a(v vVar) {
        byte[] bArr = vVar.f10906a;
        int i2 = 0;
        if ((bArr[0] & 1) == 1) {
            return -1L;
        }
        int a2 = a(bArr[0], this.n);
        if (this.p) {
            i2 = (this.o + a2) / 4;
        }
        long j = i2;
        a(vVar, j);
        this.p = true;
        this.o = a2;
        return j;
    }

    @Override // e.j.a.a.m0.w.i
    public boolean a(v vVar, long j, i.b bVar) throws IOException, InterruptedException {
        if (this.n != null) {
            return false;
        }
        this.n = b(vVar);
        if (this.n == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.n.f9522a.f9532f);
        arrayList.add(this.n.f9523b);
        l.d dVar = this.n.f9522a;
        bVar.f9516a = Format.a((String) null, "audio/vorbis", (String) null, dVar.f9529c, -1, dVar.f9527a, (int) dVar.f9528b, arrayList, (DrmInitData) null, 0, (String) null);
        return true;
    }

    public static void a(v vVar, long j) {
        vVar.d(vVar.d() + 4);
        vVar.f10906a[vVar.d() - 4] = (byte) (j & 255);
        vVar.f10906a[vVar.d() - 3] = (byte) ((j >>> 8) & 255);
        vVar.f10906a[vVar.d() - 2] = (byte) ((j >>> 16) & 255);
        vVar.f10906a[vVar.d() - 1] = (byte) ((j >>> 24) & 255);
    }

    public static int a(byte b2, a aVar) {
        if (!aVar.f9524c[a(b2, aVar.f9525d, 1)].f9526a) {
            return aVar.f9522a.f9530d;
        }
        return aVar.f9522a.f9531e;
    }
}
