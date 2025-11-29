package com.google.android.exoplayer2.source.rtsp.reader;

import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.rtsp.RtpPayloadFormat;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Ascii;

/* loaded from: classes.dex */
public final class RtpAacReader implements RtpPayloadReader {

    /* renamed from: a */
    public final RtpPayloadFormat f17871a;

    /* renamed from: b */
    public final ParsableBitArray f17872b = new ParsableBitArray();

    /* renamed from: c */
    public final int f17873c;

    /* renamed from: d */
    public final int f17874d;

    /* renamed from: e */
    public final int f17875e;

    /* renamed from: f */
    public final int f17876f;

    /* renamed from: g */
    public long f17877g;

    /* renamed from: h */
    public TrackOutput f17878h;

    /* renamed from: i */
    public long f17879i;

    public RtpAacReader(RtpPayloadFormat rtpPayloadFormat) {
        this.f17871a = rtpPayloadFormat;
        this.f17873c = this.f17871a.f17712b;
        String str = rtpPayloadFormat.f17714d.get("mode");
        Assertions.m25717a(str);
        String str2 = str;
        if (Ascii.m19141a(str2, "AAC-hbr")) {
            this.f17874d = 13;
            this.f17875e = 3;
        } else if (Ascii.m19141a(str2, "AAC-lbr")) {
            this.f17874d = 6;
            this.f17875e = 2;
        } else {
            throw new UnsupportedOperationException("AAC mode not supported");
        }
        this.f17876f = this.f17875e + this.f17874d;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* renamed from: a */
    public void mo27051a(ExtractorOutput extractorOutput, int i) {
        this.f17878h = extractorOutput.mo27185a(i, 1);
        this.f17878h.mo27492a(this.f17871a.f17713c);
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* renamed from: a */
    public void mo27053a(long j, int i) {
        this.f17877g = j;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* renamed from: a */
    public void mo27050a(ParsableByteArray parsableByteArray, long j, int i, boolean z) {
        Assertions.m25717a(this.f17878h);
        short u = parsableByteArray.m25483u();
        int i2 = u / this.f17876f;
        long a = m27067a(this.f17879i, j, this.f17877g, this.f17873c);
        this.f17872b.m25535a(parsableByteArray);
        if (i2 == 1) {
            int a2 = this.f17872b.m25538a(this.f17874d);
            this.f17872b.m25525d(this.f17875e);
            this.f17878h.mo27488a(parsableByteArray, parsableByteArray.m25516a());
            if (z) {
                m27066a(this.f17878h, a, a2);
                return;
            }
            return;
        }
        parsableByteArray.m25497g((u + 7) / 8);
        for (int i3 = 0; i3 < i2; i3++) {
            int a3 = this.f17872b.m25538a(this.f17874d);
            this.f17872b.m25525d(this.f17875e);
            this.f17878h.mo27488a(parsableByteArray, a3);
            m27066a(this.f17878h, a, a3);
            a += Util.m25282c(i2, 1000000L, this.f17873c);
        }
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* renamed from: a */
    public void mo27052a(long j, long j2) {
        this.f17877g = j;
        this.f17879i = j2;
    }

    /* renamed from: a */
    public static void m27066a(TrackOutput trackOutput, long j, int i) {
        trackOutput.mo27486a(j, 1, i, 0, null);
    }

    /* renamed from: a */
    public static long m27067a(long j, long j2, long j3, int i) {
        return j + Util.m25282c(j2 - j3, 1000000L, i);
    }
}
