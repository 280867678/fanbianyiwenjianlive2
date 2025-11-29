package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;
import p013c.p017b.p018a.p019a.p024e.p027c.C0876a;

/* loaded from: classes.dex */
public final class FlvExtractor implements Extractor {

    /* renamed from: a */
    public static final ExtractorsFactory f15169a = C0876a.f6759a;

    /* renamed from: g */
    public ExtractorOutput f15175g;

    /* renamed from: i */
    public boolean f15177i;

    /* renamed from: j */
    public long f15178j;

    /* renamed from: k */
    public int f15179k;

    /* renamed from: l */
    public int f15180l;

    /* renamed from: m */
    public int f15181m;

    /* renamed from: n */
    public long f15182n;

    /* renamed from: o */
    public boolean f15183o;

    /* renamed from: p */
    public AudioTagPayloadReader f15184p;

    /* renamed from: q */
    public VideoTagPayloadReader f15185q;

    /* renamed from: b */
    public final ParsableByteArray f15170b = new ParsableByteArray(4);

    /* renamed from: c */
    public final ParsableByteArray f15171c = new ParsableByteArray(9);

    /* renamed from: d */
    public final ParsableByteArray f15172d = new ParsableByteArray(11);

    /* renamed from: e */
    public final ParsableByteArray f15173e = new ParsableByteArray();

    /* renamed from: f */
    public final ScriptTagPayloadReader f15174f = new ScriptTagPayloadReader();

    /* renamed from: h */
    public int f15176h = 1;

    /* renamed from: c */
    public static /* synthetic */ Extractor[] m29268c() {
        return new Extractor[]{new FlvExtractor()};
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo27316a(ExtractorInput extractorInput) throws IOException {
        extractorInput.mo29322b(this.f15170b.m25506c(), 0, 3);
        this.f15170b.m25499f(0);
        if (this.f15170b.m25478z() != 4607062) {
            return false;
        }
        extractorInput.mo29322b(this.f15170b.m25506c(), 0, 2);
        this.f15170b.m25499f(0);
        if ((this.f15170b.m25518C() & 250) != 0) {
            return false;
        }
        extractorInput.mo29322b(this.f15170b.m25506c(), 0, 4);
        this.f15170b.m25499f(0);
        int j = this.f15170b.m25494j();
        extractorInput.mo29319e();
        extractorInput.mo29327a(j);
        extractorInput.mo29322b(this.f15170b.m25506c(), 0, 4);
        this.f15170b.m25499f(0);
        return this.f15170b.m25494j() == 0;
    }

    /* renamed from: b */
    public final ParsableByteArray m29269b(ExtractorInput extractorInput) throws IOException {
        if (this.f15181m > this.f15173e.m25508b()) {
            ParsableByteArray parsableByteArray = this.f15173e;
            parsableByteArray.m25510a(new byte[Math.max(parsableByteArray.m25508b() * 2, this.f15181m)], 0);
        } else {
            this.f15173e.m25499f(0);
        }
        this.f15173e.m25501e(this.f15181m);
        extractorInput.readFully(this.f15173e.m25506c(), 0, this.f15181m);
        return this.f15173e;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008f  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m29266d(com.google.android.exoplayer2.extractor.ExtractorInput r10) throws java.io.IOException {
        /*
            r9 = this;
            long r0 = r9.m29270b()
            int r2 = r9.f15180l
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = 0
            r6 = 1
            r7 = 8
            if (r2 != r7) goto L24
            com.google.android.exoplayer2.extractor.flv.AudioTagPayloadReader r2 = r9.f15184p
            if (r2 == 0) goto L24
            r9.m29271a()
            com.google.android.exoplayer2.extractor.flv.AudioTagPayloadReader r2 = r9.f15184p
            com.google.android.exoplayer2.util.ParsableByteArray r10 = r9.m29269b(r10)
            boolean r5 = r2.m29251a(r10, r0)
        L22:
            r10 = 1
            goto L79
        L24:
            int r2 = r9.f15180l
            r7 = 9
            if (r2 != r7) goto L3c
            com.google.android.exoplayer2.extractor.flv.VideoTagPayloadReader r2 = r9.f15185q
            if (r2 == 0) goto L3c
            r9.m29271a()
            com.google.android.exoplayer2.extractor.flv.VideoTagPayloadReader r2 = r9.f15185q
            com.google.android.exoplayer2.util.ParsableByteArray r10 = r9.m29269b(r10)
            boolean r5 = r2.m29251a(r10, r0)
            goto L22
        L3c:
            int r2 = r9.f15180l
            r7 = 18
            if (r2 != r7) goto L73
            boolean r2 = r9.f15183o
            if (r2 != 0) goto L73
            com.google.android.exoplayer2.extractor.flv.ScriptTagPayloadReader r2 = r9.f15174f
            com.google.android.exoplayer2.util.ParsableByteArray r10 = r9.m29269b(r10)
            boolean r5 = r2.m29251a(r10, r0)
            com.google.android.exoplayer2.extractor.flv.ScriptTagPayloadReader r10 = r9.f15174f
            long r0 = r10.m29263a()
            int r10 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r10 == 0) goto L22
            com.google.android.exoplayer2.extractor.ExtractorOutput r10 = r9.f15175g
            com.google.android.exoplayer2.extractor.IndexSeekMap r2 = new com.google.android.exoplayer2.extractor.IndexSeekMap
            com.google.android.exoplayer2.extractor.flv.ScriptTagPayloadReader r7 = r9.f15174f
            long[] r7 = r7.m29261b()
            com.google.android.exoplayer2.extractor.flv.ScriptTagPayloadReader r8 = r9.f15174f
            long[] r8 = r8.m29259c()
            r2.<init>(r7, r8, r0)
            r10.mo27182a(r2)
            r9.f15183o = r6
            goto L22
        L73:
            int r0 = r9.f15181m
            r10.mo29320c(r0)
            r10 = 0
        L79:
            boolean r0 = r9.f15177i
            if (r0 != 0) goto L93
            if (r5 == 0) goto L93
            r9.f15177i = r6
            com.google.android.exoplayer2.extractor.flv.ScriptTagPayloadReader r0 = r9.f15174f
            long r0 = r0.m29263a()
            int r2 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r2 != 0) goto L8f
            long r0 = r9.f15182n
            long r0 = -r0
            goto L91
        L8f:
            r0 = 0
        L91:
            r9.f15178j = r0
        L93:
            r0 = 4
            r9.f15179k = r0
            r0 = 2
            r9.f15176h = r0
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.flv.FlvExtractor.m29266d(com.google.android.exoplayer2.extractor.ExtractorInput):boolean");
    }

    /* renamed from: e */
    public final boolean m29265e(ExtractorInput extractorInput) throws IOException {
        if (!extractorInput.mo29321b(this.f15172d.m25506c(), 0, 11, true)) {
            return false;
        }
        this.f15172d.m25499f(0);
        this.f15180l = this.f15172d.m25481w();
        this.f15181m = this.f15172d.m25478z();
        this.f15182n = this.f15172d.m25478z();
        this.f15182n = ((this.f15172d.m25481w() << 24) | this.f15182n) * 1000;
        this.f15172d.m25497g(3);
        this.f15176h = 4;
        return true;
    }

    /* renamed from: f */
    public final void m29264f(ExtractorInput extractorInput) throws IOException {
        extractorInput.mo29320c(this.f15179k);
        this.f15179k = 0;
        this.f15176h = 3;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    /* renamed from: c */
    public final boolean m29267c(ExtractorInput extractorInput) throws IOException {
        boolean z = false;
        if (!extractorInput.mo29321b(this.f15171c.m25506c(), 0, 9, true)) {
            return false;
        }
        this.f15171c.m25499f(0);
        this.f15171c.m25497g(4);
        int w = this.f15171c.m25481w();
        boolean z2 = (w & 4) != 0;
        if ((w & 1) != 0) {
            z = true;
        }
        if (z2 && this.f15184p == null) {
            this.f15184p = new AudioTagPayloadReader(this.f15175g.mo27185a(8, 1));
        }
        if (z && this.f15185q == null) {
            this.f15185q = new VideoTagPayloadReader(this.f15175g.mo27185a(9, 2));
        }
        this.f15175g.mo27186a();
        this.f15179k = (this.f15171c.m25494j() - 9) + 4;
        this.f15176h = 2;
        return true;
    }

    /* renamed from: b */
    public final long m29270b() {
        if (this.f15177i) {
            return this.f15178j + this.f15182n;
        }
        if (this.f15174f.m29263a() == -9223372036854775807L) {
            return 0L;
        }
        return this.f15182n;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo27314a(ExtractorOutput extractorOutput) {
        this.f15175g = extractorOutput;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo27317a(long j, long j2) {
        if (j == 0) {
            this.f15176h = 1;
            this.f15177i = false;
        } else {
            this.f15176h = 3;
        }
        this.f15179k = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo27315a(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        Assertions.m25712b(this.f15175g);
        while (true) {
            int i = this.f15176h;
            if (i != 1) {
                if (i == 2) {
                    m29264f(extractorInput);
                } else if (i != 3) {
                    if (i != 4) {
                        throw new IllegalStateException();
                    } else if (m29266d(extractorInput)) {
                        return 0;
                    }
                } else if (!m29265e(extractorInput)) {
                    return -1;
                }
            } else if (!m29267c(extractorInput)) {
                return -1;
            }
        }
    }

    /* renamed from: a */
    public final void m29271a() {
        if (!this.f15183o) {
            this.f15175g.mo27182a(new SeekMap.Unseekable(-9223372036854775807L));
            this.f15183o = true;
        }
    }
}
