package p063c.p120j.p121a.p122a.p156n2.p164u;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.util.List;
import p063c.p120j.p121a.p122a.p156n2.AbstractC2341d;
import p063c.p120j.p121a.p122a.p156n2.AbstractC2343f;
import p063c.p120j.p121a.p122a.p156n2.C2338c;
import p063c.p120j.p121a.p122a.p156n2.C2345h;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;
import p063c.p120j.p184b.p185a.C2665c;

/* renamed from: c.j.a.a.n2.u.a */
/* loaded from: classes.dex */
public final class C2401a extends AbstractC2341d {

    /* renamed from: o */
    private final C2461b0 f10159o = new C2461b0();

    /* renamed from: p */
    private final boolean f10160p;

    /* renamed from: q */
    private final int f10161q;

    /* renamed from: r */
    private final int f10162r;

    /* renamed from: s */
    private final String f10163s;

    /* renamed from: t */
    private final float f10164t;

    /* renamed from: u */
    private final int f10165u;

    public C2401a(List<byte[]> list) {
        super("Tx3gDecoder");
        String str = "sans-serif";
        boolean z = true;
        if (list.size() != 1 || (list.get(0).length != 48 && list.get(0).length != 53)) {
            this.f10161q = 0;
            this.f10162r = -1;
            this.f10163s = str;
            this.f10160p = false;
            this.f10164t = 0.85f;
            this.f10165u = -1;
            return;
        }
        byte[] bArr = list.get(0);
        this.f10161q = bArr[24];
        this.f10162r = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.f10163s = "Serif".equals(C2500p0.m18454E(bArr, 43, bArr.length - 43)) ? "serif" : str;
        int i = bArr[25] * 20;
        this.f10165u = i;
        z = (bArr[0] & 32) == 0 ? false : z;
        this.f10160p = z;
        if (z) {
            this.f10164t = C2500p0.m18380p(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i, 0.0f, 0.95f);
        } else {
            this.f10164t = 0.85f;
        }
    }

    /* renamed from: B */
    private void m18887B(C2461b0 c2461b0, SpannableStringBuilder spannableStringBuilder) {
        int i;
        m18886C(c2461b0.m18614a() >= 12);
        int m18622J = c2461b0.m18622J();
        int m18622J2 = c2461b0.m18622J();
        c2461b0.m18615Q(2);
        int m18628D = c2461b0.m18628D();
        c2461b0.m18615Q(1);
        int m18601n = c2461b0.m18601n();
        if (m18622J2 > spannableStringBuilder.length()) {
            int length = spannableStringBuilder.length();
            StringBuilder sb = new StringBuilder(68);
            sb.append("Truncating styl end (");
            sb.append(m18622J2);
            sb.append(") to cueText.length() (");
            sb.append(length);
            sb.append(").");
            C2509u.m18303h("Tx3gDecoder", sb.toString());
            i = spannableStringBuilder.length();
        } else {
            i = m18622J2;
        }
        if (m18622J < i) {
            int i2 = i;
            m18884E(spannableStringBuilder, m18628D, this.f10161q, m18622J, i2, 0);
            m18885D(spannableStringBuilder, m18601n, this.f10162r, m18622J, i2, 0);
            return;
        }
        StringBuilder sb2 = new StringBuilder(60);
        sb2.append("Ignoring styl with start (");
        sb2.append(m18622J);
        sb2.append(") >= end (");
        sb2.append(i);
        sb2.append(").");
        C2509u.m18303h("Tx3gDecoder", sb2.toString());
    }

    /* renamed from: C */
    private static void m18886C(boolean z) {
        if (z) {
            return;
        }
        throw new C2345h("Unexpected subtitle format.");
    }

    /* renamed from: D */
    private static void m18885D(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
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
    private static void m18884E(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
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
    private static void m18883F(SpannableStringBuilder spannableStringBuilder, String str, int i, int i2) {
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), i, i2, 16711713);
        }
    }

    /* renamed from: G */
    private static String m18882G(C2461b0 c2461b0) {
        char m18608g;
        m18886C(c2461b0.m18614a() >= 2);
        int m18622J = c2461b0.m18622J();
        if (m18622J == 0) {
            return "";
        }
        return c2461b0.m18630B(m18622J, (c2461b0.m18614a() < 2 || !((m18608g = c2461b0.m18608g()) == 65279 || m18608g == 65534)) ? C2665c.f12016c : C2665c.f12019f);
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2341d
    /* renamed from: y */
    protected AbstractC2343f mo18802y(byte[] bArr, int i, boolean z) {
        this.f10159o.m18618N(bArr, i);
        String m18882G = m18882G(this.f10159o);
        if (m18882G.isEmpty()) {
            return C2402b.f10166a;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(m18882G);
        m18884E(spannableStringBuilder, this.f10161q, 0, 0, spannableStringBuilder.length(), 16711680);
        m18885D(spannableStringBuilder, this.f10162r, -1, 0, spannableStringBuilder.length(), 16711680);
        m18883F(spannableStringBuilder, this.f10163s, 0, spannableStringBuilder.length());
        float f = this.f10164t;
        while (this.f10159o.m18614a() >= 8) {
            int m18610e = this.f10159o.m18610e();
            int m18601n = this.f10159o.m18601n();
            int m18601n2 = this.f10159o.m18601n();
            boolean z2 = true;
            if (m18601n2 == 1937013100) {
                if (this.f10159o.m18614a() < 2) {
                    z2 = false;
                }
                m18886C(z2);
                int m18622J = this.f10159o.m18622J();
                for (int i2 = 0; i2 < m18622J; i2++) {
                    m18887B(this.f10159o, spannableStringBuilder);
                }
            } else if (m18601n2 == 1952608120 && this.f10160p) {
                if (this.f10159o.m18614a() < 2) {
                    z2 = false;
                }
                m18886C(z2);
                f = C2500p0.m18380p(this.f10159o.m18622J() / this.f10165u, 0.0f, 0.95f);
            }
            this.f10159o.m18616P(m18610e + m18601n);
        }
        return new C2402b(new C2338c.C2340b().m19136m(spannableStringBuilder).m19141h(f, 0).m19140i(0).m19148a());
    }
}
