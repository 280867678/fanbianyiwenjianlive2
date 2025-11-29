package p067e.p170j.p171a.p172a.p196r0.p201k0;

import android.text.TextUtils;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import java.io.IOException;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p067e.p170j.p171a.p172a.p179m0.Extractor;
import p067e.p170j.p171a.p172a.p179m0.ExtractorInput;
import p067e.p170j.p171a.p172a.p179m0.ExtractorOutput;
import p067e.p170j.p171a.p172a.p179m0.PositionHolder;
import p067e.p170j.p171a.p172a.p179m0.SeekMap;
import p067e.p170j.p171a.p172a.p179m0.TrackOutput;
import p067e.p170j.p171a.p172a.p205s0.p213s.WebvttParserUtil;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;
import p067e.p170j.p171a.p172a.p219w0.TimestampAdjuster;

/* renamed from: e.j.a.a.r0.k0.p */
/* loaded from: classes.dex */
public final class WebvttExtractor implements Extractor {

    /* renamed from: g */
    public static final Pattern f15414g = Pattern.compile("LOCAL:([^,]+)");

    /* renamed from: h */
    public static final Pattern f15415h = Pattern.compile("MPEGTS:(\\d+)");

    /* renamed from: a */
    public final String f15416a;

    /* renamed from: b */
    public final TimestampAdjuster f15417b;

    /* renamed from: d */
    public ExtractorOutput f15419d;

    /* renamed from: f */
    public int f15421f;

    /* renamed from: c */
    public final ParsableByteArray f15418c = new ParsableByteArray();

    /* renamed from: e */
    public byte[] f15420e = new byte[1024];

    public WebvttExtractor(String str, TimestampAdjuster f0Var) {
        this.f15416a = str;
        this.f15417b = f0Var;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public boolean mo7235a(ExtractorInput hVar) throws IOException, InterruptedException {
        hVar.mo8291b(this.f15420e, 0, 6, false);
        this.f15418c.m6124a(this.f15420e, 6);
        if (WebvttParserUtil.m6690b(this.f15418c)) {
            return true;
        }
        hVar.mo8291b(this.f15420e, 6, 3, false);
        this.f15418c.m6124a(this.f15420e, 9);
        return WebvttParserUtil.m6690b(this.f15418c);
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    public void release() {
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public void mo7233a(ExtractorOutput iVar) {
        this.f15419d = iVar;
        iVar.mo7091a(new SeekMap.C4410b(-9223372036854775807L));
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public void mo7236a(long j, long j2) {
        throw new IllegalStateException();
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public int mo7234a(ExtractorInput hVar, PositionHolder nVar) throws IOException, InterruptedException {
        int a = (int) hVar.mo8298a();
        int i = this.f15421f;
        byte[] bArr = this.f15420e;
        if (i == bArr.length) {
            this.f15420e = Arrays.copyOf(bArr, ((a != -1 ? a : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.f15420e;
        int i2 = this.f15421f;
        int read = hVar.read(bArr2, i2, bArr2.length - i2);
        if (read != -1) {
            this.f15421f += read;
            if (a == -1 || this.f15421f != a) {
                return 0;
            }
        }
        m7238a();
        return -1;
    }

    /* renamed from: a */
    public final void m7238a() throws ParserException {
        ParsableByteArray vVar = new ParsableByteArray(this.f15420e);
        WebvttParserUtil.m6688c(vVar);
        long j = 0;
        long j2 = 0;
        while (true) {
            String k = vVar.m6108k();
            if (TextUtils.isEmpty(k)) {
                Matcher a = WebvttParserUtil.m6692a(vVar);
                if (a == null) {
                    m7237a(0L);
                    return;
                }
                long b = WebvttParserUtil.m6689b(a.group(1));
                long b2 = this.f15417b.m6322b(TimestampAdjuster.m6316e((j + b) - j2));
                TrackOutput a2 = m7237a(b2 - b);
                this.f15418c.m6124a(this.f15420e, this.f15421f);
                a2.mo7421a(this.f15418c, this.f15421f);
                a2.mo7426a(b2, 1, this.f15421f, 0, null);
                return;
            } else if (k.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher = f15414g.matcher(k);
                if (matcher.find()) {
                    Matcher matcher2 = f15415h.matcher(k);
                    if (matcher2.find()) {
                        j2 = WebvttParserUtil.m6689b(matcher.group(1));
                        j = TimestampAdjuster.m6318d(Long.parseLong(matcher2.group(1)));
                    } else {
                        throw new ParserException("X-TIMESTAMP-MAP doesn't contain media timestamp: " + k);
                    }
                } else {
                    throw new ParserException("X-TIMESTAMP-MAP doesn't contain local timestamp: " + k);
                }
            }
        }
    }

    /* renamed from: a */
    public final TrackOutput m7237a(long j) {
        TrackOutput a = this.f15419d.mo7098a(0, 3);
        a.mo7242a(Format.m19259a((String) null, "text/vtt", (String) null, -1, 0, this.f15416a, (DrmInitData) null, j));
        this.f15419d.mo7100a();
        return a;
    }
}
