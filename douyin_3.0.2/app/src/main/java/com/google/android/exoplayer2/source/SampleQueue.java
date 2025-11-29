package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.SampleMetadataQueue;
import com.google.android.exoplayer2.upstream.Allocation;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.ByteCompanionObject;

/* renamed from: com.google.android.exoplayer2.source.w */
/* loaded from: classes.dex */
public final class SampleQueue implements TrackOutput {

    /* renamed from: a */
    public static final int f16914a = -1;

    /* renamed from: b */
    private static final int f16915b = 32;

    /* renamed from: c */
    private final Allocator f16916c;

    /* renamed from: d */
    private final int f16917d;

    /* renamed from: e */
    private final SampleMetadataQueue f16918e = new SampleMetadataQueue();

    /* renamed from: f */
    private final SampleMetadataQueue.C2396a f16919f = new SampleMetadataQueue.C2396a();

    /* renamed from: g */
    private final ParsableByteArray f16920g = new ParsableByteArray(32);

    /* renamed from: h */
    private C2397a f16921h;

    /* renamed from: i */
    private C2397a f16922i;

    /* renamed from: j */
    private C2397a f16923j;

    /* renamed from: k */
    private Format f16924k;

    /* renamed from: l */
    private boolean f16925l;

    /* renamed from: m */
    private Format f16926m;

    /* renamed from: n */
    private long f16927n;

    /* renamed from: o */
    private long f16928o;

    /* renamed from: p */
    private boolean f16929p;

    /* renamed from: q */
    private AbstractC2398b f16930q;

    /* compiled from: SampleQueue.java */
    /* renamed from: com.google.android.exoplayer2.source.w$b */
    /* loaded from: classes.dex */
    public interface AbstractC2398b {
        /* renamed from: a */
        void mo21351a(Format format);
    }

    public SampleQueue(Allocator bVar) {
        this.f16916c = bVar;
        this.f16917d = bVar.mo20468d();
        this.f16921h = new C2397a(0L, this.f16917d);
        C2397a aVar = this.f16921h;
        this.f16922i = aVar;
        this.f16923j = aVar;
    }

    /* renamed from: a */
    public void m21390a() {
        m21375a(false);
    }

    /* renamed from: a */
    public void m21375a(boolean z) {
        this.f16918e.m21409a(z);
        m21378a(this.f16921h);
        this.f16921h = new C2397a(0L, this.f16917d);
        C2397a aVar = this.f16921h;
        this.f16922i = aVar;
        this.f16923j = aVar;
        this.f16928o = 0L;
        this.f16916c.mo20470b();
    }

    /* renamed from: a */
    public void m21389a(int i) {
        this.f16918e.m21407b(i);
    }

    /* renamed from: b */
    public void m21374b() {
        this.f16929p = true;
    }

    /* renamed from: c */
    public int m21370c() {
        return this.f16918e.m21417a();
    }

    /* renamed from: b */
    public void m21373b(int i) {
        this.f16928o = this.f16918e.m21416a(i);
        long j = this.f16928o;
        if (j == 0 || j == this.f16921h.f16931a) {
            m21378a(this.f16921h);
            this.f16921h = new C2397a(this.f16928o, this.f16917d);
            C2397a aVar = this.f16921h;
            this.f16922i = aVar;
            this.f16923j = aVar;
            return;
        }
        C2397a aVar2 = this.f16921h;
        while (this.f16928o > aVar2.f16932b) {
            aVar2 = aVar2.f16935e;
        }
        C2397a aVar3 = aVar2.f16935e;
        m21378a(aVar3);
        aVar2.f16935e = new C2397a(aVar2.f16932b, this.f16917d);
        this.f16923j = this.f16928o == aVar2.f16932b ? aVar2.f16935e : aVar2;
        if (this.f16922i == aVar3) {
            this.f16922i = aVar2.f16935e;
        }
    }

    /* renamed from: d */
    public boolean m21367d() {
        return this.f16918e.m21400e();
    }

    /* renamed from: e */
    public int m21365e() {
        return this.f16918e.m21408b();
    }

    /* renamed from: f */
    public int m21363f() {
        return this.f16918e.m21404c();
    }

    /* renamed from: g */
    public int m21362g() {
        return this.f16918e.m21402d();
    }

    /* renamed from: h */
    public Format m21361h() {
        return this.f16918e.m21398f();
    }

    /* renamed from: i */
    public long m21360i() {
        return this.f16918e.m21396g();
    }

    /* renamed from: j */
    public long m21359j() {
        return this.f16918e.m21395h();
    }

    /* renamed from: k */
    public void m21358k() {
        this.f16918e.m21394i();
        this.f16922i = this.f16921h;
    }

    /* renamed from: a */
    public void m21385a(long j, boolean z, boolean z2) {
        m21368c(this.f16918e.m21405b(j, z, z2));
    }

    /* renamed from: l */
    public void m21357l() {
        m21368c(this.f16918e.m21392k());
    }

    /* renamed from: m */
    public void m21356m() {
        m21368c(this.f16918e.m21391l());
    }

    /* renamed from: n */
    public int m21355n() {
        return this.f16918e.m21393j();
    }

    /* renamed from: b */
    public int m21371b(long j, boolean z, boolean z2) {
        return this.f16918e.m21412a(j, z, z2);
    }

    /* renamed from: c */
    public boolean m21369c(int i) {
        return this.f16918e.m21403c(i);
    }

    /* renamed from: a */
    public int m21379a(FormatHolder mVar, DecoderInputBuffer decoderInputBuffer, boolean z, boolean z2, long j) {
        switch (this.f16918e.m21410a(mVar, decoderInputBuffer, z, z2, this.f16924k, this.f16919f)) {
            case C2061C.f13059aA /* -5 */:
                this.f16924k = mVar.f15307a;
                return -5;
            case -4:
                if (decoderInputBuffer.m23409c()) {
                    return -4;
                }
                if (decoderInputBuffer.f13670f < j) {
                    decoderInputBuffer.m23411b(Integer.MIN_VALUE);
                }
                if (decoderInputBuffer.m23413g()) {
                    m21381a(decoderInputBuffer, this.f16919f);
                }
                decoderInputBuffer.m23416e(this.f16919f.f16911a);
                m21386a(this.f16919f.f16912b, decoderInputBuffer.f13669e, this.f16919f.f16911a);
                return -4;
            case -3:
                return -3;
            default:
                throw new IllegalStateException();
        }
    }

    /* renamed from: a */
    private void m21381a(DecoderInputBuffer decoderInputBuffer, SampleMetadataQueue.C2396a aVar) {
        int i;
        long j = aVar.f16912b;
        this.f16920g.m20199a(1);
        m21384a(j, this.f16920g.f18482a, 1);
        long j2 = j + 1;
        byte b = this.f16920g.f18482a[0];
        boolean z = (b & ByteCompanionObject.MIN_VALUE) != 0;
        int i2 = b & ByteCompanionObject.MAX_VALUE;
        if (decoderInputBuffer.f13668d.f13673a == null) {
            decoderInputBuffer.f13668d.f13673a = new byte[16];
        }
        m21384a(j2, decoderInputBuffer.f13668d.f13673a, i2);
        long j3 = j2 + i2;
        if (z) {
            this.f16920g.m20199a(2);
            m21384a(j3, this.f16920g.f18482a, 2);
            j3 += 2;
            i = this.f16920g.m20181i();
        } else {
            i = 1;
        }
        int[] iArr = decoderInputBuffer.f13668d.f13676d;
        int[] iArr2 = (iArr == null || iArr.length < i) ? new int[i] : iArr;
        int[] iArr3 = decoderInputBuffer.f13668d.f13677e;
        int[] iArr4 = (iArr3 == null || iArr3.length < i) ? new int[i] : iArr3;
        if (z) {
            int i3 = i * 6;
            this.f16920g.m20199a(i3);
            m21384a(j3, this.f16920g.f18482a, i3);
            j3 += i3;
            this.f16920g.m20190c(0);
            for (int i4 = 0; i4 < i; i4++) {
                iArr2[i4] = this.f16920g.m20181i();
                iArr4[i4] = this.f16920g.m20165y();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = aVar.f16911a - ((int) (j3 - aVar.f16912b));
        }
        TrackOutput.C2185a aVar2 = aVar.f16913c;
        decoderInputBuffer.f13668d.m23403a(i, iArr2, iArr4, aVar2.f14754b, decoderInputBuffer.f13668d.f13673a, aVar2.f14753a, aVar2.f14755c, aVar2.f14756d);
        int i5 = (int) (j3 - aVar.f16912b);
        aVar.f16912b += i5;
        aVar.f16911a -= i5;
    }

    /* renamed from: a */
    private void m21386a(long j, ByteBuffer byteBuffer, int i) {
        m21372b(j);
        while (i > 0) {
            int min = Math.min(i, (int) (this.f16922i.f16932b - j));
            byteBuffer.put(this.f16922i.f16934d.f18063a, this.f16922i.m21353a(j), min);
            i -= min;
            j += min;
            if (j == this.f16922i.f16932b) {
                this.f16922i = this.f16922i.f16935e;
            }
        }
    }

    /* renamed from: a */
    private void m21384a(long j, byte[] bArr, int i) {
        m21372b(j);
        long j2 = j;
        int i2 = i;
        while (i2 > 0) {
            int min = Math.min(i2, (int) (this.f16922i.f16932b - j2));
            System.arraycopy(this.f16922i.f16934d.f18063a, this.f16922i.m21353a(j2), bArr, i - i2, min);
            i2 -= min;
            j2 += min;
            if (j2 == this.f16922i.f16932b) {
                this.f16922i = this.f16922i.f16935e;
            }
        }
    }

    /* renamed from: b */
    private void m21372b(long j) {
        while (j >= this.f16922i.f16932b) {
            this.f16922i = this.f16922i.f16935e;
        }
    }

    /* renamed from: c */
    private void m21368c(long j) {
        if (j != -1) {
            while (j >= this.f16921h.f16932b) {
                this.f16916c.mo20472a(this.f16921h.f16934d);
                this.f16921h = this.f16921h.m21354a();
            }
            if (this.f16922i.f16931a < this.f16921h.f16931a) {
                this.f16922i = this.f16921h;
            }
        }
    }

    /* renamed from: a */
    public void m21377a(AbstractC2398b bVar) {
        this.f16930q = bVar;
    }

    /* renamed from: a */
    public void m21388a(long j) {
        if (this.f16927n != j) {
            this.f16927n = j;
            this.f16925l = true;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    /* renamed from: a */
    public void mo21383a(Format format) {
        Format a = m21382a(format, this.f16927n);
        boolean a2 = this.f16918e.m21411a(a);
        this.f16926m = format;
        this.f16925l = false;
        AbstractC2398b bVar = this.f16930q;
        if (bVar != null && a2) {
            bVar.mo21351a(a);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    /* renamed from: a */
    public int mo21380a(ExtractorInput fVar, int i, boolean z) throws IOException, InterruptedException {
        int a = fVar.mo23135a(this.f16923j.f16934d.f18063a, this.f16923j.m21353a(this.f16928o), m21366d(i));
        if (a != -1) {
            m21364e(a);
            return a;
        } else if (z) {
            return -1;
        } else {
            throw new EOFException();
        }
    }

    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    /* renamed from: a */
    public void mo21376a(ParsableByteArray qVar, int i) {
        while (i > 0) {
            int d = m21366d(i);
            qVar.m20194a(this.f16923j.f16934d.f18063a, this.f16923j.m21353a(this.f16928o), d);
            i -= d;
            m21364e(d);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    /* renamed from: a */
    public void mo21387a(long j, int i, int i2, int i3, TrackOutput.C2185a aVar) {
        if (this.f16925l) {
            mo21383a(this.f16926m);
        }
        if (this.f16929p) {
            if ((i & 1) != 0 && this.f16918e.m21406b(j)) {
                this.f16929p = false;
            } else {
                return;
            }
        }
        this.f16918e.m21413a(j + this.f16927n, i, (this.f16928o - i2) - i3, i2, aVar);
    }

    /* renamed from: a */
    private void m21378a(C2397a aVar) {
        if (aVar.f16933c) {
            Allocation[] aVarArr = new Allocation[(this.f16923j.f16933c ? 1 : 0) + (((int) (this.f16923j.f16931a - aVar.f16931a)) / this.f16917d)];
            for (int i = 0; i < aVarArr.length; i++) {
                aVarArr[i] = aVar.f16934d;
                aVar = aVar.m21354a();
            }
            this.f16916c.mo20471a(aVarArr);
        }
    }

    /* renamed from: d */
    private int m21366d(int i) {
        if (!this.f16923j.f16933c) {
            this.f16923j.m21352a(this.f16916c.mo20474a(), new C2397a(this.f16923j.f16932b, this.f16917d));
        }
        return Math.min(i, (int) (this.f16923j.f16932b - this.f16928o));
    }

    /* renamed from: e */
    private void m21364e(int i) {
        this.f16928o += i;
        if (this.f16928o == this.f16923j.f16932b) {
            this.f16923j = this.f16923j.f16935e;
        }
    }

    /* renamed from: a */
    private static Format m21382a(Format format, long j) {
        if (format == null) {
            return null;
        }
        return (j == 0 || format.f13191l == Long.MAX_VALUE) ? format : format.m23793a(format.f13191l + j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SampleQueue.java */
    /* renamed from: com.google.android.exoplayer2.source.w$a */
    /* loaded from: classes.dex */
    public static final class C2397a {

        /* renamed from: a */
        public final long f16931a;

        /* renamed from: b */
        public final long f16932b;

        /* renamed from: c */
        public boolean f16933c;
        @Nullable

        /* renamed from: d */
        public Allocation f16934d;
        @Nullable

        /* renamed from: e */
        public C2397a f16935e;

        public C2397a(long j, int i) {
            this.f16931a = j;
            this.f16932b = j + i;
        }

        /* renamed from: a */
        public void m21352a(Allocation aVar, C2397a aVar2) {
            this.f16934d = aVar;
            this.f16935e = aVar2;
            this.f16933c = true;
        }

        /* renamed from: a */
        public int m21353a(long j) {
            return ((int) (j - this.f16931a)) + this.f16934d.f18064b;
        }

        /* renamed from: a */
        public C2397a m21354a() {
            this.f16934d = null;
            C2397a aVar = this.f16935e;
            this.f16935e = null;
            return aVar;
        }
    }
}
