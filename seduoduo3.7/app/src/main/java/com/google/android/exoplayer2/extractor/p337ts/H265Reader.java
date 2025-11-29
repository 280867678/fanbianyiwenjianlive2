package com.google.android.exoplayer2.extractor.p337ts;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p337ts.TsPayloadReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.ParsableNalUnitBitArray;
import com.google.android.exoplayer2.util.Util;
import java.util.Collections;

/* renamed from: com.google.android.exoplayer2.extractor.ts.H265Reader */
/* loaded from: classes.dex */
public final class H265Reader implements ElementaryStreamReader {

    /* renamed from: a */
    public final SeiReader f15823a;

    /* renamed from: b */
    public String f15824b;

    /* renamed from: c */
    public TrackOutput f15825c;

    /* renamed from: d */
    public SampleReader f15826d;

    /* renamed from: e */
    public boolean f15827e;

    /* renamed from: l */
    public long f15834l;

    /* renamed from: m */
    public long f15835m;

    /* renamed from: f */
    public final boolean[] f15828f = new boolean[3];

    /* renamed from: g */
    public final NalUnitTargetBuffer f15829g = new NalUnitTargetBuffer(32, 128);

    /* renamed from: h */
    public final NalUnitTargetBuffer f15830h = new NalUnitTargetBuffer(33, 128);

    /* renamed from: i */
    public final NalUnitTargetBuffer f15831i = new NalUnitTargetBuffer(34, 128);

    /* renamed from: j */
    public final NalUnitTargetBuffer f15832j = new NalUnitTargetBuffer(39, 128);

    /* renamed from: k */
    public final NalUnitTargetBuffer f15833k = new NalUnitTargetBuffer(40, 128);

    /* renamed from: n */
    public final ParsableByteArray f15836n = new ParsableByteArray();

    public H265Reader(SeiReader seiReader) {
        this.f15823a = seiReader;
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28829a() {
        this.f15834l = 0L;
        NalUnitUtil.m25556a(this.f15828f);
        this.f15829g.m28818b();
        this.f15830h.m28818b();
        this.f15831i.m28818b();
        this.f15832j.m28818b();
        this.f15833k.m28818b();
        SampleReader sampleReader = this.f15826d;
        if (sampleReader != null) {
            sampleReader.m28844a();
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: b */
    public void mo28825b() {
    }

    /* renamed from: b */
    public final void m28847b(long j, int i, int i2, long j2) {
        this.f15826d.m28842a(j, i, i2, j2, this.f15827e);
        if (!this.f15827e) {
            this.f15829g.m28817b(i2);
            this.f15830h.m28817b(i2);
            this.f15831i.m28817b(i2);
        }
        this.f15832j.m28817b(i2);
        this.f15833k.m28817b(i2);
    }

    /* renamed from: c */
    public final void m28845c() {
        Assertions.m25712b(this.f15825c);
        Util.m25335a(this.f15826d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.extractor.ts.H265Reader$SampleReader */
    /* loaded from: classes.dex */
    public static final class SampleReader {

        /* renamed from: a */
        public final TrackOutput f15837a;

        /* renamed from: b */
        public long f15838b;

        /* renamed from: c */
        public boolean f15839c;

        /* renamed from: d */
        public int f15840d;

        /* renamed from: e */
        public long f15841e;

        /* renamed from: f */
        public boolean f15842f;

        /* renamed from: g */
        public boolean f15843g;

        /* renamed from: h */
        public boolean f15844h;

        /* renamed from: i */
        public boolean f15845i;

        /* renamed from: j */
        public boolean f15846j;

        /* renamed from: k */
        public long f15847k;

        /* renamed from: l */
        public long f15848l;

        /* renamed from: m */
        public boolean f15849m;

        public SampleReader(TrackOutput trackOutput) {
            this.f15837a = trackOutput;
        }

        /* renamed from: a */
        public static boolean m28843a(int i) {
            return (32 <= i && i <= 35) || i == 39;
        }

        /* renamed from: b */
        public static boolean m28839b(int i) {
            return i < 32 || i == 40;
        }

        /* renamed from: a */
        public void m28844a() {
            this.f15842f = false;
            this.f15843g = false;
            this.f15844h = false;
            this.f15845i = false;
            this.f15846j = false;
        }

        /* renamed from: c */
        public final void m28838c(int i) {
            boolean z = this.f15849m;
            this.f15837a.mo27486a(this.f15848l, z ? 1 : 0, (int) (this.f15838b - this.f15847k), i, null);
        }

        /* renamed from: a */
        public void m28842a(long j, int i, int i2, long j2, boolean z) {
            this.f15843g = false;
            this.f15844h = false;
            this.f15841e = j2;
            this.f15840d = 0;
            this.f15838b = j;
            boolean z2 = true;
            if (!m28839b(i2)) {
                if (this.f15845i && !this.f15846j) {
                    if (z) {
                        m28838c(i);
                    }
                    this.f15845i = false;
                }
                if (m28843a(i2)) {
                    this.f15844h = !this.f15846j;
                    this.f15846j = true;
                }
            }
            this.f15839c = i2 >= 16 && i2 <= 21;
            if (!this.f15839c && i2 > 9) {
                z2 = false;
            }
            this.f15842f = z2;
        }

        /* renamed from: a */
        public void m28840a(byte[] bArr, int i, int i2) {
            if (this.f15842f) {
                int i3 = this.f15840d;
                int i4 = (i + 2) - i3;
                if (i4 < i2) {
                    this.f15843g = (bArr[i4] & 128) != 0;
                    this.f15842f = false;
                    return;
                }
                this.f15840d = i3 + (i2 - i);
            }
        }

        /* renamed from: a */
        public void m28841a(long j, int i, boolean z) {
            if (this.f15846j && this.f15843g) {
                this.f15849m = this.f15839c;
                this.f15846j = false;
            } else if (this.f15844h || this.f15843g) {
                if (z && this.f15845i) {
                    m28838c(i + ((int) (j - this.f15838b)));
                }
                this.f15847k = this.f15838b;
                this.f15848l = this.f15841e;
                this.f15849m = this.f15839c;
                this.f15845i = true;
            }
        }
    }

    /* renamed from: b */
    public static void m28846b(ParsableNalUnitBitArray parsableNalUnitBitArray) {
        int f = parsableNalUnitBitArray.m25467f();
        boolean z = false;
        int i = 0;
        for (int i2 = 0; i2 < f; i2++) {
            if (i2 != 0) {
                z = parsableNalUnitBitArray.m25472c();
            }
            if (z) {
                parsableNalUnitBitArray.m25466g();
                parsableNalUnitBitArray.m25467f();
                for (int i3 = 0; i3 <= i; i3++) {
                    if (parsableNalUnitBitArray.m25472c()) {
                        parsableNalUnitBitArray.m25466g();
                    }
                }
            } else {
                int f2 = parsableNalUnitBitArray.m25467f();
                int f3 = parsableNalUnitBitArray.m25467f();
                i = f2 + f3;
                for (int i4 = 0; i4 < f2; i4++) {
                    parsableNalUnitBitArray.m25467f();
                    parsableNalUnitBitArray.m25466g();
                }
                for (int i5 = 0; i5 < f3; i5++) {
                    parsableNalUnitBitArray.m25467f();
                    parsableNalUnitBitArray.m25466g();
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28827a(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m28745a();
        this.f15824b = trackIdGenerator.m28744b();
        this.f15825c = extractorOutput.mo27185a(trackIdGenerator.m28743c(), 2);
        this.f15826d = new SampleReader(this.f15825c);
        this.f15823a.m28787a(extractorOutput, trackIdGenerator);
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28828a(long j, int i) {
        this.f15835m = j;
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28826a(ParsableByteArray parsableByteArray) {
        m28845c();
        while (parsableByteArray.m25516a() > 0) {
            int d = parsableByteArray.m25504d();
            int e = parsableByteArray.m25502e();
            byte[] c = parsableByteArray.m25506c();
            this.f15834l += parsableByteArray.m25516a();
            this.f15825c.mo27488a(parsableByteArray, parsableByteArray.m25516a());
            while (d < e) {
                int a = NalUnitUtil.m25557a(c, d, e, this.f15828f);
                if (a == e) {
                    m28848a(c, d, e);
                    return;
                }
                int a2 = NalUnitUtil.m25559a(c, a);
                int i = a - d;
                if (i > 0) {
                    m28848a(c, d, a);
                }
                int i2 = e - a;
                long j = this.f15834l - i2;
                m28851a(j, i2, i < 0 ? -i : 0, this.f15835m);
                m28847b(j, i2, a2, this.f15835m);
                d = a + 3;
            }
        }
    }

    /* renamed from: a */
    public final void m28848a(byte[] bArr, int i, int i2) {
        this.f15826d.m28840a(bArr, i, i2);
        if (!this.f15827e) {
            this.f15829g.m28819a(bArr, i, i2);
            this.f15830h.m28819a(bArr, i, i2);
            this.f15831i.m28819a(bArr, i, i2);
        }
        this.f15832j.m28819a(bArr, i, i2);
        this.f15833k.m28819a(bArr, i, i2);
    }

    /* renamed from: a */
    public final void m28851a(long j, int i, int i2, long j2) {
        this.f15826d.m28841a(j, i, this.f15827e);
        if (!this.f15827e) {
            this.f15829g.m28820a(i2);
            this.f15830h.m28820a(i2);
            this.f15831i.m28820a(i2);
            if (this.f15829g.m28821a() && this.f15830h.m28821a() && this.f15831i.m28821a()) {
                this.f15825c.mo27492a(m28849a(this.f15824b, this.f15829g, this.f15830h, this.f15831i));
                this.f15827e = true;
            }
        }
        if (this.f15832j.m28820a(i2)) {
            NalUnitTargetBuffer nalUnitTargetBuffer = this.f15832j;
            this.f15836n.m25510a(this.f15832j.f15892d, NalUnitUtil.m25553c(nalUnitTargetBuffer.f15892d, nalUnitTargetBuffer.f15893e));
            this.f15836n.m25497g(5);
            this.f15823a.m28788a(j2, this.f15836n);
        }
        if (this.f15833k.m28820a(i2)) {
            NalUnitTargetBuffer nalUnitTargetBuffer2 = this.f15833k;
            this.f15836n.m25510a(this.f15833k.f15892d, NalUnitUtil.m25553c(nalUnitTargetBuffer2.f15892d, nalUnitTargetBuffer2.f15893e));
            this.f15836n.m25497g(5);
            this.f15823a.m28788a(j2, this.f15836n);
        }
    }

    /* renamed from: a */
    public static Format m28849a(@Nullable String str, NalUnitTargetBuffer nalUnitTargetBuffer, NalUnitTargetBuffer nalUnitTargetBuffer2, NalUnitTargetBuffer nalUnitTargetBuffer3) {
        int i = nalUnitTargetBuffer.f15893e;
        byte[] bArr = new byte[nalUnitTargetBuffer2.f15893e + i + nalUnitTargetBuffer3.f15893e];
        System.arraycopy(nalUnitTargetBuffer.f15892d, 0, bArr, 0, i);
        System.arraycopy(nalUnitTargetBuffer2.f15892d, 0, bArr, nalUnitTargetBuffer.f15893e, nalUnitTargetBuffer2.f15893e);
        System.arraycopy(nalUnitTargetBuffer3.f15892d, 0, bArr, nalUnitTargetBuffer.f15893e + nalUnitTargetBuffer2.f15893e, nalUnitTargetBuffer3.f15893e);
        ParsableNalUnitBitArray parsableNalUnitBitArray = new ParsableNalUnitBitArray(nalUnitTargetBuffer2.f15892d, 0, nalUnitTargetBuffer2.f15893e);
        parsableNalUnitBitArray.m25469d(44);
        int b = parsableNalUnitBitArray.m25473b(3);
        parsableNalUnitBitArray.m25466g();
        parsableNalUnitBitArray.m25469d(88);
        parsableNalUnitBitArray.m25469d(8);
        int i2 = 0;
        for (int i3 = 0; i3 < b; i3++) {
            if (parsableNalUnitBitArray.m25472c()) {
                i2 += 89;
            }
            if (parsableNalUnitBitArray.m25472c()) {
                i2 += 8;
            }
        }
        parsableNalUnitBitArray.m25469d(i2);
        if (b > 0) {
            parsableNalUnitBitArray.m25469d((8 - b) * 2);
        }
        parsableNalUnitBitArray.m25467f();
        int f = parsableNalUnitBitArray.m25467f();
        if (f == 3) {
            parsableNalUnitBitArray.m25466g();
        }
        int f2 = parsableNalUnitBitArray.m25467f();
        int f3 = parsableNalUnitBitArray.m25467f();
        if (parsableNalUnitBitArray.m25472c()) {
            int f4 = parsableNalUnitBitArray.m25467f();
            int f5 = parsableNalUnitBitArray.m25467f();
            int f6 = parsableNalUnitBitArray.m25467f();
            int f7 = parsableNalUnitBitArray.m25467f();
            f2 -= ((f == 1 || f == 2) ? 2 : 1) * (f4 + f5);
            f3 -= (f == 1 ? 2 : 1) * (f6 + f7);
        }
        parsableNalUnitBitArray.m25467f();
        parsableNalUnitBitArray.m25467f();
        int f8 = parsableNalUnitBitArray.m25467f();
        for (int i4 = parsableNalUnitBitArray.m25472c() ? 0 : b; i4 <= b; i4++) {
            parsableNalUnitBitArray.m25467f();
            parsableNalUnitBitArray.m25467f();
            parsableNalUnitBitArray.m25467f();
        }
        parsableNalUnitBitArray.m25467f();
        parsableNalUnitBitArray.m25467f();
        parsableNalUnitBitArray.m25467f();
        parsableNalUnitBitArray.m25467f();
        parsableNalUnitBitArray.m25467f();
        parsableNalUnitBitArray.m25467f();
        if (parsableNalUnitBitArray.m25472c() && parsableNalUnitBitArray.m25472c()) {
            m28850a(parsableNalUnitBitArray);
        }
        parsableNalUnitBitArray.m25469d(2);
        if (parsableNalUnitBitArray.m25472c()) {
            parsableNalUnitBitArray.m25469d(8);
            parsableNalUnitBitArray.m25467f();
            parsableNalUnitBitArray.m25467f();
            parsableNalUnitBitArray.m25466g();
        }
        m28846b(parsableNalUnitBitArray);
        if (parsableNalUnitBitArray.m25472c()) {
            for (int i5 = 0; i5 < parsableNalUnitBitArray.m25467f(); i5++) {
                parsableNalUnitBitArray.m25469d(f8 + 4 + 1);
            }
        }
        parsableNalUnitBitArray.m25469d(2);
        float f9 = 1.0f;
        if (parsableNalUnitBitArray.m25472c()) {
            if (parsableNalUnitBitArray.m25472c()) {
                int b2 = parsableNalUnitBitArray.m25473b(8);
                if (b2 == 255) {
                    int b3 = parsableNalUnitBitArray.m25473b(16);
                    int b4 = parsableNalUnitBitArray.m25473b(16);
                    if (!(b3 == 0 || b4 == 0)) {
                        f9 = b3 / b4;
                    }
                } else {
                    float[] fArr = NalUnitUtil.f19496b;
                    if (b2 < fArr.length) {
                        f9 = fArr[b2];
                    } else {
                        StringBuilder sb = new StringBuilder(46);
                        sb.append("Unexpected aspect_ratio_idc value: ");
                        sb.append(b2);
                        Log.m25592d("H265Reader", sb.toString());
                    }
                }
            }
            if (parsableNalUnitBitArray.m25472c()) {
                parsableNalUnitBitArray.m25466g();
            }
            if (parsableNalUnitBitArray.m25472c()) {
                parsableNalUnitBitArray.m25469d(4);
                if (parsableNalUnitBitArray.m25472c()) {
                    parsableNalUnitBitArray.m25469d(24);
                }
            }
            if (parsableNalUnitBitArray.m25472c()) {
                parsableNalUnitBitArray.m25467f();
                parsableNalUnitBitArray.m25467f();
            }
            parsableNalUnitBitArray.m25466g();
            if (parsableNalUnitBitArray.m25472c()) {
                f3 *= 2;
            }
        }
        parsableNalUnitBitArray.m25475a(nalUnitTargetBuffer2.f15892d, 0, nalUnitTargetBuffer2.f15893e);
        parsableNalUnitBitArray.m25469d(24);
        return new Format.Builder().m30513c(str).m30504f("video/hevc").m30522a(CodecSpecificDataUtil.m25701a(parsableNalUnitBitArray)).m30485p(f2).m30506f(f3).m30519b(f9).m30521a(Collections.singletonList(bArr)).m30531a();
    }

    /* renamed from: a */
    public static void m28850a(ParsableNalUnitBitArray parsableNalUnitBitArray) {
        for (int i = 0; i < 4; i++) {
            int i2 = 0;
            while (i2 < 6) {
                if (!parsableNalUnitBitArray.m25472c()) {
                    parsableNalUnitBitArray.m25467f();
                } else {
                    int min = Math.min(64, 1 << ((i << 1) + 4));
                    if (i > 1) {
                        parsableNalUnitBitArray.m25468e();
                    }
                    for (int i3 = 0; i3 < min; i3++) {
                        parsableNalUnitBitArray.m25468e();
                    }
                }
                int i4 = 3;
                if (i != 3) {
                    i4 = 1;
                }
                i2 += i4;
            }
        }
    }
}
