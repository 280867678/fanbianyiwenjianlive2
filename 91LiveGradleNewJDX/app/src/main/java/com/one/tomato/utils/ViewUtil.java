package com.one.tomato.utils;

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import com.one.tomato.thirdpart.emotion.EmotionEditFilter;
import com.sj.emoji.EmojiDisplay;
import sj.keyboard.utils.EmoticonsKeyboardUtils;

/* loaded from: classes3.dex */
public class ViewUtil {
    public static void initTextViewWithSpannableString(TextView textView, String[] strArr, String[] strArr2, String[] strArr3) {
        textView.setText("");
        SpannableString[] spannableString = getSpannableString(strArr, strArr2, strArr3);
        if (spannableString != null) {
            for (SpannableString spannableString2 : spannableString) {
                textView.append(spannableString2);
            }
        }
    }

    public static void initTextViewWithSpannableEmotionString(TextView textView, String str, String[] strArr, String[] strArr2, String[] strArr3) {
        textView.setText("");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString[] spannableString = getSpannableString(strArr, strArr2, strArr3);
        if (spannableString != null) {
            for (SpannableString spannableString2 : spannableString) {
                spannableStringBuilder.append((CharSequence) spannableString2);
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str);
            EmojiDisplay.spannableFilter(textView.getContext(), spannableStringBuilder2, str, EmoticonsKeyboardUtils.getFontHeight(textView));
            spannableStringBuilder.append((CharSequence) EmotionEditFilter.spannableFilter(textView.getContext(), spannableStringBuilder2, str, EmoticonsKeyboardUtils.getFontHeight(textView), null));
            textView.setText(spannableStringBuilder);
        }
    }

    public static SpannableString[] getSpannableString(String[] strArr, String[] strArr2, String[] strArr3) {
        if (!(strArr.length != 0 && strArr3.length == strArr.length && strArr2.length == strArr.length)) {
            return null;
        }
        SpannableString[] spannableStringArr = new SpannableString[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            spannableStringArr[i] = new SpannableString(strArr[i]);
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(Integer.valueOf(strArr2[i]).intValue());
            AbsoluteSizeSpan absoluteSizeSpan = new AbsoluteSizeSpan((int) (DisplayMetricsUtils.getDensity() * Integer.valueOf(strArr3[i]).intValue()));
            spannableStringArr[i].setSpan(foregroundColorSpan, 0, spannableStringArr[i].length(), 33);
            spannableStringArr[i].setSpan(absoluteSizeSpan, 0, spannableStringArr[i].length(), 33);
        }
        return spannableStringArr;
    }

    public static Typeface getNumFontTypeface(Context context) {
        try {
            return Typeface.createFromAsset(context.getAssets(), "number.ttf");
        } catch (Exception unused) {
            return Typeface.defaultFromStyle(0);
        }
    }
}
