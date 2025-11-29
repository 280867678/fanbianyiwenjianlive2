package com.qq.ssw.widgets.fittext;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.qq.ssw6.R;
import java.util.Objects;
import tencent.p267hq.BaseTextView;
import tencent.p267hq.FitTextHelper;

/* renamed from: com.qq.ssw.widgets.fittext.FitTextView */
/* loaded from: classes.dex */
public class FitTextView extends BaseTextView {

    /* renamed from: j */
    public boolean f3207j;

    /* renamed from: k */
    public boolean f3208k;

    /* renamed from: l */
    public float f3209l;

    /* renamed from: m */
    public float f3210m;

    /* renamed from: n */
    public float f3211n;

    /* renamed from: o */
    public CharSequence f3212o;

    /* renamed from: p */
    public volatile boolean f3213p;

    /* renamed from: q */
    public FitTextHelper f3214q;

    public FitTextView(Context context) {
        this(context, null);
    }

    /* renamed from: b */
    public void m11348b(CharSequence charSequence) {
        float f;
        if (this.f3208k && this.f3207j && !this.f3213p && !this.f10416a && !TextUtils.isEmpty(charSequence)) {
            this.f3213p = true;
            TextPaint paint = getPaint();
            FitTextHelper fitTextHelper = getFitTextHelper();
            float f2 = this.f3211n;
            float f3 = this.f3210m;
            Objects.requireNonNull(fitTextHelper);
            if (TextUtils.isEmpty(charSequence)) {
                if (paint != null) {
                    f = paint.getTextSize();
                } else {
                    BaseTextView aVar = fitTextHelper.f10425a;
                    if (aVar != null) {
                        f = aVar.getTextSize();
                    }
                }
                super.setTextSize(0, f);
                super.setText(getFitTextHelper().m8231b(charSequence, getPaint()));
                this.f3213p = false;
            }
            TextPaint textPaint = new TextPaint(paint);
            while (Math.abs(f2 - f3) > 0.001f) {
                textPaint.setTextSize((f3 + f2) / 2.0f);
                CharSequence b = fitTextHelper.m8231b(charSequence, textPaint);
                boolean isSingleLine = fitTextHelper.f10425a.isSingleLine();
                int maxLinesCompat = fitTextHelper.f10425a.getMaxLinesCompat();
                float lineSpacingExtraCompat = fitTextHelper.f10425a.getLineSpacingExtraCompat() * fitTextHelper.f10425a.getLineSpacingMultiplierCompat();
                int textHeight = fitTextHelper.f10425a.getTextHeight();
                if (!isSingleLine) {
                    textHeight += Math.round(lineSpacingExtraCompat);
                }
                int max = isSingleLine ? 1 : Math.max(1, maxLinesCompat);
                StaticLayout c = FitTextHelper.m8230c(fitTextHelper.f10425a.getTextView(), b, textPaint);
                if (c.getLineCount() <= max && c.getHeight() <= textHeight) {
                    f3 = textPaint.getTextSize();
                } else {
                    f2 = textPaint.getTextSize();
                }
            }
            f = f3;
            super.setTextSize(0, f);
            super.setText(getFitTextHelper().m8231b(charSequence, getPaint()));
            this.f3213p = false;
        }
    }

    public FitTextHelper getFitTextHelper() {
        if (this.f3214q == null) {
            this.f3214q = new FitTextHelper(this);
        }
        return this.f3214q;
    }

    @Override // tencent.p267hq.BaseTextView
    @TargetApi(16)
    public /* bridge */ /* synthetic */ boolean getIncludeFontPaddingCompat() {
        return super.getIncludeFontPaddingCompat();
    }

    @Override // tencent.p267hq.BaseTextView
    @TargetApi(16)
    public /* bridge */ /* synthetic */ float getLineSpacingExtraCompat() {
        return super.getLineSpacingExtraCompat();
    }

    @Override // tencent.p267hq.BaseTextView
    @TargetApi(16)
    public /* bridge */ /* synthetic */ float getLineSpacingMultiplierCompat() {
        return super.getLineSpacingMultiplierCompat();
    }

    @Override // tencent.p267hq.BaseTextView
    @TargetApi(16)
    public /* bridge */ /* synthetic */ int getMaxLinesCompat() {
        return super.getMaxLinesCompat();
    }

    public float getMaxTextSize() {
        return this.f3211n;
    }

    public float getMinTextSize() {
        return this.f3210m;
    }

    public CharSequence getOriginalText() {
        return this.f3212o;
    }

    public float getOriginalTextSize() {
        return this.f3209l;
    }

    @Override // tencent.p267hq.BaseTextView
    public /* bridge */ /* synthetic */ int getTextHeight() {
        return super.getTextHeight();
    }

    @Override // tencent.p267hq.BaseTextView
    public /* bridge */ /* synthetic */ float getTextLineHeight() {
        return super.getTextLineHeight();
    }

    @Override // tencent.p267hq.BaseTextView
    public /* bridge */ /* synthetic */ TextView getTextView() {
        return super.getTextView();
    }

    @Override // tencent.p267hq.BaseTextView
    public /* bridge */ /* synthetic */ int getTextWidth() {
        return super.getTextWidth();
    }

    @Override // tencent.p267hq.BaseTextView, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode == 0 && mode2 == 0) {
            super.setTextSize(0, this.f3209l);
            this.f3207j = false;
            return;
        }
        this.f3207j = true;
        m11348b(getOriginalText());
    }

    @Override // tencent.p267hq.BaseTextView
    public /* bridge */ /* synthetic */ void setBoldText(boolean z) {
        super.setBoldText(z);
    }

    @Override // tencent.p267hq.BaseTextView, android.widget.TextView
    public /* bridge */ /* synthetic */ void setIncludeFontPadding(boolean z) {
        super.setIncludeFontPadding(z);
    }

    @Override // tencent.p267hq.BaseTextView
    public /* bridge */ /* synthetic */ void setItalicText(boolean z) {
        super.setItalicText(z);
    }

    @Override // tencent.p267hq.BaseTextView
    public /* bridge */ /* synthetic */ void setJustify(boolean z) {
        super.setJustify(z);
    }

    @Override // tencent.p267hq.BaseTextView
    public /* bridge */ /* synthetic */ void setKeepWord(boolean z) {
        super.setKeepWord(z);
    }

    @Override // tencent.p267hq.BaseTextView
    public /* bridge */ /* synthetic */ void setLineEndNoSpace(boolean z) {
        super.setLineEndNoSpace(z);
    }

    @Override // tencent.p267hq.BaseTextView, android.widget.TextView
    public /* bridge */ /* synthetic */ void setMaxLines(int i) {
        super.setMaxLines(i);
    }

    public void setMaxTextSize(float f) {
        this.f3211n = f;
    }

    public void setMinTextSize(float f) {
        this.f3210m = f;
    }

    public void setNeedFit(boolean z) {
        this.f3208k = z;
    }

    @Override // tencent.p267hq.BaseTextView, android.widget.TextView
    public /* bridge */ /* synthetic */ void setSingleLine(boolean z) {
        super.setSingleLine(z);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        this.f3212o = charSequence;
        super.setText(charSequence, bufferType);
        m11348b(charSequence);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        super.setTextSize(i, f);
        this.f3209l = getTextSize();
    }

    public FitTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FitTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f3207j = false;
        this.f3208k = true;
        this.f3209l = 0.0f;
        this.f3213p = false;
        float textSize = getTextSize();
        this.f3209l = textSize;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.ftMaxTextSize, R.attr.ftMinTextSize});
            this.f3211n = obtainStyledAttributes.getDimension(0, this.f3209l * 2.0f);
            this.f3210m = obtainStyledAttributes.getDimension(1, this.f3209l / 2.0f);
            obtainStyledAttributes.recycle();
            return;
        }
        this.f3210m = textSize;
        this.f3211n = textSize;
    }
}
