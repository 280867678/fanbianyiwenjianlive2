package com.google.android.exoplayer2.extractor.p337ts;

import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.p337ts.TsPayloadReader;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;

/* renamed from: com.google.android.exoplayer2.extractor.ts.SectionReader */
/* loaded from: classes.dex */
public final class SectionReader implements TsPayloadReader {

    /* renamed from: a */
    public final SectionPayloadReader f15939a;

    /* renamed from: b */
    public final ParsableByteArray f15940b = new ParsableByteArray(32);

    /* renamed from: c */
    public int f15941c;

    /* renamed from: d */
    public int f15942d;

    /* renamed from: e */
    public boolean f15943e;

    /* renamed from: f */
    public boolean f15944f;

    public SectionReader(SectionPayloadReader sectionPayloadReader) {
        this.f15939a = sectionPayloadReader;
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.TsPayloadReader
    /* renamed from: a */
    public void mo28748a(TimestampAdjuster timestampAdjuster, ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        this.f15939a.mo28751a(timestampAdjuster, extractorOutput, trackIdGenerator);
        this.f15944f = true;
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.TsPayloadReader
    /* renamed from: a */
    public void mo28750a() {
        this.f15944f = true;
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.TsPayloadReader
    /* renamed from: a */
    public void mo28749a(ParsableByteArray parsableByteArray, int i) {
        boolean z = (i & 1) != 0;
        int w = z ? parsableByteArray.m25481w() + parsableByteArray.m25504d() : -1;
        if (this.f15944f) {
            if (z) {
                this.f15944f = false;
                parsableByteArray.m25499f(w);
                this.f15942d = 0;
            } else {
                return;
            }
        }
        while (parsableByteArray.m25516a() > 0) {
            int i2 = this.f15942d;
            if (i2 < 3) {
                if (i2 == 0) {
                    int w2 = parsableByteArray.m25481w();
                    parsableByteArray.m25499f(parsableByteArray.m25504d() - 1);
                    if (w2 == 255) {
                        this.f15944f = true;
                        return;
                    }
                }
                int min = Math.min(parsableByteArray.m25516a(), 3 - this.f15942d);
                parsableByteArray.m25509a(this.f15940b.m25506c(), this.f15942d, min);
                this.f15942d += min;
                if (this.f15942d == 3) {
                    this.f15940b.m25499f(0);
                    this.f15940b.m25501e(3);
                    this.f15940b.m25497g(1);
                    int w3 = this.f15940b.m25481w();
                    int w4 = this.f15940b.m25481w();
                    this.f15943e = (w3 & 128) != 0;
                    this.f15941c = (((w3 & 15) << 8) | w4) + 3;
                    int b = this.f15940b.m25508b();
                    int i3 = this.f15941c;
                    if (b < i3) {
                        this.f15940b.m25514a(Math.min(4098, Math.max(i3, this.f15940b.m25508b() * 2)));
                    }
                }
            } else {
                int min2 = Math.min(parsableByteArray.m25516a(), this.f15941c - this.f15942d);
                parsableByteArray.m25509a(this.f15940b.m25506c(), this.f15942d, min2);
                this.f15942d += min2;
                int i4 = this.f15942d;
                int i5 = this.f15941c;
                if (i4 != i5) {
                    continue;
                } else {
                    if (!this.f15943e) {
                        this.f15940b.m25501e(i5);
                    } else if (Util.m25318a(this.f15940b.m25506c(), 0, this.f15941c, -1) != 0) {
                        this.f15944f = true;
                        return;
                    } else {
                        this.f15940b.m25501e(this.f15941c - 4);
                    }
                    this.f15940b.m25499f(0);
                    this.f15939a.mo28753a(this.f15940b);
                    this.f15942d = 0;
                }
            }
        }
    }
}
