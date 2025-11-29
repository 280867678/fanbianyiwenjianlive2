package com.google.android.exoplayer2.p322ui;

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
import p063c.p118i.p119a.p120a.p154n2.p158q.C2356a;
import p063c.p118i.p119a.p120a.p154n2.p158q.C2357b;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p182b.p184b.AbstractC2742s;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.ui.q0 */
/* loaded from: classes.dex */
public final class C4446q0 {

    /* renamed from: a */
    private static final Pattern f17142a = Pattern.compile("(&#13;)?&#10;");

    /* renamed from: com.google.android.exoplayer2.ui.q0$b */
    /* loaded from: classes.dex */
    public static class C4448b {

        /* renamed from: a */
        public final String f17143a;

        /* renamed from: b */
        public final Map<String, String> f17144b;

        private C4448b(String str, Map<String, String> map) {
            this.f17143a = str;
            this.f17144b = map;
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.q0$c */
    /* loaded from: classes.dex */
    public static final class C4449c {

        /* renamed from: a */
        private static final Comparator<C4449c> f17145a = C4421e.f16932a;

        /* renamed from: b */
        private static final Comparator<C4449c> f17146b = C4423f.f16935a;

        /* renamed from: c */
        public final int f17147c;

        /* renamed from: d */
        public final int f17148d;

        /* renamed from: e */
        public final String f17149e;

        /* renamed from: f */
        public final String f17150f;

        private C4449c(int i, int i2, String str, String str2) {
            this.f17147c = i;
            this.f17148d = i2;
            this.f17149e = str;
            this.f17150f = str2;
        }

        /* renamed from: c */
        public static /* synthetic */ int m11354c(C4449c c4449c, C4449c c4449c2) {
            int compare = Integer.compare(c4449c2.f17148d, c4449c.f17148d);
            if (compare != 0) {
                return compare;
            }
            int compareTo = c4449c.f17149e.compareTo(c4449c2.f17149e);
            return compareTo != 0 ? compareTo : c4449c.f17150f.compareTo(c4449c2.f17150f);
        }

        /* renamed from: d */
        public static /* synthetic */ int m11353d(C4449c c4449c, C4449c c4449c2) {
            int compare = Integer.compare(c4449c2.f17147c, c4449c.f17147c);
            if (compare != 0) {
                return compare;
            }
            int compareTo = c4449c2.f17149e.compareTo(c4449c.f17149e);
            return compareTo != 0 ? compareTo : c4449c2.f17150f.compareTo(c4449c.f17150f);
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.q0$d */
    /* loaded from: classes.dex */
    public static final class C4450d {

        /* renamed from: a */
        private final List<C4449c> f17151a = new ArrayList();

        /* renamed from: b */
        private final List<C4449c> f17152b = new ArrayList();
    }

    /* renamed from: a */
    public static C4448b m11362a(CharSequence charSequence, float f) {
        if (charSequence == null) {
            return new C4448b("", AbstractC2742s.m16169j());
        }
        if (!(charSequence instanceof Spanned)) {
            return new C4448b(m11361b(charSequence), AbstractC2742s.m16169j());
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
            hashMap.put(C4420d0.m11364a(sb.toString()), C2476p0.m17451C("background-color:%s;", C4420d0.m11363b(intValue)));
        }
        SparseArray<C4450d> m11360c = m11360c(spanned, f);
        StringBuilder sb2 = new StringBuilder(spanned.length());
        int i2 = 0;
        while (i < m11360c.size()) {
            int keyAt = m11360c.keyAt(i);
            sb2.append(m11361b(spanned.subSequence(i2, keyAt)));
            C4450d c4450d = m11360c.get(keyAt);
            Collections.sort(c4450d.f17152b, C4449c.f17146b);
            for (C4449c c4449c : c4450d.f17152b) {
                sb2.append(c4449c.f17150f);
            }
            Collections.sort(c4450d.f17151a, C4449c.f17145a);
            for (C4449c c4449c2 : c4450d.f17151a) {
                sb2.append(c4449c2.f17149e);
            }
            i++;
            i2 = keyAt;
        }
        sb2.append(m11361b(spanned.subSequence(i2, spanned.length())));
        return new C4448b(sb2.toString(), hashMap);
    }

    /* renamed from: b */
    private static String m11361b(CharSequence charSequence) {
        return f17142a.matcher(Html.escapeHtml(charSequence)).replaceAll("<br>");
    }

    /* renamed from: c */
    private static SparseArray<C4450d> m11360c(Spanned spanned, float f) {
        Object[] spans;
        SparseArray<C4450d> sparseArray = new SparseArray<>();
        for (Object obj : spanned.getSpans(0, spanned.length(), Object.class)) {
            String m11358e = m11358e(obj, f);
            String m11359d = m11359d(obj);
            int spanStart = spanned.getSpanStart(obj);
            int spanEnd = spanned.getSpanEnd(obj);
            if (m11358e != null) {
                C2445f.m17560e(m11359d);
                C4449c c4449c = new C4449c(spanStart, spanEnd, m11358e, m11359d);
                m11357f(sparseArray, spanStart).f17151a.add(c4449c);
                m11357f(sparseArray, spanEnd).f17152b.add(c4449c);
            }
        }
        return sparseArray;
    }

    /* renamed from: d */
    private static String m11359d(Object obj) {
        if ((obj instanceof StrikethroughSpan) || (obj instanceof ForegroundColorSpan) || (obj instanceof BackgroundColorSpan) || (obj instanceof C2356a) || (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan)) {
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
        } else if (obj instanceof C2357b) {
            String m11361b = m11361b(((C2357b) obj).f10035a);
            StringBuilder sb = new StringBuilder(String.valueOf(m11361b).length() + 16);
            sb.append("<rt>");
            sb.append(m11361b);
            sb.append("</rt></ruby>");
            return sb.toString();
        } else if (obj instanceof UnderlineSpan) {
            return "</u>";
        }
        return null;
    }

    /* renamed from: e */
    private static String m11358e(Object obj, float f) {
        if (obj instanceof StrikethroughSpan) {
            return "<span style='text-decoration:line-through;'>";
        }
        if (obj instanceof ForegroundColorSpan) {
            return C2476p0.m17451C("<span style='color:%s;'>", C4420d0.m11363b(((ForegroundColorSpan) obj).getForegroundColor()));
        }
        if (obj instanceof BackgroundColorSpan) {
            return C2476p0.m17451C("<span class='bg_%s'>", Integer.valueOf(((BackgroundColorSpan) obj).getBackgroundColor()));
        }
        if (obj instanceof C2356a) {
            return "<span style='text-combine-upright:all;'>";
        }
        if (obj instanceof AbsoluteSizeSpan) {
            AbsoluteSizeSpan absoluteSizeSpan = (AbsoluteSizeSpan) obj;
            boolean dip = absoluteSizeSpan.getDip();
            float size = absoluteSizeSpan.getSize();
            if (!dip) {
                size /= f;
            }
            return C2476p0.m17451C("<span style='font-size:%.2fpx;'>", Float.valueOf(size));
        } else if (obj instanceof RelativeSizeSpan) {
            return C2476p0.m17451C("<span style='font-size:%.2f%%;'>", Float.valueOf(((RelativeSizeSpan) obj).getSizeChange() * 100.0f));
        } else {
            if (obj instanceof TypefaceSpan) {
                String family = ((TypefaceSpan) obj).getFamily();
                if (family == null) {
                    return null;
                }
                return C2476p0.m17451C("<span style='font-family:\"%s\";'>", family);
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
            } else if (!(obj instanceof C2357b)) {
                if (!(obj instanceof UnderlineSpan)) {
                    return null;
                }
                return "<u>";
            } else {
                int i = ((C2357b) obj).f10036b;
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
    private static C4450d m11357f(SparseArray<C4450d> sparseArray, int i) {
        C4450d c4450d = sparseArray.get(i);
        if (c4450d == null) {
            C4450d c4450d2 = new C4450d();
            sparseArray.put(i, c4450d2);
            return c4450d2;
        }
        return c4450d;
    }
}
