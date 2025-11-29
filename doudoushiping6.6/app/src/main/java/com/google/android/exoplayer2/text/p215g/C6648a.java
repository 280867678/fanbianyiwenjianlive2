package com.google.android.exoplayer2.text.p215g;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.text.AbstractC6625c;
import com.google.android.exoplayer2.text.AbstractC6632e;
import com.google.android.exoplayer2.text.C6610b;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6836r;
import com.one.cucumber.entity.event.WatchPreEvent;
import java.nio.charset.Charset;
import java.util.List;
import org.eclipse.jetty.http.AbstractC20557o;

/* renamed from: com.google.android.exoplayer2.text.g.a */
/* loaded from: classes4.dex */
public final class C6648a extends AbstractC6625c {

    /* renamed from: a */
    private static final char f21579a = 65279;

    /* renamed from: b */
    private static final char f21580b = 65534;

    /* renamed from: c */
    private static final int f21581c = C6812ad.m47729h("styl");

    /* renamed from: d */
    private static final int f21582d = C6812ad.m47729h("tbox");

    /* renamed from: e */
    private static final String f21583e = "Serif";

    /* renamed from: f */
    private static final int f21584f = 8;

    /* renamed from: g */
    private static final int f21585g = 2;

    /* renamed from: h */
    private static final int f21586h = 2;

    /* renamed from: i */
    private static final int f21587i = 12;

    /* renamed from: j */
    private static final int f21588j = 1;

    /* renamed from: k */
    private static final int f21589k = 2;

    /* renamed from: l */
    private static final int f21590l = 4;

    /* renamed from: m */
    private static final int f21591m = 16711680;

    /* renamed from: n */
    private static final int f21592n = 0;

    /* renamed from: o */
    private static final int f21593o = 0;

    /* renamed from: p */
    private static final int f21594p = -1;

    /* renamed from: q */
    private static final String f21595q = "sans-serif";

    /* renamed from: r */
    private static final float f21596r = 0.85f;

    /* renamed from: s */
    private final C6836r f21597s = new C6836r();

    /* renamed from: t */
    private boolean f21598t;

    /* renamed from: u */
    private int f21599u;

    /* renamed from: v */
    private int f21600v;

    /* renamed from: w */
    private String f21601w;

    /* renamed from: x */
    private float f21602x;

    /* renamed from: y */
    private int f21603y;

    public C6648a(List<byte[]> list) {
        super("Tx3gDecoder");
        m48543a(list);
    }

    /* renamed from: a */
    private void m48543a(List<byte[]> list) {
        String str = "sans-serif";
        boolean z = false;
        if (list != null && list.size() == 1 && (list.get(0).length == 48 || list.get(0).length == 53)) {
            byte[] bArr = list.get(0);
            this.f21599u = bArr[24];
            this.f21600v = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
            if (f21583e.equals(C6812ad.m47766a(bArr, 43, bArr.length - 43))) {
                str = C6011c.f17784l;
            }
            this.f21601w = str;
            this.f21603y = bArr[25] * WatchPreEvent.NO_CHIOCE;
            if ((bArr[0] & AbstractC20557o.f63715b) != 0) {
                z = true;
            }
            this.f21598t = z;
            if (this.f21598t) {
                this.f21602x = ((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / this.f21603y;
                this.f21602x = C6812ad.m47800a(this.f21602x, 0.0f, 0.95f);
                return;
            }
            this.f21602x = f21596r;
            return;
        }
        this.f21599u = 0;
        this.f21600v = -1;
        this.f21601w = str;
        this.f21598t = false;
        this.f21602x = f21596r;
    }

    @Override // com.google.android.exoplayer2.text.AbstractC6625c
    /* renamed from: a */
    protected AbstractC6632e mo48463a(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        this.f21597s.m47601a(bArr, i);
        String a = m48545a(this.f21597s);
        if (a.isEmpty()) {
            return C6649b.f21604a;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a);
        m48547a(spannableStringBuilder, this.f21599u, 0, 0, spannableStringBuilder.length(), (int) f21591m);
        m48541b(spannableStringBuilder, this.f21600v, -1, 0, spannableStringBuilder.length(), f21591m);
        m48546a(spannableStringBuilder, this.f21601w, "sans-serif", 0, spannableStringBuilder.length(), (int) f21591m);
        float f = this.f21602x;
        while (this.f21597s.m47599b() >= 8) {
            int d = this.f21597s.m47595d();
            int s = this.f21597s.m47577s();
            int s2 = this.f21597s.m47577s();
            boolean z2 = true;
            if (s2 == f21581c) {
                if (this.f21597s.m47599b() < 2) {
                    z2 = false;
                }
                m48542a(z2);
                int i2 = this.f21597s.m47587i();
                for (int i3 = 0; i3 < i2; i3++) {
                    m48544a(this.f21597s, spannableStringBuilder);
                }
            } else if (s2 == f21582d && this.f21598t) {
                if (this.f21597s.m47599b() < 2) {
                    z2 = false;
                }
                m48542a(z2);
                f = C6812ad.m47800a(this.f21597s.m47587i() / this.f21603y, 0.0f, 0.95f);
            }
            this.f21597s.m47596c(d + s);
        }
        return new C6649b(new C6610b(spannableStringBuilder, null, f, 0, 0, Float.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE));
    }

    /* renamed from: a */
    private static String m48545a(C6836r rVar) throws SubtitleDecoderException {
        char g;
        m48542a(rVar.m47599b() >= 2);
        int i = rVar.m47587i();
        if (i == 0) {
            return "";
        }
        if (rVar.m47599b() < 2 || ((g = rVar.m47589g()) != 65279 && g != 65534)) {
            return rVar.m47604a(i, Charset.forName("UTF-8"));
        }
        return rVar.m47604a(i, Charset.forName("UTF-16"));
    }

    /* renamed from: a */
    private void m48544a(C6836r rVar, SpannableStringBuilder spannableStringBuilder) throws SubtitleDecoderException {
        m48542a(rVar.m47599b() >= 12);
        int i = rVar.m47587i();
        int i2 = rVar.m47587i();
        rVar.m47594d(2);
        int h = rVar.m47588h();
        rVar.m47594d(1);
        int s = rVar.m47577s();
        m48547a(spannableStringBuilder, h, this.f21599u, i, i2, 0);
        m48541b(spannableStringBuilder, s, this.f21600v, i, i2, 0);
    }

    /* renamed from: a */
    private static void m48547a(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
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
    private static void m48541b(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i >>> 8) | ((i & 255) << 24)), i3, i4, i5 | 33);
        }
    }

    /* renamed from: a */
    private static void m48546a(SpannableStringBuilder spannableStringBuilder, String str, String str2, int i, int i2, int i3) {
        if (str != str2) {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), i, i2, i3 | 33);
        }
    }

    /* renamed from: a */
    private static void m48542a(boolean z) throws SubtitleDecoderException {
        if (!z) {
            throw new SubtitleDecoderException("Unexpected subtitle format.");
        }
    }
}
