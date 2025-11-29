package com.google.android.exoplayer2.text.ttml;

import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.AlignmentSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.text.ttml.d */
/* loaded from: classes.dex */
final class TtmlRenderUtil {
    /* renamed from: a */
    public static TtmlStyle m23694a(TtmlStyle ttmlStyle, String[] strArr, Map<String, TtmlStyle> map) {
        if (ttmlStyle == null && strArr == null) {
            return null;
        }
        int i = 0;
        if (ttmlStyle == null && strArr.length == 1) {
            return map.get(strArr[0]);
        }
        if (ttmlStyle == null && strArr.length > 1) {
            TtmlStyle ttmlStyle2 = new TtmlStyle();
            int length = strArr.length;
            while (i < length) {
                ttmlStyle2.m23739b(map.get(strArr[i]));
                i++;
            }
            return ttmlStyle2;
        } else if (ttmlStyle != null && strArr != null && strArr.length == 1) {
            return ttmlStyle.m23739b(map.get(strArr[0]));
        } else {
            if (ttmlStyle == null || strArr == null || strArr.length <= 1) {
                return ttmlStyle;
            }
            int length2 = strArr.length;
            while (i < length2) {
                ttmlStyle.m23739b(map.get(strArr[i]));
                i++;
            }
            return ttmlStyle;
        }
    }

    /* renamed from: a */
    public static void m23695a(SpannableStringBuilder spannableStringBuilder, int i, int i2, TtmlStyle ttmlStyle) {
        if (ttmlStyle.m23749a() != -1) {
            spannableStringBuilder.setSpan(new StyleSpan(ttmlStyle.m23749a()), i, i2, 33);
        }
        if (ttmlStyle.m23741b()) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i, i2, 33);
        }
        if (ttmlStyle.m23736c()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i, i2, 33);
        }
        if (ttmlStyle.m23730f()) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(ttmlStyle.m23731e()), i, i2, 33);
        }
        if (ttmlStyle.m23728h()) {
            spannableStringBuilder.setSpan(new BackgroundColorSpan(ttmlStyle.m23729g()), i, i2, 33);
        }
        if (ttmlStyle.m23733d() != null) {
            spannableStringBuilder.setSpan(new TypefaceSpan(ttmlStyle.m23733d()), i, i2, 33);
        }
        if (ttmlStyle.m23726j() != null) {
            spannableStringBuilder.setSpan(new AlignmentSpan.Standard(ttmlStyle.m23726j()), i, i2, 33);
        }
        switch (ttmlStyle.m23725k()) {
            case 1:
                spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) ttmlStyle.m23724l(), true), i, i2, 33);
                return;
            case 2:
                spannableStringBuilder.setSpan(new RelativeSizeSpan(ttmlStyle.m23724l()), i, i2, 33);
                return;
            case 3:
                spannableStringBuilder.setSpan(new RelativeSizeSpan(ttmlStyle.m23724l() / 100.0f), i, i2, 33);
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m23696a(SpannableStringBuilder spannableStringBuilder) {
        int length = spannableStringBuilder.length() - 1;
        while (length >= 0 && spannableStringBuilder.charAt(length) == ' ') {
            length--;
        }
        if (length >= 0 && spannableStringBuilder.charAt(length) != '\n') {
            spannableStringBuilder.append('\n');
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m23693a(String str) {
        return str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " ");
    }

    private TtmlRenderUtil() {
    }
}
