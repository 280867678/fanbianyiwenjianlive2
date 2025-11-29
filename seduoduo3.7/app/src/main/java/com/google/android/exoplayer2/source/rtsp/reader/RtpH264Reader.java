package com.google.android.exoplayer2.source.rtsp.reader;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.rtsp.RtpPayloadFormat;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;

/* loaded from: classes.dex */
public final class RtpH264Reader implements RtpPayloadReader {

    /* renamed from: a */
    public static final ParsableByteArray f17887a = new ParsableByteArray(NalUnitUtil.f19495a);

    /* renamed from: b */
    public static final int f17888b = NalUnitUtil.f19495a.length;

    /* renamed from: d */
    public final RtpPayloadFormat f17890d;

    /* renamed from: e */
    public TrackOutput f17891e;

    /* renamed from: f */
    public int f17892f;

    /* renamed from: i */
    public int f17895i;

    /* renamed from: j */
    public long f17896j;

    /* renamed from: c */
    public final ParsableByteArray f17889c = new ParsableByteArray();

    /* renamed from: g */
    public long f17893g = -9223372036854775807L;

    /* renamed from: h */
    public int f17894h = -1;

    public RtpH264Reader(RtpPayloadFormat rtpPayloadFormat) {
        this.f17890d = rtpPayloadFormat;
    }

    /* renamed from: a */
    public static int m27059a(int i) {
        return i == 5 ? 1 : 0;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* renamed from: a */
    public void mo27053a(long j, int i) {
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* renamed from: a */
    public void mo27051a(ExtractorOutput extractorOutput, int i) {
        this.f17891e = extractorOutput.mo27185a(i, 2);
        TrackOutput trackOutput = this.f17891e;
        Util.m25335a(trackOutput);
        trackOutput.mo27492a(this.f17890d.f17713c);
    }

    /* renamed from: b */
    public final void m27054b(ParsableByteArray parsableByteArray) {
        parsableByteArray.m25481w();
        while (parsableByteArray.m25516a() > 4) {
            int C = parsableByteArray.m25518C();
            this.f17895i += m27057a(this.f17891e);
            this.f17891e.mo27488a(parsableByteArray, C);
            this.f17895i += C;
        }
        this.f17892f = 0;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* renamed from: a */
    public void mo27050a(ParsableByteArray parsableByteArray, long j, int i, boolean z) throws ParserException {
        try {
            int i2 = parsableByteArray.m25506c()[0] & 31;
            Assertions.m25712b(this.f17891e);
            if (i2 > 0 && i2 < 24) {
                m27056a(parsableByteArray);
            } else if (i2 == 24) {
                m27054b(parsableByteArray);
            } else if (i2 == 28) {
                m27055a(parsableByteArray, i);
            } else {
                throw new ParserException(String.format("RTP H264 packetization mode [%d] not supported.", Integer.valueOf(i2)));
            }
            if (z) {
                if (this.f17893g == -9223372036854775807L) {
                    this.f17893g = j;
                }
                this.f17891e.mo27486a(m27058a(this.f17896j, j, this.f17893g), this.f17892f, this.f17895i, 0, null);
                this.f17895i = 0;
            }
            this.f17894h = i;
        } catch (IndexOutOfBoundsException e) {
            throw new ParserException(e);
        }
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* renamed from: a */
    public void mo27052a(long j, long j2) {
        this.f17893g = j;
        this.f17895i = 0;
        this.f17896j = j2;
    }

    /* renamed from: a */
    public final void m27056a(ParsableByteArray parsableByteArray) {
        int a = parsableByteArray.m25516a();
        this.f17895i += m27057a(this.f17891e);
        this.f17891e.mo27488a(parsableByteArray, a);
        this.f17895i += a;
        this.f17892f = m27059a(parsableByteArray.m25506c()[0] & 31);
    }

    /* renamed from: a */
    public final void m27055a(ParsableByteArray parsableByteArray, int i) {
        byte b = parsableByteArray.m25506c()[0];
        byte b2 = parsableByteArray.m25506c()[1];
        int i2 = (b & 224) | (b2 & 31);
        boolean z = (b2 & 128) > 0;
        boolean z2 = (b2 & 64) > 0;
        if (z) {
            this.f17895i += m27057a(this.f17891e);
            parsableByteArray.m25506c()[1] = (byte) i2;
            this.f17889c.m25511a(parsableByteArray.m25506c());
            this.f17889c.m25499f(1);
        } else {
            int i3 = (this.f17894h + 1) % 65535;
            if (i != i3) {
                Log.m25592d("RtpH264Reader", Util.m25329a("Received RTP packet with unexpected sequence number. Expected: %d; received: %d. Dropping packet.", Integer.valueOf(i3), Integer.valueOf(i)));
                return;
            } else {
                this.f17889c.m25511a(parsableByteArray.m25506c());
                this.f17889c.m25499f(2);
            }
        }
        int a = this.f17889c.m25516a();
        this.f17891e.mo27488a(this.f17889c, a);
        this.f17895i += a;
        if (z2) {
            this.f17892f = m27059a(i2 & 31);
        }
    }

    /* renamed from: a */
    public static long m27058a(long j, long j2, long j3) {
        return j + Util.m25282c(j2 - j3, 1000000L, 90000L);
    }

    /* renamed from: a */
    public static int m27057a(TrackOutput trackOutput) {
        trackOutput.mo27488a(f17887a, f17888b);
        f17887a.m25499f(0);
        return f17888b;
    }
}
