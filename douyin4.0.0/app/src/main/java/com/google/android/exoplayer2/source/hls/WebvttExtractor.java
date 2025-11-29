package com.google.android.exoplayer2.source.hls;

import android.text.TextUtils;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.text.webvtt.WebvttParserUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import java.io.IOException;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.google.android.exoplayer2.source.hls.p */
/* loaded from: classes.dex */
final class WebvttExtractor implements Extractor {

    /* renamed from: d */
    private static final Pattern f18455d = Pattern.compile("LOCAL:([^,]+)");

    /* renamed from: e */
    private static final Pattern f18456e = Pattern.compile("MPEGTS:(\\d+)");

    /* renamed from: f */
    private final String f18457f;

    /* renamed from: g */
    private final TimestampAdjuster f18458g;

    /* renamed from: i */
    private ExtractorOutput f18460i;

    /* renamed from: k */
    private int f18462k;

    /* renamed from: h */
    private final ParsableByteArray f18459h = new ParsableByteArray();

    /* renamed from: j */
    private byte[] f18461j = new byte[1024];

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: c */
    public void mo24289c() {
    }

    public WebvttExtractor(String str, TimestampAdjuster yVar) {
        this.f18457f = str;
        this.f18458g = yVar;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo24292a(ExtractorInput fVar) throws IOException, InterruptedException {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo24290a(ExtractorOutput gVar) {
        this.f18460i = gVar;
        gVar.mo24197a(new SeekMap.C2521b(C2423C.f15137b));
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo24293a(long j, long j2) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo24291a(ExtractorInput fVar, PositionHolder lVar) throws IOException, InterruptedException {
        int d = (int) fVar.mo25710d();
        int i = this.f18462k;
        byte[] bArr = this.f18461j;
        if (i == bArr.length) {
            this.f18461j = Arrays.copyOf(bArr, ((d != -1 ? d : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.f18461j;
        int i2 = this.f18462k;
        int a = fVar.mo25720a(bArr2, i2, bArr2.length - i2);
        if (a != -1) {
            this.f18462k += a;
            if (d == -1 || this.f18462k != d) {
                return 0;
            }
        }
        m24295a();
        return -1;
    }

    /* renamed from: a */
    private void m24295a() throws ParserException {
        ParsableByteArray qVar = new ParsableByteArray(this.f18461j);
        try {
            WebvttParserUtil.m23610a(qVar);
            long j = 0;
            long j2 = 0;
            while (true) {
                String E = qVar.m22787E();
                if (TextUtils.isEmpty(E)) {
                    Matcher b = WebvttParserUtil.m23608b(qVar);
                    if (b == null) {
                        m24294a(0L);
                        return;
                    }
                    long a = WebvttParserUtil.m23609a(b.group(1));
                    long b2 = this.f18458g.m22704b(TimestampAdjuster.m22698e((j + a) - j2));
                    TrackOutput a2 = m24294a(b2 - a);
                    this.f18459h.m22780a(this.f18461j, this.f18462k);
                    a2.mo23961a(this.f18459h, this.f18462k);
                    a2.mo23972a(b2, 1, this.f18462k, 0, null);
                    return;
                } else if (E.startsWith("X-TIMESTAMP-MAP")) {
                    Matcher matcher = f18455d.matcher(E);
                    if (matcher.find()) {
                        Matcher matcher2 = f18456e.matcher(E);
                        if (matcher2.find()) {
                            j2 = WebvttParserUtil.m23609a(matcher.group(1));
                            j = TimestampAdjuster.m22700d(Long.parseLong(matcher2.group(1)));
                        } else {
                            throw new ParserException("X-TIMESTAMP-MAP doesn't contain media timestamp: " + E);
                        }
                    } else {
                        throw new ParserException("X-TIMESTAMP-MAP doesn't contain local timestamp: " + E);
                    }
                }
            }
        } catch (SubtitleDecoderException e) {
            throw new ParserException(e);
        }
    }

    /* renamed from: a */
    private TrackOutput m24294a(long j) {
        TrackOutput a = this.f18460i.mo24200a(0, 3);
        a.mo23968a(Format.m26362a((String) null, MimeTypes.f20429O, (String) null, -1, 0, this.f18457f, (DrmInitData) null, j));
        this.f18460i.mo24202a();
        return a;
    }
}
