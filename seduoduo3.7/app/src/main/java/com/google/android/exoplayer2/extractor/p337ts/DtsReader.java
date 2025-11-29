package com.google.android.exoplayer2.extractor.p337ts;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.DtsUtil;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p337ts.TsPayloadReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* renamed from: com.google.android.exoplayer2.extractor.ts.DtsReader */
/* loaded from: classes.dex */
public final class DtsReader implements ElementaryStreamReader {
    @Nullable

    /* renamed from: b */
    public final String f15710b;

    /* renamed from: c */
    public String f15711c;

    /* renamed from: d */
    public TrackOutput f15712d;

    /* renamed from: f */
    public int f15714f;

    /* renamed from: g */
    public int f15715g;

    /* renamed from: h */
    public long f15716h;

    /* renamed from: i */
    public Format f15717i;

    /* renamed from: j */
    public int f15718j;

    /* renamed from: k */
    public long f15719k;

    /* renamed from: a */
    public final ParsableByteArray f15709a = new ParsableByteArray(new byte[18]);

    /* renamed from: e */
    public int f15713e = 0;

    public DtsReader(@Nullable String str) {
        this.f15710b = str;
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28829a() {
        this.f15713e = 0;
        this.f15714f = 0;
        this.f15715g = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: b */
    public void mo28825b() {
    }

    /* renamed from: b */
    public final boolean m28884b(ParsableByteArray parsableByteArray) {
        while (parsableByteArray.m25516a() > 0) {
            this.f15715g <<= 8;
            this.f15715g |= parsableByteArray.m25481w();
            if (DtsUtil.m29725a(this.f15715g)) {
                byte[] c = this.f15709a.m25506c();
                int i = this.f15715g;
                c[0] = (byte) ((i >> 24) & 255);
                c[1] = (byte) ((i >> 16) & 255);
                c[2] = (byte) ((i >> 8) & 255);
                c[3] = (byte) (i & 255);
                this.f15714f = 4;
                this.f15715g = 0;
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public final void m28883c() {
        byte[] c = this.f15709a.m25506c();
        if (this.f15717i == null) {
            this.f15717i = DtsUtil.m29722a(c, this.f15711c, this.f15710b, null);
            this.f15712d.mo27492a(this.f15717i);
        }
        this.f15718j = DtsUtil.m29723a(c);
        this.f15716h = (int) ((DtsUtil.m29719d(c) * 1000000) / this.f15717i.f13946z);
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28827a(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m28745a();
        this.f15711c = trackIdGenerator.m28744b();
        this.f15712d = extractorOutput.mo27185a(trackIdGenerator.m28743c(), 1);
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28828a(long j, int i) {
        this.f15719k = j;
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28826a(ParsableByteArray parsableByteArray) {
        Assertions.m25712b(this.f15712d);
        while (parsableByteArray.m25516a() > 0) {
            int i = this.f15713e;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        int min = Math.min(parsableByteArray.m25516a(), this.f15718j - this.f15714f);
                        this.f15712d.mo27488a(parsableByteArray, min);
                        this.f15714f += min;
                        int i2 = this.f15714f;
                        int i3 = this.f15718j;
                        if (i2 == i3) {
                            this.f15712d.mo27486a(this.f15719k, 1, i3, 0, null);
                            this.f15719k += this.f15716h;
                            this.f15713e = 0;
                        }
                    } else {
                        throw new IllegalStateException();
                    }
                } else if (m28885a(parsableByteArray, this.f15709a.m25506c(), 18)) {
                    m28883c();
                    this.f15709a.m25499f(0);
                    this.f15712d.mo27488a(this.f15709a, 18);
                    this.f15713e = 2;
                }
            } else if (m28884b(parsableByteArray)) {
                this.f15713e = 1;
            }
        }
    }

    /* renamed from: a */
    public final boolean m28885a(ParsableByteArray parsableByteArray, byte[] bArr, int i) {
        int min = Math.min(parsableByteArray.m25516a(), i - this.f15714f);
        parsableByteArray.m25509a(bArr, this.f15714f, min);
        this.f15714f += min;
        return this.f15714f == i;
    }
}
