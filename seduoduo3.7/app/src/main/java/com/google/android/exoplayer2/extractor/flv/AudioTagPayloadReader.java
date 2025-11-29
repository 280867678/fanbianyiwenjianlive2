package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.flv.TagPayloadReader;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.Collections;

/* loaded from: classes.dex */
public final class AudioTagPayloadReader extends TagPayloadReader {

    /* renamed from: b */
    public static final int[] f15165b = {5512, 11025, 22050, 44100};

    /* renamed from: c */
    public boolean f15166c;

    /* renamed from: d */
    public boolean f15167d;

    /* renamed from: e */
    public int f15168e;

    public AudioTagPayloadReader(TrackOutput trackOutput) {
        super(trackOutput);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: a */
    public boolean mo29250a(ParsableByteArray parsableByteArray) throws TagPayloadReader.UnsupportedFormatException {
        if (!this.f15166c) {
            int w = parsableByteArray.m25481w();
            this.f15168e = (w >> 4) & 15;
            int i = this.f15168e;
            if (i == 2) {
                this.f15189a.mo27492a(new Format.Builder().m30504f("audio/mpeg").m30515c(1).m30491m(f15165b[(w >> 2) & 3]).m30531a());
                this.f15167d = true;
            } else if (i == 7 || i == 8) {
                this.f15189a.mo27492a(new Format.Builder().m30504f(this.f15168e == 7 ? "audio/g711-alaw" : "audio/g711-mlaw").m30515c(1).m30491m(8000).m30531a());
                this.f15167d = true;
            } else if (i != 10) {
                StringBuilder sb = new StringBuilder(39);
                sb.append("Audio format not supported: ");
                sb.append(i);
                throw new TagPayloadReader.UnsupportedFormatException(sb.toString());
            }
            this.f15166c = true;
        } else {
            parsableByteArray.m25497g(1);
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: b */
    public boolean mo29249b(ParsableByteArray parsableByteArray, long j) throws ParserException {
        if (this.f15168e == 2) {
            int a = parsableByteArray.m25516a();
            this.f15189a.mo27488a(parsableByteArray, a);
            this.f15189a.mo27486a(j, 1, a, 0, null);
            return true;
        }
        int w = parsableByteArray.m25481w();
        if (w == 0 && !this.f15167d) {
            byte[] bArr = new byte[parsableByteArray.m25516a()];
            parsableByteArray.m25509a(bArr, 0, bArr.length);
            AacUtil.Config a2 = AacUtil.m29906a(bArr);
            this.f15189a.mo27492a(new Format.Builder().m30504f("audio/mp4a-latm").m30522a(a2.f14522c).m30515c(a2.f14521b).m30491m(a2.f14520a).m30521a(Collections.singletonList(bArr)).m30531a());
            this.f15167d = true;
            return false;
        } else if (this.f15168e == 10 && w != 1) {
            return false;
        } else {
            int a3 = parsableByteArray.m25516a();
            this.f15189a.mo27488a(parsableByteArray, a3);
            this.f15189a.mo27486a(j, 1, a3, 0, null);
            return true;
        }
    }
}
