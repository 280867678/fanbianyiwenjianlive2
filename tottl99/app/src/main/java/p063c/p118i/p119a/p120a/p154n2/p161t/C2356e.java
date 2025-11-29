package p063c.p118i.p119a.p120a.p154n2.p161t;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayDeque;
import java.util.Map;
import p063c.p118i.p119a.p120a.p154n2.p158q.C2338a;
import p063c.p118i.p119a.p120a.p154n2.p158q.C2339b;
import p063c.p118i.p119a.p120a.p154n2.p158q.C2340c;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.n2.t.e */
/* loaded from: classes.dex */
public final class C2356e {
    /* renamed from: a */
    public static void m11351a(Spannable spannable, int i, int i2, C2357f c2357f, C2354c c2354c, Map<String, C2357f> map) {
        C2354c m11355e;
        Object c2339b;
        Object absoluteSizeSpan;
        int i3 = -1;
        if (c2357f.mo8665j() != -1) {
            spannable.setSpan(new StyleSpan(c2357f.mo8665j()), i, i2, 33);
        }
        if (c2357f.mo8670p()) {
            spannable.setSpan(new StrikethroughSpan(), i, i2, 33);
        }
        if (c2357f.mo8671q()) {
            spannable.setSpan(new UnderlineSpan(), i, i2, 33);
        }
        if (c2357f.mo8669n()) {
            C2340c.m11282a(spannable, new ForegroundColorSpan(c2357f.mo8658c()), i, i2, 33);
        }
        if (c2357f.mo8668m()) {
            C2340c.m11282a(spannable, new BackgroundColorSpan(c2357f.mo8657b()), i, i2, 33);
        }
        if (c2357f.mo8659d() != null) {
            C2340c.m11282a(spannable, new TypefaceSpan(c2357f.mo8659d()), i, i2, 33);
        }
        int mo8664i = c2357f.mo8664i();
        if (mo8664i == 2) {
            C2354c m11354d = m11354d(c2354c, map);
            if (m11354d != null && (m11355e = m11355e(m11354d, map)) != null) {
                if (m11355e.mo8646g() != 1 || m11355e.mo8645f(0).f10082b == null) {
                    C2467u.m12052f("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                } else {
                    String str = (String) C2458p0.m11962i(m11355e.mo8645f(0).f10082b);
                    C2357f c2357f2 = m11354d.f10086f;
                    if (c2357f2 != null) {
                        i3 = c2357f2.mo8663h();
                    }
                    c2339b = new C2339b(str, i3);
                    spannable.setSpan(c2339b, i, i2, 33);
                }
            }
        } else if (mo8664i == 3 || mo8664i == 4) {
            c2339b = new C2349a();
            spannable.setSpan(c2339b, i, i2, 33);
        }
        if (c2357f.mo8667l()) {
            C2340c.m11282a(spannable, new C2338a(), i, i2, 33);
        }
        int mo8661f = c2357f.mo8661f();
        if (mo8661f == 1) {
            absoluteSizeSpan = new AbsoluteSizeSpan((int) c2357f.mo8660e(), true);
        } else if (mo8661f == 2) {
            absoluteSizeSpan = new RelativeSizeSpan(c2357f.mo8660e());
        } else if (mo8661f != 3) {
            return;
        } else {
            absoluteSizeSpan = new RelativeSizeSpan(c2357f.mo8660e() / 100.0f);
        }
        C2340c.m11282a(spannable, absoluteSizeSpan, i, i2, 33);
    }

    /* renamed from: b */
    public static String m11352b(String str) {
        return str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " ");
    }

    /* renamed from: c */
    public static void m11353c(SpannableStringBuilder spannableStringBuilder) {
        int length = spannableStringBuilder.length() - 1;
        while (length >= 0 && spannableStringBuilder.charAt(length) == ' ') {
            length--;
        }
        if (length < 0 || spannableStringBuilder.charAt(length) == '\n') {
            return;
        }
        spannableStringBuilder.append('\n');
    }

    /* renamed from: d */
    private static C2354c m11354d(C2354c c2354c, Map<String, C2357f> map) {
        while (c2354c != null) {
            C2357f m11356f = m11356f(c2354c.f10086f, c2354c.mo8649l(), map);
            if (m11356f != null && m11356f.mo8664i() == 1) {
                return c2354c;
            }
            c2354c = c2354c.f10090j;
        }
        return null;
    }

    /* renamed from: e */
    private static C2354c m11355e(C2354c c2354c, Map<String, C2357f> map) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(c2354c);
        while (!arrayDeque.isEmpty()) {
            C2354c c2354c2 = (C2354c) arrayDeque.pop();
            C2357f m11356f = m11356f(c2354c2.f10086f, c2354c2.mo8649l(), map);
            if (m11356f != null && m11356f.mo8664i() == 3) {
                return c2354c2;
            }
            for (int mo8646g = c2354c2.mo8646g() - 1; mo8646g >= 0; mo8646g--) {
                arrayDeque.push(c2354c2.mo8645f(mo8646g));
            }
        }
        return null;
    }

    /* renamed from: f */
    public static C2357f m11356f(C2357f c2357f, String[] strArr, Map<String, C2357f> map) {
        int i = 0;
        if (c2357f == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                C2357f c2357f2 = new C2357f();
                int length = strArr.length;
                while (i < length) {
                    c2357f2.mo8656a(map.get(strArr[i]));
                    i++;
                }
                return c2357f2;
            }
        } else if (strArr != null && strArr.length == 1) {
            return c2357f.mo8656a(map.get(strArr[0]));
        } else {
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    c2357f.mo8656a(map.get(strArr[i]));
                    i++;
                }
            }
        }
        return c2357f;
    }
}
