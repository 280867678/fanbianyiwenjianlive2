package com.wasai.apk.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.wasai.apk.C4605a;
import com.wasai.apk.p436j.C6042e;

@SuppressLint({"AppCompatCustomView"})
/* loaded from: classes2.dex */
public class RoundImageView extends ImageView {

    /* renamed from: a */
    float f23304a;

    /* renamed from: b */
    float f23305b;

    /* renamed from: c */
    int f23306c;

    public RoundImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        this.f23306c = C6042e.m3875a(context, 10.0f);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4605a.C4606a.RoundImageView);
            this.f23306c = obtainStyledAttributes.getDimensionPixelOffset(0, this.f23306c);
            obtainStyledAttributes.recycle();
        }
    }

    public RoundImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f23306c = C6042e.m3875a(context, 10.0f);
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.f23304a = getWidth();
        this.f23305b = getHeight();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        int i = this.f23306c;
        if (i > 0 && this.f23304a > i && this.f23305b > i) {
            Path path = new Path();
            path.moveTo(this.f23306c, 0.0f);
            path.lineTo(this.f23304a - this.f23306c, 0.0f);
            float f = this.f23304a;
            path.quadTo(f, 0.0f, f, this.f23306c);
            path.lineTo(this.f23304a, this.f23305b - this.f23306c);
            float f2 = this.f23304a;
            float f3 = this.f23305b;
            path.quadTo(f2, f3, f2 - this.f23306c, f3);
            path.lineTo(this.f23306c, this.f23305b);
            float f4 = this.f23305b;
            path.quadTo(0.0f, f4, 0.0f, f4 - this.f23306c);
            path.lineTo(0.0f, this.f23306c);
            path.quadTo(0.0f, 0.0f, this.f23306c, 0.0f);
            canvas.clipPath(path);
        }
        super.onDraw(canvas);
    }
}
