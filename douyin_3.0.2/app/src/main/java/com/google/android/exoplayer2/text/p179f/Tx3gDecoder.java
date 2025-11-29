package com.google.android.exoplayer2.text.p179f;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.nio.charset.Charset;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.text.f.a */
/* loaded from: classes.dex */
public final class Tx3gDecoder extends SimpleSubtitleDecoder {

    /* renamed from: a */
    private static final char f17330a = 65279;

    /* renamed from: b */
    private static final char f17331b = 65534;

    /* renamed from: c */
    private static final int f17332c = C2493ab.m20321h("styl");

    /* renamed from: d */
    private static final int f17333d = C2493ab.m20321h("tbox");

    /* renamed from: e */
    private static final String f17334e = "Serif";

    /* renamed from: f */
    private static final int f17335f = 8;

    /* renamed from: g */
    private static final int f17336g = 2;

    /* renamed from: h */
    private static final int f17337h = 2;

    /* renamed from: i */
    private static final int f17338i = 12;

    /* renamed from: j */
    private static final int f17339j = 1;

    /* renamed from: k */
    private static final int f17340k = 2;

    /* renamed from: l */
    private static final int f17341l = 4;

    /* renamed from: m */
    private static final int f17342m = 16711680;

    /* renamed from: n */
    private static final int f17343n = 0;

    /* renamed from: o */
    private static final int f17344o = 0;

    /* renamed from: p */
    private static final int f17345p = -1;

    /* renamed from: q */
    private static final String f17346q = "sans-serif";

    /* renamed from: r */
    private static final float f17347r = 0.85f;

    /* renamed from: s */
    private final ParsableByteArray f17348s = new ParsableByteArray();

    /* renamed from: t */
    private boolean f17349t;

    /* renamed from: u */
    private int f17350u;

    /* renamed from: v */
    private int f17351v;

    /* renamed from: w */
    private String f17352w;

    /* renamed from: x */
    private float f17353x;

    /* renamed from: y */
    private int f17354y;

    public Tx3gDecoder(List<byte[]> list) {
        super("Tx3gDecoder");
        m21179a(list);
    }

    /* renamed from: a */
    private void m21179a(List<byte[]> list) {
        boolean z = false;
        if (list != null && list.size() == 1 && (list.get(0).length == 48 || list.get(0).length == 53)) {
            byte[] bArr = list.get(0);
            this.f17350u = bArr[24];
            this.f17351v = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
            this.f17352w = f17334e.equals(C2493ab.m20358a(bArr, 43, bArr.length - 43)) ? C2061C.f13152l : "sans-serif";
            this.f17354y = bArr[25] * 20;
            if ((bArr[0] & 32) != 0) {
                z = true;
            }
            this.f17349t = z;
            if (this.f17349t) {
                this.f17353x = ((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / this.f17354y;
                this.f17353x = C2493ab.m20392a(this.f17353x, 0.0f, 0.95f);
                return;
            }
            this.f17353x = f17347r;
            return;
        }
        this.f17350u = 0;
        this.f17351v = -1;
        this.f17352w = "sans-serif";
        this.f17349t = false;
        this.f17353x = f17347r;
    }

    @Override // com.google.android.exoplayer2.text.SimpleSubtitleDecoder
    /* renamed from: a */
    protected Subtitle mo21028a(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        this.f17348s.m20195a(bArr, i);
        String a = m21181a(this.f17348s);
        if (a.isEmpty()) {
            return Tx3gSubtitle.f17355a;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a);
        m21183a(spannableStringBuilder, this.f17350u, 0, 0, spannableStringBuilder.length(), (int) f17342m);
        m21177b(spannableStringBuilder, this.f17351v, -1, 0, spannableStringBuilder.length(), f17342m);
        m21182a(spannableStringBuilder, this.f17352w, "sans-serif", 0, spannableStringBuilder.length(), (int) f17342m);
        float f = this.f17353x;
        while (this.f17348s.m20193b() >= 8) {
            int d = this.f17348s.m20189d();
            int s = this.f17348s.m20171s();
            int s2 = this.f17348s.m20171s();
            boolean z2 = true;
            if (s2 == f17332c) {
                if (this.f17348s.m20193b() < 2) {
                    z2 = false;
                }
                m21178a(z2);
                int i2 = this.f17348s.m20181i();
                for (int i3 = 0; i3 < i2; i3++) {
                    m21180a(this.f17348s, spannableStringBuilder);
                }
            } else if (s2 == f17333d && this.f17349t) {
                if (this.f17348s.m20193b() < 2) {
                    z2 = false;
                }
                m21178a(z2);
                f = C2493ab.m20392a(this.f17348s.m20181i() / this.f17354y, 0.0f, 0.95f);
            }
            this.f17348s.m20190c(d + s);
        }
        return new Tx3gSubtitle(new Cue(spannableStringBuilder, null, f, 0, 0, Float.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE));
    }

    /* renamed from: a */
    private static String m21181a(ParsableByteArray qVar) throws SubtitleDecoderException {
        char g;
        m21178a(qVar.m20193b() >= 2);
        int i = qVar.m20181i();
        if (i == 0) {
            return "";
        }
        if (qVar.m20193b() < 2 || ((g = qVar.m20183g()) != 65279 && g != 65534)) {
            return qVar.m20198a(i, Charset.forName("UTF-8"));
        }
        return qVar.m20198a(i, Charset.forName(C2061C.f13151k));
    }

    /* renamed from: a */
    private void m21180a(ParsableByteArray qVar, SpannableStringBuilder spannableStringBuilder) throws SubtitleDecoderException {
        m21178a(qVar.m20193b() >= 12);
        int i = qVar.m20181i();
        int i2 = qVar.m20181i();
        qVar.m20188d(2);
        int h = qVar.m20182h();
        qVar.m20188d(1);
        int s = qVar.m20171s();
        m21183a(spannableStringBuilder, h, this.f17350u, i, i2, 0);
        m21177b(spannableStringBuilder, s, this.f17351v, i, i2, 0);
    }

    /* renamed from: a */
    private static void m21183a(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            int i6 = i5 | 33;
            boolean z = true;
            boolean z2 = (i & 1) != 0;
            boolean z3 = (i & 2) != 0;
            if (z2) {
                if (z3) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i3, i4, i6);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i3, i4, i6);
                }
            } else if (z3) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i3, i4, i6);
            }
            if ((i & 4) == 0) {
                z = false;
            }
            if (z) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, i6);
            }
            if (!z && !z2 && !z3) {
                spannableStringBuilder.setSpan(new StyleSpan(0), i3, i4, i6);
            }
        }
    }

    /* renamed from: b */
    private static void m21177b(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i >>> 8) | ((i & 255) << 24)), i3, i4, i5 | 33);
        }
    }

    /* renamed from: a */
    private static void m21182a(SpannableStringBuilder spannableStringBuilder, String str, String str2, int i, int i2, int i3) {
        if (str != str2) {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), i, i2, i3 | 33);
        }
    }

    /* renamed from: a */
    private static void m21178a(boolean z) throws SubtitleDecoderException {
        if (!z) {
            throw new SubtitleDecoderException("Unexpected subtitle format.");
        }
    }
}
