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
import com.yalantis.ucrop.C5857R;
import com.yalantis.ucrop.model.AspectRatio;
import java.util.Locale;

/* loaded from: classes2.dex */
public class AspectRatioTextView extends TextView {

    /* renamed from: a */
    private final Rect f31546a;

    /* renamed from: b */
    private Paint f31547b;

    /* renamed from: c */
    private int f31548c;

    /* renamed from: d */
    private float f31549d;

    /* renamed from: e */
    private String f31550e;

    /* renamed from: f */
    private float f31551f;

    /* renamed from: g */
    private float f31552g;

    public AspectRatioTextView(Context context) {
        this(context, null);
    }

    public AspectRatioTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AspectRatioTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f31546a = new Rect();
        m4105a(context.obtainStyledAttributes(attributeSet, C5857R.styleable.ucrop_AspectRatioTextView));
    }

    @TargetApi(21)
    public AspectRatioTextView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f31546a = new Rect();
        m4105a(context.obtainStyledAttributes(attributeSet, C5857R.styleable.ucrop_AspectRatioTextView));
    }

    public void setActiveColor(@ColorInt int i) {
        m4106a(i);
        invalidate();
    }

    public void setAspectRatio(@NonNull AspectRatio aspectRatio) {
        this.f31550e = aspectRatio.m4189a();
        this.f31551f = aspectRatio.m4188b();
        this.f31552g = aspectRatio.m4187c();
        float f = this.f31551f;
        if (f != 0.0f) {
            float f2 = this.f31552g;
            if (f2 != 0.0f) {
                this.f31549d = f / f2;
                m4103b();
            }
        }
        this.f31549d = 0.0f;
        m4103b();
    }

    /* renamed from: a */
    public float m4104a(boolean z) {
        if (z) {
            m4107a();
            m4103b();
        }
        return this.f31549d;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isSelected()) {
            canvas.getClipBounds(this.f31546a);
            int i = this.f31546a.bottom;
            int i2 = this.f31548c;
            canvas.drawCircle((this.f31546a.right - this.f31546a.left) / 2.0f, i - i2, i2 / 2, this.f31547b);
        }
    }

    /* renamed from: a */
    private void m4105a(@NonNull TypedArray typedArray) {
        setGravity(1);
        this.f31550e = typedArray.getString(C5857R.styleable.ucrop_AspectRatioTextView_ucrop_artv_ratio_title);
        this.f31551f = typedArray.getFloat(C5857R.styleable.ucrop_AspectRatioTextView_ucrop_artv_ratio_x, 0.0f);
        this.f31552g = typedArray.getFloat(C5857R.styleable.ucrop_AspectRatioTextView_ucrop_artv_ratio_y, 0.0f);
        float f = this.f31551f;
        if (f != 0.0f) {
            float f2 = this.f31552g;
            if (f2 != 0.0f) {
                this.f31549d = f / f2;
                this.f31548c = getContext().getResources().getDimensionPixelSize(C5857R.dimen.ucrop_size_dot_scale_text_view);
                this.f31547b = new Paint(1);
                this.f31547b.setStyle(Paint.Style.FILL);
                m4103b();
                m4106a(getResources().getColor(C5857R.color.ucrop_color_widget_active));
                typedArray.recycle();
            }
        }
        this.f31549d = 0.0f;
        this.f31548c = getContext().getResources().getDimensionPixelSize(C5857R.dimen.ucrop_size_dot_scale_text_view);
        this.f31547b = new Paint(1);
        this.f31547b.setStyle(Paint.Style.FILL);
        m4103b();
        m4106a(getResources().getColor(C5857R.color.ucrop_color_widget_active));
        typedArray.recycle();
    }

    /* renamed from: a */
    private void m4106a(@ColorInt int i) {
        Paint paint = this.f31547b;
        if (paint != null) {
            paint.setColor(i);
        }
        setTextColor(new ColorStateList(new int[][]{new int[]{16842913}, new int[]{0}}, new int[]{i, ContextCompat.m35928c(getContext(), C5857R.color.ucrop_color_widget)}));
    }

    /* renamed from: a */
    private void m4107a() {
        if (this.f31549d != 0.0f) {
            float f = this.f31551f;
            this.f31551f = this.f31552g;
            this.f31552g = f;
            this.f31549d = this.f31551f / this.f31552g;
        }
    }

    /* renamed from: b */
    private void m4103b() {
        if (!TextUtils.isEmpty(this.f31550e)) {
            setText(this.f31550e);
        } else {
            setText(String.format(Locale.US, "%d:%d", Integer.valueOf((int) this.f31551f), Integer.valueOf((int) this.f31552g)));
        }
    }
}
