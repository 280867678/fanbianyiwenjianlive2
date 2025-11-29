package com.hex.wanshiwu.widgets.fittext;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.os.Build;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;

/* loaded from: classes2.dex */
public class BaseTextView extends TextView {

    /* renamed from: a */
    public static final int[] f32441a = {16843103, 16843288, 16843287, 16843091, 16843101};

    /* renamed from: b */
    public boolean f32442b;

    /* renamed from: c */
    public boolean f32443c;

    /* renamed from: d */
    public float f32444d;

    /* renamed from: e */
    public float f32445e;

    /* renamed from: f */
    public int f32446f;

    /* renamed from: g */
    public boolean f32447g;

    /* renamed from: h */
    public boolean f32448h;

    /* renamed from: i */
    public boolean f32449i;

    public BaseTextView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public boolean m8750a() {
        return getPaint().getTextSkewX() != 0.0f;
    }

    /* renamed from: b */
    public boolean m8747b() {
        return this.f32449i;
    }

    @TargetApi(16)
    public boolean getIncludeFontPaddingCompat() {
        if (Build.VERSION.SDK_INT >= 16) {
            return getIncludeFontPadding();
        }
        return this.f32443c;
    }

    @TargetApi(16)
    public float getLineSpacingExtraCompat() {
        if (Build.VERSION.SDK_INT >= 16) {
            return getLineSpacingExtra();
        }
        return this.f32445e;
    }

    @TargetApi(16)
    public float getLineSpacingMultiplierCompat() {
        if (Build.VERSION.SDK_INT >= 16) {
            return getLineSpacingMultiplier();
        }
        return this.f32444d;
    }

    @TargetApi(16)
    public int getMaxLinesCompat() {
        if (Build.VERSION.SDK_INT >= 16) {
            return getMaxLines();
        }
        return this.f32446f;
    }

    public int getTextHeight() {
        return (getMeasuredHeight() - getCompoundPaddingTop()) - getCompoundPaddingBottom();
    }

    public float getTextLineHeight() {
        return getLineHeight();
    }

    public TextView getTextView() {
        return this;
    }

    public int getTextWidth() {
        return FitTextHelper.m8741b(this);
    }

    @Override // android.widget.TextView
    public boolean isSingleLine() {
        return this.f32442b;
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Layout layout;
        boolean z;
        int i;
        if (!this.f32448h || this.f32442b) {
            super.onDraw(canvas);
            return;
        }
        TextPaint paint = getPaint();
        float textWidth = getTextWidth();
        if (m8750a()) {
            textWidth -= getPaint().measureText("a");
        }
        float f = textWidth;
        CharSequence text = getText();
        Layout layout2 = getLayout();
        if (layout2 == null) {
            layout2 = FitTextHelper.m8743a(this, getText(), getPaint());
        }
        Layout layout3 = layout2;
        int lineCount = layout3.getLineCount();
        int i2 = 0;
        while (i2 < lineCount) {
            int lineStart = layout3.getLineStart(i2);
            int lineEnd = layout3.getLineEnd(i2);
            float lineLeft = layout3.getLineLeft(i2);
            int i3 = i2 + 1;
            int topPadding = layout3.getTopPadding() + (getLineHeight() * i3);
            CharSequence subSequence = text.subSequence(lineStart, lineEnd);
            if (subSequence.length() == 0) {
                layout = layout3;
            } else {
                if (this.f32447g) {
                    if (TextUtils.equals(subSequence.subSequence(subSequence.length() - 1, subSequence.length()), " ")) {
                        i = 0;
                        subSequence = subSequence.subSequence(0, subSequence.length() - 1);
                    } else {
                        i = 0;
                    }
                    layout = layout3;
                    z = true;
                    if (TextUtils.equals(subSequence.subSequence(i, 1), " ")) {
                        subSequence = subSequence.subSequence(1, subSequence.length() - 1);
                    }
                } else {
                    layout = layout3;
                    z = true;
                }
                float measureText = getPaint().measureText(text, lineStart, lineEnd);
                if (i2 >= lineCount - 1 || !m8746b(text.subSequence(lineEnd - 1, lineEnd))) {
                    z = false;
                }
                if (!z || f <= measureText) {
                    canvas.drawText(subSequence, 0, subSequence.length(), lineLeft, topPadding, paint);
                } else {
                    float a = (f - measureText) / m8749a(subSequence);
                    int i4 = 0;
                    while (i4 < subSequence.length()) {
                        int i5 = i4 + 1;
                        float measureText2 = getPaint().measureText(subSequence, i4, i5);
                        canvas.drawText(subSequence, i4, i5, lineLeft, topPadding, getPaint());
                        lineLeft += measureText2;
                        if (m8748a(subSequence, i5, i4 + 2)) {
                            lineLeft += a / 2.0f;
                        }
                        if (m8748a(subSequence, i4, i5)) {
                            lineLeft += a / 2.0f;
                        }
                        i4 = i5;
                    }
                }
            }
            i2 = i3;
            layout3 = layout;
        }
    }

    public void setBoldText(boolean z) {
        getPaint().setFakeBoldText(z);
    }

    @Override // android.widget.TextView
    public void setIncludeFontPadding(boolean z) {
        super.setIncludeFontPadding(z);
        this.f32443c = z;
    }

    public void setItalicText(boolean z) {
        getPaint().setTextSkewX(z ? -0.25f : 0.0f);
    }

    public void setJustify(boolean z) {
        this.f32448h = z;
    }

    public void setKeepWord(boolean z) {
        this.f32449i = z;
    }

    public void setLineEndNoSpace(boolean z) {
        this.f32447g = z;
    }

    @Override // android.widget.TextView
    public void setLineSpacing(float f, float f2) {
        super.setLineSpacing(f, f2);
        this.f32445e = f;
        this.f32444d = f2;
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        super.setMaxLines(i);
        this.f32446f = i;
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z) {
        super.setSingleLine(z);
        this.f32442b = z;
    }

    public BaseTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f32442b = false;
        this.f32443c = true;
        this.f32444d = 1.0f;
        this.f32445e = 0.0f;
        this.f32446f = Integer.MAX_VALUE;
        this.f32447g = true;
        this.f32448h = false;
        this.f32449i = true;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f32441a);
            if (Build.VERSION.SDK_INT < 16) {
                this.f32443c = obtainStyledAttributes.getBoolean(obtainStyledAttributes.getIndex(0), this.f32443c);
                this.f32444d = obtainStyledAttributes.getFloat(obtainStyledAttributes.getIndex(1), this.f32444d);
                this.f32445e = obtainStyledAttributes.getDimensionPixelSize(obtainStyledAttributes.getIndex(2), (int) this.f32445e);
                this.f32446f = obtainStyledAttributes.getInteger(obtainStyledAttributes.getIndex(3), this.f32446f);
            }
            this.f32442b = obtainStyledAttributes.getBoolean(16843101, this.f32442b);
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: a */
    public int m8749a(CharSequence charSequence) {
        int length = charSequence.length();
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i + 1;
            if (m8748a(charSequence, i, i3)) {
                i2++;
            }
            i = i3;
        }
        return i2;
    }

    /* renamed from: b */
    public boolean m8746b(CharSequence charSequence) {
        return TextUtils.equals(charSequence, " ");
    }

    /* renamed from: a */
    public boolean m8748a(CharSequence charSequence, int i, int i2) {
        if (i2 >= charSequence.length()) {
            return false;
        }
        CharSequence subSequence = charSequence.subSequence(i, i2);
        return TextUtils.equals(subSequence, "\t") || TextUtils.equals(subSequence, " ") || FitTextHelper.f32450a.contains(subSequence);
    }

    public BaseTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        this.f32442b = false;
        this.f32443c = true;
        this.f32444d = 1.0f;
        this.f32445e = 0.0f;
        this.f32446f = Integer.MAX_VALUE;
        this.f32447g = true;
        this.f32448h = false;
        this.f32449i = true;
    }
}
