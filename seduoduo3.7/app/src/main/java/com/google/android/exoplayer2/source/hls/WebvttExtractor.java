package com.google.android.exoplayer2.source.hls;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.text.webvtt.WebvttParserUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import java.io.IOException;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class WebvttExtractor implements Extractor {

    /* renamed from: a */
    public static final Pattern f17452a = Pattern.compile("LOCAL:([^,]+)");

    /* renamed from: b */
    public static final Pattern f17453b = Pattern.compile("MPEGTS:(-?\\d+)");
    @Nullable

    /* renamed from: c */
    public final String f17454c;

    /* renamed from: d */
    public final TimestampAdjuster f17455d;

    /* renamed from: f */
    public ExtractorOutput f17457f;

    /* renamed from: h */
    public int f17459h;

    /* renamed from: e */
    public final ParsableByteArray f17456e = new ParsableByteArray();

    /* renamed from: g */
    public byte[] f17458g = new byte[1024];

    public WebvttExtractor(@Nullable String str, TimestampAdjuster timestampAdjuster) {
        this.f17454c = str;
        this.f17455d = timestampAdjuster;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo27316a(ExtractorInput extractorInput) throws IOException {
        extractorInput.mo29324a(this.f17458g, 0, 6, false);
        this.f17456e.m25510a(this.f17458g, 6);
        if (WebvttParserUtil.m26619b(this.f17456e)) {
            return true;
        }
        extractorInput.mo29324a(this.f17458g, 6, 3, false);
        this.f17456e.m25510a(this.f17458g, 9);
        return WebvttParserUtil.m26619b(this.f17456e);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo27314a(ExtractorOutput extractorOutput) {
        this.f17457f = extractorOutput;
        extractorOutput.mo27182a(new SeekMap.Unseekable(-9223372036854775807L));
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo27317a(long j, long j2) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo27315a(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        Assertions.m25717a(this.f17457f);
        int length = (int) extractorInput.getLength();
        int i = this.f17459h;
        byte[] bArr = this.f17458g;
        if (i == bArr.length) {
            this.f17458g = Arrays.copyOf(bArr, ((length != -1 ? length : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.f17458g;
        int i2 = this.f17459h;
        int read = extractorInput.read(bArr2, i2, bArr2.length - i2);
        if (read != -1) {
            this.f17459h += read;
            if (length == -1 || this.f17459h != length) {
                return 0;
            }
        }
        m27467a();
        return -1;
    }

    /* renamed from: a */
    public final void m27467a() throws ParserException {
        ParsableByteArray parsableByteArray = new ParsableByteArray(this.f17458g);
        WebvttParserUtil.m26617c(parsableByteArray);
        long j = 0;
        long j2 = 0;
        for (String l = parsableByteArray.m25492l(); !TextUtils.isEmpty(l); l = parsableByteArray.m25492l()) {
            if (l.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher = f17452a.matcher(l);
                if (!matcher.find()) {
                    String valueOf = String.valueOf(l);
                    throw new ParserException(valueOf.length() != 0 ? "X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(valueOf) : new String("X-TIMESTAMP-MAP doesn't contain local timestamp: "));
                }
                Matcher matcher2 = f17453b.matcher(l);
                if (!matcher2.find()) {
                    String valueOf2 = String.valueOf(l);
                    throw new ParserException(valueOf2.length() != 0 ? "X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(valueOf2) : new String("X-TIMESTAMP-MAP doesn't contain media timestamp: "));
                }
                String group = matcher.group(1);
                Assertions.m25717a(group);
                j2 = WebvttParserUtil.m26618b(group);
                String group2 = matcher2.group(1);
                Assertions.m25717a(group2);
                j = TimestampAdjuster.m25377c(Long.parseLong(group2));
            }
        }
        Matcher a = WebvttParserUtil.m26621a(parsableByteArray);
        if (a == null) {
            m27466a(0L);
            return;
        }
        String group3 = a.group(1);
        Assertions.m25717a(group3);
        long b = WebvttParserUtil.m26618b(group3);
        long b2 = this.f17455d.m25379b(TimestampAdjuster.m25374f((j + b) - j2));
        TrackOutput a2 = m27466a(b2 - b);
        this.f17456e.m25510a(this.f17458g, this.f17459h);
        a2.mo27488a(this.f17456e, this.f17459h);
        a2.mo27486a(b2, 1, this.f17459h, 0, null);
    }

    /* renamed from: a */
    public final TrackOutput m27466a(long j) {
        TrackOutput a = this.f17457f.mo27185a(0, 3);
        a.mo27492a(new Format.Builder().m30504f("text/vtt").m30507e(this.f17454c).m30528a(j).m30531a());
        this.f17457f.mo27186a();
        return a;
    }
}
