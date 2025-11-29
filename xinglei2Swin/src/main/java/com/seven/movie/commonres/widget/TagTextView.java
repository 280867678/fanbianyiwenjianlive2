package com.seven.movie.commonres.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.ViewGroup.LayoutParams;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.jess.arms.utils.DeviceUtils;

public class TagTextView extends TextView {
    public TagTextView(Context context) {
        super(context);
    }

    public TagTextView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public TagTextView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public void addTagToTextView(TextView textView, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(str2);
        Object stringBuilder2 = stringBuilder.toString();
        LinearLayout linearLayout = new LinearLayout(getContext());
        View textView2 = new TextView(getContext());
        textView2.setText(str2);
        textView2.setTextSize(12.0f);
        textView2.setTextColor(Color.parseColor("#FDA413"));
        textView2.setIncludeFontPadding(false);
        textView2.setPadding((int) DeviceUtils.dpToPixel(getContext(), 6.0f), 0, (int) DeviceUtils.dpToPixel(getContext(), 6.0f), 0);
        textView2.setHeight((int) DeviceUtils.dpToPixel(getContext(), 17.0f));
        textView2.setGravity(16);
        LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = (int) DeviceUtils.dpToPixel(getContext(), 6.0f);
        layoutParams.bottomMargin = (int) DeviceUtils.dpToPixel(getContext(), 3.0f);
        linearLayout.addView(textView2, layoutParams);
        linearLayout.setDrawingCacheEnabled(true);
        linearLayout.measure(MeasureSpec.makeMeasureSpec(0, 0), MeasureSpec.makeMeasureSpec(0, 0));
        linearLayout.layout(0, 0, textView2.getMeasuredWidth() + ((int) DeviceUtils.dpToPixel(getContext(), 9.0f)), textView2.getMeasuredHeight());
        str2 = Bitmap.createBitmap(linearLayout.getDrawingCache());
        linearLayout.destroyDrawingCache();
        ImageSpan imageSpan = new ImageSpan(getContext(), str2);
        str2 = new SpannableStringBuilder(stringBuilder2);
        str2.setSpan(imageSpan, str.length(), stringBuilder2.length(), 34);
        textView.setText(str2);
    }
}
