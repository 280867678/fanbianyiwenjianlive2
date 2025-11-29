package p067e.p170j.p171a.p172a.p196r0;

import android.support.annotation.Nullable;
import android.support.p004v7.widget.RecyclerView;
import com.google.android.exoplayer2.Format;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import p067e.p170j.p171a.p172a.FormatHolder;
import p067e.p170j.p171a.p172a.p175j0.CryptoInfo;
import p067e.p170j.p171a.p172a.p175j0.DecoderInputBuffer;
import p067e.p170j.p171a.p172a.p179m0.ExtractorInput;
import p067e.p170j.p171a.p172a.p179m0.TrackOutput;
import p067e.p170j.p171a.p172a.p196r0.SampleMetadataQueue;
import p067e.p170j.p171a.p172a.p217v0.Allocation;
import p067e.p170j.p171a.p172a.p217v0.Allocator;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.r0.c0 */
/* loaded from: classes.dex */
public class SampleQueue implements TrackOutput {

    /* renamed from: a */
    public final Allocator f14912a;

    /* renamed from: b */
    public final int f14913b;

    /* renamed from: c */
    public final SampleMetadataQueue f14914c = new SampleMetadataQueue();

    /* renamed from: d */
    public final SampleMetadataQueue.C4488a f14915d = new SampleMetadataQueue.C4488a();

    /* renamed from: e */
    public final ParsableByteArray f14916e = new ParsableByteArray(32);

    /* renamed from: f */
    public C4490a f14917f;

    /* renamed from: g */
    public C4490a f14918g;

    /* renamed from: h */
    public C4490a f14919h;

    /* renamed from: i */
    public Format f14920i;

    /* renamed from: j */
    public boolean f14921j;

    /* renamed from: k */
    public Format f14922k;

    /* renamed from: l */
    public long f14923l;

    /* renamed from: m */
    public long f14924m;

    /* renamed from: n */
    public boolean f14925n;

    /* renamed from: o */
    public AbstractC4491b f14926o;

    /* compiled from: SampleQueue.java */
    /* renamed from: e.j.a.a.r0.c0$b */
    /* loaded from: classes.dex */
    public interface AbstractC4491b {
        /* renamed from: a */
        void mo7095a(Format format);
    }

    public SampleQueue(Allocator dVar) {
        this.f14912a = dVar;
        this.f14913b = dVar.mo6452c();
        this.f14917f = new C4490a(0L, this.f14913b);
        C4490a aVar = this.f14917f;
        this.f14918g = aVar;
        this.f14919h = aVar;
    }

    /* renamed from: a */
    public void m7605a(boolean z) {
        this.f14914c.m7635a(z);
        m7607a(this.f14917f);
        this.f14917f = new C4490a(0L, this.f14913b);
        C4490a aVar = this.f14917f;
        this.f14918g = aVar;
        this.f14919h = aVar;
        this.f14924m = 0L;
        this.f14912a.mo6453b();
    }

    /* renamed from: b */
    public void m7601b(long j, boolean z, boolean z2) {
        m7602b(this.f14914c.m7631b(j, z, z2));
    }

    /* renamed from: c */
    public void m7600c() {
        m7602b(this.f14914c.m7630c());
    }

    /* renamed from: d */
    public int m7597d() {
        return this.f14914c.m7628d();
    }

    /* renamed from: e */
    public void m7594e(int i) {
        this.f14914c.m7623f(i);
    }

    /* renamed from: f */
    public long m7593f() {
        return this.f14914c.m7624f();
    }

    /* renamed from: g */
    public int m7592g() {
        return this.f14914c.m7622g();
    }

    /* renamed from: h */
    public Format m7591h() {
        return this.f14914c.m7621h();
    }

    /* renamed from: i */
    public int m7590i() {
        return this.f14914c.m7620i();
    }

    /* renamed from: j */
    public boolean m7589j() {
        return this.f14914c.m7619j();
    }

    /* renamed from: k */
    public int m7588k() {
        return this.f14914c.m7618k();
    }

    /* renamed from: l */
    public void m7587l() {
        m7605a(false);
    }

    /* renamed from: m */
    public void m7586m() {
        this.f14914c.m7617l();
        this.f14918g = this.f14917f;
    }

    /* renamed from: n */
    public void m7585n() {
        this.f14925n = true;
    }

    /* renamed from: b */
    public void m7604b() {
        m7602b(this.f14914c.m7634b());
    }

    /* renamed from: c */
    public void m7598c(long j) {
        if (this.f14923l != j) {
            this.f14923l = j;
            this.f14921j = true;
        }
    }

    /* renamed from: d */
    public boolean m7596d(int i) {
        return this.f14914c.m7625e(i);
    }

    /* renamed from: e */
    public long m7595e() {
        return this.f14914c.m7626e();
    }

    /* compiled from: SampleQueue.java */
    /* renamed from: e.j.a.a.r0.c0$a */
    /* loaded from: classes.dex */
    public static final class C4490a {

        /* renamed from: a */
        public final long f14927a;

        /* renamed from: b */
        public final long f14928b;

        /* renamed from: c */
        public boolean f14929c;
        @Nullable

        /* renamed from: d */
        public Allocation f14930d;
        @Nullable

        /* renamed from: e */
        public C4490a f14931e;

        public C4490a(long j, int i) {
            this.f14927a = j;
            this.f14928b = j + i;
        }

        /* renamed from: a */
        public void m7582a(Allocation cVar, C4490a aVar) {
            this.f14930d = cVar;
            this.f14931e = aVar;
            this.f14929c = true;
        }

        /* renamed from: a */
        public int m7583a(long j) {
            return ((int) (j - this.f14927a)) + this.f14930d.f16281b;
        }

        /* renamed from: a */
        public C4490a m7584a() {
            this.f14930d = null;
            C4490a aVar = this.f14931e;
            this.f14931e = null;
            return aVar;
        }
    }

    /* renamed from: b */
    public final void m7602b(long j) {
        C4490a aVar;
        if (j != -1) {
            while (true) {
                aVar = this.f14917f;
                if (j < aVar.f14928b) {
                    break;
                }
                this.f14912a.mo6455a(aVar.f14930d);
                this.f14917f = this.f14917f.m7584a();
            }
            if (this.f14918g.f14927a < aVar.f14927a) {
                this.f14918g = aVar;
            }
        }
    }

    /* renamed from: c */
    public final int m7599c(int i) {
        C4490a aVar = this.f14919h;
        if (!aVar.f14929c) {
            aVar.m7582a(this.f14912a.mo6457a(), new C4490a(this.f14919h.f14928b, this.f14913b));
        }
        return Math.min(i, (int) (this.f14919h.f14928b - this.f14924m));
    }

    /* renamed from: a */
    public void m7615a(int i) {
        this.f14924m = this.f14914c.m7633b(i);
        long j = this.f14924m;
        if (j != 0) {
            C4490a aVar = this.f14917f;
            if (j != aVar.f14927a) {
                while (this.f14924m > aVar.f14928b) {
                    aVar = aVar.f14931e;
                }
                C4490a aVar2 = aVar.f14931e;
                m7607a(aVar2);
                aVar.f14931e = new C4490a(aVar.f14928b, this.f14913b);
                this.f14919h = this.f14924m == aVar.f14928b ? aVar.f14931e : aVar;
                if (this.f14918g == aVar2) {
                    this.f14918g = aVar.f14931e;
                    return;
                }
                return;
            }
        }
        m7607a(this.f14917f);
        this.f14917f = new C4490a(this.f14924m, this.f14913b);
        C4490a aVar3 = this.f14917f;
        this.f14918g = aVar3;
        this.f14919h = aVar3;
    }

    /* renamed from: b */
    public final void m7603b(int i) {
        this.f14924m += i;
        long j = this.f14924m;
        C4490a aVar = this.f14919h;
        if (j == aVar.f14928b) {
            this.f14919h = aVar.f14931e;
        }
    }

    /* renamed from: a */
    public int m7616a() {
        return this.f14914c.m7643a();
    }

    /* renamed from: a */
    public int m7612a(long j, boolean z, boolean z2) {
        return this.f14914c.m7638a(j, z, z2);
    }

    /* renamed from: a */
    public int m7608a(FormatHolder oVar, DecoderInputBuffer eVar, boolean z, boolean z2, long j) {
        int a = this.f14914c.m7636a(oVar, eVar, z, z2, this.f14920i, this.f14915d);
        if (a == -5) {
            this.f14920i = oVar.f14817a;
            return -5;
        } else if (a == -4) {
            if (!eVar.m8521d()) {
                if (eVar.f13669e < j) {
                    eVar.m8524b(Integer.MIN_VALUE);
                }
                if (eVar.m8508g()) {
                    m7609a(eVar, this.f14915d);
                }
                eVar.m8507g(this.f14915d.f14903a);
                SampleMetadataQueue.C4488a aVar = this.f14915d;
                m7613a(aVar.f14904b, eVar.f13668d, aVar.f14903a);
            }
            return -4;
        } else if (a == -3) {
            return -3;
        } else {
            throw new IllegalStateException();
        }
    }

    /* renamed from: a */
    public final void m7609a(DecoderInputBuffer eVar, SampleMetadataQueue.C4488a aVar) {
        int i;
        long j = aVar.f14904b;
        this.f14916e.m6119c(1);
        m7611a(j, this.f14916e.f16474a, 1);
        long j2 = j + 1;
        byte b = this.f14916e.f16474a[0];
        boolean z = (b & 128) != 0;
        int i2 = b & Byte.MAX_VALUE;
        CryptoInfo bVar = eVar.f13667c;
        if (bVar.f13646a == null) {
            bVar.f13646a = new byte[16];
        }
        m7611a(j2, eVar.f13667c.f13646a, i2);
        long j3 = j2 + i2;
        if (z) {
            this.f14916e.m6119c(2);
            m7611a(j3, this.f14916e.f16474a, 2);
            j3 += 2;
            i = this.f14916e.m6132A();
        } else {
            i = 1;
        }
        int[] iArr = eVar.f13667c.f13649d;
        if (iArr == null || iArr.length < i) {
            iArr = new int[i];
        }
        int[] iArr2 = eVar.f13667c.f13650e;
        if (iArr2 == null || iArr2.length < i) {
            iArr2 = new int[i];
        }
        if (z) {
            int i3 = i * 6;
            this.f14916e.m6119c(i3);
            m7611a(j3, this.f14916e.f16474a, i3);
            j3 += i3;
            this.f14916e.m6115e(0);
            for (int i4 = 0; i4 < i; i4++) {
                iArr[i4] = this.f14916e.m6132A();
                iArr2[i4] = this.f14916e.m6094y();
            }
        } else {
            iArr[0] = 0;
            iArr2[0] = aVar.f14903a - ((int) (j3 - aVar.f14904b));
        }
        TrackOutput.C4411a aVar2 = aVar.f14905c;
        CryptoInfo bVar2 = eVar.f13667c;
        bVar2.m8516a(i, iArr, iArr2, aVar2.f13882b, bVar2.f13646a, aVar2.f13881a, aVar2.f13883c, aVar2.f13884d);
        long j4 = aVar.f14904b;
        int i5 = (int) (j3 - j4);
        aVar.f14904b = j4 + i5;
        aVar.f14903a -= i5;
    }

    /* renamed from: a */
    public final void m7613a(long j, ByteBuffer byteBuffer, int i) {
        m7614a(j);
        while (i > 0) {
            int min = Math.min(i, (int) (this.f14918g.f14928b - j));
            C4490a aVar = this.f14918g;
            byteBuffer.put(aVar.f14930d.f16280a, aVar.m7583a(j), min);
            i -= min;
            j += min;
            C4490a aVar2 = this.f14918g;
            if (j == aVar2.f14928b) {
                this.f14918g = aVar2.f14931e;
            }
        }
    }

    /* renamed from: a */
    public final void m7611a(long j, byte[] bArr, int i) {
        m7614a(j);
        long j2 = j;
        int i2 = i;
        while (i2 > 0) {
            int min = Math.min(i2, (int) (this.f14918g.f14928b - j2));
            C4490a aVar = this.f14918g;
            System.arraycopy(aVar.f14930d.f16280a, aVar.m7583a(j2), bArr, i - i2, min);
            i2 -= min;
            j2 += min;
            C4490a aVar2 = this.f14918g;
            if (j2 == aVar2.f14928b) {
                this.f14918g = aVar2.f14931e;
            }
        }
    }

    /* renamed from: a */
    public final void m7614a(long j) {
        while (true) {
            C4490a aVar = this.f14918g;
            if (j >= aVar.f14928b) {
                this.f14918g = aVar.f14931e;
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public void m7606a(AbstractC4491b bVar) {
        this.f14926o = bVar;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.TrackOutput
    /* renamed from: a */
    public void mo7242a(Format format) {
        Format a = m7610a(format, this.f14923l);
        boolean a2 = this.f14914c.m7637a(a);
        this.f14922k = format;
        this.f14921j = false;
        AbstractC4491b bVar = this.f14926o;
        if (bVar != null && a2) {
            bVar.mo7095a(a);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.TrackOutput
    /* renamed from: a */
    public int mo7423a(ExtractorInput hVar, int i, boolean z) throws IOException, InterruptedException {
        int c = m7599c(i);
        C4490a aVar = this.f14919h;
        int read = hVar.read(aVar.f14930d.f16280a, aVar.m7583a(this.f14924m), c);
        if (read != -1) {
            m7603b(read);
            return read;
        } else if (z) {
            return -1;
        } else {
            throw new EOFException();
        }
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.TrackOutput
    /* renamed from: a */
    public void mo7421a(ParsableByteArray vVar, int i) {
        while (i > 0) {
            int c = m7599c(i);
            C4490a aVar = this.f14919h;
            vVar.m6123a(aVar.f14930d.f16280a, aVar.m7583a(this.f14924m), c);
            i -= c;
            m7603b(c);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.TrackOutput
    /* renamed from: a */
    public void mo7426a(long j, int i, int i2, int i3, @Nullable TrackOutput.C4411a aVar) {
        if (this.f14921j) {
            mo7242a(this.f14922k);
        }
        long j2 = j + this.f14923l;
        if (this.f14925n) {
            if ((i & 1) != 0 && this.f14914c.m7640a(j2)) {
                this.f14925n = false;
            } else {
                return;
            }
        }
        this.f14914c.m7639a(j2, i, (this.f14924m - i2) - i3, i2, aVar);
    }

    /* renamed from: a */
    public final void m7607a(C4490a aVar) {
        if (aVar.f14929c) {
            C4490a aVar2 = this.f14919h;
            Allocation[] cVarArr = new Allocation[(aVar2.f14929c ? 1 : 0) + (((int) (aVar2.f14927a - aVar.f14927a)) / this.f14913b)];
            for (int i = 0; i < cVarArr.length; i++) {
                cVarArr[i] = aVar.f14930d;
                aVar = aVar.m7584a();
            }
            this.f14912a.mo6454a(cVarArr);
        }
    }

    /* renamed from: a */
    public static Format m7610a(Format format, long j) {
        if (format == null) {
            return null;
        }
        if (j == 0) {
            return format;
        }
        long j2 = format.f3254l;
        return j2 != RecyclerView.FOREVER_NS ? format.m19272a(j2 + j) : format;
    }
}
