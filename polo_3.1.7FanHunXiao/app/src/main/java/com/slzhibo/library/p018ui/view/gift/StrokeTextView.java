package com.slzhibo.library.p018ui.view.gift;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.support.p004v7.widget.AppCompatTextView;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.TextView;
import com.slzhibo.library.R$styleable;

/* renamed from: com.slzhibo.library.ui.view.gift.StrokeTextView */
/* loaded from: classes2.dex */
public class StrokeTextView extends AppCompatTextView {

    /* renamed from: b */
    public TextView f7795b;

    /* renamed from: c */
    public int f7796c;

    /* renamed from: d */
    public int f7797d;

    public StrokeTextView(Context context) {
        super(context);
        this.f7795b = null;
        this.f7796c = -1;
        this.f7797d = 0;
        this.f7795b = new TextView(context);
        m14574a();
    }

    /* renamed from: a */
    public final void m14574a() {
        TextPaint paint = this.f7795b.getPaint();
        paint.setStrokeWidth(this.f7797d);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setAntiAlias(true);
        this.f7795b.setTextColor(this.f7796c);
        this.f7795b.setGravity(getGravity());
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        this.f7795b.draw(canvas);
        super.onDraw(canvas);
    }

    @Override // android.support.p004v7.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.f7795b.layout(i, i2, i3, i4);
    }

    @Override // android.support.p004v7.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        CharSequence text = this.f7795b.getText();
        if (text == null || !text.equals(getText())) {
            this.f7795b.setText(getText());
            postInvalidate();
        }
        super.onMeasure(i, i2);
        this.f7795b.measure(i, i2);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        this.f7795b.setLayoutParams(layoutParams);
    }

    public StrokeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public StrokeTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f7795b = null;
        this.f7796c = -1;
        this.f7797d = 0;
        this.f7795b = new TextView(context, attributeSet, i);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.StrokeTextView, i, 0);
        this.f7797d = obtainStyledAttributes.getDimensionPixelSize(R$styleable.StrokeTextView_strokeWidth, 0);
        this.f7796c = obtainStyledAttributes.getColor(R$styleable.StrokeTextView_strokeColor, -1);
        obtainStyledAttributes.recycle();
        m14574a();
    }
}
