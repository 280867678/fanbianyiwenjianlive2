package a.b.v.k;

import a.b.a.g0;
import a.b.a.h0;
import android.annotation.SuppressLint;
import android.os.Build;
import android.text.Html;
import android.text.Spanned;

/* compiled from: HtmlCompat.java */
@SuppressLint({"InlinedApi"})
/* loaded from: classes.dex */
public final class b {
    public static final int FROM_HTML_MODE_COMPACT = 63;
    public static final int FROM_HTML_MODE_LEGACY = 0;
    public static final int FROM_HTML_OPTION_USE_CSS_COLORS = 256;
    public static final int FROM_HTML_SEPARATOR_LINE_BREAK_BLOCKQUOTE = 32;
    public static final int FROM_HTML_SEPARATOR_LINE_BREAK_DIV = 16;
    public static final int FROM_HTML_SEPARATOR_LINE_BREAK_HEADING = 2;
    public static final int FROM_HTML_SEPARATOR_LINE_BREAK_LIST = 8;
    public static final int FROM_HTML_SEPARATOR_LINE_BREAK_LIST_ITEM = 4;
    public static final int FROM_HTML_SEPARATOR_LINE_BREAK_PARAGRAPH = 1;
    public static final int TO_HTML_PARAGRAPH_LINES_CONSECUTIVE = 0;
    public static final int TO_HTML_PARAGRAPH_LINES_INDIVIDUAL = 1;

    private b() {
    }

    @g0
    public static Spanned a(@g0 String str, int i2) {
        if (Build.VERSION.SDK_INT >= 24) {
            return Html.fromHtml(str, i2);
        }
        return Html.fromHtml(str);
    }

    @g0
    public static Spanned a(@g0 String str, int i2, @h0 Html.ImageGetter imageGetter, @h0 Html.TagHandler tagHandler) {
        if (Build.VERSION.SDK_INT >= 24) {
            return Html.fromHtml(str, i2, imageGetter, tagHandler);
        }
        return Html.fromHtml(str, imageGetter, tagHandler);
    }

    @g0
    public static String a(@g0 Spanned spanned, int i2) {
        if (Build.VERSION.SDK_INT >= 24) {
            return Html.toHtml(spanned, i2);
        }
        return Html.toHtml(spanned);
    }
}
