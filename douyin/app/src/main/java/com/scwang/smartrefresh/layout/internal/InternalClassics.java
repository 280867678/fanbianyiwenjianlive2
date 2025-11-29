package com.scwang.smartrefresh.layout.internal;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import com.scwang.smartrefresh.layout.b.h;
import com.scwang.smartrefresh.layout.b.i;
import com.scwang.smartrefresh.layout.b.j;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.d.b;
import com.scwang.smartrefresh.layout.d.e;
import com.scwang.smartrefresh.layout.internal.InternalClassics;
import com.yalantis.ucrop.view.CropImageView;

/* loaded from: classes2.dex */
public abstract class InternalClassics<T extends InternalClassics> extends InternalAbstract implements h {
    public static final byte F0 = 1;
    public static final byte G0 = 2;
    public static final byte H0 = 3;
    protected int A0;
    protected int C0;
    protected int D0;
    protected TextView r0;
    protected ImageView s0;
    protected ImageView t0;
    protected LinearLayout u0;
    protected i v0;
    protected b w0;
    protected b x0;
    protected Integer y0;
    protected Integer z0;
    protected int B0 = CropImageView.U0;
    protected int E0 = 0;

    public InternalClassics(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.C0 = 20;
        this.D0 = 20;
        this.p0 = SpinnerStyle.Translate;
        this.s0 = new ImageView(context);
        this.t0 = new ImageView(context);
        this.r0 = new TextView(context);
        this.r0.setTextColor(-10066330);
        this.u0 = new LinearLayout(context);
        this.u0.setGravity(1);
        this.u0.setOrientation(1);
        ImageView imageView = this.s0;
        TextView textView = this.r0;
        ImageView imageView2 = this.t0;
        LinearLayout linearLayout = this.u0;
        b bVar = new b();
        textView.setId(1);
        imageView.setId(2);
        imageView2.setId(3);
        linearLayout.setId(16908312);
        linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        addView(linearLayout, layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(bVar.a(20.0f), bVar.a(20.0f));
        layoutParams2.addRule(15);
        layoutParams2.addRule(0, 16908312);
        addView(imageView, layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams((ViewGroup.LayoutParams) layoutParams2);
        layoutParams3.addRule(15);
        layoutParams3.addRule(0, 16908312);
        imageView2.animate().setInterpolator(new LinearInterpolator());
        addView(imageView2, layoutParams3);
        if (getPaddingTop() == 0) {
            if (getPaddingBottom() == 0) {
                int paddingLeft = getPaddingLeft();
                int a2 = bVar.a(20.0f);
                this.C0 = a2;
                int paddingRight = getPaddingRight();
                int a3 = bVar.a(20.0f);
                this.D0 = a3;
                setPadding(paddingLeft, a2, paddingRight, a3);
            } else {
                int paddingLeft2 = getPaddingLeft();
                int a4 = bVar.a(20.0f);
                this.C0 = a4;
                int paddingRight2 = getPaddingRight();
                int paddingBottom = getPaddingBottom();
                this.D0 = paddingBottom;
                setPadding(paddingLeft2, a4, paddingRight2, paddingBottom);
            }
        } else if (getPaddingBottom() == 0) {
            int paddingLeft3 = getPaddingLeft();
            int paddingTop = getPaddingTop();
            this.C0 = paddingTop;
            int paddingRight3 = getPaddingRight();
            int a5 = bVar.a(20.0f);
            this.D0 = a5;
            setPadding(paddingLeft3, paddingTop, paddingRight3, a5);
        } else {
            this.C0 = getPaddingTop();
            this.D0 = getPaddingBottom();
        }
        if (isInEditMode()) {
            imageView.setVisibility(8);
        } else {
            imageView2.setVisibility(8);
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.b.h
    public void a(@NonNull i iVar, int i, int i2) {
        this.v0 = iVar;
        this.v0.a(this, this.A0);
    }

    protected T b() {
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.b.h
    public void b(@NonNull j jVar, int i, int i2) {
        a(jVar, i, i2);
    }

    public T c(@DrawableRes int i) {
        this.w0 = null;
        this.s0.setImageResource(i);
        return b();
    }

    public T d(int i) {
        this.B0 = i;
        return b();
    }

    public T e(@ColorInt int i) {
        Integer valueOf = Integer.valueOf(i);
        this.z0 = valueOf;
        this.A0 = valueOf.intValue();
        i iVar = this.v0;
        if (iVar != null) {
            iVar.a(this, this.z0.intValue());
        }
        return b();
    }

    public T f(@ColorRes int i) {
        e(e.a(getContext(), i));
        return b();
    }

    public T g(@DrawableRes int i) {
        this.x0 = null;
        this.t0.setImageResource(i);
        return b();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (Build.VERSION.SDK_INT >= 14) {
            ImageView imageView = this.s0;
            ImageView imageView2 = this.t0;
            imageView.animate().cancel();
            imageView2.animate().cancel();
        }
        Drawable drawable = this.t0.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getMode(i2) == 1073741824) {
            int size = View.MeasureSpec.getSize(i2);
            int i3 = this.E0;
            if (size < i3) {
                int i4 = (size - i3) / 2;
                setPadding(getPaddingLeft(), i4, getPaddingRight(), i4);
            } else {
                setPadding(getPaddingLeft(), 0, getPaddingRight(), 0);
            }
        } else {
            setPadding(getPaddingLeft(), this.C0, getPaddingRight(), this.D0);
        }
        super.onMeasure(i, i2);
        if (this.E0 == 0) {
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                int measuredHeight = getChildAt(i5).getMeasuredHeight();
                if (this.E0 < measuredHeight) {
                    this.E0 = measuredHeight;
                }
            }
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.b.h
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0) {
            if (!(getBackground() instanceof BitmapDrawable) && this.z0 == null) {
                e(iArr[0]);
                this.z0 = null;
            }
            if (this.y0 == null) {
                if (iArr.length > 1) {
                    a(iArr[1]);
                }
                this.y0 = null;
            }
        }
    }

    public T b(Drawable drawable) {
        this.x0 = null;
        this.t0.setImageDrawable(drawable);
        return b();
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.b.h
    public void a(@NonNull j jVar, int i, int i2) {
        ImageView imageView = this.t0;
        if (imageView.getVisibility() != 0) {
            imageView.setVisibility(0);
            Drawable drawable = this.t0.getDrawable();
            if (drawable instanceof Animatable) {
                ((Animatable) drawable).start();
            } else {
                imageView.animate().rotation(36000.0f).setDuration(100000L);
            }
        }
    }

    public T d(float f) {
        ImageView imageView = this.s0;
        ImageView imageView2 = this.t0;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
        int b2 = b.b(f);
        layoutParams2.width = b2;
        layoutParams.width = b2;
        int b3 = b.b(f);
        layoutParams2.height = b3;
        layoutParams.height = b3;
        imageView.setLayoutParams(layoutParams);
        imageView2.setLayoutParams(layoutParams2);
        return b();
    }

    public T c(float f) {
        ImageView imageView = this.t0;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int b2 = b.b(f);
        layoutParams.width = b2;
        layoutParams.height = b2;
        imageView.setLayoutParams(layoutParams);
        return b();
    }

    public T b(@ColorRes int i) {
        a(e.a(getContext(), i));
        return b();
    }

    public T e(float f) {
        this.r0.setTextSize(f);
        i iVar = this.v0;
        if (iVar != null) {
            iVar.a(this);
        }
        return b();
    }

    public T b(float f) {
        ImageView imageView = this.s0;
        ImageView imageView2 = this.t0;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) imageView2.getLayoutParams();
        int b2 = b.b(f);
        marginLayoutParams2.rightMargin = b2;
        marginLayoutParams.rightMargin = b2;
        imageView.setLayoutParams(marginLayoutParams);
        imageView2.setLayoutParams(marginLayoutParams2);
        return b();
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.b.h
    public int a(@NonNull j jVar, boolean z) {
        ImageView imageView = this.t0;
        Drawable drawable = imageView.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
        } else {
            imageView.animate().rotation(0.0f).setDuration(0L);
        }
        imageView.setVisibility(8);
        return this.B0;
    }

    public T a(Drawable drawable) {
        this.w0 = null;
        this.s0.setImageDrawable(drawable);
        return b();
    }

    public T a(SpinnerStyle spinnerStyle) {
        this.p0 = spinnerStyle;
        return b();
    }

    public T a(@ColorInt int i) {
        this.y0 = Integer.valueOf(i);
        this.r0.setTextColor(i);
        b bVar = this.w0;
        if (bVar != null) {
            bVar.a(i);
            this.s0.invalidateDrawable(this.w0);
        }
        b bVar2 = this.x0;
        if (bVar2 != null) {
            bVar2.a(i);
            this.t0.invalidateDrawable(this.x0);
        }
        return b();
    }

    public T a(float f) {
        ImageView imageView = this.s0;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int b2 = b.b(f);
        layoutParams.width = b2;
        layoutParams.height = b2;
        imageView.setLayoutParams(layoutParams);
        return b();
    }
}
