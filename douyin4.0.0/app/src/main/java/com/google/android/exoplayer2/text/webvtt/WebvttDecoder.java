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
    private static final int f19598a = -1;

    /* renamed from: b */
    private static final int f19599b = 0;

    /* renamed from: c */
    private static final int f19600c = 1;

    /* renamed from: d */
    private static final int f19601d = 2;

    /* renamed from: e */
    private static final int f19602e = 3;

    /* renamed from: f */
    private static final String f19603f = "NOTE";

    /* renamed from: g */
    private static final String f19604g = "STYLE";

    /* renamed from: h */
    private final WebvttCueParser f19605h = new WebvttCueParser();

    /* renamed from: i */
    private final ParsableByteArray f19606i = new ParsableByteArray();

    /* renamed from: j */
    private final WebvttCue.C2785a f19607j = new WebvttCue.C2785a();

    /* renamed from: k */
    private final CssParser f19608k = new CssParser();

    /* renamed from: l */
    private final List<WebvttCssStyle> f19609l = new ArrayList();

    public WebvttDecoder() {
        super("WebvttDecoder");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public WebvttSubtitle mo23613a(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        this.f19606i.m22780a(bArr, i);
        this.f19607j.m23645a();
        this.f19609l.clear();
        WebvttParserUtil.m23610a(this.f19606i);
        do {
        } while (!TextUtils.isEmpty(this.f19606i.m22787E()));
        ArrayList arrayList = new ArrayList();
        while (true) {
            int a = m23614a(this.f19606i);
            if (a == 0) {
                return new WebvttSubtitle(arrayList);
            }
            if (a == 1) {
                m23612b(this.f19606i);
            } else if (a == 2) {
                if (arrayList.isEmpty()) {
                    this.f19606i.m22787E();
                    WebvttCssStyle a2 = this.f19608k.m23660a(this.f19606i);
                    if (a2 != null) {
                        this.f19609l.add(a2);
                    }
                } else {
                    throw new SubtitleDecoderException("A style block was found after the first cue.");
                }
            } else if (a == 3 && this.f19605h.m23631a(this.f19606i, this.f19607j, this.f19609l)) {
                arrayList.add(this.f19607j.m23639b());
                this.f19607j.m23645a();
            }
        }
    }

    /* renamed from: a */
    private static int m23614a(ParsableByteArray qVar) {
        int i = -1;
        int i2 = 0;
        while (i == -1) {
            i2 = qVar.m22774d();
            String E = qVar.m22787E();
            if (E == null) {
                i = 0;
            } else if (f19604g.equals(E)) {
                i = 2;
            } else {
                i = f19603f.startsWith(E) ? 1 : 3;
            }
        }
        qVar.m22775c(i2);
        return i;
    }

    /* renamed from: b */
    private static void m23612b(ParsableByteArray qVar) {
        do {
        } while (!TextUtils.isEmpty(qVar.m22787E()));
    }
}
