package androidx.core.text;

import android.annotation.SuppressLint;
import android.text.Spannable;
import android.text.SpannableString;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.C1479hx;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes3.dex */
public final class SpannableStringKt {
    @SuppressLint({"SyntheticAccessor"})
    public static final void clearSpans(Spannable spannable) {
        C1907tw.OooO0o0(spannable, "<this>");
        Object[] spans = spannable.getSpans(0, spannable.length(), Object.class);
        C1907tw.OooO0Oo(spans, "getSpans(start, end, T::class.java)");
        for (Object obj : spans) {
            spannable.removeSpan(obj);
        }
    }

    public static final void set(Spannable spannable, int i, int i2, Object obj) {
        C1907tw.OooO0o0(spannable, "<this>");
        C1907tw.OooO0o0(obj, TtmlNode.TAG_SPAN);
        spannable.setSpan(obj, i, i2, 17);
    }

    public static final Spannable toSpannable(CharSequence charSequence) {
        C1907tw.OooO0o0(charSequence, "<this>");
        SpannableString valueOf = SpannableString.valueOf(charSequence);
        C1907tw.OooO0Oo(valueOf, "valueOf(this)");
        return valueOf;
    }

    public static final void set(Spannable spannable, C1479hx hxVar, Object obj) {
        C1907tw.OooO0o0(spannable, "<this>");
        C1907tw.OooO0o0(hxVar, "range");
        C1907tw.OooO0o0(obj, TtmlNode.TAG_SPAN);
        spannable.setSpan(obj, hxVar.getStart().intValue(), hxVar.getEndInclusive().intValue(), 17);
    }
}
