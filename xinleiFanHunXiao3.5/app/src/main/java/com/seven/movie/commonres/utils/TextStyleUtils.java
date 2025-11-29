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
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.common.use.util.StringUtils;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.C4053R;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.List;

/* loaded from: classes10.dex */
public class TextStyleUtils {
    public static SpannableString specifyColorStyle(Context context, String str, int i) {
        int color = ContextCompat.getColor(context, i);
        SpannableString spannableString = new SpannableString(String.valueOf(str));
        spannableString.setSpan(new ForegroundColorSpan(color), 0, spannableString.length(), 33);
        return spannableString;
    }

    public static SpannableString specifyColorAndBoldStyle(Context context, String str, int i) {
        int color = ContextCompat.getColor(context, i);
        SpannableString spannableString = new SpannableString(String.valueOf(str));
        spannableString.setSpan(new ForegroundColorSpan(color), 0, spannableString.length(), 33);
        spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
        return spannableString;
    }

    public static SpannableString specifyColorAndBoldAndSizeStyle(Context context, String str, int i, int i2) {
        int color = ContextCompat.getColor(context, i);
        SpannableString spannableString = new SpannableString(String.valueOf(str));
        spannableString.setSpan(new ForegroundColorSpan(color), 0, spannableString.length(), 33);
        spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
        spannableString.setSpan(new AbsoluteSizeSpan((int) DeviceUtils.dpToPixel(context, i2)), 0, spannableString.length(), 34);
        return spannableString;
    }

    public static SpannableString specifyColorAndSizeStyle(Context context, String str, int i, int i2) {
        int color = ContextCompat.getColor(context, i);
        SpannableString spannableString = new SpannableString(String.valueOf(str));
        spannableString.setSpan(new ForegroundColorSpan(color), 0, spannableString.length(), 33);
        spannableString.setSpan(new AbsoluteSizeSpan((int) DeviceUtils.dpToPixel(context, i2)), 0, spannableString.length(), 34);
        return spannableString;
    }

    public static void setSelectStyleText(final Context context, String str, String str2, final int i, TextView textView, final View.OnClickListener onClickListener, final boolean z) {
        int indexOf = str.indexOf(str2);
        int length = str2.length() + indexOf;
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, i)), indexOf, length, 34);
        spannableString.setSpan(new ClickableSpan() { // from class: com.seven.movie.commonres.utils.TextStyleUtils.1
            @Override // android.text.style.ClickableSpan
            public void onClick(@NonNull View view) {
                View.OnClickListener onClickListener2 = onClickListener;
                if (onClickListener2 != null) {
                    onClickListener2.onClick(view);
                }
                if (view instanceof TextView) {
                    ((TextView) view).setHighlightColor(context.getResources().getColor(17170445));
                }
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint textPaint) {
                if (z) {
                    super.updateDrawState(textPaint);
                }
                textPaint.clearShadowLayer();
                textPaint.setColor(ContextCompat.getColor(context, i));
                textPaint.setUnderlineText(z);
            }
        }, indexOf, length, 34);
        textView.setText(spannableString);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public static void setSelectStyleText(Context context, String str, String str2, int i, TextView textView, View.OnClickListener onClickListener) {
        setSelectStyleText(context, str, str2, i, textView, onClickListener, true);
    }

    public static SpannableString getSelectStyleText(Context context, String str, String str2, int i) {
        int indexOf = str.indexOf(str2);
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, i)), indexOf, str2.length() + indexOf, 34);
        return spannableString;
    }

    public static void setSelectStyleText(Context context, int i, int i2, int i3, TextView textView, View.OnClickListener onClickListener) {
        setSelectStyleText(context, context.getResources().getString(i), context.getResources().getString(i2), i3, textView, onClickListener);
    }

    public static SpannableString setTextSizeStyle(Context context, String str, int i, int i2, int i3) {
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new AbsoluteSizeSpan((int) DeviceUtils.dpToPixel(context, i)), i2, i3, 34);
        return spannableString;
    }

    public static void setBuyCodeStyleText(Context context, String str, TextView textView) {
        textView.setText(setTextSizeStyle(context, str, 14, 0, 1));
    }

    public static void setBuyCodeStyleText(Context context, String str, TextView textView, int i) {
        textView.setText(setTextSizeStyle(context, str, i, 0, 1));
    }

    public static void setMiddleStrokeStyleText(Context context, String str, TextView textView) {
        SpannableString textSizeStyle = setTextSizeStyle(context, str, 14, 0, 1);
        textSizeStyle.setSpan(new StrikethroughSpan(), 0, str.length(), 18);
        textView.setText(textSizeStyle);
    }

    public static void setQrSelectStyleText(final Context context, String str, String str2, String str3, int i, TextView textView, final View.OnClickListener onClickListener) {
        int indexOf = str.indexOf(str2);
        int length = str2.length() + indexOf;
        int indexOf2 = str.indexOf(str3);
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ClickableSpan() { // from class: com.seven.movie.commonres.utils.TextStyleUtils.2
            @Override // android.text.style.ClickableSpan
            public void onClick(@NonNull View view) {
                onClickListener.onClick(view);
                if (view instanceof TextView) {
                    ((TextView) view).setHighlightColor(context.getResources().getColor(17170445));
                }
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint textPaint) {
                super.updateDrawState(textPaint);
                textPaint.clearShadowLayer();
            }
        }, indexOf, length, 34);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, i)), indexOf, length, 34);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, i)), indexOf2, str3.length() + indexOf2, 34);
        textView.setText(spannableString);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public static void setDBScoreText(Context context, TextView textView, String str) {
        int indexOf = str.indexOf(".");
        int length = str.length();
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new AbsoluteSizeSpan((int) DeviceUtils.dpToPixel(context, 18.0f)), 0, indexOf, 34);
        spannableString.setSpan(new AbsoluteSizeSpan((int) DeviceUtils.dpToPixel(context, 12.0f)), indexOf, length, 34);
        textView.setText(spannableString);
    }

    public static void setSpecialPrice(Context context, TextView textView, String str, String str2, int i, int i2) {
        String str3 = str + str2;
        int length = str.length();
        int length2 = str3.length();
        SpannableString spannableString = new SpannableString(str3);
        spannableString.setSpan(new AbsoluteSizeSpan((int) DeviceUtils.dpToPixel(context, i)), 0, length, 34);
        spannableString.setSpan(new AbsoluteSizeSpan((int) DeviceUtils.dpToPixel(context, i2)), length, length2, 34);
        textView.setText(spannableString);
    }

    public static SpannableString setMySelectStyleText(Context context, String str, int i, int i2, int i3) {
        int length = str.length();
        int length2 = String.valueOf(i).length() + length;
        SpannableString spannableString = new SpannableString(str + i);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, i3)), length, length2, 34);
        spannableString.setSpan(new AbsoluteSizeSpan((int) DeviceUtils.dpToPixel(context, (float) i2)), length, length2, 34);
        return spannableString;
    }

    public static SpannableString setBalanceStyleText(Context context, String str) {
        String str2 = "我的余额:" + str;
        int length = str2.length();
        SpannableString spannableString = new SpannableString(str2);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, C4053R.C4056color.text_66)), 0, 5, 34);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, C4053R.C4056color.public_color_e3ad4c)), 5, length, 34);
        return spannableString;
    }

    public static SpannableString setVipStyleText(Context context, String str, String str2, int i) {
        int indexOf = str.indexOf(str2);
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, i)), indexOf, str2.length() + indexOf, 34);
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
        SpannableString spannableString = new SpannableString(str + str2);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, i)), 0, length, 34);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, i2)), length, length2, 34);
        spannableString.setSpan(new AbsoluteSizeSpan((int) DeviceUtils.dpToPixel(context, (float) i3)), 0, length, 34);
        spannableString.setSpan(new AbsoluteSizeSpan((int) DeviceUtils.dpToPixel(context, i4)), length, length2, 34);
        return spannableString;
    }

    public static SpannableString setTwoDifferentBoldTextStyle(Context context, String str, String str2, int i, int i2, int i3, int i4, String str3) {
        SpannableString twoDifferentTextStyle = setTwoDifferentTextStyle(context, str, str2, i, i2, i3, i4);
        int length = str3.length();
        int indexOf = (str + str2).indexOf(str3);
        if (indexOf != -1) {
            twoDifferentTextStyle.setSpan(new StyleSpan(1), indexOf, length + indexOf, 34);
        }
        return twoDifferentTextStyle;
    }

    public static SpannableString setMyMoneyStyleText(Context context, String str) {
        return setTwoDifferentTextStyle(context, str, "元", C4053R.C4056color.public_white, C4053R.C4056color.text_cc, 18, 11);
    }

    public static SpannableString setTwoDifferentBoldTextStyle(Context context, String str) {
        int i = C4053R.C4056color.public_color_e3ad4c;
        return setTwoDifferentBoldTextStyle(context, str, "元", i, i, 22, 14, str);
    }

    public static SpannableString setStyleRechargeMoneyText(Context context, String str, String str2) {
        return setTwoDifferentTextStyle(context, str, str2, C4053R.C4056color.text_title, C4053R.C4056color.text_9f, 16, 12);
    }

    public static void setIssuerText(TextView textView, TextView textView2, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            textView2.setText(StringUtils.emptyString(str2));
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        TextPaint paint = textView.getPaint();
        TextPaint paint2 = textView2.getPaint();
        float measureText = paint.measureText(str);
        int dpToPixel = (int) ((measureText + (DeviceUtils.dpToPixel(textView.getContext(), 4.0f) * 2.0f)) / paint2.measureText(ConstantUtils.PLACEHOLDER_STR_ONE));
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < dpToPixel + 2; i++) {
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        }
        sb.append(str2);
        textView.setText(str);
        textView2.setText(sb.toString());
    }

    public static SpannableString setStyleMultiParams(Context context, String str, List<String> list, int i) {
        SpannableString spannableString = new SpannableString(str);
        for (int i2 = 0; i2 < list.size(); i2++) {
            spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, i)), str.indexOf(list.get(i2)), str.indexOf(list.get(i2)) + list.get(i2).length(), 34);
        }
        return spannableString;
    }

    public static SpannableString setStyleLevelCenterLikeNum(Context context, String str, String str2, String str3, int i, int i2, int i3, int i4) {
        int indexOf = str.indexOf(str2);
        int indexOf2 = str.indexOf(str3);
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, i)), indexOf, str2.length() + indexOf, 34);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, i2)), indexOf2, str3.length() + indexOf2, 34);
        spannableString.setSpan(new AbsoluteSizeSpan((int) DeviceUtils.dpToPixel(context, i3)), indexOf, str2.length() + indexOf, 34);
        spannableString.setSpan(new AbsoluteSizeSpan((int) DeviceUtils.dpToPixel(context, i4)), indexOf2, str3.length() + indexOf2, 34);
        spannableString.setSpan(new StyleSpan(1), indexOf, str2.length() + indexOf, 34);
        return spannableString;
    }

    public static SpannableString setStyleMyBalance(Context context, String str, String str2, String str3, int i, int i2, int i3, int i4) {
        int indexOf = str.indexOf(str2);
        int indexOf2 = str.indexOf(str3);
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, i)), indexOf, str2.length() + indexOf, 34);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, i2)), indexOf2, str3.length() + indexOf2, 34);
        spannableString.setSpan(new AbsoluteSizeSpan((int) DeviceUtils.dpToPixel(context, i3)), indexOf, str2.length() + indexOf, 34);
        spannableString.setSpan(new AbsoluteSizeSpan((int) DeviceUtils.dpToPixel(context, i4)), indexOf2, str3.length() + indexOf2, 34);
        spannableString.setSpan(new StyleSpan(1), indexOf, str2.length() + indexOf, 34);
        spannableString.setSpan(new StyleSpan(0), str2.length(), str2.length() + indexOf2, 34);
        return spannableString;
    }

    public static void addTagToTextView(Activity activity, TextView textView, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        String str3 = str + str2;
        LinearLayout linearLayout = new LinearLayout(activity);
        TextView textView2 = new TextView(activity);
        textView2.setText(str2);
        textView2.setBackground(activity.getResources().getDrawable(C4053R.C4057drawable.tv_video_ad_bg));
        textView2.setTextSize(2, 9.0f);
        textView2.setTextColor(ContextCompat.getColor(activity, C4053R.C4056color.white_transparent_80));
        textView2.setIncludeFontPadding(false);
        int dpToPixel = (int) DeviceUtils.dpToPixel(activity, 6.0f);
        int dpToPixel2 = (int) DeviceUtils.dpToPixel(activity, 2.0f);
        textView2.setPadding(dpToPixel, dpToPixel2, dpToPixel, dpToPixel2);
        textView2.setGravity(16);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = (int) DeviceUtils.dpToPixel(activity, 10.0f);
        layoutParams.bottomMargin = (int) DeviceUtils.dpToPixel(activity, 6.0f);
        linearLayout.addView(textView2, layoutParams);
        linearLayout.setDrawingCacheEnabled(true);
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        linearLayout.layout(0, 0, textView2.getMeasuredWidth() + ((int) DeviceUtils.dpToPixel(activity, 12.0f)), textView2.getMeasuredHeight() + ((int) DeviceUtils.dpToPixel(activity, 1.0f)));
        Bitmap createBitmap = Bitmap.createBitmap(linearLayout.getDrawingCache());
        linearLayout.destroyDrawingCache();
        ImageSpan imageSpan = new ImageSpan(activity, createBitmap);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str3);
        spannableStringBuilder.setSpan(imageSpan, str.length(), str3.length(), 34);
        textView.setText(spannableStringBuilder);
    }
}
