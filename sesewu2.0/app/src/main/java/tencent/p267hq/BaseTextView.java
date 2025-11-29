package tencent.p267hq;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;

/* renamed from: tencent.hq.a */
/* loaded from: classes.dex */
public class BaseTextView extends TextView {

    /* renamed from: i */
    public static final int[] f10415i = {16843103, 16843288, 16843287, 16843091, 16843101};

    /* renamed from: a */
    public boolean f10416a;

    /* renamed from: b */
    public boolean f10417b;

    /* renamed from: c */
    public float f10418c;

    /* renamed from: d */
    public float f10419d;

    /* renamed from: e */
    public int f10420e;

    /* renamed from: f */
    public boolean f10421f;

    /* renamed from: g */
    public boolean f10422g;

    /* renamed from: h */
    public boolean f10423h;

    public BaseTextView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public boolean m8233a(CharSequence charSequence, int i, int i2) {
        if (i2 >= charSequence.length()) {
            return false;
        }
        CharSequence subSequence = charSequence.subSequence(i, i2);
        return TextUtils.equals(subSequence, "\t") || TextUtils.equals(subSequence, " ") || FitTextHelper.f10424b.contains(subSequence);
    }

    @TargetApi(16)
    public boolean getIncludeFontPaddingCompat() {
        return getIncludeFontPadding();
    }

    @TargetApi(16)
    public float getLineSpacingExtraCompat() {
        return getLineSpacingExtra();
    }

    @TargetApi(16)
    public float getLineSpacingMultiplierCompat() {
        return getLineSpacingMultiplier();
    }

    @TargetApi(16)
    public int getMaxLinesCompat() {
        return getMaxLines();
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
        return FitTextHelper.m8229d(this);
    }

    @Override // android.widget.TextView
    public boolean isSingleLine() {
        return this.f10416a;
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Layout layout;
        int i;
        int i2;
        int i3;
        if (!this.f10422g || this.f10416a) {
            super.onDraw(canvas);
            return;
        }
        TextPaint paint = getPaint();
        float textWidth = getTextWidth();
        int i4 = 1;
        if (getPaint().getTextSkewX() != 0.0f) {
            textWidth -= getPaint().measureText("a");
        }
        float f = textWidth;
        CharSequence text = getText();
        Layout layout2 = getLayout();
        if (layout2 == null) {
            layout2 = FitTextHelper.m8230c(this, getText(), getPaint());
        }
        Layout layout3 = layout2;
        int lineCount = layout3.getLineCount();
        int i5 = 0;
        while (i5 < lineCount) {
            int lineStart = layout3.getLineStart(i5);
            int lineEnd = layout3.getLineEnd(i5);
            float lineLeft = layout3.getLineLeft(i5);
            int i6 = i5 + 1;
            int lineHeight = (getLineHeight() * i6) + layout3.getTopPadding();
            CharSequence subSequence = text.subSequence(lineStart, lineEnd);
            if (subSequence.length() == 0) {
                i = i4;
                layout = layout3;
            } else {
                if (this.f10421f) {
                    if (TextUtils.equals(subSequence.subSequence(subSequence.length() - i4, subSequence.length()), " ")) {
                        i2 = 0;
                        subSequence = subSequence.subSequence(0, subSequence.length() - 1);
                    } else {
                        i2 = 0;
                    }
                    layout = layout3;
                    i3 = 1;
                    if (TextUtils.equals(subSequence.subSequence(i2, 1), " ")) {
                        subSequence = subSequence.subSequence(1, subSequence.length() - 1);
                    }
                } else {
                    i3 = i4;
                    layout = layout3;
                    i2 = 0;
                }
                float measureText = getPaint().measureText(text, lineStart, lineEnd);
                if (((i5 >= lineCount + (-1) || !TextUtils.equals(text.subSequence(lineEnd + (-1), lineEnd), " ")) ? i2 : i3) == 0 || f <= measureText) {
                    i = i3;
                    canvas.drawText(subSequence, 0, subSequence.length(), lineLeft, lineHeight, paint);
                } else {
                    int length = subSequence.length();
                    int i7 = i2;
                    int i8 = i7;
                    while (i7 < length) {
                        int i9 = i7 + 1;
                        if (m8233a(subSequence, i7, i9)) {
                            i8++;
                        }
                        i7 = i9;
                    }
                    float f2 = (f - measureText) / i8;
                    int i10 = i2;
                    while (i10 < subSequence.length()) {
                        int i11 = i10 + 1;
                        float measureText2 = getPaint().measureText(subSequence, i10, i11);
                        canvas.drawText(subSequence, i10, i11, lineLeft, lineHeight, getPaint());
                        lineLeft += measureText2;
                        if (m8233a(subSequence, i11, i10 + 2)) {
                            lineLeft += f2 / 2.0f;
                        }
                        if (m8233a(subSequence, i10, i11)) {
                            lineLeft = (f2 / 2.0f) + lineLeft;
                        }
                        i10 = i11;
                    }
                    i = i3;
                }
            }
            i4 = i;
            i5 = i6;
            layout3 = layout;
        }
    }

    public void setBoldText(boolean z) {
        getPaint().setFakeBoldText(z);
    }

    @Override // android.widget.TextView
    public void setIncludeFontPadding(boolean z) {
        super.setIncludeFontPadding(z);
        this.f10417b = z;
    }

    public void setItalicText(boolean z) {
        getPaint().setTextSkewX(z ? -0.25f : 0.0f);
    }

    public void setJustify(boolean z) {
        this.f10422g = z;
    }

    public void setKeepWord(boolean z) {
        this.f10423h = z;
    }

    public void setLineEndNoSpace(boolean z) {
        this.f10421f = z;
    }

    @Override // android.widget.TextView
    public void setLineSpacing(float f, float f2) {
        super.setLineSpacing(f, f2);
        this.f10419d = f;
        this.f10418c = f2;
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        super.setMaxLines(i);
        this.f10420e = i;
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z) {
        super.setSingleLine(z);
        this.f10416a = z;
    }

    public BaseTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10416a = false;
        this.f10417b = true;
        this.f10418c = 1.0f;
        this.f10419d = 0.0f;
        this.f10420e = Integer.MAX_VALUE;
        this.f10421f = true;
        this.f10422g = false;
        this.f10423h = true;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f10415i);
            this.f10416a = obtainStyledAttributes.getBoolean(16843101, this.f10416a);
            obtainStyledAttributes.recycle();
        }
    }

    public BaseTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        this.f10416a = false;
        this.f10417b = true;
        this.f10418c = 1.0f;
        this.f10419d = 0.0f;
        this.f10420e = Integer.MAX_VALUE;
        this.f10421f = true;
        this.f10422g = false;
        this.f10423h = true;
    }
}
