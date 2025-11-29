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
import androidx.core.content.ContextCompat;
import com.yalantis.ucrop.C6927R;
import com.yalantis.ucrop.model.AspectRatio;
import java.util.Locale;

/* loaded from: classes2.dex */
public class AspectRatioTextView extends TextView {

    /* renamed from: a */
    private final Rect f35172a;

    /* renamed from: b */
    private Paint f35173b;

    /* renamed from: c */
    private int f35174c;

    /* renamed from: d */
    private float f35175d;

    /* renamed from: e */
    private String f35176e;

    /* renamed from: f */
    private float f35177f;

    /* renamed from: g */
    private float f35178g;

    public AspectRatioTextView(Context context) {
        this(context, null);
    }

    public AspectRatioTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AspectRatioTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f35172a = new Rect();
        m4032a(context.obtainStyledAttributes(attributeSet, C6927R.styleable.ucrop_AspectRatioTextView));
    }

    @TargetApi(21)
    public AspectRatioTextView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f35172a = new Rect();
        m4032a(context.obtainStyledAttributes(attributeSet, C6927R.styleable.ucrop_AspectRatioTextView));
    }

    public void setActiveColor(@ColorInt int i) {
        m4033a(i);
        invalidate();
    }

    public void setAspectRatio(@NonNull AspectRatio aspectRatio) {
        this.f35176e = aspectRatio.m4116a();
        this.f35177f = aspectRatio.m4115b();
        this.f35178g = aspectRatio.m4114c();
        float f = this.f35177f;
        if (f != 0.0f) {
            float f2 = this.f35178g;
            if (f2 != 0.0f) {
                this.f35175d = f / f2;
                m4030b();
            }
        }
        this.f35175d = 0.0f;
        m4030b();
    }

    /* renamed from: a */
    public float m4031a(boolean z) {
        if (z) {
            m4034a();
            m4030b();
        }
        return this.f35175d;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isSelected()) {
            canvas.getClipBounds(this.f35172a);
            int i = this.f35172a.bottom;
            int i2 = this.f35174c;
            canvas.drawCircle((this.f35172a.right - this.f35172a.left) / 2.0f, i - i2, i2 / 2, this.f35173b);
        }
    }

    /* renamed from: a */
    private void m4032a(@NonNull TypedArray typedArray) {
        setGravity(1);
        this.f35176e = typedArray.getString(C6927R.styleable.ucrop_AspectRatioTextView_ucrop_artv_ratio_title);
        this.f35177f = typedArray.getFloat(C6927R.styleable.ucrop_AspectRatioTextView_ucrop_artv_ratio_x, 0.0f);
        this.f35178g = typedArray.getFloat(C6927R.styleable.ucrop_AspectRatioTextView_ucrop_artv_ratio_y, 0.0f);
        float f = this.f35177f;
        if (f != 0.0f) {
            float f2 = this.f35178g;
            if (f2 != 0.0f) {
                this.f35175d = f / f2;
                this.f35174c = getContext().getResources().getDimensionPixelSize(C6927R.dimen.ucrop_size_dot_scale_text_view);
                this.f35173b = new Paint(1);
                this.f35173b.setStyle(Paint.Style.FILL);
                m4030b();
                m4033a(getResources().getColor(C6927R.color.ucrop_color_widget_active));
                typedArray.recycle();
            }
        }
        this.f35175d = 0.0f;
        this.f35174c = getContext().getResources().getDimensionPixelSize(C6927R.dimen.ucrop_size_dot_scale_text_view);
        this.f35173b = new Paint(1);
        this.f35173b.setStyle(Paint.Style.FILL);
        m4030b();
        m4033a(getResources().getColor(C6927R.color.ucrop_color_widget_active));
        typedArray.recycle();
    }

    /* renamed from: a */
    private void m4033a(@ColorInt int i) {
        Paint paint = this.f35173b;
        if (paint != null) {
            paint.setColor(i);
        }
        setTextColor(new ColorStateList(new int[][]{new int[]{16842913}, new int[]{0}}, new int[]{i, ContextCompat.m39724c(getContext(), C6927R.color.ucrop_color_widget)}));
    }

    /* renamed from: a */
    private void m4034a() {
        if (this.f35175d != 0.0f) {
            float f = this.f35177f;
            this.f35177f = this.f35178g;
            this.f35178g = f;
            this.f35175d = this.f35177f / this.f35178g;
        }
    }

    /* renamed from: b */
    private void m4030b() {
        if (!TextUtils.isEmpty(this.f35176e)) {
            setText(this.f35176e);
        } else {
            setText(String.format(Locale.US, "%d:%d", Integer.valueOf((int) this.f35177f), Integer.valueOf((int) this.f35178g)));
        }
    }
}
