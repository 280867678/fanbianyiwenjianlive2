package com.google.android.exoplayer2.extractor.p337ts;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p337ts.TsPayloadReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.ParsableNalUnitBitArray;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.extractor.ts.H264Reader */
/* loaded from: classes.dex */
public final class H264Reader implements ElementaryStreamReader {

    /* renamed from: a */
    public final SeiReader f15774a;

    /* renamed from: b */
    public final boolean f15775b;

    /* renamed from: c */
    public final boolean f15776c;

    /* renamed from: g */
    public long f15780g;

    /* renamed from: i */
    public String f15782i;

    /* renamed from: j */
    public TrackOutput f15783j;

    /* renamed from: k */
    public SampleReader f15784k;

    /* renamed from: l */
    public boolean f15785l;

    /* renamed from: m */
    public long f15786m;

    /* renamed from: n */
    public boolean f15787n;

    /* renamed from: h */
    public final boolean[] f15781h = new boolean[3];

    /* renamed from: d */
    public final NalUnitTargetBuffer f15777d = new NalUnitTargetBuffer(7, 128);

    /* renamed from: e */
    public final NalUnitTargetBuffer f15778e = new NalUnitTargetBuffer(8, 128);

    /* renamed from: f */
    public final NalUnitTargetBuffer f15779f = new NalUnitTargetBuffer(6, 128);

    /* renamed from: o */
    public final ParsableByteArray f15788o = new ParsableByteArray();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.extractor.ts.H264Reader$SampleReader */
    /* loaded from: classes.dex */
    public static final class SampleReader {

        /* renamed from: a */
        public final TrackOutput f15789a;

        /* renamed from: b */
        public final boolean f15790b;

        /* renamed from: c */
        public final boolean f15791c;

        /* renamed from: h */
        public int f15796h;

        /* renamed from: i */
        public int f15797i;

        /* renamed from: j */
        public long f15798j;

        /* renamed from: k */
        public boolean f15799k;

        /* renamed from: l */
        public long f15800l;

        /* renamed from: o */
        public boolean f15803o;

        /* renamed from: p */
        public long f15804p;

        /* renamed from: q */
        public long f15805q;

        /* renamed from: r */
        public boolean f15806r;

        /* renamed from: d */
        public final SparseArray<NalUnitUtil.SpsData> f15792d = new SparseArray<>();

        /* renamed from: e */
        public final SparseArray<NalUnitUtil.PpsData> f15793e = new SparseArray<>();

        /* renamed from: m */
        public SliceHeaderData f15801m = new SliceHeaderData();

        /* renamed from: n */
        public SliceHeaderData f15802n = new SliceHeaderData();

        /* renamed from: g */
        public byte[] f15795g = new byte[128];

        /* renamed from: f */
        public final ParsableNalUnitBitArray f15794f = new ParsableNalUnitBitArray(this.f15795g, 0, 0);

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: com.google.android.exoplayer2.extractor.ts.H264Reader$SampleReader$SliceHeaderData */
        /* loaded from: classes.dex */
        public static final class SliceHeaderData {

            /* renamed from: a */
            public boolean f15807a;

            /* renamed from: b */
            public boolean f15808b;
            @Nullable

            /* renamed from: c */
            public NalUnitUtil.SpsData f15809c;

            /* renamed from: d */
            public int f15810d;

            /* renamed from: e */
            public int f15811e;

            /* renamed from: f */
            public int f15812f;

            /* renamed from: g */
            public int f15813g;

            /* renamed from: h */
            public boolean f15814h;

            /* renamed from: i */
            public boolean f15815i;

            /* renamed from: j */
            public boolean f15816j;

            /* renamed from: k */
            public boolean f15817k;

            /* renamed from: l */
            public int f15818l;

            /* renamed from: m */
            public int f15819m;

            /* renamed from: n */
            public int f15820n;

            /* renamed from: o */
            public int f15821o;

            /* renamed from: p */
            public int f15822p;

            public SliceHeaderData() {
            }

            /* renamed from: b */
            public boolean m28852b() {
                int i;
                return this.f15808b && ((i = this.f15811e) == 7 || i == 2);
            }

            /* renamed from: a */
            public void m28857a() {
                this.f15808b = false;
                this.f15807a = false;
            }

            /* renamed from: a */
            public void m28856a(int i) {
                this.f15811e = i;
                this.f15808b = true;
            }

            /* renamed from: a */
            public void m28853a(NalUnitUtil.SpsData spsData, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, int i5, int i6, int i7, int i8, int i9) {
                this.f15809c = spsData;
                this.f15810d = i;
                this.f15811e = i2;
                this.f15812f = i3;
                this.f15813g = i4;
                this.f15814h = z;
                this.f15815i = z2;
                this.f15816j = z3;
                this.f15817k = z4;
                this.f15818l = i5;
                this.f15819m = i6;
                this.f15820n = i7;
                this.f15821o = i8;
                this.f15822p = i9;
                this.f15807a = true;
                this.f15808b = true;
            }

            /* renamed from: a */
            public final boolean m28855a(SliceHeaderData sliceHeaderData) {
                int i;
                int i2;
                boolean z;
                if (!this.f15807a) {
                    return false;
                }
                if (!sliceHeaderData.f15807a) {
                    return true;
                }
                NalUnitUtil.SpsData spsData = this.f15809c;
                Assertions.m25712b(spsData);
                NalUnitUtil.SpsData spsData2 = spsData;
                NalUnitUtil.SpsData spsData3 = sliceHeaderData.f15809c;
                Assertions.m25712b(spsData3);
                NalUnitUtil.SpsData spsData4 = spsData3;
                return (this.f15812f == sliceHeaderData.f15812f && this.f15813g == sliceHeaderData.f15813g && this.f15814h == sliceHeaderData.f15814h && (!this.f15815i || !sliceHeaderData.f15815i || this.f15816j == sliceHeaderData.f15816j) && (((i = this.f15810d) == (i2 = sliceHeaderData.f15810d) || (i != 0 && i2 != 0)) && ((spsData2.f19512k != 0 || spsData4.f19512k != 0 || (this.f15819m == sliceHeaderData.f15819m && this.f15820n == sliceHeaderData.f15820n)) && ((spsData2.f19512k != 1 || spsData4.f19512k != 1 || (this.f15821o == sliceHeaderData.f15821o && this.f15822p == sliceHeaderData.f15822p)) && (z = this.f15817k) == sliceHeaderData.f15817k && (!z || this.f15818l == sliceHeaderData.f15818l))))) ? false : true;
            }
        }

        public SampleReader(TrackOutput trackOutput, boolean z, boolean z2) {
            this.f15789a = trackOutput;
            this.f15790b = z;
            this.f15791c = z2;
            m28858b();
        }

        /* renamed from: a */
        public boolean m28865a() {
            return this.f15791c;
        }

        /* renamed from: b */
        public void m28858b() {
            this.f15799k = false;
            this.f15803o = false;
            this.f15802n.m28857a();
        }

        /* renamed from: a */
        public void m28860a(NalUnitUtil.SpsData spsData) {
            this.f15792d.append(spsData.f19505d, spsData);
        }

        /* renamed from: a */
        public void m28861a(NalUnitUtil.PpsData ppsData) {
            this.f15793e.append(ppsData.f19499a, ppsData);
        }

        /* renamed from: a */
        public void m28863a(long j, int i, long j2) {
            this.f15797i = i;
            this.f15800l = j2;
            this.f15798j = j;
            if (!this.f15790b || this.f15797i != 1) {
                if (this.f15791c) {
                    int i2 = this.f15797i;
                    if (!(i2 == 5 || i2 == 1 || i2 == 2)) {
                        return;
                    }
                } else {
                    return;
                }
            }
            SliceHeaderData sliceHeaderData = this.f15801m;
            this.f15801m = this.f15802n;
            this.f15802n = sliceHeaderData;
            this.f15802n.m28857a();
            this.f15796h = 0;
            this.f15799k = true;
        }

        /* JADX WARN: Removed duplicated region for block: B:53:0x0101  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x0104  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0108  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x011a  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x0120  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x0150  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m28859a(byte[] r24, int r25, int r26) {
            /*
                Method dump skipped, instructions count: 410
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.p337ts.H264Reader.SampleReader.m28859a(byte[], int, int):void");
        }

        /* renamed from: a */
        public boolean m28862a(long j, int i, boolean z, boolean z2) {
            boolean z3 = false;
            if (this.f15797i == 9 || (this.f15791c && this.f15802n.m28855a(this.f15801m))) {
                if (z && this.f15803o) {
                    m28864a(i + ((int) (j - this.f15798j)));
                }
                this.f15804p = this.f15798j;
                this.f15805q = this.f15800l;
                this.f15806r = false;
                this.f15803o = true;
            }
            if (this.f15790b) {
                z2 = this.f15802n.m28852b();
            }
            boolean z4 = this.f15806r;
            int i2 = this.f15797i;
            if (i2 == 5 || (z2 && i2 == 1)) {
                z3 = true;
            }
            this.f15806r = z4 | z3;
            return this.f15806r;
        }

        /* renamed from: a */
        public final void m28864a(int i) {
            boolean z = this.f15806r;
            this.f15789a.mo27486a(this.f15805q, z ? 1 : 0, (int) (this.f15798j - this.f15804p), i, null);
        }
    }

    public H264Reader(SeiReader seiReader, boolean z, boolean z2) {
        this.f15774a = seiReader;
        this.f15775b = z;
        this.f15776c = z2;
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28829a() {
        this.f15780g = 0L;
        this.f15787n = false;
        NalUnitUtil.m25556a(this.f15781h);
        this.f15777d.m28818b();
        this.f15778e.m28818b();
        this.f15779f.m28818b();
        SampleReader sampleReader = this.f15784k;
        if (sampleReader != null) {
            sampleReader.m28858b();
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: b */
    public void mo28825b() {
    }

    /* renamed from: c */
    public final void m28866c() {
        Assertions.m25712b(this.f15783j);
        Util.m25335a(this.f15784k);
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28827a(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m28745a();
        this.f15782i = trackIdGenerator.m28744b();
        this.f15783j = extractorOutput.mo27185a(trackIdGenerator.m28743c(), 2);
        this.f15784k = new SampleReader(this.f15783j, this.f15775b, this.f15776c);
        this.f15774a.m28787a(extractorOutput, trackIdGenerator);
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28828a(long j, int i) {
        this.f15786m = j;
        this.f15787n |= (i & 2) != 0;
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28826a(ParsableByteArray parsableByteArray) {
        m28866c();
        int d = parsableByteArray.m25504d();
        int e = parsableByteArray.m25502e();
        byte[] c = parsableByteArray.m25506c();
        this.f15780g += parsableByteArray.m25516a();
        this.f15783j.mo27488a(parsableByteArray, parsableByteArray.m25516a());
        while (true) {
            int a = NalUnitUtil.m25557a(c, d, e, this.f15781h);
            if (a == e) {
                m28867a(c, d, e);
                return;
            }
            int b = NalUnitUtil.m25555b(c, a);
            int i = a - d;
            if (i > 0) {
                m28867a(c, d, a);
            }
            int i2 = e - a;
            long j = this.f15780g - i2;
            m28869a(j, i2, i < 0 ? -i : 0, this.f15786m);
            m28868a(j, b, this.f15786m);
            d = a + 3;
        }
    }

    /* renamed from: a */
    public final void m28868a(long j, int i, long j2) {
        if (!this.f15785l || this.f15784k.m28865a()) {
            this.f15777d.m28817b(i);
            this.f15778e.m28817b(i);
        }
        this.f15779f.m28817b(i);
        this.f15784k.m28863a(j, i, j2);
    }

    /* renamed from: a */
    public final void m28867a(byte[] bArr, int i, int i2) {
        if (!this.f15785l || this.f15784k.m28865a()) {
            this.f15777d.m28819a(bArr, i, i2);
            this.f15778e.m28819a(bArr, i, i2);
        }
        this.f15779f.m28819a(bArr, i, i2);
        this.f15784k.m28859a(bArr, i, i2);
    }

    /* renamed from: a */
    public final void m28869a(long j, int i, int i2, long j2) {
        if (!this.f15785l || this.f15784k.m28865a()) {
            this.f15777d.m28820a(i2);
            this.f15778e.m28820a(i2);
            if (!this.f15785l) {
                if (this.f15777d.m28821a() && this.f15778e.m28821a()) {
                    ArrayList arrayList = new ArrayList();
                    NalUnitTargetBuffer nalUnitTargetBuffer = this.f15777d;
                    arrayList.add(Arrays.copyOf(nalUnitTargetBuffer.f15892d, nalUnitTargetBuffer.f15893e));
                    NalUnitTargetBuffer nalUnitTargetBuffer2 = this.f15778e;
                    arrayList.add(Arrays.copyOf(nalUnitTargetBuffer2.f15892d, nalUnitTargetBuffer2.f15893e));
                    NalUnitTargetBuffer nalUnitTargetBuffer3 = this.f15777d;
                    NalUnitUtil.SpsData c = NalUnitUtil.m25552c(nalUnitTargetBuffer3.f15892d, 3, nalUnitTargetBuffer3.f15893e);
                    NalUnitTargetBuffer nalUnitTargetBuffer4 = this.f15778e;
                    NalUnitUtil.PpsData b = NalUnitUtil.m25554b(nalUnitTargetBuffer4.f15892d, 3, nalUnitTargetBuffer4.f15893e);
                    this.f15783j.mo27492a(new Format.Builder().m30513c(this.f15782i).m30504f("video/avc").m30522a(CodecSpecificDataUtil.m25702a(c.f19502a, c.f19503b, c.f19504c)).m30485p(c.f19506e).m30506f(c.f19507f).m30519b(c.f19508g).m30521a(arrayList).m30531a());
                    this.f15785l = true;
                    this.f15784k.m28860a(c);
                    this.f15784k.m28861a(b);
                    this.f15777d.m28818b();
                    this.f15778e.m28818b();
                }
            } else if (this.f15777d.m28821a()) {
                NalUnitTargetBuffer nalUnitTargetBuffer5 = this.f15777d;
                this.f15784k.m28860a(NalUnitUtil.m25552c(nalUnitTargetBuffer5.f15892d, 3, nalUnitTargetBuffer5.f15893e));
                this.f15777d.m28818b();
            } else if (this.f15778e.m28821a()) {
                NalUnitTargetBuffer nalUnitTargetBuffer6 = this.f15778e;
                this.f15784k.m28861a(NalUnitUtil.m25554b(nalUnitTargetBuffer6.f15892d, 3, nalUnitTargetBuffer6.f15893e));
                this.f15778e.m28818b();
            }
        }
        if (this.f15779f.m28820a(i2)) {
            NalUnitTargetBuffer nalUnitTargetBuffer7 = this.f15779f;
            this.f15788o.m25510a(this.f15779f.f15892d, NalUnitUtil.m25553c(nalUnitTargetBuffer7.f15892d, nalUnitTargetBuffer7.f15893e));
            this.f15788o.m25499f(4);
            this.f15774a.m28788a(j2, this.f15788o);
        }
        if (this.f15784k.m28862a(j, i, this.f15785l, this.f15787n)) {
            this.f15787n = false;
        }
    }
}
