package com.google.android.exoplayer2.text.ttml;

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
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.span.HorizontalTextInVerticalContextSpan;
import com.google.android.exoplayer2.text.span.RubySpan;
import com.google.android.exoplayer2.text.span.SpanUtil;
import com.google.android.exoplayer2.text.span.TextEmphasisSpan;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayDeque;
import java.util.Map;

/* loaded from: classes.dex */
public final class TtmlRenderUtil {
    @Nullable
    /* renamed from: a */
    public static TtmlStyle m26747a(@Nullable TtmlStyle ttmlStyle, @Nullable String[] strArr, Map<String, TtmlStyle> map) {
        int i = 0;
        if (ttmlStyle == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                TtmlStyle ttmlStyle2 = new TtmlStyle();
                int length = strArr.length;
                while (i < length) {
                    ttmlStyle2.m26739a(map.get(strArr[i]));
                    i++;
                }
                return ttmlStyle2;
            }
        } else if (strArr != null && strArr.length == 1) {
            return ttmlStyle.m26739a(map.get(strArr[0]));
        } else {
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    ttmlStyle.m26739a(map.get(strArr[i]));
                    i++;
                }
            }
        }
        return ttmlStyle;
    }

    @Nullable
    /* renamed from: b */
    public static TtmlNode m26745b(TtmlNode ttmlNode, Map<String, TtmlStyle> map) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(ttmlNode);
        while (!arrayDeque.isEmpty()) {
            TtmlNode ttmlNode2 = (TtmlNode) arrayDeque.pop();
            TtmlStyle a = m26747a(ttmlNode2.f18312f, ttmlNode2.m26751c(), map);
            if (a != null && a.m26717i() == 3) {
                return ttmlNode2;
            }
            for (int a2 = ttmlNode2.m26766a() - 1; a2 >= 0; a2--) {
                arrayDeque.push(ttmlNode2.m26765a(a2));
            }
        }
        return null;
    }

    /* renamed from: a */
    public static void m26750a(Spannable spannable, int i, int i2, TtmlStyle ttmlStyle, @Nullable TtmlNode ttmlNode, Map<String, TtmlStyle> map, int i3) {
        TtmlNode b;
        int i4;
        int i5 = -1;
        if (ttmlStyle.m26715k() != -1) {
            spannable.setSpan(new StyleSpan(ttmlStyle.m26715k()), i, i2, 33);
        }
        if (ttmlStyle.m26709q()) {
            spannable.setSpan(new StrikethroughSpan(), i, i2, 33);
        }
        if (ttmlStyle.m26708r()) {
            spannable.setSpan(new UnderlineSpan(), i, i2, 33);
        }
        if (ttmlStyle.m26710p()) {
            SpanUtil.m26813a(spannable, new ForegroundColorSpan(ttmlStyle.m26735b()), i, i2, 33);
        }
        if (ttmlStyle.m26711o()) {
            SpanUtil.m26813a(spannable, new BackgroundColorSpan(ttmlStyle.m26744a()), i, i2, 33);
        }
        if (ttmlStyle.m26729c() != null) {
            SpanUtil.m26813a(spannable, new TypefaceSpan(ttmlStyle.m26729c()), i, i2, 33);
        }
        if (ttmlStyle.m26712n() != null) {
            TextEmphasis n = ttmlStyle.m26712n();
            Assertions.m25717a(n);
            TextEmphasis textEmphasis = n;
            int i6 = textEmphasis.f18287f;
            if (i6 == -1) {
                i6 = (i3 == 2 || i3 == 1) ? 3 : 1;
                i4 = 1;
            } else {
                i4 = textEmphasis.f18288g;
            }
            int i7 = textEmphasis.f18289h;
            if (i7 == -2) {
                i7 = 1;
            }
            SpanUtil.m26813a(spannable, new TextEmphasisSpan(i6, i4, i7), i, i2, 33);
        }
        int i8 = ttmlStyle.m26717i();
        if (i8 == 2) {
            TtmlNode a = m26748a(ttmlNode, map);
            if (!(a == null || (b = m26745b(a, map)) == null)) {
                if (b.m26766a() != 1 || b.m26765a(0).f18308b == null) {
                    Log.m25593c("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                } else {
                    String str = b.m26765a(0).f18308b;
                    Util.m25335a(str);
                    String str2 = str;
                    TtmlStyle ttmlStyle2 = a.f18312f;
                    if (ttmlStyle2 != null) {
                        i5 = ttmlStyle2.m26718h();
                    }
                    spannable.setSpan(new RubySpan(str2, i5), i, i2, 33);
                }
            }
        } else if (i8 == 3 || i8 == 4) {
            spannable.setSpan(new DeleteTextSpan(), i, i2, 33);
        }
        if (ttmlStyle.m26713m()) {
            SpanUtil.m26813a(spannable, new HorizontalTextInVerticalContextSpan(), i, i2, 33);
        }
        int e = ttmlStyle.m26723e();
        if (e == 1) {
            SpanUtil.m26813a(spannable, new AbsoluteSizeSpan((int) ttmlStyle.m26726d(), true), i, i2, 33);
        } else if (e == 2) {
            SpanUtil.m26813a(spannable, new RelativeSizeSpan(ttmlStyle.m26726d()), i, i2, 33);
        } else if (e == 3) {
            SpanUtil.m26813a(spannable, new RelativeSizeSpan(ttmlStyle.m26726d() / 100.0f), i, i2, 33);
        }
    }

    @Nullable
    /* renamed from: a */
    public static TtmlNode m26748a(@Nullable TtmlNode ttmlNode, Map<String, TtmlStyle> map) {
        while (ttmlNode != null) {
            TtmlStyle a = m26747a(ttmlNode.f18312f, ttmlNode.m26751c(), map);
            if (a != null && a.m26717i() == 1) {
                return ttmlNode;
            }
            ttmlNode = ttmlNode.f18316j;
        }
        return null;
    }

    /* renamed from: a */
    public static void m26749a(SpannableStringBuilder spannableStringBuilder) {
        int length = spannableStringBuilder.length() - 1;
        while (length >= 0 && spannableStringBuilder.charAt(length) == ' ') {
            length--;
        }
        if (length >= 0 && spannableStringBuilder.charAt(length) != '\n') {
            spannableStringBuilder.append('\n');
        }
    }

    /* renamed from: a */
    public static String m26746a(String str) {
        return str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " ");
    }
}
