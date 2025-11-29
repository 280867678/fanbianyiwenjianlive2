package com.google.android.exoplayer2.p338ui;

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
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.span.HorizontalTextInVerticalContextSpan;
import com.google.android.exoplayer2.text.span.RubySpan;
import com.google.android.exoplayer2.text.span.TextEmphasisSpan;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import p013c.p017b.p018a.p019a.p053n.C0979i;
import p013c.p017b.p018a.p019a.p053n.C0980j;

/* renamed from: com.google.android.exoplayer2.ui.SpannedToHtmlConverter */
/* loaded from: classes.dex */
public final class SpannedToHtmlConverter {

    /* renamed from: a */
    public static final Pattern f18832a = Pattern.compile("(&#13;)?&#10;");

    /* renamed from: com.google.android.exoplayer2.ui.SpannedToHtmlConverter$HtmlAndCss */
    /* loaded from: classes.dex */
    public static class HtmlAndCss {

        /* renamed from: a */
        public final String f18833a;

        /* renamed from: b */
        public final Map<String, String> f18834b;

        public HtmlAndCss(String str, Map<String, String> map) {
            this.f18833a = str;
            this.f18834b = map;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.ui.SpannedToHtmlConverter$SpanInfo */
    /* loaded from: classes.dex */
    public static final class SpanInfo {

        /* renamed from: a */
        public static final Comparator<SpanInfo> f18835a = C0979i.f6902a;

        /* renamed from: b */
        public static final Comparator<SpanInfo> f18836b = C0980j.f6903a;

        /* renamed from: c */
        public final int f18837c;

        /* renamed from: d */
        public final int f18838d;

        /* renamed from: e */
        public final String f18839e;

        /* renamed from: f */
        public final String f18840f;

        public SpanInfo(int i, int i2, String str, String str2) {
            this.f18837c = i;
            this.f18838d = i2;
            this.f18839e = str;
            this.f18840f = str2;
        }

        /* renamed from: a */
        public static /* synthetic */ int m26269a(SpanInfo spanInfo, SpanInfo spanInfo2) {
            int compare = Integer.compare(spanInfo2.f18838d, spanInfo.f18838d);
            if (compare != 0) {
                return compare;
            }
            int compareTo = spanInfo.f18839e.compareTo(spanInfo2.f18839e);
            return compareTo != 0 ? compareTo : spanInfo.f18840f.compareTo(spanInfo2.f18840f);
        }

        /* renamed from: b */
        public static /* synthetic */ int m26267b(SpanInfo spanInfo, SpanInfo spanInfo2) {
            int compare = Integer.compare(spanInfo2.f18837c, spanInfo.f18837c);
            if (compare != 0) {
                return compare;
            }
            int compareTo = spanInfo2.f18839e.compareTo(spanInfo.f18839e);
            return compareTo != 0 ? compareTo : spanInfo2.f18840f.compareTo(spanInfo.f18840f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.ui.SpannedToHtmlConverter$Transition */
    /* loaded from: classes.dex */
    public static final class Transition {

        /* renamed from: a */
        public final List<SpanInfo> f18841a = new ArrayList();

        /* renamed from: b */
        public final List<SpanInfo> f18842b = new ArrayList();
    }

    /* renamed from: a */
    public static HtmlAndCss m26273a(@Nullable CharSequence charSequence, float f) {
        if (charSequence == null) {
            return new HtmlAndCss("", ImmutableMap.m18396j());
        }
        if (!(charSequence instanceof Spanned)) {
            return new HtmlAndCss(m26274a(charSequence), ImmutableMap.m18396j());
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
            hashMap.put(HtmlUtils.m26385a(sb.toString()), Util.m25329a("background-color:%s;", HtmlUtils.m26386a(intValue)));
        }
        SparseArray<Transition> a = m26276a(spanned, f);
        StringBuilder sb2 = new StringBuilder(spanned.length());
        int i2 = 0;
        while (i < a.size()) {
            int keyAt = a.keyAt(i);
            sb2.append(m26274a(spanned.subSequence(i2, keyAt)));
            Transition transition = a.get(keyAt);
            Collections.sort(transition.f18842b, SpanInfo.f18836b);
            for (SpanInfo spanInfo : transition.f18842b) {
                sb2.append(spanInfo.f18840f);
            }
            Collections.sort(transition.f18841a, SpanInfo.f18835a);
            for (SpanInfo spanInfo2 : transition.f18841a) {
                sb2.append(spanInfo2.f18839e);
            }
            i++;
            i2 = keyAt;
        }
        sb2.append(m26274a(spanned.subSequence(i2, spanned.length())));
        return new HtmlAndCss(sb2.toString(), hashMap);
    }

    /* renamed from: a */
    public static String m26278a(int i) {
        return i != 2 ? "over right" : "under left";
    }

    /* renamed from: a */
    public static SparseArray<Transition> m26276a(Spanned spanned, float f) {
        Object[] spans;
        SparseArray<Transition> sparseArray = new SparseArray<>();
        for (Object obj : spanned.getSpans(0, spanned.length(), Object.class)) {
            String a = m26271a(obj, f);
            String a2 = m26272a(obj);
            int spanStart = spanned.getSpanStart(obj);
            int spanEnd = spanned.getSpanEnd(obj);
            if (a != null) {
                Assertions.m25717a(a2);
                SpanInfo spanInfo = new SpanInfo(spanStart, spanEnd, a, a2);
                m26275a(sparseArray, spanStart).f18841a.add(spanInfo);
                m26275a(sparseArray, spanEnd).f18842b.add(spanInfo);
            }
        }
        return sparseArray;
    }

    @Nullable
    /* renamed from: a */
    public static String m26271a(Object obj, float f) {
        float f2;
        if (obj instanceof StrikethroughSpan) {
            return "<span style='text-decoration:line-through;'>";
        }
        if (obj instanceof ForegroundColorSpan) {
            return Util.m25329a("<span style='color:%s;'>", HtmlUtils.m26386a(((ForegroundColorSpan) obj).getForegroundColor()));
        }
        if (obj instanceof BackgroundColorSpan) {
            return Util.m25329a("<span class='bg_%s'>", Integer.valueOf(((BackgroundColorSpan) obj).getBackgroundColor()));
        }
        if (obj instanceof HorizontalTextInVerticalContextSpan) {
            return "<span style='text-combine-upright:all;'>";
        }
        if (obj instanceof AbsoluteSizeSpan) {
            AbsoluteSizeSpan absoluteSizeSpan = (AbsoluteSizeSpan) obj;
            if (absoluteSizeSpan.getDip()) {
                f2 = absoluteSizeSpan.getSize();
            } else {
                f2 = absoluteSizeSpan.getSize() / f;
            }
            return Util.m25329a("<span style='font-size:%.2fpx;'>", Float.valueOf(f2));
        } else if (obj instanceof RelativeSizeSpan) {
            return Util.m25329a("<span style='font-size:%.2f%%;'>", Float.valueOf(((RelativeSizeSpan) obj).getSizeChange() * 100.0f));
        } else {
            if (obj instanceof TypefaceSpan) {
                String family = ((TypefaceSpan) obj).getFamily();
                if (family != null) {
                    return Util.m25329a("<span style='font-family:\"%s\";'>", family);
                }
                return null;
            } else if (obj instanceof StyleSpan) {
                int style = ((StyleSpan) obj).getStyle();
                if (style == 1) {
                    return "<b>";
                }
                if (style == 2) {
                    return "<i>";
                }
                if (style != 3) {
                    return null;
                }
                return "<b><i>";
            } else if (obj instanceof RubySpan) {
                int i = ((RubySpan) obj).f18236b;
                if (i == -1) {
                    return "<ruby style='ruby-position:unset;'>";
                }
                if (i == 1) {
                    return "<ruby style='ruby-position:over;'>";
                }
                if (i != 2) {
                    return null;
                }
                return "<ruby style='ruby-position:under;'>";
            } else if (obj instanceof UnderlineSpan) {
                return "<u>";
            } else {
                if (!(obj instanceof TextEmphasisSpan)) {
                    return null;
                }
                TextEmphasisSpan textEmphasisSpan = (TextEmphasisSpan) obj;
                return Util.m25329a("<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", m26277a(textEmphasisSpan.f18237a, textEmphasisSpan.f18238b), m26278a(textEmphasisSpan.f18239c));
            }
        }
    }

    @Nullable
    /* renamed from: a */
    public static String m26272a(Object obj) {
        if ((obj instanceof StrikethroughSpan) || (obj instanceof ForegroundColorSpan) || (obj instanceof BackgroundColorSpan) || (obj instanceof HorizontalTextInVerticalContextSpan) || (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan) || (obj instanceof TextEmphasisSpan)) {
            return "</span>";
        }
        if (!(obj instanceof TypefaceSpan)) {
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
            } else if (obj instanceof RubySpan) {
                String a = m26274a((CharSequence) ((RubySpan) obj).f18235a);
                StringBuilder sb = new StringBuilder(String.valueOf(a).length() + 16);
                sb.append("<rt>");
                sb.append(a);
                sb.append("</rt></ruby>");
                return sb.toString();
            } else if (obj instanceof UnderlineSpan) {
                return "</u>";
            }
            return null;
        } else if (((TypefaceSpan) obj).getFamily() != null) {
            return "</span>";
        } else {
            return null;
        }
    }

    /* renamed from: a */
    public static String m26277a(int i, int i2) {
        StringBuilder sb = new StringBuilder();
        if (i2 == 1) {
            sb.append("filled ");
        } else if (i2 == 2) {
            sb.append("open ");
        }
        if (i == 0) {
            sb.append("none");
        } else if (i == 1) {
            sb.append("circle");
        } else if (i == 2) {
            sb.append("dot");
        } else if (i != 3) {
            sb.append("unset");
        } else {
            sb.append("sesame");
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static Transition m26275a(SparseArray<Transition> sparseArray, int i) {
        Transition transition = sparseArray.get(i);
        if (transition != null) {
            return transition;
        }
        Transition transition2 = new Transition();
        sparseArray.put(i, transition2);
        return transition2;
    }

    /* renamed from: a */
    public static String m26274a(CharSequence charSequence) {
        return f18832a.matcher(Html.escapeHtml(charSequence)).replaceAll("<br>");
    }
}
