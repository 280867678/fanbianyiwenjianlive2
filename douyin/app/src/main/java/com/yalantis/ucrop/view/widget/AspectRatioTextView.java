package com.yalantis.ucrop.view.widget;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.core.content.c;
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.model.AspectRatio;
import java.util.Locale;

/* loaded from: classes2.dex */
public class AspectRatioTextView extends TextView {
    private final Rect o0;
    private Paint p0;
    private int q0;
    private float r0;
    private String s0;
    private float t0;
    private float u0;

    public AspectRatioTextView(Context context) {
        this(context, null);
    }

    private void b() {
        if (this.r0 != 0.0f) {
            float f = this.t0;
            this.t0 = this.u0;
            this.u0 = f;
            this.r0 = this.t0 / this.u0;
        }
    }

    public float a(boolean z) {
        if (z) {
            b();
            a();
        }
        return this.r0;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isSelected()) {
            canvas.getClipBounds(this.o0);
            Rect rect = this.o0;
            int i = rect.bottom;
            int i2 = this.q0;
            canvas.drawCircle((rect.right - rect.left) / 2.0f, i - i2, i2 / 2, this.p0);
        }
    }

    public void setActiveColor(@ColorInt int i) {
        a(i);
        invalidate();
    }

    public void setAspectRatio(@NonNull AspectRatio aspectRatio) {
        this.s0 = aspectRatio.a();
        this.t0 = aspectRatio.b();
        this.u0 = aspectRatio.c();
        float f = this.t0;
        if (f != 0.0f) {
            float f2 = this.u0;
            if (f2 != 0.0f) {
                this.r0 = f / f2;
                a();
            }
        }
        this.r0 = 0.0f;
        a();
    }

    public AspectRatioTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AspectRatioTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o0 = new Rect();
        a(context.obtainStyledAttributes(attributeSet, R.styleable.ucrop_AspectRatioTextView));
    }

    private void a(@NonNull TypedArray typedArray) {
        setGravity(1);
        this.s0 = typedArray.getString(R.styleable.ucrop_AspectRatioTextView_ucrop_artv_ratio_title);
        this.t0 = typedArray.getFloat(R.styleable.ucrop_AspectRatioTextView_ucrop_artv_ratio_x, 0.0f);
        this.u0 = typedArray.getFloat(R.styleable.ucrop_AspectRatioTextView_ucrop_artv_ratio_y, 0.0f);
        float f = this.t0;
        if (f != 0.0f) {
            float f2 = this.u0;
            if (f2 != 0.0f) {
                this.r0 = f / f2;
                this.q0 = getContext().getResources().getDimensionPixelSize(R.dimen.ucrop_size_dot_scale_text_view);
                this.p0 = new Paint(1);
                this.p0.setStyle(Paint.Style.FILL);
                a();
                a(getResources().getColor(R.color.ucrop_color_widget_active));
                typedArray.recycle();
            }
        }
        this.r0 = 0.0f;
        this.q0 = getContext().getResources().getDimensionPixelSize(R.dimen.ucrop_size_dot_scale_text_view);
        this.p0 = new Paint(1);
        this.p0.setStyle(Paint.Style.FILL);
        a();
        a(getResources().getColor(R.color.ucrop_color_widget_active));
        typedArray.recycle();
    }

    @TargetApi(21)
    public AspectRatioTextView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.o0 = new Rect();
        a(context.obtainStyledAttributes(attributeSet, R.styleable.ucrop_AspectRatioTextView));
    }

    private void a(@ColorInt int i) {
        Paint paint = this.p0;
        if (paint != null) {
            paint.setColor(i);
        }
        setTextColor(new ColorStateList(new int[][]{new int[]{16842913}, new int[]{0}}, new int[]{i, c.a(getContext(), R.color.ucrop_color_widget)}));
    }

    private void a() {
        if (!TextUtils.isEmpty(this.s0)) {
            setText(this.s0);
        } else {
            setText(String.format(Locale.US, "%d:%d", Integer.valueOf((int) this.t0), Integer.valueOf((int) this.u0)));
        }
    }
}
