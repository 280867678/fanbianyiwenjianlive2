package androidx.core.text;

import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.SubscriptSpan;
import android.text.style.SuperscriptSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.ColorInt;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;

/* loaded from: classes3.dex */
public final class SpannableStringBuilderKt {
    public static final SpannableStringBuilder backgroundColor(SpannableStringBuilder spannableStringBuilder, @ColorInt int i, AbstractC2015wv<? super SpannableStringBuilder, C2122zs> wvVar) {
        C1907tw.OooO0o0(spannableStringBuilder, "<this>");
        C1907tw.OooO0o0(wvVar, "builderAction");
        BackgroundColorSpan backgroundColorSpan = new BackgroundColorSpan(i);
        int length = spannableStringBuilder.length();
        wvVar.invoke(spannableStringBuilder);
        spannableStringBuilder.setSpan(backgroundColorSpan, length, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    public static final SpannableStringBuilder bold(SpannableStringBuilder spannableStringBuilder, AbstractC2015wv<? super SpannableStringBuilder, C2122zs> wvVar) {
        C1907tw.OooO0o0(spannableStringBuilder, "<this>");
        C1907tw.OooO0o0(wvVar, "builderAction");
        StyleSpan styleSpan = new StyleSpan(1);
        int length = spannableStringBuilder.length();
        wvVar.invoke(spannableStringBuilder);
        spannableStringBuilder.setSpan(styleSpan, length, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    public static final SpannedString buildSpannedString(AbstractC2015wv<? super SpannableStringBuilder, C2122zs> wvVar) {
        C1907tw.OooO0o0(wvVar, "builderAction");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        wvVar.invoke(spannableStringBuilder);
        return new SpannedString(spannableStringBuilder);
    }

    public static final SpannableStringBuilder color(SpannableStringBuilder spannableStringBuilder, @ColorInt int i, AbstractC2015wv<? super SpannableStringBuilder, C2122zs> wvVar) {
        C1907tw.OooO0o0(spannableStringBuilder, "<this>");
        C1907tw.OooO0o0(wvVar, "builderAction");
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(i);
        int length = spannableStringBuilder.length();
        wvVar.invoke(spannableStringBuilder);
        spannableStringBuilder.setSpan(foregroundColorSpan, length, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    public static final SpannableStringBuilder inSpans(SpannableStringBuilder spannableStringBuilder, Object[] objArr, AbstractC2015wv<? super SpannableStringBuilder, C2122zs> wvVar) {
        C1907tw.OooO0o0(spannableStringBuilder, "<this>");
        C1907tw.OooO0o0(objArr, "spans");
        C1907tw.OooO0o0(wvVar, "builderAction");
        int length = spannableStringBuilder.length();
        wvVar.invoke(spannableStringBuilder);
        int length2 = objArr.length;
        int i = 0;
        while (i < length2) {
            Object obj = objArr[i];
            i++;
            spannableStringBuilder.setSpan(obj, length, spannableStringBuilder.length(), 17);
        }
        return spannableStringBuilder;
    }

    public static final SpannableStringBuilder italic(SpannableStringBuilder spannableStringBuilder, AbstractC2015wv<? super SpannableStringBuilder, C2122zs> wvVar) {
        C1907tw.OooO0o0(spannableStringBuilder, "<this>");
        C1907tw.OooO0o0(wvVar, "builderAction");
        StyleSpan styleSpan = new StyleSpan(2);
        int length = spannableStringBuilder.length();
        wvVar.invoke(spannableStringBuilder);
        spannableStringBuilder.setSpan(styleSpan, length, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    public static final SpannableStringBuilder scale(SpannableStringBuilder spannableStringBuilder, float f, AbstractC2015wv<? super SpannableStringBuilder, C2122zs> wvVar) {
        C1907tw.OooO0o0(spannableStringBuilder, "<this>");
        C1907tw.OooO0o0(wvVar, "builderAction");
        RelativeSizeSpan relativeSizeSpan = new RelativeSizeSpan(f);
        int length = spannableStringBuilder.length();
        wvVar.invoke(spannableStringBuilder);
        spannableStringBuilder.setSpan(relativeSizeSpan, length, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    public static final SpannableStringBuilder strikeThrough(SpannableStringBuilder spannableStringBuilder, AbstractC2015wv<? super SpannableStringBuilder, C2122zs> wvVar) {
        C1907tw.OooO0o0(spannableStringBuilder, "<this>");
        C1907tw.OooO0o0(wvVar, "builderAction");
        StrikethroughSpan strikethroughSpan = new StrikethroughSpan();
        int length = spannableStringBuilder.length();
        wvVar.invoke(spannableStringBuilder);
        spannableStringBuilder.setSpan(strikethroughSpan, length, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    public static final SpannableStringBuilder subscript(SpannableStringBuilder spannableStringBuilder, AbstractC2015wv<? super SpannableStringBuilder, C2122zs> wvVar) {
        C1907tw.OooO0o0(spannableStringBuilder, "<this>");
        C1907tw.OooO0o0(wvVar, "builderAction");
        SubscriptSpan subscriptSpan = new SubscriptSpan();
        int length = spannableStringBuilder.length();
        wvVar.invoke(spannableStringBuilder);
        spannableStringBuilder.setSpan(subscriptSpan, length, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    public static final SpannableStringBuilder superscript(SpannableStringBuilder spannableStringBuilder, AbstractC2015wv<? super SpannableStringBuilder, C2122zs> wvVar) {
        C1907tw.OooO0o0(spannableStringBuilder, "<this>");
        C1907tw.OooO0o0(wvVar, "builderAction");
        SuperscriptSpan superscriptSpan = new SuperscriptSpan();
        int length = spannableStringBuilder.length();
        wvVar.invoke(spannableStringBuilder);
        spannableStringBuilder.setSpan(superscriptSpan, length, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    public static final SpannableStringBuilder underline(SpannableStringBuilder spannableStringBuilder, AbstractC2015wv<? super SpannableStringBuilder, C2122zs> wvVar) {
        C1907tw.OooO0o0(spannableStringBuilder, "<this>");
        C1907tw.OooO0o0(wvVar, "builderAction");
        UnderlineSpan underlineSpan = new UnderlineSpan();
        int length = spannableStringBuilder.length();
        wvVar.invoke(spannableStringBuilder);
        spannableStringBuilder.setSpan(underlineSpan, length, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    public static final SpannableStringBuilder inSpans(SpannableStringBuilder spannableStringBuilder, Object obj, AbstractC2015wv<? super SpannableStringBuilder, C2122zs> wvVar) {
        C1907tw.OooO0o0(spannableStringBuilder, "<this>");
        C1907tw.OooO0o0(obj, TtmlNode.TAG_SPAN);
        C1907tw.OooO0o0(wvVar, "builderAction");
        int length = spannableStringBuilder.length();
        wvVar.invoke(spannableStringBuilder);
        spannableStringBuilder.setSpan(obj, length, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }
}
