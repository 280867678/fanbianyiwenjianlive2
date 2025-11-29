package p063c.p120j.p121a.p122a.p156n2.p163t;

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
import p063c.p120j.p121a.p122a.p156n2.p160q.C2380a;
import p063c.p120j.p121a.p122a.p156n2.p160q.C2381b;
import p063c.p120j.p121a.p122a.p156n2.p160q.C2382c;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.a.a.n2.t.e */
/* loaded from: classes.dex */
public final class C2398e {
    /* renamed from: a */
    public static void m18924a(Spannable spannable, int i, int i2, C2399f c2399f, C2396c c2396c, Map<String, C2399f> map) {
        C2396c m18920e;
        Object c2381b;
        Object absoluteSizeSpan;
        int i3 = -1;
        if (c2399f.m18904j() != -1) {
            spannable.setSpan(new StyleSpan(c2399f.m18904j()), i, i2, 33);
        }
        if (c2399f.m18898p()) {
            spannable.setSpan(new StrikethroughSpan(), i, i2, 33);
        }
        if (c2399f.m18897q()) {
            spannable.setSpan(new UnderlineSpan(), i, i2, 33);
        }
        if (c2399f.m18900n()) {
            C2382c.m18982a(spannable, new ForegroundColorSpan(c2399f.m18911c()), i, i2, 33);
        }
        if (c2399f.m18901m()) {
            C2382c.m18982a(spannable, new BackgroundColorSpan(c2399f.m18912b()), i, i2, 33);
        }
        if (c2399f.m18910d() != null) {
            C2382c.m18982a(spannable, new TypefaceSpan(c2399f.m18910d()), i, i2, 33);
        }
        int m18905i = c2399f.m18905i();
        if (m18905i == 2) {
            C2396c m18921d = m18921d(c2396c, map);
            if (m18921d != null && (m18920e = m18920e(m18921d, map)) != null) {
                if (m18920e.m18934g() != 1 || m18920e.m18935f(0).f10116b == null) {
                    C2509u.m18305f("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                } else {
                    String str = (String) C2500p0.m18394i(m18920e.m18935f(0).f10116b);
                    C2399f c2399f2 = m18921d.f10120f;
                    if (c2399f2 != null) {
                        i3 = c2399f2.m18906h();
                    }
                    c2381b = new C2381b(str, i3);
                    spannable.setSpan(c2381b, i, i2, 33);
                }
            }
        } else if (m18905i == 3 || m18905i == 4) {
            c2381b = new C2391a();
            spannable.setSpan(c2381b, i, i2, 33);
        }
        if (c2399f.m18902l()) {
            C2382c.m18982a(spannable, new C2380a(), i, i2, 33);
        }
        int m18908f = c2399f.m18908f();
        if (m18908f == 1) {
            absoluteSizeSpan = new AbsoluteSizeSpan((int) c2399f.m18909e(), true);
        } else if (m18908f == 2) {
            absoluteSizeSpan = new RelativeSizeSpan(c2399f.m18909e());
        } else if (m18908f != 3) {
            return;
        } else {
            absoluteSizeSpan = new RelativeSizeSpan(c2399f.m18909e() / 100.0f);
        }
        C2382c.m18982a(spannable, absoluteSizeSpan, i, i2, 33);
    }

    /* renamed from: b */
    public static String m18923b(String str) {
        return str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " ");
    }

    /* renamed from: c */
    public static void m18922c(SpannableStringBuilder spannableStringBuilder) {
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
    private static C2396c m18921d(C2396c c2396c, Map<String, C2399f> map) {
        while (c2396c != null) {
            C2399f m18919f = m18919f(c2396c.f10120f, c2396c.m18929l(), map);
            if (m18919f != null && m18919f.m18905i() == 1) {
                return c2396c;
            }
            c2396c = c2396c.f10124j;
        }
        return null;
    }

    /* renamed from: e */
    private static C2396c m18920e(C2396c c2396c, Map<String, C2399f> map) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(c2396c);
        while (!arrayDeque.isEmpty()) {
            C2396c c2396c2 = (C2396c) arrayDeque.pop();
            C2399f m18919f = m18919f(c2396c2.f10120f, c2396c2.m18929l(), map);
            if (m18919f != null && m18919f.m18905i() == 3) {
                return c2396c2;
            }
            for (int m18934g = c2396c2.m18934g() - 1; m18934g >= 0; m18934g--) {
                arrayDeque.push(c2396c2.m18935f(m18934g));
            }
        }
        return null;
    }

    /* renamed from: f */
    public static C2399f m18919f(C2399f c2399f, String[] strArr, Map<String, C2399f> map) {
        int i = 0;
        if (c2399f == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                C2399f c2399f2 = new C2399f();
                int length = strArr.length;
                while (i < length) {
                    c2399f2.m18913a(map.get(strArr[i]));
                    i++;
                }
                return c2399f2;
            }
        } else if (strArr != null && strArr.length == 1) {
            return c2399f.m18913a(map.get(strArr[0]));
        } else {
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    c2399f.m18913a(map.get(strArr[i]));
                    i++;
                }
            }
        }
        return c2399f;
    }
}
