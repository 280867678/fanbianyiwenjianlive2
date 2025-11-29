package tencent.p153e6;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import tencent.p120d5.Extractor;
import tencent.p120d5.ExtractorInput;
import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.PositionHolder;
import tencent.p120d5.SeekMap;
import tencent.p120d5.TrackOutput;
import tencent.p619t6.WebvttCueParser;
import tencent.p619t6.WebvttParserUtil;
import tencent.p679v4.Format;
import tencent.p679v4.ParserException;
import tencent.p774y6.ParsableByteArray;
import tencent.p774y6.TimestampAdjuster;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: tencent.e6.u */
/* loaded from: classes.dex */
public final class WebvttExtractor implements Extractor {

    /* renamed from: g */
    public static final Pattern f8425g = Pattern.compile("LOCAL:([^,]+)");

    /* renamed from: h */
    public static final Pattern f8426h = Pattern.compile("MPEGTS:(-?\\d+)");

    /* renamed from: a */
    public final String f8427a;

    /* renamed from: b */
    public final TimestampAdjuster f8428b;

    /* renamed from: d */
    public ExtractorOutput f8430d;

    /* renamed from: f */
    public int f8432f;

    /* renamed from: c */
    public final ParsableByteArray f8429c = new ParsableByteArray();

    /* renamed from: e */
    public byte[] f8431e = new byte[1024];

    public WebvttExtractor(String str, TimestampAdjuster l0Var) {
        this.f8427a = str;
        this.f8428b = l0Var;
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: a */
    public void mo6425a(long j, long j2) {
        throw new IllegalStateException();
    }

    @RequiresNonNull({"output"})
    /* renamed from: b */
    public final TrackOutput m8904b(long j) {
        TrackOutput q = this.f8430d.mo328q(0, 3);
        Format.C5784b bVar = new Format.C5784b();
        bVar.f22234k = "text/vtt";
        bVar.f22226c = this.f8427a;
        bVar.f22238o = j;
        q.mo297d(bVar.m2579a());
        this.f8430d.mo332g();
        return q;
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: c */
    public void mo6424c(ExtractorOutput iVar) {
        this.f8430d = iVar;
        iVar.mo333a(new SeekMap.C1491b(-9223372036854775807L, 0L));
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: e */
    public boolean mo6423e(ExtractorInput hVar) {
        hVar.mo8337o(this.f8431e, 0, 6, false);
        this.f8429c.m734C(this.f8431e, 6);
        if (WebvttParserUtil.m3396a(this.f8429c)) {
            return true;
        }
        hVar.mo8337o(this.f8431e, 6, 3, false);
        this.f8429c.m734C(this.f8431e, 9);
        return WebvttParserUtil.m3396a(this.f8429c);
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: h */
    public int mo6422h(ExtractorInput hVar, PositionHolder qVar) {
        Matcher matcher;
        String g;
        Objects.requireNonNull(this.f8430d);
        int b = (int) hVar.mo8343b();
        int i = this.f8432f;
        byte[] bArr = this.f8431e;
        if (i == bArr.length) {
            this.f8431e = Arrays.copyOf(bArr, ((b != -1 ? b : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.f8431e;
        int i2 = this.f8432f;
        int c = hVar.mo225c(bArr2, i2, bArr2.length - i2);
        if (c != -1) {
            int i3 = this.f8432f + c;
            this.f8432f = i3;
            if (b == -1 || i3 != b) {
                return 0;
            }
        }
        ParsableByteArray b0Var = new ParsableByteArray(this.f8431e);
        WebvttParserUtil.m3393d(b0Var);
        long j = 0;
        long j2 = 0;
        for (String g2 = b0Var.m724g(); !TextUtils.isEmpty(g2); g2 = b0Var.m724g()) {
            if (g2.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher2 = f8425g.matcher(g2);
                if (!matcher2.find()) {
                    throw new ParserException(g2.length() != 0 ? "X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(g2) : new String("X-TIMESTAMP-MAP doesn't contain local timestamp: "));
                }
                Matcher matcher3 = f8426h.matcher(g2);
                if (!matcher3.find()) {
                    throw new ParserException(g2.length() != 0 ? "X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(g2) : new String("X-TIMESTAMP-MAP doesn't contain media timestamp: "));
                }
                String group = matcher2.group(1);
                Objects.requireNonNull(group);
                j2 = WebvttParserUtil.m3394c(group);
                String group2 = matcher3.group(1);
                Objects.requireNonNull(group2);
                j = (Long.parseLong(group2) * 1000000) / 90000;
            }
        }
        while (true) {
            String g3 = b0Var.m724g();
            if (g3 != null) {
                if (!WebvttParserUtil.f20516a.matcher(g3).matches()) {
                    matcher = WebvttCueParser.f20490a.matcher(g3);
                    if (matcher.matches()) {
                        break;
                    }
                } else {
                    do {
                        g = b0Var.m724g();
                        if (g != null) {
                        }
                    } while (!g.isEmpty());
                }
            } else {
                matcher = null;
                break;
            }
        }
        if (matcher == null) {
            m8904b(0L);
        } else {
            String group3 = matcher.group(1);
            Objects.requireNonNull(group3);
            long c2 = WebvttParserUtil.m3394c(group3);
            long b2 = this.f8428b.m657b(((((j + c2) - j2) * 90000) / 1000000) % IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT);
            TrackOutput b3 = m8904b(b2 - c2);
            this.f8429c.m734C(this.f8431e, this.f8432f);
            b3.m9212a(this.f8429c, this.f8432f);
            b3.mo298c(b2, 1, this.f8432f, 0, null);
        }
        return -1;
    }

    @Override // tencent.p120d5.Extractor
    public void release() {
    }
}
