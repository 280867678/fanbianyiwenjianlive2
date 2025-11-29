package com.google.android.exoplayer2.source.hls;

import android.text.TextUtils;
import com.google.android.exoplayer2.C2061C;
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
    private static final Pattern f16429d = Pattern.compile("LOCAL:([^,]+)");

    /* renamed from: e */
    private static final Pattern f16430e = Pattern.compile("MPEGTS:(\\d+)");

    /* renamed from: f */
    private final String f16431f;

    /* renamed from: g */
    private final TimestampAdjuster f16432g;

    /* renamed from: i */
    private ExtractorOutput f16434i;

    /* renamed from: k */
    private int f16436k;

    /* renamed from: h */
    private final ParsableByteArray f16433h = new ParsableByteArray();

    /* renamed from: j */
    private byte[] f16435j = new byte[1024];

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: c */
    public void mo21704c() {
    }

    public WebvttExtractor(String str, TimestampAdjuster yVar) {
        this.f16431f = str;
        this.f16432g = yVar;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo21707a(ExtractorInput fVar) throws IOException, InterruptedException {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo21705a(ExtractorOutput gVar) {
        this.f16434i = gVar;
        gVar.mo21612a(new SeekMap.C2159b(C2061C.f13111b));
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo21708a(long j, long j2) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo21706a(ExtractorInput fVar, PositionHolder lVar) throws IOException, InterruptedException {
        int d = (int) fVar.mo23125d();
        int i = this.f16436k;
        byte[] bArr = this.f16435j;
        if (i == bArr.length) {
            this.f16435j = Arrays.copyOf(bArr, ((d != -1 ? d : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.f16435j;
        int i2 = this.f16436k;
        int a = fVar.mo23135a(bArr2, i2, bArr2.length - i2);
        if (a != -1) {
            this.f16436k += a;
            if (d == -1 || this.f16436k != d) {
                return 0;
            }
        }
        m21710a();
        return -1;
    }

    /* renamed from: a */
    private void m21710a() throws ParserException {
        ParsableByteArray qVar = new ParsableByteArray(this.f16435j);
        try {
            WebvttParserUtil.m21025a(qVar);
            long j = 0;
            long j2 = 0;
            while (true) {
                String E = qVar.m20202E();
                if (TextUtils.isEmpty(E)) {
                    Matcher b = WebvttParserUtil.m21023b(qVar);
                    if (b == null) {
                        m21709a(0L);
                        return;
                    }
                    long a = WebvttParserUtil.m21024a(b.group(1));
                    long b2 = this.f16432g.m20119b(TimestampAdjuster.m20113e((j + a) - j2));
                    TrackOutput a2 = m21709a(b2 - a);
                    this.f16433h.m20195a(this.f16435j, this.f16436k);
                    a2.mo21376a(this.f16433h, this.f16436k);
                    a2.mo21387a(b2, 1, this.f16436k, 0, null);
                    return;
                } else if (E.startsWith("X-TIMESTAMP-MAP")) {
                    Matcher matcher = f16429d.matcher(E);
                    if (matcher.find()) {
                        Matcher matcher2 = f16430e.matcher(E);
                        if (matcher2.find()) {
                            j2 = WebvttParserUtil.m21024a(matcher.group(1));
                            j = TimestampAdjuster.m20115d(Long.parseLong(matcher2.group(1)));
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
    private TrackOutput m21709a(long j) {
        TrackOutput a = this.f16434i.mo21615a(0, 3);
        a.mo21383a(Format.m23777a((String) null, MimeTypes.f18403O, (String) null, -1, 0, this.f16431f, (DrmInitData) null, j));
        this.f16434i.mo21617a();
        return a;
    }
}
