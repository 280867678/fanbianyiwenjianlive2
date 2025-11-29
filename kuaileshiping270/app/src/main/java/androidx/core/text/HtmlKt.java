package androidx.core.text;

import android.text.Html;
import android.text.Spanned;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes3.dex */
public final class HtmlKt {
    public static final Spanned parseAsHtml(String str, int i, Html.ImageGetter imageGetter, Html.TagHandler tagHandler) {
        C1907tw.OooO0o0(str, "<this>");
        Spanned fromHtml = HtmlCompat.fromHtml(str, i, imageGetter, tagHandler);
        C1907tw.OooO0Oo(fromHtml, "fromHtml(this, flags, imageGetter, tagHandler)");
        return fromHtml;
    }

    public static /* synthetic */ Spanned parseAsHtml$default(String str, int i, Html.ImageGetter imageGetter, Html.TagHandler tagHandler, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            imageGetter = null;
        }
        if ((i2 & 4) != 0) {
            tagHandler = null;
        }
        C1907tw.OooO0o0(str, "<this>");
        Spanned fromHtml = HtmlCompat.fromHtml(str, i, imageGetter, tagHandler);
        C1907tw.OooO0Oo(fromHtml, "fromHtml(this, flags, imageGetter, tagHandler)");
        return fromHtml;
    }

    public static final String toHtml(Spanned spanned, int i) {
        C1907tw.OooO0o0(spanned, "<this>");
        String html = HtmlCompat.toHtml(spanned, i);
        C1907tw.OooO0Oo(html, "toHtml(this, option)");
        return html;
    }

    public static /* synthetic */ String toHtml$default(Spanned spanned, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        C1907tw.OooO0o0(spanned, "<this>");
        String html = HtmlCompat.toHtml(spanned, i);
        C1907tw.OooO0Oo(html, "toHtml(this, option)");
        return html;
    }
}
