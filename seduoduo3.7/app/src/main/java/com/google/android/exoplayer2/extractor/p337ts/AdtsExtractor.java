package com.google.android.exoplayer2.extractor.p337ts;

import com.google.android.exoplayer2.extractor.ConstantBitrateSeekMap;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.p337ts.TsPayloadReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import p013c.p017b.p018a.p019a.p024e.p032h.C0887c;

/* renamed from: com.google.android.exoplayer2.extractor.ts.AdtsExtractor */
/* loaded from: classes.dex */
public final class AdtsExtractor implements Extractor {

    /* renamed from: a */
    public static final ExtractorsFactory f15672a = C0887c.f6770a;

    /* renamed from: b */
    public final int f15673b;

    /* renamed from: c */
    public final AdtsReader f15674c;

    /* renamed from: d */
    public final ParsableByteArray f15675d;

    /* renamed from: e */
    public final ParsableByteArray f15676e;

    /* renamed from: f */
    public final ParsableBitArray f15677f;

    /* renamed from: g */
    public ExtractorOutput f15678g;

    /* renamed from: h */
    public long f15679h;

    /* renamed from: i */
    public long f15680i;

    /* renamed from: j */
    public int f15681j;

    /* renamed from: k */
    public boolean f15682k;

    /* renamed from: l */
    public boolean f15683l;

    /* renamed from: m */
    public boolean f15684m;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.extractor.ts.AdtsExtractor$Flags */
    /* loaded from: classes.dex */
    public @interface Flags {
    }

    public AdtsExtractor() {
        this(0);
    }

    /* renamed from: a */
    public static /* synthetic */ Extractor[] m28913a() {
        return new Extractor[]{new AdtsExtractor()};
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x006d, code lost:
        r9.f15682k = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0076, code lost:
        throw new com.google.android.exoplayer2.ParserException("Malformed ADTS stream");
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m28909b(com.google.android.exoplayer2.extractor.ExtractorInput r10) throws java.io.IOException {
        /*
            r9 = this;
            boolean r0 = r9.f15682k
            if (r0 == 0) goto L5
            return
        L5:
            r0 = -1
            r9.f15681j = r0
            r10.mo29319e()
            long r1 = r10.getPosition()
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 != 0) goto L18
            r9.m28908c(r10)
        L18:
            r1 = 0
            r2 = 0
        L1a:
            r5 = 1
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r9.f15676e     // Catch: java.io.EOFException -> L77
            byte[] r6 = r6.m25506c()     // Catch: java.io.EOFException -> L77
            r7 = 2
            boolean r6 = r10.mo29324a(r6, r1, r7, r5)     // Catch: java.io.EOFException -> L77
            if (r6 == 0) goto L77
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r9.f15676e     // Catch: java.io.EOFException -> L77
            r6.m25499f(r1)     // Catch: java.io.EOFException -> L77
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r9.f15676e     // Catch: java.io.EOFException -> L77
            int r6 = r6.m25518C()     // Catch: java.io.EOFException -> L77
            boolean r6 = com.google.android.exoplayer2.extractor.p337ts.AdtsReader.m28906a(r6)     // Catch: java.io.EOFException -> L77
            if (r6 != 0) goto L3b
            r2 = 0
            goto L77
        L3b:
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r9.f15676e     // Catch: java.io.EOFException -> L77
            byte[] r6 = r6.m25506c()     // Catch: java.io.EOFException -> L77
            r7 = 4
            boolean r6 = r10.mo29324a(r6, r1, r7, r5)     // Catch: java.io.EOFException -> L77
            if (r6 != 0) goto L49
            goto L77
        L49:
            com.google.android.exoplayer2.util.ParsableBitArray r6 = r9.f15677f     // Catch: java.io.EOFException -> L77
            r7 = 14
            r6.m25527c(r7)     // Catch: java.io.EOFException -> L77
            com.google.android.exoplayer2.util.ParsableBitArray r6 = r9.f15677f     // Catch: java.io.EOFException -> L77
            r7 = 13
            int r6 = r6.m25538a(r7)     // Catch: java.io.EOFException -> L77
            r7 = 6
            if (r6 <= r7) goto L6d
            long r7 = (long) r6     // Catch: java.io.EOFException -> L77
            long r3 = r3 + r7
            int r2 = r2 + 1
            r7 = 1000(0x3e8, float:1.401E-42)
            if (r2 != r7) goto L64
            goto L77
        L64:
            int r6 = r6 + (-6)
            boolean r6 = r10.mo29326a(r6, r5)     // Catch: java.io.EOFException -> L77
            if (r6 != 0) goto L1a
            goto L77
        L6d:
            r9.f15682k = r5     // Catch: java.io.EOFException -> L77
            com.google.android.exoplayer2.ParserException r1 = new com.google.android.exoplayer2.ParserException     // Catch: java.io.EOFException -> L77
            java.lang.String r6 = "Malformed ADTS stream"
            r1.<init>(r6)     // Catch: java.io.EOFException -> L77
            throw r1     // Catch: java.io.EOFException -> L77
        L77:
            r10.mo29319e()
            if (r2 <= 0) goto L82
            long r0 = (long) r2
            long r3 = r3 / r0
            int r10 = (int) r3
            r9.f15681j = r10
            goto L84
        L82:
            r9.f15681j = r0
        L84:
            r9.f15682k = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.p337ts.AdtsExtractor.m28909b(com.google.android.exoplayer2.extractor.ExtractorInput):void");
    }

    /* renamed from: c */
    public final int m28908c(ExtractorInput extractorInput) throws IOException {
        int i = 0;
        while (true) {
            extractorInput.mo29322b(this.f15676e.m25506c(), 0, 10);
            this.f15676e.m25499f(0);
            if (this.f15676e.m25478z() != 4801587) {
                break;
            }
            this.f15676e.m25497g(3);
            int v = this.f15676e.m25482v();
            i += v + 10;
            extractorInput.mo29327a(v);
        }
        extractorInput.mo29319e();
        extractorInput.mo29327a(i);
        if (this.f15680i == -1) {
            this.f15680i = i;
        }
        return i;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    public AdtsExtractor(int i) {
        this.f15673b = i;
        this.f15674c = new AdtsReader(true);
        this.f15675d = new ParsableByteArray(2048);
        this.f15681j = -1;
        this.f15680i = -1L;
        this.f15676e = new ParsableByteArray(10);
        this.f15677f = new ParsableBitArray(this.f15676e.m25506c());
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0023, code lost:
        r9.mo29319e();
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x002c, code lost:
        if ((r3 - r0) < 8192) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002e, code lost:
        return false;
     */
    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo27316a(com.google.android.exoplayer2.extractor.ExtractorInput r9) throws java.io.IOException {
        /*
            r8 = this;
            int r0 = r8.m28908c(r9)
            r1 = 0
            r3 = r0
        L6:
            r2 = 0
            r4 = 0
        L8:
            com.google.android.exoplayer2.util.ParsableByteArray r5 = r8.f15676e
            byte[] r5 = r5.m25506c()
            r6 = 2
            r9.mo29322b(r5, r1, r6)
            com.google.android.exoplayer2.util.ParsableByteArray r5 = r8.f15676e
            r5.m25499f(r1)
            com.google.android.exoplayer2.util.ParsableByteArray r5 = r8.f15676e
            int r5 = r5.m25518C()
            boolean r5 = com.google.android.exoplayer2.extractor.p337ts.AdtsReader.m28906a(r5)
            if (r5 != 0) goto L33
            r9.mo29319e()
            int r3 = r3 + 1
            int r2 = r3 - r0
            r4 = 8192(0x2000, float:1.14794E-41)
            if (r2 < r4) goto L2f
            return r1
        L2f:
            r9.mo29327a(r3)
            goto L6
        L33:
            r5 = 1
            int r2 = r2 + r5
            r6 = 4
            if (r2 < r6) goto L3d
            r7 = 188(0xbc, float:2.63E-43)
            if (r4 <= r7) goto L3d
            return r5
        L3d:
            com.google.android.exoplayer2.util.ParsableByteArray r5 = r8.f15676e
            byte[] r5 = r5.m25506c()
            r9.mo29322b(r5, r1, r6)
            com.google.android.exoplayer2.util.ParsableBitArray r5 = r8.f15677f
            r6 = 14
            r5.m25527c(r6)
            com.google.android.exoplayer2.util.ParsableBitArray r5 = r8.f15677f
            r6 = 13
            int r5 = r5.m25538a(r6)
            r6 = 6
            if (r5 > r6) goto L59
            return r1
        L59:
            int r6 = r5 + (-6)
            r9.mo29327a(r6)
            int r4 = r4 + r5
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.p337ts.AdtsExtractor.mo27316a(com.google.android.exoplayer2.extractor.ExtractorInput):boolean");
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo27314a(ExtractorOutput extractorOutput) {
        this.f15678g = extractorOutput;
        this.f15674c.mo28827a(extractorOutput, new TsPayloadReader.TrackIdGenerator(0, 1));
        extractorOutput.mo27186a();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo27317a(long j, long j2) {
        this.f15683l = false;
        this.f15674c.mo28829a();
        this.f15679h = j2;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo27315a(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        Assertions.m25712b(this.f15678g);
        long length = extractorInput.getLength();
        boolean z = ((this.f15673b & 1) == 0 || length == -1) ? false : true;
        if (z) {
            m28909b(extractorInput);
        }
        int read = extractorInput.read(this.f15675d.m25506c(), 0, 2048);
        boolean z2 = read == -1;
        m28910a(length, z, z2);
        if (z2) {
            return -1;
        }
        this.f15675d.m25499f(0);
        this.f15675d.m25501e(read);
        if (!this.f15683l) {
            this.f15674c.mo28828a(this.f15679h, 4);
            this.f15683l = true;
        }
        this.f15674c.mo28826a(this.f15675d);
        return 0;
    }

    /* renamed from: a */
    public final void m28910a(long j, boolean z, boolean z2) {
        if (!this.f15684m) {
            boolean z3 = z && this.f15681j > 0;
            if (!z3 || this.f15674c.m28898d() != -9223372036854775807L || z2) {
                if (!z3 || this.f15674c.m28898d() == -9223372036854775807L) {
                    this.f15678g.mo27182a(new SeekMap.Unseekable(-9223372036854775807L));
                } else {
                    this.f15678g.mo27182a(m28911a(j));
                }
                this.f15684m = true;
            }
        }
    }

    /* renamed from: a */
    public final SeekMap m28911a(long j) {
        return new ConstantBitrateSeekMap(j, this.f15680i, m28912a(this.f15681j, this.f15674c.m28898d()), this.f15681j);
    }

    /* renamed from: a */
    public static int m28912a(int i, long j) {
        return (int) (((i * 8) * 1000000) / j);
    }
}
