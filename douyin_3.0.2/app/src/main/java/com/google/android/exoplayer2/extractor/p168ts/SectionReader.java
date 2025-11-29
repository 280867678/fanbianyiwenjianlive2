package com.google.android.exoplayer2.extractor.p168ts;

import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.p168ts.TsPayloadReader;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;

/* renamed from: com.google.android.exoplayer2.extractor.ts.r */
/* loaded from: classes.dex */
public final class SectionReader implements TsPayloadReader {

    /* renamed from: a */
    private static final int f15128a = 3;

    /* renamed from: b */
    private static final int f15129b = 32;

    /* renamed from: c */
    private static final int f15130c = 4098;

    /* renamed from: d */
    private final SectionPayloadReader f15131d;

    /* renamed from: e */
    private final ParsableByteArray f15132e = new ParsableByteArray(32);

    /* renamed from: f */
    private int f15133f;

    /* renamed from: g */
    private int f15134g;

    /* renamed from: h */
    private boolean f15135h;

    /* renamed from: i */
    private boolean f15136i;

    public SectionReader(SectionPayloadReader qVar) {
        this.f15131d = qVar;
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.TsPayloadReader
    /* renamed from: a */
    public void mo22792a(TimestampAdjuster yVar, ExtractorOutput gVar, TsPayloadReader.C2201d dVar) {
        this.f15131d.mo22795a(yVar, gVar, dVar);
        this.f15136i = true;
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.TsPayloadReader
    /* renamed from: a */
    public void mo22794a() {
        this.f15136i = true;
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.TsPayloadReader
    /* renamed from: a */
    public void mo22793a(ParsableByteArray qVar, boolean z) {
        int h = z ? qVar.m20182h() + qVar.m20189d() : -1;
        if (this.f15136i) {
            if (z) {
                this.f15136i = false;
                qVar.m20190c(h);
                this.f15134g = 0;
            } else {
                return;
            }
        }
        while (qVar.m20193b() > 0) {
            int i = this.f15134g;
            boolean z2 = true;
            if (i < 3) {
                if (i == 0) {
                    int h2 = qVar.m20182h();
                    qVar.m20190c(qVar.m20189d() - 1);
                    if (h2 == 255) {
                        this.f15136i = true;
                        return;
                    }
                }
                int min = Math.min(qVar.m20193b(), 3 - this.f15134g);
                qVar.m20194a(this.f15132e.f18482a, this.f15134g, min);
                this.f15134g += min;
                if (this.f15134g == 3) {
                    this.f15132e.m20199a(3);
                    this.f15132e.m20188d(1);
                    int h3 = this.f15132e.m20182h();
                    int h4 = this.f15132e.m20182h();
                    if ((h3 & 128) == 0) {
                        z2 = false;
                    }
                    this.f15135h = z2;
                    this.f15133f = (((h3 & 15) << 8) | h4) + 3;
                    if (this.f15132e.m20187e() < this.f15133f) {
                        byte[] bArr = this.f15132e.f18482a;
                        this.f15132e.m20199a(Math.min(4098, Math.max(this.f15133f, bArr.length * 2)));
                        System.arraycopy(bArr, 0, this.f15132e.f18482a, 0, 3);
                    }
                }
            } else {
                int min2 = Math.min(qVar.m20193b(), this.f15133f - this.f15134g);
                qVar.m20194a(this.f15132e.f18482a, this.f15134g, min2);
                this.f15134g += min2;
                int i2 = this.f15134g;
                int i3 = this.f15133f;
                if (i2 != i3) {
                    continue;
                } else {
                    if (!this.f15135h) {
                        this.f15132e.m20199a(i3);
                    } else if (C2493ab.m20357a(this.f15132e.f18482a, 0, this.f15133f, -1) != 0) {
                        this.f15136i = true;
                        return;
                    } else {
                        this.f15132e.m20199a(this.f15133f - 4);
                    }
                    this.f15131d.mo22796a(this.f15132e);
                    this.f15134g = 0;
                }
            }
        }
    }
}
