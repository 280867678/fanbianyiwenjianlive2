package com.google.android.exoplayer2.p327ui;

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
import p063c.p120j.p121a.p122a.p156n2.p160q.C2380a;
import p063c.p120j.p121a.p122a.p156n2.p160q.C2381b;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p184b.p186b.AbstractC2766s;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.ui.q0 */
/* loaded from: classes.dex */
public final class C4519q0 {

    /* renamed from: a */
    private static final Pattern f17315a = Pattern.compile("(&#13;)?&#10;");

    /* renamed from: com.google.android.exoplayer2.ui.q0$b */
    /* loaded from: classes.dex */
    public static class C4521b {

        /* renamed from: a */
        public final String f17316a;

        /* renamed from: b */
        public final Map<String, String> f17317b;

        private C4521b(String str, Map<String, String> map) {
            this.f17316a = str;
            this.f17317b = map;
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.q0$c */
    /* loaded from: classes.dex */
    public static final class C4522c {

        /* renamed from: a */
        private static final Comparator<C4522c> f17318a = C4494e.f17105a;

        /* renamed from: b */
        private static final Comparator<C4522c> f17319b = C4496f.f17108a;

        /* renamed from: c */
        public final int f17320c;

        /* renamed from: d */
        public final int f17321d;

        /* renamed from: e */
        public final String f17322e;

        /* renamed from: f */
        public final String f17323f;

        private C4522c(int i, int i2, String str, String str2) {
            this.f17320c = i;
            this.f17321d = i2;
            this.f17322e = str;
            this.f17323f = str2;
        }

        /* renamed from: c */
        public static /* synthetic */ int m12264c(C4522c c4522c, C4522c c4522c2) {
            int compare = Integer.compare(c4522c2.f17321d, c4522c.f17321d);
            if (compare != 0) {
                return compare;
            }
            int compareTo = c4522c.f17322e.compareTo(c4522c2.f17322e);
            return compareTo != 0 ? compareTo : c4522c.f17323f.compareTo(c4522c2.f17323f);
        }

        /* renamed from: d */
        public static /* synthetic */ int m12263d(C4522c c4522c, C4522c c4522c2) {
            int compare = Integer.compare(c4522c2.f17320c, c4522c.f17320c);
            if (compare != 0) {
                return compare;
            }
            int compareTo = c4522c2.f17322e.compareTo(c4522c.f17322e);
            return compareTo != 0 ? compareTo : c4522c2.f17323f.compareTo(c4522c.f17323f);
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.q0$d */
    /* loaded from: classes.dex */
    public static final class C4523d {

        /* renamed from: a */
        private final List<C4522c> f17324a = new ArrayList();

        /* renamed from: b */
        private final List<C4522c> f17325b = new ArrayList();
    }

    /* renamed from: a */
    public static C4521b m12272a(CharSequence charSequence, float f) {
        if (charSequence == null) {
            return new C4521b("", AbstractC2766s.m17176j());
        }
        if (!(charSequence instanceof Spanned)) {
            return new C4521b(m12271b(charSequence), AbstractC2766s.m17176j());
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
            hashMap.put(C4493d0.m12274a(sb.toString()), C2500p0.m18458C("background-color:%s;", C4493d0.m12273b(intValue)));
        }
        SparseArray<C4523d> m12270c = m12270c(spanned, f);
        StringBuilder sb2 = new StringBuilder(spanned.length());
        int i2 = 0;
        while (i < m12270c.size()) {
            int keyAt = m12270c.keyAt(i);
            sb2.append(m12271b(spanned.subSequence(i2, keyAt)));
            C4523d c4523d = m12270c.get(keyAt);
            Collections.sort(c4523d.f17325b, C4522c.f17319b);
            for (C4522c c4522c : c4523d.f17325b) {
                sb2.append(c4522c.f17323f);
            }
            Collections.sort(c4523d.f17324a, C4522c.f17318a);
            for (C4522c c4522c2 : c4523d.f17324a) {
                sb2.append(c4522c2.f17322e);
            }
            i++;
            i2 = keyAt;
        }
        sb2.append(m12271b(spanned.subSequence(i2, spanned.length())));
        return new C4521b(sb2.toString(), hashMap);
    }

    /* renamed from: b */
    private static String m12271b(CharSequence charSequence) {
        return f17315a.matcher(Html.escapeHtml(charSequence)).replaceAll("<br>");
    }

    /* renamed from: c */
    private static SparseArray<C4523d> m12270c(Spanned spanned, float f) {
        Object[] spans;
        SparseArray<C4523d> sparseArray = new SparseArray<>();
        for (Object obj : spanned.getSpans(0, spanned.length(), Object.class)) {
            String m12268e = m12268e(obj, f);
            String m12269d = m12269d(obj);
            int spanStart = spanned.getSpanStart(obj);
            int spanEnd = spanned.getSpanEnd(obj);
            if (m12268e != null) {
                C2469f.m18567e(m12269d);
                C4522c c4522c = new C4522c(spanStart, spanEnd, m12268e, m12269d);
                m12267f(sparseArray, spanStart).f17324a.add(c4522c);
                m12267f(sparseArray, spanEnd).f17325b.add(c4522c);
            }
        }
        return sparseArray;
    }

    /* renamed from: d */
    private static String m12269d(Object obj) {
        if ((obj instanceof StrikethroughSpan) || (obj instanceof ForegroundColorSpan) || (obj instanceof BackgroundColorSpan) || (obj instanceof C2380a) || (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan)) {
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
        } else if (obj instanceof C2381b) {
            String m12271b = m12271b(((C2381b) obj).f10063a);
            StringBuilder sb = new StringBuilder(String.valueOf(m12271b).length() + 16);
            sb.append("<rt>");
            sb.append(m12271b);
            sb.append("</rt></ruby>");
            return sb.toString();
        } else if (obj instanceof UnderlineSpan) {
            return "</u>";
        }
        return null;
    }

    /* renamed from: e */
    private static String m12268e(Object obj, float f) {
        if (obj instanceof StrikethroughSpan) {
            return "<span style='text-decoration:line-through;'>";
        }
        if (obj instanceof ForegroundColorSpan) {
            return C2500p0.m18458C("<span style='color:%s;'>", C4493d0.m12273b(((ForegroundColorSpan) obj).getForegroundColor()));
        }
        if (obj instanceof BackgroundColorSpan) {
            return C2500p0.m18458C("<span class='bg_%s'>", Integer.valueOf(((BackgroundColorSpan) obj).getBackgroundColor()));
        }
        if (obj instanceof C2380a) {
            return "<span style='text-combine-upright:all;'>";
        }
        if (obj instanceof AbsoluteSizeSpan) {
            AbsoluteSizeSpan absoluteSizeSpan = (AbsoluteSizeSpan) obj;
            boolean dip = absoluteSizeSpan.getDip();
            float size = absoluteSizeSpan.getSize();
            if (!dip) {
                size /= f;
            }
            return C2500p0.m18458C("<span style='font-size:%.2fpx;'>", Float.valueOf(size));
        } else if (obj instanceof RelativeSizeSpan) {
            return C2500p0.m18458C("<span style='font-size:%.2f%%;'>", Float.valueOf(((RelativeSizeSpan) obj).getSizeChange() * 100.0f));
        } else {
            if (obj instanceof TypefaceSpan) {
                String family = ((TypefaceSpan) obj).getFamily();
                if (family == null) {
                    return null;
                }
                return C2500p0.m18458C("<span style='font-family:\"%s\";'>", family);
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
            } else if (!(obj instanceof C2381b)) {
                if (!(obj instanceof UnderlineSpan)) {
                    return null;
                }
                return "<u>";
            } else {
                int i = ((C2381b) obj).f10064b;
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
    private static C4523d m12267f(SparseArray<C4523d> sparseArray, int i) {
        C4523d c4523d = sparseArray.get(i);
        if (c4523d == null) {
            C4523d c4523d2 = new C4523d();
            sparseArray.put(i, c4523d2);
            return c4523d2;
        }
        return c4523d;
    }
}
