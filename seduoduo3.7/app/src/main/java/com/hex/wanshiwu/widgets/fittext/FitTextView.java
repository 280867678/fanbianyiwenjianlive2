package com.hex.wanshiwu.widgets.fittext;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.aiyouni.sdd67.R;

/* loaded from: classes2.dex */
public class FitTextView extends BaseTextView {

    /* renamed from: j */
    public boolean f32453j;

    /* renamed from: k */
    public boolean f32454k;

    /* renamed from: l */
    public float f32455l;

    /* renamed from: m */
    public float f32456m;

    /* renamed from: n */
    public float f32457n;

    /* renamed from: o */
    public CharSequence f32458o;

    /* renamed from: p */
    public volatile boolean f32459p;

    /* renamed from: q */
    public FitTextHelper f32460q;

    public FitTextView(Context context) {
        this(context, null);
    }

    /* renamed from: c */
    public void m8737c(CharSequence charSequence) {
        if (this.f32454k && this.f32453j && !this.f32459p && !this.f32442b && !TextUtils.isEmpty(charSequence)) {
            this.f32459p = true;
            super.setTextSize(0, getFitTextHelper().m8745a(getPaint(), charSequence, this.f32457n, this.f32456m));
            super.setText(getFitTextHelper().m8742a(charSequence, getPaint()));
            this.f32459p = false;
        }
    }

    public FitTextHelper getFitTextHelper() {
        if (this.f32460q == null) {
            this.f32460q = new FitTextHelper(this);
        }
        return this.f32460q;
    }

    @Override // com.hex.wanshiwu.widgets.fittext.BaseTextView
    @TargetApi(16)
    public /* bridge */ /* synthetic */ boolean getIncludeFontPaddingCompat() {
        return super.getIncludeFontPaddingCompat();
    }

    @Override // com.hex.wanshiwu.widgets.fittext.BaseTextView
    @TargetApi(16)
    public /* bridge */ /* synthetic */ float getLineSpacingExtraCompat() {
        return super.getLineSpacingExtraCompat();
    }

    @Override // com.hex.wanshiwu.widgets.fittext.BaseTextView
    @TargetApi(16)
    public /* bridge */ /* synthetic */ float getLineSpacingMultiplierCompat() {
        return super.getLineSpacingMultiplierCompat();
    }

    @Override // com.hex.wanshiwu.widgets.fittext.BaseTextView
    @TargetApi(16)
    public /* bridge */ /* synthetic */ int getMaxLinesCompat() {
        return super.getMaxLinesCompat();
    }

    public float getMaxTextSize() {
        return this.f32457n;
    }

    public float getMinTextSize() {
        return this.f32456m;
    }

    public CharSequence getOriginalText() {
        return this.f32458o;
    }

    public float getOriginalTextSize() {
        return this.f32455l;
    }

    @Override // com.hex.wanshiwu.widgets.fittext.BaseTextView
    public /* bridge */ /* synthetic */ int getTextHeight() {
        return super.getTextHeight();
    }

    @Override // com.hex.wanshiwu.widgets.fittext.BaseTextView
    public /* bridge */ /* synthetic */ float getTextLineHeight() {
        return super.getTextLineHeight();
    }

    @Override // com.hex.wanshiwu.widgets.fittext.BaseTextView
    public /* bridge */ /* synthetic */ TextView getTextView() {
        super.getTextView();
        return this;
    }

    @Override // com.hex.wanshiwu.widgets.fittext.BaseTextView
    public /* bridge */ /* synthetic */ int getTextWidth() {
        return super.getTextWidth();
    }

    @Override // com.hex.wanshiwu.widgets.fittext.BaseTextView, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode == 0 && mode2 == 0) {
            super.setTextSize(0, this.f32455l);
            this.f32453j = false;
            return;
        }
        this.f32453j = true;
        m8737c(getOriginalText());
    }

    @Override // com.hex.wanshiwu.widgets.fittext.BaseTextView
    public /* bridge */ /* synthetic */ void setBoldText(boolean z) {
        super.setBoldText(z);
    }

    @Override // com.hex.wanshiwu.widgets.fittext.BaseTextView, android.widget.TextView
    public /* bridge */ /* synthetic */ void setIncludeFontPadding(boolean z) {
        super.setIncludeFontPadding(z);
    }

    @Override // com.hex.wanshiwu.widgets.fittext.BaseTextView
    public /* bridge */ /* synthetic */ void setItalicText(boolean z) {
        super.setItalicText(z);
    }

    @Override // com.hex.wanshiwu.widgets.fittext.BaseTextView
    public /* bridge */ /* synthetic */ void setJustify(boolean z) {
        super.setJustify(z);
    }

    @Override // com.hex.wanshiwu.widgets.fittext.BaseTextView
    public /* bridge */ /* synthetic */ void setKeepWord(boolean z) {
        super.setKeepWord(z);
    }

    @Override // com.hex.wanshiwu.widgets.fittext.BaseTextView
    public /* bridge */ /* synthetic */ void setLineEndNoSpace(boolean z) {
        super.setLineEndNoSpace(z);
    }

    @Override // com.hex.wanshiwu.widgets.fittext.BaseTextView, android.widget.TextView
    public /* bridge */ /* synthetic */ void setMaxLines(int i) {
        super.setMaxLines(i);
    }

    public void setMaxTextSize(float f) {
        this.f32457n = f;
    }

    public void setMinTextSize(float f) {
        this.f32456m = f;
    }

    public void setNeedFit(boolean z) {
        this.f32454k = z;
    }

    @Override // com.hex.wanshiwu.widgets.fittext.BaseTextView, android.widget.TextView
    public /* bridge */ /* synthetic */ void setSingleLine(boolean z) {
        super.setSingleLine(z);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        this.f32458o = charSequence;
        super.setText(charSequence, bufferType);
        m8737c(charSequence);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        super.setTextSize(i, f);
        this.f32455l = getTextSize();
    }

    public FitTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FitTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f32453j = false;
        this.f32454k = true;
        this.f32455l = 0.0f;
        this.f32459p = false;
        this.f32455l = getTextSize();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.ftMaxTextSize, R.attr.ftMinTextSize});
            this.f32457n = obtainStyledAttributes.getDimension(0, this.f32455l * 2.0f);
            this.f32456m = obtainStyledAttributes.getDimension(1, this.f32455l / 2.0f);
            obtainStyledAttributes.recycle();
            return;
        }
        float f = this.f32455l;
        this.f32456m = f;
        this.f32457n = f;
    }
}
