package p067e.p170j.p171a.p172a.p205s0.p213s;

import android.text.TextUtils;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import java.util.ArrayList;
import java.util.List;
import p067e.p170j.p171a.p172a.p205s0.SimpleSubtitleDecoder;
import p067e.p170j.p171a.p172a.p205s0.p213s.WebvttCue;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.s0.s.g */
/* loaded from: classes.dex */
public final class WebvttDecoder extends SimpleSubtitleDecoder {

    /* renamed from: n */
    public final WebvttCueParser f16044n = new WebvttCueParser();

    /* renamed from: o */
    public final ParsableByteArray f16045o = new ParsableByteArray();

    /* renamed from: p */
    public final WebvttCue.C4597b f16046p = new WebvttCue.C4597b();

    /* renamed from: q */
    public final CssParser f16047q = new CssParser();

    /* renamed from: r */
    public final List<WebvttCssStyle> f16048r = new ArrayList();

    public WebvttDecoder() {
        super("WebvttDecoder");
    }

    /* renamed from: b */
    public static void m6693b(ParsableByteArray vVar) {
        do {
        } while (!TextUtils.isEmpty(vVar.m6108k()));
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.SimpleSubtitleDecoder
    /* renamed from: a */
    public WebvttSubtitle mo6694a(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        this.f16045o.m6124a(bArr, i);
        this.f16046p.m6716c();
        this.f16048r.clear();
        try {
            WebvttParserUtil.m6688c(this.f16045o);
            do {
            } while (!TextUtils.isEmpty(this.f16045o.m6108k()));
            ArrayList arrayList = new ArrayList();
            while (true) {
                int a = m6695a(this.f16045o);
                if (a == 0) {
                    return new WebvttSubtitle(arrayList);
                }
                if (a == 1) {
                    m6693b(this.f16045o);
                } else if (a == 2) {
                    if (arrayList.isEmpty()) {
                        this.f16045o.m6108k();
                        WebvttCssStyle a2 = this.f16047q.m6764a(this.f16045o);
                        if (a2 != null) {
                            this.f16048r.add(a2);
                        }
                    } else {
                        throw new SubtitleDecoderException("A style block was found after the first cue.");
                    }
                } else if (a == 3 && this.f16044n.m6712a(this.f16045o, this.f16046p, this.f16048r)) {
                    arrayList.add(this.f16046p.m6726a());
                    this.f16046p.m6716c();
                }
            }
        } catch (ParserException e) {
            throw new SubtitleDecoderException(e);
        }
    }

    /* renamed from: a */
    public static int m6695a(ParsableByteArray vVar) {
        int i = -1;
        int i2 = 0;
        while (i == -1) {
            i2 = vVar.m6120c();
            String k = vVar.m6108k();
            if (k == null) {
                i = 0;
            } else if ("STYLE".equals(k)) {
                i = 2;
            } else {
                i = k.startsWith("NOTE") ? 1 : 3;
            }
        }
        vVar.m6115e(i2);
        return i;
    }
}
