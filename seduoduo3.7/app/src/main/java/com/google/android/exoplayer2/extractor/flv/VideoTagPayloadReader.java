package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.flv.TagPayloadReader;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.video.AvcConfig;

/* loaded from: classes.dex */
public final class VideoTagPayloadReader extends TagPayloadReader {

    /* renamed from: b */
    public final ParsableByteArray f15190b = new ParsableByteArray(NalUnitUtil.f19495a);

    /* renamed from: c */
    public final ParsableByteArray f15191c = new ParsableByteArray(4);

    /* renamed from: d */
    public int f15192d;

    /* renamed from: e */
    public boolean f15193e;

    /* renamed from: f */
    public boolean f15194f;

    /* renamed from: g */
    public int f15195g;

    public VideoTagPayloadReader(TrackOutput trackOutput) {
        super(trackOutput);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: a */
    public boolean mo29250a(ParsableByteArray parsableByteArray) throws TagPayloadReader.UnsupportedFormatException {
        int w = parsableByteArray.m25481w();
        int i = (w >> 4) & 15;
        int i2 = w & 15;
        if (i2 == 7) {
            this.f15195g = i;
            return i != 5;
        }
        StringBuilder sb = new StringBuilder(39);
        sb.append("Video format not supported: ");
        sb.append(i2);
        throw new TagPayloadReader.UnsupportedFormatException(sb.toString());
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: b */
    public boolean mo29249b(ParsableByteArray parsableByteArray, long j) throws ParserException {
        int w = parsableByteArray.m25481w();
        long k = j + (parsableByteArray.m25493k() * 1000);
        if (w == 0 && !this.f15193e) {
            ParsableByteArray parsableByteArray2 = new ParsableByteArray(new byte[parsableByteArray.m25516a()]);
            parsableByteArray.m25509a(parsableByteArray2.m25506c(), 0, parsableByteArray.m25516a());
            AvcConfig b = AvcConfig.m25252b(parsableByteArray2);
            this.f15192d = b.f19593b;
            this.f15189a.mo27492a(new Format.Builder().m30504f("video/avc").m30522a(b.f19597f).m30485p(b.f19594c).m30506f(b.f19595d).m30519b(b.f19596e).m30521a(b.f19592a).m30531a());
            this.f15193e = true;
            return false;
        } else if (w != 1 || !this.f15193e) {
            return false;
        } else {
            int i = this.f15195g == 1 ? 1 : 0;
            if (!this.f15194f && i == 0) {
                return false;
            }
            byte[] c = this.f15191c.m25506c();
            c[0] = 0;
            c[1] = 0;
            c[2] = 0;
            int i2 = 4 - this.f15192d;
            int i3 = 0;
            while (parsableByteArray.m25516a() > 0) {
                parsableByteArray.m25509a(this.f15191c.m25506c(), i2, this.f15192d);
                this.f15191c.m25499f(0);
                int A = this.f15191c.m25520A();
                this.f15190b.m25499f(0);
                this.f15189a.mo27488a(this.f15190b, 4);
                this.f15189a.mo27488a(parsableByteArray, A);
                i3 = i3 + 4 + A;
            }
            this.f15189a.mo27486a(k, i, i3, 0, null);
            this.f15194f = true;
            return true;
        }
    }
}
