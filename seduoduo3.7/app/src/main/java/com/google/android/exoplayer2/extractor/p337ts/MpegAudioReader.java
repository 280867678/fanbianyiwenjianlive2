package com.google.android.exoplayer2.extractor.p337ts;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.MpegAudioUtil;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p337ts.TsPayloadReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* renamed from: com.google.android.exoplayer2.extractor.ts.MpegAudioReader */
/* loaded from: classes.dex */
public final class MpegAudioReader implements ElementaryStreamReader {

    /* renamed from: a */
    public final ParsableByteArray f15877a;

    /* renamed from: b */
    public final MpegAudioUtil.Header f15878b;
    @Nullable

    /* renamed from: c */
    public final String f15879c;

    /* renamed from: d */
    public TrackOutput f15880d;

    /* renamed from: e */
    public String f15881e;

    /* renamed from: f */
    public int f15882f;

    /* renamed from: g */
    public int f15883g;

    /* renamed from: h */
    public boolean f15884h;

    /* renamed from: i */
    public boolean f15885i;

    /* renamed from: j */
    public long f15886j;

    /* renamed from: k */
    public int f15887k;

    /* renamed from: l */
    public long f15888l;

    public MpegAudioReader() {
        this(null);
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28829a() {
        this.f15882f = 0;
        this.f15883g = 0;
        this.f15885i = false;
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: b */
    public void mo28825b() {
    }

    /* renamed from: b */
    public final void m28824b(ParsableByteArray parsableByteArray) {
        byte[] c = parsableByteArray.m25506c();
        int e = parsableByteArray.m25502e();
        for (int d = parsableByteArray.m25504d(); d < e; d++) {
            boolean z = (c[d] & 255) == 255;
            boolean z2 = this.f15885i && (c[d] & 224) == 224;
            this.f15885i = z;
            if (z2) {
                parsableByteArray.m25499f(d + 1);
                this.f15885i = false;
                this.f15877a.m25506c()[1] = c[d];
                this.f15883g = 2;
                this.f15882f = 1;
                return;
            }
        }
        parsableByteArray.m25499f(e);
    }

    /* renamed from: c */
    public final void m28823c(ParsableByteArray parsableByteArray) {
        int min = Math.min(parsableByteArray.m25516a(), this.f15887k - this.f15883g);
        this.f15880d.mo27488a(parsableByteArray, min);
        this.f15883g += min;
        int i = this.f15883g;
        int i2 = this.f15887k;
        if (i >= i2) {
            this.f15880d.mo27486a(this.f15888l, 1, i2, 0, null);
            this.f15888l += this.f15886j;
            this.f15883g = 0;
            this.f15882f = 0;
        }
    }

    /* renamed from: d */
    public final void m28822d(ParsableByteArray parsableByteArray) {
        MpegAudioUtil.Header header;
        int min = Math.min(parsableByteArray.m25516a(), 4 - this.f15883g);
        parsableByteArray.m25509a(this.f15877a.m25506c(), this.f15883g, min);
        this.f15883g += min;
        if (this.f15883g >= 4) {
            this.f15877a.m25499f(0);
            if (!this.f15878b.m29669a(this.f15877a.m25494j())) {
                this.f15883g = 0;
                this.f15882f = 1;
                return;
            }
            this.f15887k = this.f15878b.f14754c;
            if (!this.f15884h) {
                this.f15886j = (header.f14758g * 1000000) / header.f14755d;
                this.f15880d.mo27492a(new Format.Builder().m30513c(this.f15881e).m30504f(this.f15878b.f14753b).m30501h(4096).m30515c(this.f15878b.f14756e).m30491m(this.f15878b.f14755d).m30507e(this.f15879c).m30531a());
                this.f15884h = true;
            }
            this.f15877a.m25499f(0);
            this.f15880d.mo27488a(this.f15877a, 4);
            this.f15882f = 2;
        }
    }

    public MpegAudioReader(@Nullable String str) {
        this.f15882f = 0;
        this.f15877a = new ParsableByteArray(4);
        this.f15877a.m25506c()[0] = -1;
        this.f15878b = new MpegAudioUtil.Header();
        this.f15879c = str;
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28827a(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m28745a();
        this.f15881e = trackIdGenerator.m28744b();
        this.f15880d = extractorOutput.mo27185a(trackIdGenerator.m28743c(), 1);
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28828a(long j, int i) {
        this.f15888l = j;
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28826a(ParsableByteArray parsableByteArray) {
        Assertions.m25712b(this.f15880d);
        while (parsableByteArray.m25516a() > 0) {
            int i = this.f15882f;
            if (i == 0) {
                m28824b(parsableByteArray);
            } else if (i == 1) {
                m28822d(parsableByteArray);
            } else if (i == 2) {
                m28823c(parsableByteArray);
            } else {
                throw new IllegalStateException();
            }
        }
    }
}
