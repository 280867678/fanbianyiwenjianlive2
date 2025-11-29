package com.google.android.exoplayer2.extractor.p337ts;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.Ac4Util;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p337ts.TsPayloadReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* renamed from: com.google.android.exoplayer2.extractor.ts.Ac4Reader */
/* loaded from: classes.dex */
public final class Ac4Reader implements ElementaryStreamReader {

    /* renamed from: a */
    public final ParsableBitArray f15659a;

    /* renamed from: b */
    public final ParsableByteArray f15660b;
    @Nullable

    /* renamed from: c */
    public final String f15661c;

    /* renamed from: d */
    public String f15662d;

    /* renamed from: e */
    public TrackOutput f15663e;

    /* renamed from: f */
    public int f15664f;

    /* renamed from: g */
    public int f15665g;

    /* renamed from: h */
    public boolean f15666h;

    /* renamed from: i */
    public boolean f15667i;

    /* renamed from: j */
    public long f15668j;

    /* renamed from: k */
    public Format f15669k;

    /* renamed from: l */
    public int f15670l;

    /* renamed from: m */
    public long f15671m;

    public Ac4Reader() {
        this(null);
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28829a() {
        this.f15664f = 0;
        this.f15665g = 0;
        this.f15666h = false;
        this.f15667i = false;
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: b */
    public void mo28825b() {
    }

    /* renamed from: b */
    public final boolean m28915b(ParsableByteArray parsableByteArray) {
        boolean z;
        int w;
        while (true) {
            z = false;
            if (parsableByteArray.m25516a() <= 0) {
                return false;
            }
            if (!this.f15666h) {
                if (parsableByteArray.m25481w() == 172) {
                    z = true;
                }
                this.f15666h = z;
            } else {
                w = parsableByteArray.m25481w();
                this.f15666h = w == 172;
                if (w == 64 || w == 65) {
                    break;
                }
            }
        }
        if (w == 65) {
            z = true;
        }
        this.f15667i = z;
        return true;
    }

    /* renamed from: c */
    public final void m28914c() {
        this.f15659a.m25527c(0);
        Ac4Util.SyncFrameInfo a = Ac4Util.m29894a(this.f15659a);
        Format format = this.f15669k;
        if (format == null || a.f14538c != format.f13945y || a.f14537b != format.f13946z || !"audio/ac4".equals(format.f13932l)) {
            this.f15669k = new Format.Builder().m30513c(this.f15662d).m30504f("audio/ac4").m30515c(a.f14538c).m30491m(a.f14537b).m30507e(this.f15661c).m30531a();
            this.f15663e.mo27492a(this.f15669k);
        }
        this.f15670l = a.f14539d;
        this.f15668j = (a.f14540e * 1000000) / this.f15669k.f13946z;
    }

    public Ac4Reader(@Nullable String str) {
        this.f15659a = new ParsableBitArray(new byte[16]);
        this.f15660b = new ParsableByteArray(this.f15659a.f19520a);
        this.f15664f = 0;
        this.f15665g = 0;
        this.f15666h = false;
        this.f15667i = false;
        this.f15661c = str;
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28827a(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m28745a();
        this.f15662d = trackIdGenerator.m28744b();
        this.f15663e = extractorOutput.mo27185a(trackIdGenerator.m28743c(), 1);
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28828a(long j, int i) {
        this.f15671m = j;
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28826a(ParsableByteArray parsableByteArray) {
        Assertions.m25712b(this.f15663e);
        while (parsableByteArray.m25516a() > 0) {
            int i = this.f15664f;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        int min = Math.min(parsableByteArray.m25516a(), this.f15670l - this.f15665g);
                        this.f15663e.mo27488a(parsableByteArray, min);
                        this.f15665g += min;
                        int i2 = this.f15665g;
                        int i3 = this.f15670l;
                        if (i2 == i3) {
                            this.f15663e.mo27486a(this.f15671m, 1, i3, 0, null);
                            this.f15671m += this.f15668j;
                            this.f15664f = 0;
                        }
                    }
                } else if (m28916a(parsableByteArray, this.f15660b.m25506c(), 16)) {
                    m28914c();
                    this.f15660b.m25499f(0);
                    this.f15663e.mo27488a(this.f15660b, 16);
                    this.f15664f = 2;
                }
            } else if (m28915b(parsableByteArray)) {
                this.f15664f = 1;
                this.f15660b.m25506c()[0] = -84;
                this.f15660b.m25506c()[1] = (byte) (this.f15667i ? 65 : 64);
                this.f15665g = 2;
            }
        }
    }

    /* renamed from: a */
    public final boolean m28916a(ParsableByteArray parsableByteArray, byte[] bArr, int i) {
        int min = Math.min(parsableByteArray.m25516a(), i - this.f15665g);
        parsableByteArray.m25509a(bArr, this.f15665g, min);
        this.f15665g += min;
        return this.f15665g == i;
    }
}
