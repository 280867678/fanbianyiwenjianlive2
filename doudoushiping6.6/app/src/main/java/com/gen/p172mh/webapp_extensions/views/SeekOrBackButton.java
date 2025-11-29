package com.gen.p172mh.webapp_extensions.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.content.ContextCompat;
import android.util.AttributeSet;
import android.view.View;
import com.gen.p172mh.webapp_extensions.C5201R;

/* renamed from: com.gen.mh.webapp_extensions.views.SeekOrBackButton */
/* loaded from: classes4.dex */
public class SeekOrBackButton extends View {

    /* renamed from: a */
    Bitmap f16046a;

    /* renamed from: b */
    int f16047b;

    /* renamed from: c */
    boolean f16048c;

    /* renamed from: d */
    Paint f16049d;

    public SeekOrBackButton(Context context) {
        this(context, null);
    }

    public SeekOrBackButton(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SeekOrBackButton(Context context, @AbstractC0209ag AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f16047b = 2;
        this.f16048c = true;
        m52012a(attributeSet);
    }

    /* renamed from: a */
    private void m52012a(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C5201R.styleable.SeekOrBackButton);
            int resourceId = obtainStyledAttributes.getResourceId(C5201R.styleable.SeekOrBackButton_resource, 0);
            this.f16047b = obtainStyledAttributes.getInteger(C5201R.styleable.SeekOrBackButton_times, 1);
            this.f16048c = obtainStyledAttributes.getBoolean(C5201R.styleable.SeekOrBackButton_is_mirror, false);
            this.f16046a = m52013a(ContextCompat.getDrawable(getContext(), resourceId));
            obtainStyledAttributes.recycle();
        }
        this.f16049d = new Paint();
        m52014a();
    }

    public void setTimes(int i) {
        this.f16047b = i;
    }

    /* renamed from: a */
    public void m52014a() {
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f16046a != null) {
            for (int i = 0; i < this.f16047b; i++) {
                if (this.f16048c) {
                    Matrix matrix = new Matrix();
                    matrix.postScale(-1.0f, 1.0f, this.f16046a.getWidth() / 2, this.f16046a.getHeight() / 2);
                    matrix.postTranslate(this.f16046a.getWidth() * i, 0.0f);
                    canvas.drawBitmap(this.f16046a, matrix, this.f16049d);
                } else {
                    Bitmap bitmap = this.f16046a;
                    canvas.drawBitmap(bitmap, bitmap.getWidth() * i, 0.0f, this.f16049d);
                }
            }
        }
    }

    /* renamed from: a */
    public Bitmap m52013a(Drawable drawable) {
        Bitmap createBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        drawable.draw(canvas);
        return createBitmap;
    }
}
