package com.google.android.exoplayer2.source.rtsp.reader;

import com.google.android.exoplayer2.audio.Ac3Util;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.rtsp.RtpPayloadFormat;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;

/* loaded from: classes.dex */
public final class RtpAc3Reader implements RtpPayloadReader {

    /* renamed from: a */
    public final RtpPayloadFormat f17880a;

    /* renamed from: c */
    public TrackOutput f17882c;

    /* renamed from: d */
    public int f17883d;

    /* renamed from: f */
    public long f17885f;

    /* renamed from: g */
    public long f17886g;

    /* renamed from: b */
    public final ParsableBitArray f17881b = new ParsableBitArray();

    /* renamed from: e */
    public long f17884e = -9223372036854775807L;

    public RtpAc3Reader(RtpPayloadFormat rtpPayloadFormat) {
        this.f17880a = rtpPayloadFormat;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* renamed from: a */
    public void mo27051a(ExtractorOutput extractorOutput, int i) {
        this.f17882c = extractorOutput.mo27185a(i, 1);
        this.f17882c.mo27492a(this.f17880a.f17713c);
    }

    /* renamed from: b */
    public final void m27060b() {
        TrackOutput trackOutput = this.f17882c;
        Util.m25335a(trackOutput);
        trackOutput.mo27486a(this.f17885f, 1, this.f17883d, 0, null);
        this.f17883d = 0;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* renamed from: a */
    public void mo27053a(long j, int i) {
        Assertions.m25710b(this.f17884e == -9223372036854775807L);
        this.f17884e = j;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* renamed from: a */
    public void mo27050a(ParsableByteArray parsableByteArray, long j, int i, boolean z) {
        int w = parsableByteArray.m25481w() & 3;
        int w2 = parsableByteArray.m25481w() & 255;
        long a = m27064a(this.f17886g, j, this.f17884e, this.f17880a.f17712b);
        if (w != 0) {
            if (w == 1 || w == 2) {
                m27065a();
            } else if (w != 3) {
                throw new IllegalArgumentException(String.valueOf(w));
            }
            m27061a(parsableByteArray, z, w, a);
            return;
        }
        m27065a();
        if (w2 == 1) {
            m27062a(parsableByteArray, a);
        } else {
            m27063a(parsableByteArray, w2, a);
        }
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* renamed from: a */
    public void mo27052a(long j, long j2) {
        this.f17884e = j;
        this.f17886g = j2;
    }

    /* renamed from: a */
    public final void m27062a(ParsableByteArray parsableByteArray, long j) {
        int a = parsableByteArray.m25516a();
        TrackOutput trackOutput = this.f17882c;
        Assertions.m25717a(trackOutput);
        trackOutput.mo27488a(parsableByteArray, a);
        TrackOutput trackOutput2 = this.f17882c;
        Util.m25335a(trackOutput2);
        trackOutput2.mo27486a(j, 1, a, 0, null);
    }

    /* renamed from: a */
    public final void m27063a(ParsableByteArray parsableByteArray, int i, long j) {
        this.f17881b.m25534a(parsableByteArray.m25506c());
        this.f17881b.m25523e(2);
        for (int i2 = 0; i2 < i; i2++) {
            Ac3Util.SyncFrameInfo a = Ac3Util.m29903a(this.f17881b);
            TrackOutput trackOutput = this.f17882c;
            Assertions.m25717a(trackOutput);
            trackOutput.mo27488a(parsableByteArray, a.f14533e);
            TrackOutput trackOutput2 = this.f17882c;
            Util.m25335a(trackOutput2);
            trackOutput2.mo27486a(j, 1, a.f14533e, 0, null);
            j += (a.f14534f / a.f14531c) * 1000000;
            this.f17881b.m25523e(a.f14533e);
        }
    }

    /* renamed from: a */
    public final void m27061a(ParsableByteArray parsableByteArray, boolean z, int i, long j) {
        int a = parsableByteArray.m25516a();
        TrackOutput trackOutput = this.f17882c;
        Assertions.m25717a(trackOutput);
        trackOutput.mo27488a(parsableByteArray, a);
        this.f17883d += a;
        this.f17885f = j;
        if (z && i == 3) {
            m27060b();
        }
    }

    /* renamed from: a */
    public final void m27065a() {
        if (this.f17883d > 0) {
            m27060b();
        }
    }

    /* renamed from: a */
    public static long m27064a(long j, long j2, long j3, int i) {
        return j + Util.m25282c(j2 - j3, 1000000L, i);
    }
}
