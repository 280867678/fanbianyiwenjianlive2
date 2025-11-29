package com.google.android.exoplayer2.extractor.p337ts;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.Ac3Util;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p337ts.TsPayloadReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;

/* renamed from: com.google.android.exoplayer2.extractor.ts.Ac3Reader */
/* loaded from: classes.dex */
public final class Ac3Reader implements ElementaryStreamReader {

    /* renamed from: a */
    public final ParsableBitArray f15643a;

    /* renamed from: b */
    public final ParsableByteArray f15644b;
    @Nullable

    /* renamed from: c */
    public final String f15645c;

    /* renamed from: d */
    public String f15646d;

    /* renamed from: e */
    public TrackOutput f15647e;

    /* renamed from: f */
    public int f15648f;

    /* renamed from: g */
    public int f15649g;

    /* renamed from: h */
    public boolean f15650h;

    /* renamed from: i */
    public long f15651i;

    /* renamed from: j */
    public Format f15652j;

    /* renamed from: k */
    public int f15653k;

    /* renamed from: l */
    public long f15654l;

    public Ac3Reader() {
        this(null);
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28829a() {
        this.f15648f = 0;
        this.f15649g = 0;
        this.f15650h = false;
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: b */
    public void mo28825b() {
    }

    /* renamed from: b */
    public final boolean m28919b(ParsableByteArray parsableByteArray) {
        while (true) {
            boolean z = false;
            if (parsableByteArray.m25516a() <= 0) {
                return false;
            }
            if (!this.f15650h) {
                if (parsableByteArray.m25481w() == 11) {
                    z = true;
                }
                this.f15650h = z;
            } else {
                int w = parsableByteArray.m25481w();
                if (w == 119) {
                    this.f15650h = false;
                    return true;
                }
                if (w == 11) {
                    z = true;
                }
                this.f15650h = z;
            }
        }
    }

    /* renamed from: c */
    public final void m28918c() {
        this.f15643a.m25527c(0);
        Ac3Util.SyncFrameInfo a = Ac3Util.m29903a(this.f15643a);
        Format format = this.f15652j;
        if (format == null || a.f14532d != format.f13945y || a.f14531c != format.f13946z || !Util.m25334a((Object) a.f14529a, (Object) format.f13932l)) {
            this.f15652j = new Format.Builder().m30513c(this.f15646d).m30504f(a.f14529a).m30515c(a.f14532d).m30491m(a.f14531c).m30507e(this.f15645c).m30531a();
            this.f15647e.mo27492a(this.f15652j);
        }
        this.f15653k = a.f14533e;
        this.f15651i = (a.f14534f * 1000000) / this.f15652j.f13946z;
    }

    public Ac3Reader(@Nullable String str) {
        this.f15643a = new ParsableBitArray(new byte[128]);
        this.f15644b = new ParsableByteArray(this.f15643a.f19520a);
        this.f15648f = 0;
        this.f15645c = str;
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28827a(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m28745a();
        this.f15646d = trackIdGenerator.m28744b();
        this.f15647e = extractorOutput.mo27185a(trackIdGenerator.m28743c(), 1);
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28828a(long j, int i) {
        this.f15654l = j;
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28826a(ParsableByteArray parsableByteArray) {
        Assertions.m25712b(this.f15647e);
        while (parsableByteArray.m25516a() > 0) {
            int i = this.f15648f;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        int min = Math.min(parsableByteArray.m25516a(), this.f15653k - this.f15649g);
                        this.f15647e.mo27488a(parsableByteArray, min);
                        this.f15649g += min;
                        int i2 = this.f15649g;
                        int i3 = this.f15653k;
                        if (i2 == i3) {
                            this.f15647e.mo27486a(this.f15654l, 1, i3, 0, null);
                            this.f15654l += this.f15651i;
                            this.f15648f = 0;
                        }
                    }
                } else if (m28920a(parsableByteArray, this.f15644b.m25506c(), 128)) {
                    m28918c();
                    this.f15644b.m25499f(0);
                    this.f15647e.mo27488a(this.f15644b, 128);
                    this.f15648f = 2;
                }
            } else if (m28919b(parsableByteArray)) {
                this.f15648f = 1;
                this.f15644b.m25506c()[0] = 11;
                this.f15644b.m25506c()[1] = 119;
                this.f15649g = 2;
            }
        }
    }

    /* renamed from: a */
    public final boolean m28920a(ParsableByteArray parsableByteArray, byte[] bArr, int i) {
        int min = Math.min(parsableByteArray.m25516a(), i - this.f15649g);
        parsableByteArray.m25509a(bArr, this.f15649g, min);
        this.f15649g += min;
        return this.f15649g == i;
    }
}
