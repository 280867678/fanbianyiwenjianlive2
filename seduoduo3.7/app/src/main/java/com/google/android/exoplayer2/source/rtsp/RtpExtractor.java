package com.google.android.exoplayer2.source.rtsp;

import android.os.SystemClock;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.source.rtsp.reader.DefaultRtpPayloadReaderFactory;
import com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

/* loaded from: classes.dex */
public final class RtpExtractor implements Extractor {

    /* renamed from: a */
    public final RtpPayloadReader f17672a;

    /* renamed from: d */
    public final int f17675d;

    /* renamed from: g */
    public ExtractorOutput f17678g;

    /* renamed from: h */
    public boolean f17679h;

    /* renamed from: k */
    public boolean f17682k;

    /* renamed from: b */
    public final ParsableByteArray f17673b = new ParsableByteArray(65507);

    /* renamed from: c */
    public final ParsableByteArray f17674c = new ParsableByteArray();

    /* renamed from: e */
    public final Object f17676e = new Object();

    /* renamed from: f */
    public final RtpPacketReorderingQueue f17677f = new RtpPacketReorderingQueue();

    /* renamed from: i */
    public volatile long f17680i = -9223372036854775807L;

    /* renamed from: j */
    public volatile int f17681j = -1;

    /* renamed from: l */
    public long f17683l = -9223372036854775807L;

    /* renamed from: m */
    public long f17684m = -9223372036854775807L;

    public RtpExtractor(RtpPayloadFormat rtpPayloadFormat, int i) {
        this.f17675d = i;
        RtpPayloadReader a = new DefaultRtpPayloadReaderFactory().m27068a(rtpPayloadFormat);
        Assertions.m25717a(a);
        this.f17672a = a;
    }

    /* renamed from: a */
    public static long m27318a(long j) {
        return j - 30;
    }

    /* renamed from: a */
    public void m27319a(int i) {
        this.f17681j = i;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo27316a(ExtractorInput extractorInput) {
        return false;
    }

    /* renamed from: b */
    public void m27312b(long j) {
        this.f17680i = j;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    /* renamed from: a */
    public boolean m27320a() {
        return this.f17679h;
    }

    /* renamed from: b */
    public void m27313b() {
        synchronized (this.f17676e) {
            this.f17682k = true;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo27314a(ExtractorOutput extractorOutput) {
        this.f17672a.mo27051a(extractorOutput, this.f17675d);
        extractorOutput.mo27186a();
        extractorOutput.mo27182a(new SeekMap.Unseekable(-9223372036854775807L));
        this.f17678g = extractorOutput;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo27315a(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        Assertions.m25717a(this.f17678g);
        int read = extractorInput.read(this.f17673b.m25506c(), 0, 65507);
        if (read == -1) {
            return -1;
        }
        if (read == 0) {
            return 0;
        }
        this.f17673b.m25499f(0);
        this.f17673b.m25501e(read);
        RtpPacket a = RtpPacket.m27310a(this.f17673b);
        if (a == null) {
            return 0;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long a2 = m27318a(elapsedRealtime);
        this.f17677f.m27288a(a, elapsedRealtime);
        RtpPacket a3 = this.f17677f.m27289a(a2);
        if (a3 == null) {
            return 0;
        }
        if (!this.f17679h) {
            if (this.f17680i == -9223372036854775807L) {
                this.f17680i = a3.f17693i;
            }
            if (this.f17681j == -1) {
                this.f17681j = a3.f17692h;
            }
            this.f17672a.mo27053a(this.f17680i, this.f17681j);
            this.f17679h = true;
        }
        synchronized (this.f17676e) {
            if (!this.f17682k) {
                do {
                    this.f17674c.m25511a(a3.f17696l);
                    this.f17672a.mo27050a(this.f17674c, a3.f17693i, a3.f17692h, a3.f17690f);
                    a3 = this.f17677f.m27289a(a2);
                } while (a3 != null);
            } else if (!(this.f17683l == -9223372036854775807L || this.f17684m == -9223372036854775807L)) {
                this.f17677f.m27292a();
                this.f17672a.mo27052a(this.f17683l, this.f17684m);
                this.f17682k = false;
                this.f17683l = -9223372036854775807L;
                this.f17684m = -9223372036854775807L;
            }
        }
        return 0;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo27317a(long j, long j2) {
        synchronized (this.f17676e) {
            this.f17683l = j;
            this.f17684m = j2;
        }
    }
}
