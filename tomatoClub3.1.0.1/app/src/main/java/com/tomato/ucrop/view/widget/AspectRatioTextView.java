package com.tomato.ucrop.view.widget;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.support.annotation.ColorInt;
import android.support.annotation.NonNull;
import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import com.one.tomato.ucrop.R$color;
import com.one.tomato.ucrop.R$dimen;
import com.one.tomato.ucrop.R$styleable;
import com.tomato.ucrop.model.AspectRatio;
import java.util.Locale;

/* loaded from: classes2.dex */
public class AspectRatioTextView extends TextView {
    private final Rect a;
    private Paint b;
    private int c;
    private float d;
    private String e;
    private float f;
    private float g;

    public AspectRatioTextView(Context context) {
        this(context, null);
    }

    private void b() {
        if (this.d != 0.0f) {
            float f = this.f;
            this.f = this.g;
            this.g = f;
            this.d = this.f / this.g;
        }
    }

    public float a(boolean z) {
        if (z) {
            b();
            a();
        }
        return this.d;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isSelected()) {
            canvas.getClipBounds(this.a);
            Rect rect = this.a;
            int i = rect.bottom;
            int i2 = this.c;
            canvas.drawCircle((rect.right - rect.left) / 2.0f, i - i2, i2 / 2, this.b);
        }
    }

    public void setActiveColor(@ColorInt int i) {
        a(i);
        invalidate();
    }

    public void setAspectRatio(@NonNull AspectRatio aspectRatio) {
        this.e = aspectRatio.a();
        this.f = aspectRatio.b();
        this.g = aspectRatio.c();
        float f = this.f;
        if (f != 0.0f) {
            float f2 = this.g;
            if (f2 != 0.0f) {
                this.d = f / f2;
                a();
            }
        }
        this.d = 0.0f;
        a();
    }

    public AspectRatioTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AspectRatioTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new Rect();
        a(context.obtainStyledAttributes(attributeSet, R$styleable.ucrop_AspectRatioTextView));
    }

    private void a(@NonNull TypedArray typedArray) {
        setGravity(1);
        this.e = typedArray.getString(R$styleable.ucrop_AspectRatioTextView_ucrop_artv_ratio_title);
        this.f = typedArray.getFloat(R$styleable.ucrop_AspectRatioTextView_ucrop_artv_ratio_x, 0.0f);
        this.g = typedArray.getFloat(R$styleable.ucrop_AspectRatioTextView_ucrop_artv_ratio_y, 0.0f);
        float f = this.f;
        if (f != 0.0f) {
            float f2 = this.g;
            if (f2 != 0.0f) {
                this.d = f / f2;
                this.c = getContext().getResources().getDimensionPixelSize(R$dimen.ucrop_size_dot_scale_text_view);
                this.b = new Paint(1);
                this.b.setStyle(Paint.Style.FILL);
                a();
                a(getResources().getColor(R$color.ucrop_color_widget_active));
                typedArray.recycle();
            }
        }
        this.d = 0.0f;
        this.c = getContext().getResources().getDimensionPixelSize(R$dimen.ucrop_size_dot_scale_text_view);
        this.b = new Paint(1);
        this.b.setStyle(Paint.Style.FILL);
        a();
        a(getResources().getColor(R$color.ucrop_color_widget_active));
        typedArray.recycle();
    }

    @TargetApi(21)
    public AspectRatioTextView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.a = new Rect();
        a(context.obtainStyledAttributes(attributeSet, R$styleable.ucrop_AspectRatioTextView));
    }

    private void a(@ColorInt int i) {
        Paint paint = this.b;
        if (paint != null) {
            paint.setColor(i);
        }
        setTextColor(new ColorStateList(new int[][]{new int[]{16842913}, new int[]{0}}, new int[]{i, ContextCompat.getColor(getContext(), R$color.ucrop_color_widget)}));
    }

    private void a() {
        if (!TextUtils.isEmpty(this.e)) {
            setText(this.e);
        } else {
            setText(String.format(Locale.US, "%d:%d", Integer.valueOf((int) this.f), Integer.valueOf((int) this.g)));
        }
    }
}
