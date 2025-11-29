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
import p063c.p118i.p119a.p120a.p154n2.p158q.C2356a;
import p063c.p118i.p119a.p120a.p154n2.p158q.C2357b;
import p063c.p118i.p119a.p120a.p154n2.p158q.C2358c;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;

/* renamed from: c.i.a.a.n2.t.e */
/* loaded from: classes.dex */
public final class C2374e {
    /* renamed from: a */
    public static void m17917a(Spannable spannable, int i, int i2, C2375f c2375f, C2372c c2372c, Map<String, C2375f> map) {
        C2372c m17913e;
        Object c2357b;
        Object absoluteSizeSpan;
        int i3 = -1;
        if (c2375f.m17897j() != -1) {
            spannable.setSpan(new StyleSpan(c2375f.m17897j()), i, i2, 33);
        }
        if (c2375f.m17891p()) {
            spannable.setSpan(new StrikethroughSpan(), i, i2, 33);
        }
        if (c2375f.m17890q()) {
            spannable.setSpan(new UnderlineSpan(), i, i2, 33);
        }
        if (c2375f.m17893n()) {
            C2358c.m17975a(spannable, new ForegroundColorSpan(c2375f.m17904c()), i, i2, 33);
        }
        if (c2375f.m17894m()) {
            C2358c.m17975a(spannable, new BackgroundColorSpan(c2375f.m17905b()), i, i2, 33);
        }
        if (c2375f.m17903d() != null) {
            C2358c.m17975a(spannable, new TypefaceSpan(c2375f.m17903d()), i, i2, 33);
        }
        int m17898i = c2375f.m17898i();
        if (m17898i == 2) {
            C2372c m17914d = m17914d(c2372c, map);
            if (m17914d != null && (m17913e = m17913e(m17914d, map)) != null) {
                if (m17913e.m17927g() != 1 || m17913e.m17928f(0).f10088b == null) {
                    C2485u.m17298f("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                } else {
                    String str = (String) C2476p0.m17387i(m17913e.m17928f(0).f10088b);
                    C2375f c2375f2 = m17914d.f10092f;
                    if (c2375f2 != null) {
                        i3 = c2375f2.m17899h();
                    }
                    c2357b = new C2357b(str, i3);
                    spannable.setSpan(c2357b, i, i2, 33);
                }
            }
        } else if (m17898i == 3 || m17898i == 4) {
            c2357b = new C2367a();
            spannable.setSpan(c2357b, i, i2, 33);
        }
        if (c2375f.m17895l()) {
            C2358c.m17975a(spannable, new C2356a(), i, i2, 33);
        }
        int m17901f = c2375f.m17901f();
        if (m17901f == 1) {
            absoluteSizeSpan = new AbsoluteSizeSpan((int) c2375f.m17902e(), true);
        } else if (m17901f == 2) {
            absoluteSizeSpan = new RelativeSizeSpan(c2375f.m17902e());
        } else if (m17901f != 3) {
            return;
        } else {
            absoluteSizeSpan = new RelativeSizeSpan(c2375f.m17902e() / 100.0f);
        }
        C2358c.m17975a(spannable, absoluteSizeSpan, i, i2, 33);
    }

    /* renamed from: b */
    public static String m17916b(String str) {
        return str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " ");
    }

    /* renamed from: c */
    public static void m17915c(SpannableStringBuilder spannableStringBuilder) {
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
    private static C2372c m17914d(C2372c c2372c, Map<String, C2375f> map) {
        while (c2372c != null) {
            C2375f m17912f = m17912f(c2372c.f10092f, c2372c.m17922l(), map);
            if (m17912f != null && m17912f.m17898i() == 1) {
                return c2372c;
            }
            c2372c = c2372c.f10096j;
        }
        return null;
    }

    /* renamed from: e */
    private static C2372c m17913e(C2372c c2372c, Map<String, C2375f> map) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(c2372c);
        while (!arrayDeque.isEmpty()) {
            C2372c c2372c2 = (C2372c) arrayDeque.pop();
            C2375f m17912f = m17912f(c2372c2.f10092f, c2372c2.m17922l(), map);
            if (m17912f != null && m17912f.m17898i() == 3) {
                return c2372c2;
            }
            for (int m17927g = c2372c2.m17927g() - 1; m17927g >= 0; m17927g--) {
                arrayDeque.push(c2372c2.m17928f(m17927g));
            }
        }
        return null;
    }

    /* renamed from: f */
    public static C2375f m17912f(C2375f c2375f, String[] strArr, Map<String, C2375f> map) {
        int i = 0;
        if (c2375f == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                C2375f c2375f2 = new C2375f();
                int length = strArr.length;
                while (i < length) {
                    c2375f2.m17906a(map.get(strArr[i]));
                    i++;
                }
                return c2375f2;
            }
        } else if (strArr != null && strArr.length == 1) {
            return c2375f.m17906a(map.get(strArr[0]));
        } else {
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    c2375f.m17906a(map.get(strArr[i]));
                    i++;
                }
            }
        }
        return c2375f;
    }
}
