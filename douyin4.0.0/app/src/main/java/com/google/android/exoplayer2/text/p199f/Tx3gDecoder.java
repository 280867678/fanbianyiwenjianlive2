package com.google.android.exoplayer2.text.p199f;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.nio.charset.Charset;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.text.f.a */
/* loaded from: classes.dex */
public final class Tx3gDecoder extends SimpleSubtitleDecoder {

    /* renamed from: a */
    private static final char f19356a = 65279;

    /* renamed from: b */
    private static final char f19357b = 65534;

    /* renamed from: c */
    private static final int f19358c = C2855ab.m22906h("styl");

    /* renamed from: d */
    private static final int f19359d = C2855ab.m22906h("tbox");

    /* renamed from: e */
    private static final String f19360e = "Serif";

    /* renamed from: f */
    private static final int f19361f = 8;

    /* renamed from: g */
    private static final int f19362g = 2;

    /* renamed from: h */
    private static final int f19363h = 2;

    /* renamed from: i */
    private static final int f19364i = 12;

    /* renamed from: j */
    private static final int f19365j = 1;

    /* renamed from: k */
    private static final int f19366k = 2;

    /* renamed from: l */
    private static final int f19367l = 4;

    /* renamed from: m */
    private static final int f19368m = 16711680;

    /* renamed from: n */
    private static final int f19369n = 0;

    /* renamed from: o */
    private static final int f19370o = 0;

    /* renamed from: p */
    private static final int f19371p = -1;

    /* renamed from: q */
    private static final String f19372q = "sans-serif";

    /* renamed from: r */
    private static final float f19373r = 0.85f;

    /* renamed from: s */
    private final ParsableByteArray f19374s = new ParsableByteArray();

    /* renamed from: t */
    private boolean f19375t;

    /* renamed from: u */
    private int f19376u;

    /* renamed from: v */
    private int f19377v;

    /* renamed from: w */
    private String f19378w;

    /* renamed from: x */
    private float f19379x;

    /* renamed from: y */
    private int f19380y;

    public Tx3gDecoder(List<byte[]> list) {
        super("Tx3gDecoder");
        m23764a(list);
    }

    /* renamed from: a */
    private void m23764a(List<byte[]> list) {
        boolean z = false;
        if (list != null && list.size() == 1 && (list.get(0).length == 48 || list.get(0).length == 53)) {
            byte[] bArr = list.get(0);
            this.f19376u = bArr[24];
            this.f19377v = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
            this.f19378w = f19360e.equals(C2855ab.m22943a(bArr, 43, bArr.length - 43)) ? C2423C.f15178l : "sans-serif";
            this.f19380y = bArr[25] * 20;
            if ((bArr[0] & 32) != 0) {
                z = true;
            }
            this.f19375t = z;
            if (this.f19375t) {
                this.f19379x = ((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / this.f19380y;
                this.f19379x = C2855ab.m22977a(this.f19379x, 0.0f, 0.95f);
                return;
            }
            this.f19379x = f19373r;
            return;
        }
        this.f19376u = 0;
        this.f19377v = -1;
        this.f19378w = "sans-serif";
        this.f19375t = false;
        this.f19379x = f19373r;
    }

    @Override // com.google.android.exoplayer2.text.SimpleSubtitleDecoder
    /* renamed from: a */
    protected Subtitle mo23613a(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        this.f19374s.m22780a(bArr, i);
        String a = m23766a(this.f19374s);
        if (a.isEmpty()) {
            return Tx3gSubtitle.f19381a;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a);
        m23768a(spannableStringBuilder, this.f19376u, 0, 0, spannableStringBuilder.length(), (int) f19368m);
        m23762b(spannableStringBuilder, this.f19377v, -1, 0, spannableStringBuilder.length(), f19368m);
        m23767a(spannableStringBuilder, this.f19378w, "sans-serif", 0, spannableStringBuilder.length(), (int) f19368m);
        float f = this.f19379x;
        while (this.f19374s.m22778b() >= 8) {
            int d = this.f19374s.m22774d();
            int s = this.f19374s.m22756s();
            int s2 = this.f19374s.m22756s();
            boolean z2 = true;
            if (s2 == f19358c) {
                if (this.f19374s.m22778b() < 2) {
                    z2 = false;
                }
                m23763a(z2);
                int i2 = this.f19374s.m22766i();
                for (int i3 = 0; i3 < i2; i3++) {
                    m23765a(this.f19374s, spannableStringBuilder);
                }
            } else if (s2 == f19359d && this.f19375t) {
                if (this.f19374s.m22778b() < 2) {
                    z2 = false;
                }
                m23763a(z2);
                f = C2855ab.m22977a(this.f19374s.m22766i() / this.f19380y, 0.0f, 0.95f);
            }
            this.f19374s.m22775c(d + s);
        }
        return new Tx3gSubtitle(new Cue(spannableStringBuilder, null, f, 0, 0, Float.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE));
    }

    /* renamed from: a */
    private static String m23766a(ParsableByteArray qVar) throws SubtitleDecoderException {
        char g;
        m23763a(qVar.m22778b() >= 2);
        int i = qVar.m22766i();
        if (i == 0) {
            return "";
        }
        if (qVar.m22778b() < 2 || ((g = qVar.m22768g()) != 65279 && g != 65534)) {
            return qVar.m22783a(i, Charset.forName("UTF-8"));
        }
        return qVar.m22783a(i, Charset.forName(C2423C.f15177k));
    }

    /* renamed from: a */
    private void m23765a(ParsableByteArray qVar, SpannableStringBuilder spannableStringBuilder) throws SubtitleDecoderException {
        m23763a(qVar.m22778b() >= 12);
        int i = qVar.m22766i();
        int i2 = qVar.m22766i();
        qVar.m22773d(2);
        int h = qVar.m22767h();
        qVar.m22773d(1);
        int s = qVar.m22756s();
        m23768a(spannableStringBuilder, h, this.f19376u, i, i2, 0);
        m23762b(spannableStringBuilder, s, this.f19377v, i, i2, 0);
    }

    /* renamed from: a */
    private static void m23768a(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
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
    private static void m23762b(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i >>> 8) | ((i & 255) << 24)), i3, i4, i5 | 33);
        }
    }

    /* renamed from: a */
    private static void m23767a(SpannableStringBuilder spannableStringBuilder, String str, String str2, int i, int i2, int i3) {
        if (str != str2) {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), i, i2, i3 | 33);
        }
    }

    /* renamed from: a */
    private static void m23763a(boolean z) throws SubtitleDecoderException {
        if (!z) {
            throw new SubtitleDecoderException("Unexpected subtitle format.");
        }
    }
}
