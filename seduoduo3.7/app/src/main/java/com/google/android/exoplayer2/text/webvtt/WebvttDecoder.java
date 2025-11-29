package com.google.android.exoplayer2.text.webvtt;

import android.text.TextUtils;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class WebvttDecoder extends SimpleSubtitleDecoder {

    /* renamed from: o */
    public final ParsableByteArray f18412o = new ParsableByteArray();

    /* renamed from: p */
    public final CssParser f18413p = new CssParser();

    public WebvttDecoder() {
        super("WebvttDecoder");
    }

    /* renamed from: b */
    public static void m26622b(ParsableByteArray parsableByteArray) {
        do {
        } while (!TextUtils.isEmpty(parsableByteArray.m25492l()));
    }

    @Override // com.google.android.exoplayer2.text.SimpleSubtitleDecoder
    /* renamed from: a */
    public Subtitle mo26623a(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        WebvttCueInfo a;
        this.f18412o.m25510a(bArr, i);
        ArrayList arrayList = new ArrayList();
        try {
            WebvttParserUtil.m26617c(this.f18412o);
            do {
            } while (!TextUtils.isEmpty(this.f18412o.m25492l()));
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int a2 = m26624a(this.f18412o);
                if (a2 == 0) {
                    return new WebvttSubtitle(arrayList2);
                }
                if (a2 == 1) {
                    m26622b(this.f18412o);
                } else if (a2 == 2) {
                    if (arrayList2.isEmpty()) {
                        this.f18412o.m25492l();
                        arrayList.addAll(this.f18413p.m26694c(this.f18412o));
                    } else {
                        throw new SubtitleDecoderException("A style block was found after the first cue.");
                    }
                } else if (a2 == 3 && (a = WebvttCueParser.m26657a(this.f18412o, arrayList)) != null) {
                    arrayList2.add(a);
                }
            }
        } catch (ParserException e) {
            throw new SubtitleDecoderException(e);
        }
    }

    /* renamed from: a */
    public static int m26624a(ParsableByteArray parsableByteArray) {
        int i = -1;
        int i2 = 0;
        while (i == -1) {
            i2 = parsableByteArray.m25504d();
            String l = parsableByteArray.m25492l();
            if (l == null) {
                i = 0;
            } else if ("STYLE".equals(l)) {
                i = 2;
            } else {
                i = l.startsWith("NOTE") ? 1 : 3;
            }
        }
        parsableByteArray.m25499f(i2);
        return i;
    }
}
