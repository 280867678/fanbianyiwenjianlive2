package com.seven.movie.commonres.utils;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.View.OnClickListener;
import android.view.ViewGroup.LayoutParams;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.common.use.util.StringUtils;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.R$color;
import com.seven.movie.commonres.R$drawable;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.List;

public class TextStyleUtils {
    public static SpannableString specifyColorStyle(Context context, String str, int i) {
        context = ContextCompat.getColor(context, i);
        i = new SpannableString(String.valueOf(str));
        i.setSpan(new ForegroundColorSpan(context), 0, i.length(), 33);
        return i;
    }

    public static SpannableString specifyColorAndBoldStyle(Context context, String str, int i) {
        context = ContextCompat.getColor(context, i);
        i = new SpannableString(String.valueOf(str));
        i.setSpan(new ForegroundColorSpan(context), 0, i.length(), 33);
        i.setSpan(new StyleSpan(1), 0, i.length(), 33);
        return i;
    }

    public static SpannableString specifyColorAndBoldAndSizeStyle(Context context, String str, int i, int i2) {
        i = ContextCompat.getColor(context, i);
        SpannableString spannableString = new SpannableString(String.valueOf(str));
        spannableString.setSpan(new ForegroundColorSpan(i), 0, spannableString.length(), 33);
        spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
        spannableString.setSpan(new AbsoluteSizeSpan((int) DeviceUtils.dpToPixel(context, (float) i2)), 0, spannableString.length(), 34);
        return spannableString;
    }

    public static SpannableString specifyColorAndSizeStyle(Context context, String str, int i, int i2) {
        i = ContextCompat.getColor(context, i);
        SpannableString spannableString = new SpannableString(String.valueOf(str));
        spannableString.setSpan(new ForegroundColorSpan(i), 0, spannableString.length(), 33);
        spannableString.setSpan(new AbsoluteSizeSpan((int) DeviceUtils.dpToPixel(context, (float) i2)), 0, spannableString.length(), 34);
        return spannableString;
    }

    public static void setSelectStyleText(final Context context, String str, String str2, final int i, TextView textView, final OnClickListener onClickListener, final boolean z) {
        int indexOf = str.indexOf(str2);
        str2 = str2.length() + indexOf;
        CharSequence spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, i)), indexOf, str2, 34);
        spannableString.setSpan(new ClickableSpan() {
            public void onClick(@NonNull View view) {
                OnClickListener onClickListener = onClickListener;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                }
                if (view instanceof TextView) {
                    ((TextView) view).setHighlightColor(context.getResources().getColor(17170445));
                }
            }

            public void updateDrawState(TextPaint textPaint) {
                if (z) {
                    super.updateDrawState(textPaint);
                }
                textPaint.clearShadowLayer();
                textPaint.setColor(ContextCompat.getColor(context, i));
                textPaint.setUnderlineText(z);
            }
        }, indexOf, str2, 34);
        textView.setText(spannableString);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public static void setSelectStyleText(Context context, String str, String str2, int i, TextView textView, OnClickListener onClickListener) {
        setSelectStyleText(context, str, str2, i, textView, onClickListener, true);
    }

    public static SpannableString getSelectStyleText(Context context, String str, String str2, int i) {
        int indexOf = str.indexOf(str2);
        str2 = str2.length() + indexOf;
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, i)), indexOf, str2, 34);
        return spannableString;
    }

    public static void setSelectStyleText(Context context, int i, int i2, int i3, TextView textView, OnClickListener onClickListener) {
        setSelectStyleText(context, context.getResources().getString(i), context.getResources().getString(i2), i3, textView, onClickListener);
    }

    public static SpannableString setTextSizeStyle(Context context, String str, int i, int i2, int i3) {
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new AbsoluteSizeSpan((int) DeviceUtils.dpToPixel(context, (float) i)), i2, i3, 34);
        return spannableString;
    }

    public static void setBuyCodeStyleText(Context context, String str, TextView textView) {
        textView.setText(setTextSizeStyle(context, str, 14, 0, 1));
    }

    public static void setBuyCodeStyleText(Context context, String str, TextView textView, int i) {
        textView.setText(setTextSizeStyle(context, str, i, 0, 1));
    }

    public static void setMiddleStrokeStyleText(Context context, String str, TextView textView) {
        context = setTextSizeStyle(context, str, 14, 0, 1);
        context.setSpan(new StrikethroughSpan(), 0, str.length(), 18);
        textView.setText(context);
    }

    public static void setQrSelectStyleText(final Context context, String str, String str2, String str3, int i, TextView textView, final OnClickListener onClickListener) {
        int indexOf = str.indexOf(str2);
        str2 = str2.length() + indexOf;
        int indexOf2 = str.indexOf(str3);
        str3 = str3.length() + indexOf2;
        CharSequence spannableString = new SpannableString(str);
        spannableString.setSpan(new ClickableSpan() {
            public void onClick(@NonNull View view) {
                onClickListener.onClick(view);
                if (view instanceof TextView) {
                    ((TextView) view).setHighlightColor(context.getResources().getColor(17170445));
                }
            }

            public void updateDrawState(TextPaint textPaint) {
                super.updateDrawState(textPaint);
                textPaint.clearShadowLayer();
            }
        }, indexOf, str2, 34);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, i)), indexOf, str2, 34);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, i)), indexOf2, str3, 34);
        textView.setText(spannableString);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public static void setDBScoreText(Context context, TextView textView, String str) {
        int indexOf = str.indexOf(".");
        int length = str.length();
        CharSequence spannableString = new SpannableString(str);
        spannableString.setSpan(new AbsoluteSizeSpan((int) DeviceUtils.dpToPixel(context, 18.0f)), 0, indexOf, 34);
        spannableString.setSpan(new AbsoluteSizeSpan((int) DeviceUtils.dpToPixel(context, 12.0f)), indexOf, length, 34);
        textView.setText(spannableString);
    }

    public static void setSpecialPrice(Context context, TextView textView, String str, String str2, int i, int i2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(str2);
        str2 = stringBuilder.toString();
        str = str.length();
        int length = str2.length();
        CharSequence spannableString = new SpannableString(str2);
        spannableString.setSpan(new AbsoluteSizeSpan((int) DeviceUtils.dpToPixel(context, (float) i)), 0, str, 34);
        spannableString.setSpan(new AbsoluteSizeSpan((int) DeviceUtils.dpToPixel(context, (float) i2)), str, length, 34);
        textView.setText(spannableString);
    }

    public static SpannableString setMySelectStyleText(Context context, String str, int i, int i2, int i3) {
        int length = str.length();
        int length2 = String.valueOf(i).length() + length;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(i);
        i = new SpannableString(stringBuilder.toString());
        i.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, i3)), length, length2, 34);
        i.setSpan(new AbsoluteSizeSpan((int) DeviceUtils.dpToPixel(context, (float) i2)), length, length2, 34);
        return i;
    }

    public static SpannableString setBalanceStyleText(Context context, String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("我的余额:");
        stringBuilder.append(str);
        str = stringBuilder.toString();
        int length = str.length();
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, R$color.text_66)), 0, 5, 34);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, R$color.public_color_e3ad4c)), 5, length, 34);
        return spannableString;
    }

    public static SpannableString setVipStyleText(Context context, String str, String str2, int i) {
        int indexOf = str.indexOf(str2);
        str2 = str2.length() + indexOf;
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, i)), indexOf, str2, 34);
        return spannableString;
    }

    public static SpannableString setVipContentStyleText(Context context, String str, String str2, String str3, String str4, int i) {
        int indexOf = str.indexOf(str2) + str2.length();
        int indexOf2 = str.indexOf(str3) + str3.length();
        int indexOf3 = str.indexOf(str4) + str4.length();
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, i)), str.indexOf(str2), indexOf, 34);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, i)), str.indexOf(str3), indexOf2, 34);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, i)), str.indexOf(str4), indexOf3, 34);
        return spannableString;
    }

    public static SpannableString setTwoDifferentTextStyle(Context context, String str, String str2, int i, int i2, int i3, int i4) {
        int length = str.length();
        int length2 = str2.length() + length;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(str2);
        str2 = new SpannableString(stringBuilder.toString());
        str2.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, i)), 0, length, 34);
        str2.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, i2)), length, length2, 34);
        str2.setSpan(new AbsoluteSizeSpan((int) DeviceUtils.dpToPixel(context, (float) i3)), 0, length, 34);
        str2.setSpan(new AbsoluteSizeSpan((int) DeviceUtils.dpToPixel(context, (float) i4)), length, length2, 34);
        return str2;
    }

    public static SpannableString setTwoDifferentBoldTextStyle(Context context, String str, String str2, int i, int i2, int i3, int i4, String str3) {
        context = setTwoDifferentTextStyle(context, str, str2, i, i2, i3, i4);
        i = str3.length();
        i2 = new StringBuilder();
        i2.append(str);
        i2.append(str2);
        str = i2.toString().indexOf(str3);
        if (str != -1) {
            context.setSpan(new StyleSpan(1), str, i + str, 34);
        }
        return context;
    }

    public static SpannableString setMyMoneyStyleText(Context context, String str) {
        return setTwoDifferentTextStyle(context, str, "元", R$color.public_white, R$color.text_cc, 18, 11);
    }

    public static SpannableString setTwoDifferentBoldTextStyle(Context context, String str) {
        int i = R$color.public_color_e3ad4c;
        return setTwoDifferentBoldTextStyle(context, str, "元", i, i, 22, 14, str);
    }

    public static SpannableString setStyleRechargeMoneyText(Context context, String str, String str2) {
        return setTwoDifferentTextStyle(context, str, str2, R$color.text_title, R$color.text_9f, 16, 12);
    }

    public static void setIssuerText(TextView textView, TextView textView2, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            textView2.setText(StringUtils.emptyString(str2));
            textView.setVisibility(8);
            return;
        }
        int i = 0;
        textView.setVisibility(0);
        TextPaint paint = textView.getPaint();
        TextPaint paint2 = textView2.getPaint();
        float measureText = paint.measureText(str);
        String str3 = ConstantUtils.PLACEHOLDER_STR_ONE;
        int dpToPixel = (int) ((measureText + (DeviceUtils.dpToPixel(textView.getContext(), 4.0f) * 2.0f)) / paint2.measureText(str3));
        StringBuilder stringBuilder = new StringBuilder();
        while (i < dpToPixel + 2) {
            stringBuilder.append(str3);
            i++;
        }
        stringBuilder.append(str2);
        textView.setText(str);
        textView2.setText(stringBuilder.toString());
    }

    public static SpannableString setStyleMultiParams(Context context, String str, List<String> list, int i) {
        SpannableString spannableString = new SpannableString(str);
        for (int i2 = 0; i2 < list.size(); i2++) {
            spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, i)), str.indexOf((String) list.get(i2)), str.indexOf((String) list.get(i2)) + ((String) list.get(i2)).length(), 34);
        }
        return spannableString;
    }

    public static SpannableString setStyleLevelCenterLikeNum(Context context, String str, String str2, String str3, int i, int i2, int i3, int i4) {
        int indexOf = str.indexOf(str2);
        int indexOf2 = str.indexOf(str3);
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, i)), indexOf, str2.length() + indexOf, 34);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, i2)), indexOf2, str3.length() + indexOf2, 34);
        spannableString.setSpan(new AbsoluteSizeSpan((int) DeviceUtils.dpToPixel(context, (float) i3)), indexOf, str2.length() + indexOf, 34);
        spannableString.setSpan(new AbsoluteSizeSpan((int) DeviceUtils.dpToPixel(context, (float) i4)), indexOf2, str3.length() + indexOf2, 34);
        spannableString.setSpan(new StyleSpan(1), indexOf, str2.length() + indexOf, 34);
        return spannableString;
    }

    public static SpannableString setStyleMyBalance(Context context, String str, String str2, String str3, int i, int i2, int i3, int i4) {
        int indexOf = str.indexOf(str2);
        int indexOf2 = str.indexOf(str3);
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, i)), indexOf, str2.length() + indexOf, 34);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, i2)), indexOf2, str3.length() + indexOf2, 34);
        spannableString.setSpan(new AbsoluteSizeSpan((int) DeviceUtils.dpToPixel(context, (float) i3)), indexOf, str2.length() + indexOf, 34);
        spannableString.setSpan(new AbsoluteSizeSpan((int) DeviceUtils.dpToPixel(context, (float) i4)), indexOf2, str3.length() + indexOf2, 34);
        spannableString.setSpan(new StyleSpan(1), indexOf, str2.length() + indexOf, 34);
        spannableString.setSpan(new StyleSpan(null), str2.length(), str2.length() + indexOf2, 34);
        return spannableString;
    }

    public static void addTagToTextView(Activity activity, TextView textView, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(str2);
        Object stringBuilder2 = stringBuilder.toString();
        LinearLayout linearLayout = new LinearLayout(activity);
        View textView2 = new TextView(activity);
        textView2.setText(str2);
        textView2.setBackground(activity.getResources().getDrawable(R$drawable.tv_video_ad_bg));
        textView2.setTextSize(2, 9.0f);
        textView2.setTextColor(ContextCompat.getColor(activity, R$color.white_transparent_80));
        textView2.setIncludeFontPadding(false);
        int dpToPixel = (int) DeviceUtils.dpToPixel(activity, 6.0f);
        int dpToPixel2 = (int) DeviceUtils.dpToPixel(activity, 2.0f);
        textView2.setPadding(dpToPixel, dpToPixel2, dpToPixel, dpToPixel2);
        textView2.setGravity(16);
        LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = (int) DeviceUtils.dpToPixel(activity, 10.0f);
        layoutParams.bottomMargin = (int) DeviceUtils.dpToPixel(activity, 6.0f);
        linearLayout.addView(textView2, layoutParams);
        linearLayout.setDrawingCacheEnabled(true);
        linearLayout.measure(MeasureSpec.makeMeasureSpec(0, 0), MeasureSpec.makeMeasureSpec(0, 0));
        linearLayout.layout(0, 0, textView2.getMeasuredWidth() + ((int) DeviceUtils.dpToPixel(activity, 12.0f)), textView2.getMeasuredHeight() + ((int) DeviceUtils.dpToPixel(activity, 1.0f)));
        str2 = Bitmap.createBitmap(linearLayout.getDrawingCache());
        linearLayout.destroyDrawingCache();
        ImageSpan imageSpan = new ImageSpan(activity, str2);
        activity = new SpannableStringBuilder(stringBuilder2);
        activity.setSpan(imageSpan, str.length(), stringBuilder2.length(), 34);
        textView.setText(activity);
    }
}
