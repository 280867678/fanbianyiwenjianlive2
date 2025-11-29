package p063c.p118i.p119a.p120a.p154n2.p162u;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.util.List;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2299d;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2301f;
import p063c.p118i.p119a.p120a.p154n2.C2296c;
import p063c.p118i.p119a.p120a.p154n2.C2303h;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;
import p063c.p118i.p182b.p183a.C2623c;

/* renamed from: c.i.a.a.n2.u.a */
/* loaded from: classes.dex */
public final class C2359a extends AbstractC2299d {

    /* renamed from: o */
    private final C2419b0 f10125o = new C2419b0();

    /* renamed from: p */
    private final boolean f10126p;

    /* renamed from: q */
    private final int f10127q;

    /* renamed from: r */
    private final int f10128r;

    /* renamed from: s */
    private final String f10129s;

    /* renamed from: t */
    private final float f10130t;

    /* renamed from: u */
    private final int f10131u;

    public C2359a(List<byte[]> list) {
        super("Tx3gDecoder");
        String str = "sans-serif";
        boolean z = true;
        if (list.size() != 1 || (list.get(0).length != 48 && list.get(0).length != 53)) {
            this.f10127q = 0;
            this.f10128r = -1;
            this.f10129s = str;
            this.f10126p = false;
            this.f10130t = 0.85f;
            this.f10131u = -1;
            return;
        }
        byte[] bArr = list.get(0);
        this.f10127q = bArr[24];
        this.f10128r = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.f10129s = "Serif".equals(C2458p0.m11902E(bArr, 43, bArr.length - 43)) ? "serif" : str;
        int i = bArr[25] * 20;
        this.f10131u = i;
        z = (bArr[0] & 32) == 0 ? false : z;
        this.f10126p = z;
        if (z) {
            this.f10130t = C2458p0.m11976p(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i, 0.0f, 0.95f);
        } else {
            this.f10130t = 0.85f;
        }
    }

    /* renamed from: B */
    private void m11392B(C2419b0 c2419b0, SpannableStringBuilder spannableStringBuilder) {
        int i;
        m11393C(c2419b0.mo8867a() >= 12);
        int mo8859J = c2419b0.mo8859J();
        int mo8859J2 = c2419b0.mo8859J();
        c2419b0.mo8866Q(2);
        int mo8853D = c2419b0.mo8853D();
        c2419b0.mo8866Q(1);
        int mo8880n = c2419b0.mo8880n();
        if (mo8859J2 > spannableStringBuilder.length()) {
            int length = spannableStringBuilder.length();
            StringBuilder sb = new StringBuilder(68);
            sb.append("Truncating styl end (");
            sb.append(mo8859J2);
            sb.append(") to cueText.length() (");
            sb.append(length);
            sb.append(").");
            C2467u.m12054h("Tx3gDecoder", sb.toString());
            i = spannableStringBuilder.length();
        } else {
            i = mo8859J2;
        }
        if (mo8859J < i) {
            int i2 = i;
            m11395E(spannableStringBuilder, mo8853D, this.f10127q, mo8859J, i2, 0);
            m11394D(spannableStringBuilder, mo8880n, this.f10128r, mo8859J, i2, 0);
            return;
        }
        StringBuilder sb2 = new StringBuilder(60);
        sb2.append("Ignoring styl with start (");
        sb2.append(mo8859J);
        sb2.append(") >= end (");
        sb2.append(i);
        sb2.append(").");
        C2467u.m12054h("Tx3gDecoder", sb2.toString());
    }

    /* renamed from: C */
    private static void m11393C(boolean z) {
        if (z) {
            return;
        }
        throw new C2303h("Unexpected subtitle format.");
    }

    /* renamed from: D */
    private static void m11394D(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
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
    private static void m11395E(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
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
    private static void m11396F(SpannableStringBuilder spannableStringBuilder, String str, int i, int i2) {
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), i, i2, 16711713);
        }
    }

    /* renamed from: G */
    private static String m11397G(C2419b0 c2419b0) {
        char mo8873g;
        m11393C(c2419b0.mo8867a() >= 2);
        int mo8859J = c2419b0.mo8859J();
        if (mo8859J == 0) {
            return "";
        }
        return c2419b0.mo8851B(mo8859J, (c2419b0.mo8867a() < 2 || !((mo8873g = c2419b0.mo8873g()) == 65279 || mo8873g == 65534)) ? C2623c.f11982c : C2623c.f11985f);
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2299d
    /* renamed from: y */
    protected AbstractC2301f mo8591y(byte[] bArr, int i, boolean z) {
        this.f10125o.mo8863N(bArr, i);
        String m11397G = m11397G(this.f10125o);
        if (m11397G.isEmpty()) {
            return C2360b.f10132a;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(m11397G);
        m11395E(spannableStringBuilder, this.f10127q, 0, 0, spannableStringBuilder.length(), 16711680);
        m11394D(spannableStringBuilder, this.f10128r, -1, 0, spannableStringBuilder.length(), 16711680);
        m11396F(spannableStringBuilder, this.f10129s, 0, spannableStringBuilder.length());
        float f = this.f10130t;
        while (this.f10125o.mo8867a() >= 8) {
            int mo8871e = this.f10125o.mo8871e();
            int mo8880n = this.f10125o.mo8880n();
            int mo8880n2 = this.f10125o.mo8880n();
            boolean z2 = true;
            if (mo8880n2 == 1937013100) {
                if (this.f10125o.mo8867a() < 2) {
                    z2 = false;
                }
                m11393C(z2);
                int mo8859J = this.f10125o.mo8859J();
                for (int i2 = 0; i2 < mo8859J; i2++) {
                    m11392B(this.f10125o, spannableStringBuilder);
                }
            } else if (mo8880n2 == 1952608120 && this.f10126p) {
                if (this.f10125o.mo8867a() < 2) {
                    z2 = false;
                }
                m11393C(z2);
                f = C2458p0.m11976p(this.f10125o.mo8859J() / this.f10131u, 0.0f, 0.95f);
            }
            this.f10125o.mo8865P(mo8871e + mo8880n);
        }
        return new C2360b(new C2296c.C2298b().mo8582m(spannableStringBuilder).mo8577h(f, 0).mo8578i(0).mo8570a());
    }
}
