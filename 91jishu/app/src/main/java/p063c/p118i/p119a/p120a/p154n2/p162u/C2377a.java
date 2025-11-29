package p063c.p118i.p119a.p120a.p154n2.p162u;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.util.List;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2317d;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2319f;
import p063c.p118i.p119a.p120a.p154n2.C2314c;
import p063c.p118i.p119a.p120a.p154n2.C2321h;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;
import p063c.p118i.p182b.p183a.C2641c;

/* renamed from: c.i.a.a.n2.u.a */
/* loaded from: classes.dex */
public final class C2377a extends AbstractC2317d {

    /* renamed from: o */
    private final C2437b0 f10131o = new C2437b0();

    /* renamed from: p */
    private final boolean f10132p;

    /* renamed from: q */
    private final int f10133q;

    /* renamed from: r */
    private final int f10134r;

    /* renamed from: s */
    private final String f10135s;

    /* renamed from: t */
    private final float f10136t;

    /* renamed from: u */
    private final int f10137u;

    public C2377a(List<byte[]> list) {
        super("Tx3gDecoder");
        String str = "sans-serif";
        boolean z = true;
        if (list.size() != 1 || (list.get(0).length != 48 && list.get(0).length != 53)) {
            this.f10133q = 0;
            this.f10134r = -1;
            this.f10135s = str;
            this.f10132p = false;
            this.f10136t = 0.85f;
            this.f10137u = -1;
            return;
        }
        byte[] bArr = list.get(0);
        this.f10133q = bArr[24];
        this.f10134r = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.f10135s = "Serif".equals(C2476p0.m17447E(bArr, 43, bArr.length - 43)) ? "serif" : str;
        int i = bArr[25] * 20;
        this.f10137u = i;
        z = (bArr[0] & 32) == 0 ? false : z;
        this.f10132p = z;
        if (z) {
            this.f10136t = C2476p0.m17373p(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i, 0.0f, 0.95f);
        } else {
            this.f10136t = 0.85f;
        }
    }

    /* renamed from: B */
    private void m17880B(C2437b0 c2437b0, SpannableStringBuilder spannableStringBuilder) {
        int i;
        m17879C(c2437b0.m17607a() >= 12);
        int m17615J = c2437b0.m17615J();
        int m17615J2 = c2437b0.m17615J();
        c2437b0.m17608Q(2);
        int m17621D = c2437b0.m17621D();
        c2437b0.m17608Q(1);
        int m17594n = c2437b0.m17594n();
        if (m17615J2 > spannableStringBuilder.length()) {
            int length = spannableStringBuilder.length();
            StringBuilder sb = new StringBuilder(68);
            sb.append("Truncating styl end (");
            sb.append(m17615J2);
            sb.append(") to cueText.length() (");
            sb.append(length);
            sb.append(").");
            C2485u.m17296h("Tx3gDecoder", sb.toString());
            i = spannableStringBuilder.length();
        } else {
            i = m17615J2;
        }
        if (m17615J < i) {
            int i2 = i;
            m17877E(spannableStringBuilder, m17621D, this.f10133q, m17615J, i2, 0);
            m17878D(spannableStringBuilder, m17594n, this.f10134r, m17615J, i2, 0);
            return;
        }
        StringBuilder sb2 = new StringBuilder(60);
        sb2.append("Ignoring styl with start (");
        sb2.append(m17615J);
        sb2.append(") >= end (");
        sb2.append(i);
        sb2.append(").");
        C2485u.m17296h("Tx3gDecoder", sb2.toString());
    }

    /* renamed from: C */
    private static void m17879C(boolean z) {
        if (z) {
            return;
        }
        throw new C2321h("Unexpected subtitle format.");
    }

    /* renamed from: D */
    private static void m17878D(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i >>> 8) | ((i & 255) << 24)), i3, i4, i5 | 33);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m17877E(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        StyleSpan styleSpan;
        if (i != i2) {
            int i6 = i5 | 33;
            boolean z = true;
            boolean z2 = (i & 1) != 0;
            boolean z3 = (i & 2) != 0;
            if (!z2) {
                if (z3) {
                    styleSpan = new StyleSpan(2);
                }
                if ((i & 4) == 0) {
                    z = false;
                }
                if (z) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, i6);
                }
                if (z || z2 || z3) {
                    return;
                }
                spannableStringBuilder.setSpan(new StyleSpan(0), i3, i4, i6);
                return;
            }
            styleSpan = z3 ? new StyleSpan(3) : new StyleSpan(1);
            spannableStringBuilder.setSpan(styleSpan, i3, i4, i6);
            if ((i & 4) == 0) {
            }
            if (z) {
            }
            if (z) {
            }
        }
    }

    /* renamed from: F */
    private static void m17876F(SpannableStringBuilder spannableStringBuilder, String str, int i, int i2) {
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), i, i2, 16711713);
        }
    }

    /* renamed from: G */
    private static String m17875G(C2437b0 c2437b0) {
        char m17601g;
        m17879C(c2437b0.m17607a() >= 2);
        int m17615J = c2437b0.m17615J();
        if (m17615J == 0) {
            return "";
        }
        return c2437b0.m17623B(m17615J, (c2437b0.m17607a() < 2 || !((m17601g = c2437b0.m17601g()) == 65279 || m17601g == 65534)) ? C2641c.f11988c : C2641c.f11991f);
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2317d
    /* renamed from: y */
    protected AbstractC2319f mo17795y(byte[] bArr, int i, boolean z) {
        this.f10131o.m17611N(bArr, i);
        String m17875G = m17875G(this.f10131o);
        if (m17875G.isEmpty()) {
            return C2378b.f10138a;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(m17875G);
        m17877E(spannableStringBuilder, this.f10133q, 0, 0, spannableStringBuilder.length(), 16711680);
        m17878D(spannableStringBuilder, this.f10134r, -1, 0, spannableStringBuilder.length(), 16711680);
        m17876F(spannableStringBuilder, this.f10135s, 0, spannableStringBuilder.length());
        float f = this.f10136t;
        while (this.f10131o.m17607a() >= 8) {
            int m17603e = this.f10131o.m17603e();
            int m17594n = this.f10131o.m17594n();
            int m17594n2 = this.f10131o.m17594n();
            boolean z2 = true;
            if (m17594n2 == 1937013100) {
                if (this.f10131o.m17607a() < 2) {
                    z2 = false;
                }
                m17879C(z2);
                int m17615J = this.f10131o.m17615J();
                for (int i2 = 0; i2 < m17615J; i2++) {
                    m17880B(this.f10131o, spannableStringBuilder);
                }
            } else if (m17594n2 == 1952608120 && this.f10132p) {
                if (this.f10131o.m17607a() < 2) {
                    z2 = false;
                }
                m17879C(z2);
                f = C2476p0.m17373p(this.f10131o.m17615J() / this.f10137u, 0.0f, 0.95f);
            }
            this.f10131o.m17609P(m17603e + m17594n);
        }
        return new C2378b(new C2314c.C2316b().m18129m(spannableStringBuilder).m18134h(f, 0).m18133i(0).m18141a());
    }
}
