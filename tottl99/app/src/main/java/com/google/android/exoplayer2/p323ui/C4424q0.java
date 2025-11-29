package com.google.android.exoplayer2.p323ui;

import android.text.Html;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import p063c.p118i.p119a.p120a.p154n2.p158q.C2338a;
import p063c.p118i.p119a.p120a.p154n2.p158q.C2339b;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p182b.p184b.AbstractC2724s;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.ui.q0 */
/* loaded from: classes.dex */
public final class C4424q0 {

    /* renamed from: a */
    private static final Pattern f17129a = Pattern.compile("(&#13;)?&#10;");

    /* renamed from: com.google.android.exoplayer2.ui.q0$b */
    /* loaded from: classes.dex */
    public static class C4426b {

        /* renamed from: a */
        public final String f17130a;

        /* renamed from: b */
        public final Map<String, String> f17131b;

        private C4426b(String str, Map<String, String> map) {
            this.f17130a = str;
            this.f17131b = map;
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.q0$c */
    /* loaded from: classes.dex */
    public static final class C4427c {

        /* renamed from: a */
        private static final Comparator<C4427c> f17132a = C4399e.f16919a;

        /* renamed from: b */
        private static final Comparator<C4427c> f17133b = C4401f.f16922a;

        /* renamed from: c */
        public final int f17134c;

        /* renamed from: d */
        public final int f17135d;

        /* renamed from: e */
        public final String f17136e;

        /* renamed from: f */
        public final String f17137f;

        private C4427c(int i, int i2, String str, String str2) {
            this.f17134c = i;
            this.f17135d = i2;
            this.f17136e = str;
            this.f17137f = str2;
        }

        /* renamed from: c */
        public static /* synthetic */ int m19314c(C4427c c4427c, C4427c c4427c2) {
            int compare = Integer.compare(c4427c2.f17135d, c4427c.f17135d);
            if (compare != 0) {
                return compare;
            }
            int compareTo = c4427c.f17136e.compareTo(c4427c2.f17136e);
            return compareTo != 0 ? compareTo : c4427c.f17137f.compareTo(c4427c2.f17137f);
        }

        /* renamed from: d */
        public static /* synthetic */ int m19315d(C4427c c4427c, C4427c c4427c2) {
            int compare = Integer.compare(c4427c2.f17134c, c4427c.f17134c);
            if (compare != 0) {
                return compare;
            }
            int compareTo = c4427c2.f17136e.compareTo(c4427c.f17136e);
            return compareTo != 0 ? compareTo : c4427c2.f17137f.compareTo(c4427c.f17137f);
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.q0$d */
    /* loaded from: classes.dex */
    public static final class C4428d {

        /* renamed from: a */
        private final List<C4427c> f17138a = new ArrayList();

        /* renamed from: b */
        private final List<C4427c> f17139b = new ArrayList();
    }

    /* renamed from: a */
    public static C4426b m19306a(CharSequence charSequence, float f) {
        if (charSequence == null) {
            return new C4426b("", AbstractC2724s.m13365j());
        }
        if (!(charSequence instanceof Spanned)) {
            return new C4426b(m19307b(charSequence), AbstractC2724s.m13365j());
        }
        Spanned spanned = (Spanned) charSequence;
        HashSet<Integer> hashSet = new HashSet();
        int i = 0;
        for (BackgroundColorSpan backgroundColorSpan : (BackgroundColorSpan[]) spanned.getSpans(0, spanned.length(), BackgroundColorSpan.class)) {
            hashSet.add(Integer.valueOf(backgroundColorSpan.getBackgroundColor()));
        }
        HashMap hashMap = new HashMap();
        for (Integer num : hashSet) {
            int intValue = num.intValue();
            StringBuilder sb = new StringBuilder(14);
            sb.append("bg_");
            sb.append(intValue);
            hashMap.put(C4398d0.m19304a(sb.toString()), C2458p0.m11898C("background-color:%s;", C4398d0.m19305b(intValue)));
        }
        SparseArray<C4428d> m19308c = m19308c(spanned, f);
        StringBuilder sb2 = new StringBuilder(spanned.length());
        int i2 = 0;
        while (i < m19308c.size()) {
            int keyAt = m19308c.keyAt(i);
            sb2.append(m19307b(spanned.subSequence(i2, keyAt)));
            C4428d c4428d = m19308c.get(keyAt);
            Collections.sort(c4428d.f17139b, C4427c.f17133b);
            for (C4427c c4427c : c4428d.f17139b) {
                sb2.append(c4427c.f17137f);
            }
            Collections.sort(c4428d.f17138a, C4427c.f17132a);
            for (C4427c c4427c2 : c4428d.f17138a) {
                sb2.append(c4427c2.f17136e);
            }
            i++;
            i2 = keyAt;
        }
        sb2.append(m19307b(spanned.subSequence(i2, spanned.length())));
        return new C4426b(sb2.toString(), hashMap);
    }

    /* renamed from: b */
    private static String m19307b(CharSequence charSequence) {
        return f17129a.matcher(Html.escapeHtml(charSequence)).replaceAll("<br>");
    }

    /* renamed from: c */
    private static SparseArray<C4428d> m19308c(Spanned spanned, float f) {
        Object[] spans;
        SparseArray<C4428d> sparseArray = new SparseArray<>();
        for (Object obj : spanned.getSpans(0, spanned.length(), Object.class)) {
            String m19310e = m19310e(obj, f);
            String m19309d = m19309d(obj);
            int spanStart = spanned.getSpanStart(obj);
            int spanEnd = spanned.getSpanEnd(obj);
            if (m19310e != null) {
                C2427f.m11766e(m19309d);
                C4427c c4427c = new C4427c(spanStart, spanEnd, m19310e, m19309d);
                m19311f(sparseArray, spanStart).f17138a.add(c4427c);
                m19311f(sparseArray, spanEnd).f17139b.add(c4427c);
            }
        }
        return sparseArray;
    }

    /* renamed from: d */
    private static String m19309d(Object obj) {
        if ((obj instanceof StrikethroughSpan) || (obj instanceof ForegroundColorSpan) || (obj instanceof BackgroundColorSpan) || (obj instanceof C2338a) || (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan)) {
            return "</span>";
        }
        if (obj instanceof TypefaceSpan) {
            if (((TypefaceSpan) obj).getFamily() == null) {
                return null;
            }
            return "</span>";
        }
        if (obj instanceof StyleSpan) {
            int style = ((StyleSpan) obj).getStyle();
            if (style == 1) {
                return "</b>";
            }
            if (style == 2) {
                return "</i>";
            }
            if (style == 3) {
                return "</i></b>";
            }
        } else if (obj instanceof C2339b) {
            String m19307b = m19307b(((C2339b) obj).f10029a);
            StringBuilder sb = new StringBuilder(String.valueOf(m19307b).length() + 16);
            sb.append("<rt>");
            sb.append(m19307b);
            sb.append("</rt></ruby>");
            return sb.toString();
        } else if (obj instanceof UnderlineSpan) {
            return "</u>";
        }
        return null;
    }

    /* renamed from: e */
    private static String m19310e(Object obj, float f) {
        if (obj instanceof StrikethroughSpan) {
            return "<span style='text-decoration:line-through;'>";
        }
        if (obj instanceof ForegroundColorSpan) {
            return C2458p0.m11898C("<span style='color:%s;'>", C4398d0.m19305b(((ForegroundColorSpan) obj).getForegroundColor()));
        }
        if (obj instanceof BackgroundColorSpan) {
            return C2458p0.m11898C("<span class='bg_%s'>", Integer.valueOf(((BackgroundColorSpan) obj).getBackgroundColor()));
        }
        if (obj instanceof C2338a) {
            return "<span style='text-combine-upright:all;'>";
        }
        if (obj instanceof AbsoluteSizeSpan) {
            AbsoluteSizeSpan absoluteSizeSpan = (AbsoluteSizeSpan) obj;
            boolean dip = absoluteSizeSpan.getDip();
            float size = absoluteSizeSpan.getSize();
            if (!dip) {
                size /= f;
            }
            return C2458p0.m11898C("<span style='font-size:%.2fpx;'>", Float.valueOf(size));
        } else if (obj instanceof RelativeSizeSpan) {
            return C2458p0.m11898C("<span style='font-size:%.2f%%;'>", Float.valueOf(((RelativeSizeSpan) obj).getSizeChange() * 100.0f));
        } else {
            if (obj instanceof TypefaceSpan) {
                String family = ((TypefaceSpan) obj).getFamily();
                if (family == null) {
                    return null;
                }
                return C2458p0.m11898C("<span style='font-family:\"%s\";'>", family);
            } else if (obj instanceof StyleSpan) {
                int style = ((StyleSpan) obj).getStyle();
                if (style == 1) {
                    return "<b>";
                }
                if (style == 2) {
                    return "<i>";
                }
                if (style == 3) {
                    return "<b><i>";
                }
                return null;
            } else if (!(obj instanceof C2339b)) {
                if (!(obj instanceof UnderlineSpan)) {
                    return null;
                }
                return "<u>";
            } else {
                int i = ((C2339b) obj).f10030b;
                if (i == -1) {
                    return "<ruby style='ruby-position:unset;'>";
                }
                if (i == 1) {
                    return "<ruby style='ruby-position:over;'>";
                }
                if (i == 2) {
                    return "<ruby style='ruby-position:under;'>";
                }
                return null;
            }
        }
    }

    /* renamed from: f */
    private static C4428d m19311f(SparseArray<C4428d> sparseArray, int i) {
        C4428d c4428d = sparseArray.get(i);
        if (c4428d == null) {
            C4428d c4428d2 = new C4428d();
            sparseArray.put(i, c4428d2);
            return c4428d2;
        }
        return c4428d;
    }
}
