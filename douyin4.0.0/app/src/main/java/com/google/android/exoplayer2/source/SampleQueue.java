package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2423C;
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
    public static final int f18940a = -1;

    /* renamed from: b */
    private static final int f18941b = 32;

    /* renamed from: c */
    private final Allocator f18942c;

    /* renamed from: d */
    private final int f18943d;

    /* renamed from: e */
    private final SampleMetadataQueue f18944e = new SampleMetadataQueue();

    /* renamed from: f */
    private final SampleMetadataQueue.C2758a f18945f = new SampleMetadataQueue.C2758a();

    /* renamed from: g */
    private final ParsableByteArray f18946g = new ParsableByteArray(32);

    /* renamed from: h */
    private C2759a f18947h;

    /* renamed from: i */
    private C2759a f18948i;

    /* renamed from: j */
    private C2759a f18949j;

    /* renamed from: k */
    private Format f18950k;

    /* renamed from: l */
    private boolean f18951l;

    /* renamed from: m */
    private Format f18952m;

    /* renamed from: n */
    private long f18953n;

    /* renamed from: o */
    private long f18954o;

    /* renamed from: p */
    private boolean f18955p;

    /* renamed from: q */
    private AbstractC2760b f18956q;

    /* compiled from: SampleQueue.java */
    /* renamed from: com.google.android.exoplayer2.source.w$b */
    /* loaded from: classes.dex */
    public interface AbstractC2760b {
        /* renamed from: a */
        void mo23936a(Format format);
    }

    public SampleQueue(Allocator bVar) {
        this.f18942c = bVar;
        this.f18943d = bVar.mo23053d();
        this.f18947h = new C2759a(0L, this.f18943d);
        C2759a aVar = this.f18947h;
        this.f18948i = aVar;
        this.f18949j = aVar;
    }

    /* renamed from: a */
    public void m23975a() {
        m23960a(false);
    }

    /* renamed from: a */
    public void m23960a(boolean z) {
        this.f18944e.m23994a(z);
        m23963a(this.f18947h);
        this.f18947h = new C2759a(0L, this.f18943d);
        C2759a aVar = this.f18947h;
        this.f18948i = aVar;
        this.f18949j = aVar;
        this.f18954o = 0L;
        this.f18942c.mo23055b();
    }

    /* renamed from: a */
    public void m23974a(int i) {
        this.f18944e.m23992b(i);
    }

    /* renamed from: b */
    public void m23959b() {
        this.f18955p = true;
    }

    /* renamed from: c */
    public int m23955c() {
        return this.f18944e.m24002a();
    }

    /* renamed from: b */
    public void m23958b(int i) {
        this.f18954o = this.f18944e.m24001a(i);
        long j = this.f18954o;
        if (j == 0 || j == this.f18947h.f18957a) {
            m23963a(this.f18947h);
            this.f18947h = new C2759a(this.f18954o, this.f18943d);
            C2759a aVar = this.f18947h;
            this.f18948i = aVar;
            this.f18949j = aVar;
            return;
        }
        C2759a aVar2 = this.f18947h;
        while (this.f18954o > aVar2.f18958b) {
            aVar2 = aVar2.f18961e;
        }
        C2759a aVar3 = aVar2.f18961e;
        m23963a(aVar3);
        aVar2.f18961e = new C2759a(aVar2.f18958b, this.f18943d);
        this.f18949j = this.f18954o == aVar2.f18958b ? aVar2.f18961e : aVar2;
        if (this.f18948i == aVar3) {
            this.f18948i = aVar2.f18961e;
        }
    }

    /* renamed from: d */
    public boolean m23952d() {
        return this.f18944e.m23985e();
    }

    /* renamed from: e */
    public int m23950e() {
        return this.f18944e.m23993b();
    }

    /* renamed from: f */
    public int m23948f() {
        return this.f18944e.m23989c();
    }

    /* renamed from: g */
    public int m23947g() {
        return this.f18944e.m23987d();
    }

    /* renamed from: h */
    public Format m23946h() {
        return this.f18944e.m23983f();
    }

    /* renamed from: i */
    public long m23945i() {
        return this.f18944e.m23981g();
    }

    /* renamed from: j */
    public long m23944j() {
        return this.f18944e.m23980h();
    }

    /* renamed from: k */
    public void m23943k() {
        this.f18944e.m23979i();
        this.f18948i = this.f18947h;
    }

    /* renamed from: a */
    public void m23970a(long j, boolean z, boolean z2) {
        m23953c(this.f18944e.m23990b(j, z, z2));
    }

    /* renamed from: l */
    public void m23942l() {
        m23953c(this.f18944e.m23977k());
    }

    /* renamed from: m */
    public void m23941m() {
        m23953c(this.f18944e.m23976l());
    }

    /* renamed from: n */
    public int m23940n() {
        return this.f18944e.m23978j();
    }

    /* renamed from: b */
    public int m23956b(long j, boolean z, boolean z2) {
        return this.f18944e.m23997a(j, z, z2);
    }

    /* renamed from: c */
    public boolean m23954c(int i) {
        return this.f18944e.m23988c(i);
    }

    /* renamed from: a */
    public int m23964a(FormatHolder mVar, DecoderInputBuffer decoderInputBuffer, boolean z, boolean z2, long j) {
        switch (this.f18944e.m23995a(mVar, decoderInputBuffer, z, z2, this.f18950k, this.f18945f)) {
            case C2423C.f15085aA /* -5 */:
                this.f18950k = mVar.f17333a;
                return -5;
            case -4:
                if (decoderInputBuffer.m25995c()) {
                    return -4;
                }
                if (decoderInputBuffer.f15696f < j) {
                    decoderInputBuffer.m25996b(Integer.MIN_VALUE);
                }
                if (decoderInputBuffer.m25998g()) {
                    m23966a(decoderInputBuffer, this.f18945f);
                }
                decoderInputBuffer.m26001e(this.f18945f.f18937a);
                m23971a(this.f18945f.f18938b, decoderInputBuffer.f15695e, this.f18945f.f18937a);
                return -4;
            case -3:
                return -3;
            default:
                throw new IllegalStateException();
        }
    }

    /* renamed from: a */
    private void m23966a(DecoderInputBuffer decoderInputBuffer, SampleMetadataQueue.C2758a aVar) {
        int i;
        long j = aVar.f18938b;
        this.f18946g.m22784a(1);
        m23969a(j, this.f18946g.f20508a, 1);
        long j2 = j + 1;
        byte b = this.f18946g.f20508a[0];
        boolean z = (b & ByteCompanionObject.MIN_VALUE) != 0;
        int i2 = b & ByteCompanionObject.MAX_VALUE;
        if (decoderInputBuffer.f15694d.f15699a == null) {
            decoderInputBuffer.f15694d.f15699a = new byte[16];
        }
        m23969a(j2, decoderInputBuffer.f15694d.f15699a, i2);
        long j3 = j2 + i2;
        if (z) {
            this.f18946g.m22784a(2);
            m23969a(j3, this.f18946g.f20508a, 2);
            j3 += 2;
            i = this.f18946g.m22766i();
        } else {
            i = 1;
        }
        int[] iArr = decoderInputBuffer.f15694d.f15702d;
        int[] iArr2 = (iArr == null || iArr.length < i) ? new int[i] : iArr;
        int[] iArr3 = decoderInputBuffer.f15694d.f15703e;
        int[] iArr4 = (iArr3 == null || iArr3.length < i) ? new int[i] : iArr3;
        if (z) {
            int i3 = i * 6;
            this.f18946g.m22784a(i3);
            m23969a(j3, this.f18946g.f20508a, i3);
            j3 += i3;
            this.f18946g.m22775c(0);
            for (int i4 = 0; i4 < i; i4++) {
                iArr2[i4] = this.f18946g.m22766i();
                iArr4[i4] = this.f18946g.m22750y();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = aVar.f18937a - ((int) (j3 - aVar.f18938b));
        }
        TrackOutput.C2547a aVar2 = aVar.f18939c;
        decoderInputBuffer.f15694d.m25988a(i, iArr2, iArr4, aVar2.f16780b, decoderInputBuffer.f15694d.f15699a, aVar2.f16779a, aVar2.f16781c, aVar2.f16782d);
        int i5 = (int) (j3 - aVar.f18938b);
        aVar.f18938b += i5;
        aVar.f18937a -= i5;
    }

    /* renamed from: a */
    private void m23971a(long j, ByteBuffer byteBuffer, int i) {
        m23957b(j);
        while (i > 0) {
            int min = Math.min(i, (int) (this.f18948i.f18958b - j));
            byteBuffer.put(this.f18948i.f18960d.f20089a, this.f18948i.m23938a(j), min);
            i -= min;
            j += min;
            if (j == this.f18948i.f18958b) {
                this.f18948i = this.f18948i.f18961e;
            }
        }
    }

    /* renamed from: a */
    private void m23969a(long j, byte[] bArr, int i) {
        m23957b(j);
        long j2 = j;
        int i2 = i;
        while (i2 > 0) {
            int min = Math.min(i2, (int) (this.f18948i.f18958b - j2));
            System.arraycopy(this.f18948i.f18960d.f20089a, this.f18948i.m23938a(j2), bArr, i - i2, min);
            i2 -= min;
            j2 += min;
            if (j2 == this.f18948i.f18958b) {
                this.f18948i = this.f18948i.f18961e;
            }
        }
    }

    /* renamed from: b */
    private void m23957b(long j) {
        while (j >= this.f18948i.f18958b) {
            this.f18948i = this.f18948i.f18961e;
        }
    }

    /* renamed from: c */
    private void m23953c(long j) {
        if (j != -1) {
            while (j >= this.f18947h.f18958b) {
                this.f18942c.mo23057a(this.f18947h.f18960d);
                this.f18947h = this.f18947h.m23939a();
            }
            if (this.f18948i.f18957a < this.f18947h.f18957a) {
                this.f18948i = this.f18947h;
            }
        }
    }

    /* renamed from: a */
    public void m23962a(AbstractC2760b bVar) {
        this.f18956q = bVar;
    }

    /* renamed from: a */
    public void m23973a(long j) {
        if (this.f18953n != j) {
            this.f18953n = j;
            this.f18951l = true;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    /* renamed from: a */
    public void mo23968a(Format format) {
        Format a = m23967a(format, this.f18953n);
        boolean a2 = this.f18944e.m23996a(a);
        this.f18952m = format;
        this.f18951l = false;
        AbstractC2760b bVar = this.f18956q;
        if (bVar != null && a2) {
            bVar.mo23936a(a);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    /* renamed from: a */
    public int mo23965a(ExtractorInput fVar, int i, boolean z) throws IOException, InterruptedException {
        int a = fVar.mo25720a(this.f18949j.f18960d.f20089a, this.f18949j.m23938a(this.f18954o), m23951d(i));
        if (a != -1) {
            m23949e(a);
            return a;
        } else if (z) {
            return -1;
        } else {
            throw new EOFException();
        }
    }

    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    /* renamed from: a */
    public void mo23961a(ParsableByteArray qVar, int i) {
        while (i > 0) {
            int d = m23951d(i);
            qVar.m22779a(this.f18949j.f18960d.f20089a, this.f18949j.m23938a(this.f18954o), d);
            i -= d;
            m23949e(d);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    /* renamed from: a */
    public void mo23972a(long j, int i, int i2, int i3, TrackOutput.C2547a aVar) {
        if (this.f18951l) {
            mo23968a(this.f18952m);
        }
        if (this.f18955p) {
            if ((i & 1) != 0 && this.f18944e.m23991b(j)) {
                this.f18955p = false;
            } else {
                return;
            }
        }
        this.f18944e.m23998a(j + this.f18953n, i, (this.f18954o - i2) - i3, i2, aVar);
    }

    /* renamed from: a */
    private void m23963a(C2759a aVar) {
        if (aVar.f18959c) {
            Allocation[] aVarArr = new Allocation[(this.f18949j.f18959c ? 1 : 0) + (((int) (this.f18949j.f18957a - aVar.f18957a)) / this.f18943d)];
            for (int i = 0; i < aVarArr.length; i++) {
                aVarArr[i] = aVar.f18960d;
                aVar = aVar.m23939a();
            }
            this.f18942c.mo23056a(aVarArr);
        }
    }

    /* renamed from: d */
    private int m23951d(int i) {
        if (!this.f18949j.f18959c) {
            this.f18949j.m23937a(this.f18942c.mo23059a(), new C2759a(this.f18949j.f18958b, this.f18943d));
        }
        return Math.min(i, (int) (this.f18949j.f18958b - this.f18954o));
    }

    /* renamed from: e */
    private void m23949e(int i) {
        this.f18954o += i;
        if (this.f18954o == this.f18949j.f18958b) {
            this.f18949j = this.f18949j.f18961e;
        }
    }

    /* renamed from: a */
    private static Format m23967a(Format format, long j) {
        if (format == null) {
            return null;
        }
        return (j == 0 || format.f15217l == Long.MAX_VALUE) ? format : format.m26378a(format.f15217l + j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SampleQueue.java */
    /* renamed from: com.google.android.exoplayer2.source.w$a */
    /* loaded from: classes.dex */
    public static final class C2759a {

        /* renamed from: a */
        public final long f18957a;

        /* renamed from: b */
        public final long f18958b;

        /* renamed from: c */
        public boolean f18959c;
        @Nullable

        /* renamed from: d */
        public Allocation f18960d;
        @Nullable

        /* renamed from: e */
        public C2759a f18961e;

        public C2759a(long j, int i) {
            this.f18957a = j;
            this.f18958b = j + i;
        }

        /* renamed from: a */
        public void m23937a(Allocation aVar, C2759a aVar2) {
            this.f18960d = aVar;
            this.f18961e = aVar2;
            this.f18959c = true;
        }

        /* renamed from: a */
        public int m23938a(long j) {
            return ((int) (j - this.f18957a)) + this.f18960d.f20090b;
        }

        /* renamed from: a */
        public C2759a m23939a() {
            this.f18960d = null;
            C2759a aVar = this.f18961e;
            this.f18961e = null;
            return aVar;
        }
    }
}
