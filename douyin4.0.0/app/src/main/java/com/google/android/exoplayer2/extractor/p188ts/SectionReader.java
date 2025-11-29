package com.google.android.exoplayer2.extractor.p188ts;

import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.p188ts.TsPayloadReader;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;

/* renamed from: com.google.android.exoplayer2.extractor.ts.r */
/* loaded from: classes.dex */
public final class SectionReader implements TsPayloadReader {

    /* renamed from: a */
    private static final int f17154a = 3;

    /* renamed from: b */
    private static final int f17155b = 32;

    /* renamed from: c */
    private static final int f17156c = 4098;

    /* renamed from: d */
    private final SectionPayloadReader f17157d;

    /* renamed from: e */
    private final ParsableByteArray f17158e = new ParsableByteArray(32);

    /* renamed from: f */
    private int f17159f;

    /* renamed from: g */
    private int f17160g;

    /* renamed from: h */
    private boolean f17161h;

    /* renamed from: i */
    private boolean f17162i;

    public SectionReader(SectionPayloadReader qVar) {
        this.f17157d = qVar;
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.TsPayloadReader
    /* renamed from: a */
    public void mo25377a(TimestampAdjuster yVar, ExtractorOutput gVar, TsPayloadReader.C2563d dVar) {
        this.f17157d.mo25380a(yVar, gVar, dVar);
        this.f17162i = true;
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.TsPayloadReader
    /* renamed from: a */
    public void mo25379a() {
        this.f17162i = true;
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.TsPayloadReader
    /* renamed from: a */
    public void mo25378a(ParsableByteArray qVar, boolean z) {
        int h = z ? qVar.m22767h() + qVar.m22774d() : -1;
        if (this.f17162i) {
            if (z) {
                this.f17162i = false;
                qVar.m22775c(h);
                this.f17160g = 0;
            } else {
                return;
            }
        }
        while (qVar.m22778b() > 0) {
            int i = this.f17160g;
            boolean z2 = true;
            if (i < 3) {
                if (i == 0) {
                    int h2 = qVar.m22767h();
                    qVar.m22775c(qVar.m22774d() - 1);
                    if (h2 == 255) {
                        this.f17162i = true;
                        return;
                    }
                }
                int min = Math.min(qVar.m22778b(), 3 - this.f17160g);
                qVar.m22779a(this.f17158e.f20508a, this.f17160g, min);
                this.f17160g += min;
                if (this.f17160g == 3) {
                    this.f17158e.m22784a(3);
                    this.f17158e.m22773d(1);
                    int h3 = this.f17158e.m22767h();
                    int h4 = this.f17158e.m22767h();
                    if ((h3 & 128) == 0) {
                        z2 = false;
                    }
                    this.f17161h = z2;
                    this.f17159f = (((h3 & 15) << 8) | h4) + 3;
                    if (this.f17158e.m22772e() < this.f17159f) {
                        byte[] bArr = this.f17158e.f20508a;
                        this.f17158e.m22784a(Math.min(4098, Math.max(this.f17159f, bArr.length * 2)));
                        System.arraycopy(bArr, 0, this.f17158e.f20508a, 0, 3);
                    }
                }
            } else {
                int min2 = Math.min(qVar.m22778b(), this.f17159f - this.f17160g);
                qVar.m22779a(this.f17158e.f20508a, this.f17160g, min2);
                this.f17160g += min2;
                int i2 = this.f17160g;
                int i3 = this.f17159f;
                if (i2 != i3) {
                    continue;
                } else {
                    if (!this.f17161h) {
                        this.f17158e.m22784a(i3);
                    } else if (C2855ab.m22942a(this.f17158e.f20508a, 0, this.f17159f, -1) != 0) {
                        this.f17162i = true;
                        return;
                    } else {
                        this.f17158e.m22784a(this.f17159f - 4);
                    }
                    this.f17157d.mo25381a(this.f17158e);
                    this.f17160g = 0;
                }
            }
        }
    }
}
