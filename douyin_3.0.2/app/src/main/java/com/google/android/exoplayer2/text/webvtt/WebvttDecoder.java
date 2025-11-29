package com.google.android.exoplayer2.text.webvtt;

import android.text.TextUtils;
import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.text.webvtt.WebvttCue;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.text.webvtt.f */
/* loaded from: classes.dex */
public final class WebvttDecoder extends SimpleSubtitleDecoder {

    /* renamed from: a */
    private static final int f17572a = -1;

    /* renamed from: b */
    private static final int f17573b = 0;

    /* renamed from: c */
    private static final int f17574c = 1;

    /* renamed from: d */
    private static final int f17575d = 2;

    /* renamed from: e */
    private static final int f17576e = 3;

    /* renamed from: f */
    private static final String f17577f = "NOTE";

    /* renamed from: g */
    private static final String f17578g = "STYLE";

    /* renamed from: h */
    private final WebvttCueParser f17579h = new WebvttCueParser();

    /* renamed from: i */
    private final ParsableByteArray f17580i = new ParsableByteArray();

    /* renamed from: j */
    private final WebvttCue.C2423a f17581j = new WebvttCue.C2423a();

    /* renamed from: k */
    private final CssParser f17582k = new CssParser();

    /* renamed from: l */
    private final List<WebvttCssStyle> f17583l = new ArrayList();

    public WebvttDecoder() {
        super("WebvttDecoder");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public WebvttSubtitle mo21028a(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        this.f17580i.m20195a(bArr, i);
        this.f17581j.m21060a();
        this.f17583l.clear();
        WebvttParserUtil.m21025a(this.f17580i);
        do {
        } while (!TextUtils.isEmpty(this.f17580i.m20202E()));
        ArrayList arrayList = new ArrayList();
        while (true) {
            int a = m21029a(this.f17580i);
            if (a == 0) {
                return new WebvttSubtitle(arrayList);
            }
            if (a == 1) {
                m21027b(this.f17580i);
            } else if (a == 2) {
                if (arrayList.isEmpty()) {
                    this.f17580i.m20202E();
                    WebvttCssStyle a2 = this.f17582k.m21075a(this.f17580i);
                    if (a2 != null) {
                        this.f17583l.add(a2);
                    }
                } else {
                    throw new SubtitleDecoderException("A style block was found after the first cue.");
                }
            } else if (a == 3 && this.f17579h.m21046a(this.f17580i, this.f17581j, this.f17583l)) {
                arrayList.add(this.f17581j.m21054b());
                this.f17581j.m21060a();
            }
        }
    }

    /* renamed from: a */
    private static int m21029a(ParsableByteArray qVar) {
        int i = -1;
        int i2 = 0;
        while (i == -1) {
            i2 = qVar.m20189d();
            String E = qVar.m20202E();
            if (E == null) {
                i = 0;
            } else if (f17578g.equals(E)) {
                i = 2;
            } else {
                i = f17577f.startsWith(E) ? 1 : 3;
            }
        }
        qVar.m20190c(i2);
        return i;
    }

    /* renamed from: b */
    private static void m21027b(ParsableByteArray qVar) {
        do {
        } while (!TextUtils.isEmpty(qVar.m20202E()));
    }
}
