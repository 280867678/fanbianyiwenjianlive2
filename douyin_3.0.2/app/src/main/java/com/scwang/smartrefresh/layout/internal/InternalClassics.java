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
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.internal.InternalClassics;
import com.scwang.smartrefresh.layout.p288a.RefreshInternal;
import com.scwang.smartrefresh.layout.p288a.RefreshKernel;
import com.scwang.smartrefresh.layout.p288a.RefreshLayout;
import com.scwang.smartrefresh.layout.p290c.DensityUtil;
import com.scwang.smartrefresh.layout.p290c.SmartUtil;
import com.yalantis.ucrop.view.CropImageView;

/* loaded from: classes2.dex */
public abstract class InternalClassics<T extends InternalClassics> extends InternalAbstract implements RefreshInternal {

    /* renamed from: x */
    public static final byte f29939x = 1;

    /* renamed from: y */
    public static final byte f29940y = 2;

    /* renamed from: z */
    public static final byte f29941z = 3;

    /* renamed from: D */
    protected TextView f29942D;

    /* renamed from: E */
    protected ImageView f29943E;

    /* renamed from: F */
    protected ImageView f29944F;

    /* renamed from: G */
    protected LinearLayout f29945G;

    /* renamed from: H */
    protected RefreshKernel f29946H;

    /* renamed from: I */
    protected PaintDrawable f29947I;

    /* renamed from: J */
    protected PaintDrawable f29948J;

    /* renamed from: K */
    protected Integer f29949K;

    /* renamed from: L */
    protected Integer f29950L;

    /* renamed from: M */
    protected int f29951M;

    /* renamed from: O */
    protected int f29953O;

    /* renamed from: P */
    protected int f29954P;

    /* renamed from: N */
    protected int f29952N = CropImageView.f31440b;

    /* renamed from: Q */
    protected int f29955Q = 0;

    /* renamed from: b */
    protected T m5809b() {
        return this;
    }

    public InternalClassics(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f29953O = 20;
        this.f29954P = 20;
        this.f29937B = SpinnerStyle.Translate;
        this.f29943E = new ImageView(context);
        this.f29944F = new ImageView(context);
        this.f29942D = new TextView(context);
        this.f29942D.setTextColor(-10066330);
        this.f29945G = new LinearLayout(context);
        this.f29945G.setGravity(1);
        this.f29945G.setOrientation(1);
        ImageView imageView = this.f29943E;
        TextView textView = this.f29942D;
        ImageView imageView2 = this.f29944F;
        LinearLayout linearLayout = this.f29945G;
        DensityUtil bVar = new DensityUtil();
        textView.setId(1);
        imageView.setId(2);
        imageView2.setId(3);
        linearLayout.setId(16908312);
        linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        addView(linearLayout, layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(bVar.m5883b(20.0f), bVar.m5883b(20.0f));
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
                int b = bVar.m5883b(20.0f);
                this.f29953O = b;
                int paddingRight = getPaddingRight();
                int b2 = bVar.m5883b(20.0f);
                this.f29954P = b2;
                setPadding(paddingLeft, b, paddingRight, b2);
            } else {
                int paddingLeft2 = getPaddingLeft();
                int b3 = bVar.m5883b(20.0f);
                this.f29953O = b3;
                int paddingRight2 = getPaddingRight();
                int paddingBottom = getPaddingBottom();
                this.f29954P = paddingBottom;
                setPadding(paddingLeft2, b3, paddingRight2, paddingBottom);
            }
        } else if (getPaddingBottom() == 0) {
            int paddingLeft3 = getPaddingLeft();
            int paddingTop = getPaddingTop();
            this.f29953O = paddingTop;
            int paddingRight3 = getPaddingRight();
            int b4 = bVar.m5883b(20.0f);
            this.f29954P = b4;
            setPadding(paddingLeft3, paddingTop, paddingRight3, b4);
        } else {
            this.f29953O = getPaddingTop();
            this.f29954P = getPaddingBottom();
        }
        if (isInEditMode()) {
            imageView.setVisibility(8);
        } else {
            imageView2.setVisibility(8);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getMode(i2) == 1073741824) {
            int size = View.MeasureSpec.getSize(i2);
            int i3 = this.f29955Q;
            if (size < i3) {
                int i4 = (size - i3) / 2;
                setPadding(getPaddingLeft(), i4, getPaddingRight(), i4);
            } else {
                setPadding(getPaddingLeft(), 0, getPaddingRight(), 0);
            }
        } else {
            setPadding(getPaddingLeft(), this.f29953O, getPaddingRight(), this.f29954P);
        }
        super.onMeasure(i, i2);
        if (this.f29955Q == 0) {
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                int measuredHeight = getChildAt(i5).getMeasuredHeight();
                if (this.f29955Q < measuredHeight) {
                    this.f29955Q = measuredHeight;
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (Build.VERSION.SDK_INT >= 14) {
            ImageView imageView = this.f29943E;
            ImageView imageView2 = this.f29944F;
            imageView.animate().cancel();
            imageView2.animate().cancel();
        }
        Drawable drawable = this.f29944F.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p288a.RefreshInternal
    /* renamed from: a */
    public void mo5813a(@NonNull RefreshKernel iVar, int i, int i2) {
        this.f29946H = iVar;
        this.f29946H.mo5965a(this, this.f29951M);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p288a.RefreshInternal
    /* renamed from: b */
    public void mo5806b(@NonNull RefreshLayout jVar, int i, int i2) {
        ImageView imageView = this.f29944F;
        if (imageView.getVisibility() != 0) {
            imageView.setVisibility(0);
            Drawable drawable = this.f29944F.getDrawable();
            if (drawable instanceof Animatable) {
                ((Animatable) drawable).start();
            } else {
                imageView.animate().rotation(36000.0f).setDuration(100000L);
            }
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p288a.RefreshInternal
    /* renamed from: a */
    public void mo5812a(@NonNull RefreshLayout jVar, int i, int i2) {
        mo5806b(jVar, i, i2);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p288a.RefreshInternal
    /* renamed from: a */
    public int mo5811a(@NonNull RefreshLayout jVar, boolean z) {
        ImageView imageView = this.f29944F;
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
        return this.f29952N;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p288a.RefreshInternal
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0) {
            if (!(getBackground() instanceof BitmapDrawable) && this.f29950L == null) {
                m5800e(iArr[0]);
                this.f29950L = null;
            }
            if (this.f29949K == null) {
                if (iArr.length > 1) {
                    mo5808b(iArr[1]);
                }
                this.f29949K = null;
            }
        }
    }

    /* renamed from: a */
    public T m5814a(Drawable drawable) {
        this.f29948J = null;
        this.f29944F.setImageDrawable(drawable);
        return m5809b();
    }

    /* renamed from: c */
    public T m5804c(@DrawableRes int i) {
        this.f29948J = null;
        this.f29944F.setImageResource(i);
        return m5809b();
    }

    /* renamed from: b */
    public T m5807b(Drawable drawable) {
        this.f29947I = null;
        this.f29943E.setImageDrawable(drawable);
        return m5809b();
    }

    /* renamed from: d */
    public T m5802d(@DrawableRes int i) {
        this.f29947I = null;
        this.f29943E.setImageResource(i);
        return m5809b();
    }

    /* renamed from: a */
    public T m5810a(SpinnerStyle spinnerStyle) {
        this.f29937B = spinnerStyle;
        return m5809b();
    }

    /* renamed from: e */
    public T m5800e(@ColorInt int i) {
        Integer valueOf = Integer.valueOf(i);
        this.f29950L = valueOf;
        this.f29951M = valueOf.intValue();
        RefreshKernel iVar = this.f29946H;
        if (iVar != null) {
            iVar.mo5965a(this, this.f29950L.intValue());
        }
        return m5809b();
    }

    /* renamed from: b */
    public T mo5808b(@ColorInt int i) {
        this.f29949K = Integer.valueOf(i);
        this.f29942D.setTextColor(i);
        PaintDrawable bVar = this.f29947I;
        if (bVar != null) {
            bVar.m5794a(i);
            this.f29943E.invalidateDrawable(this.f29947I);
        }
        PaintDrawable bVar2 = this.f29948J;
        if (bVar2 != null) {
            bVar2.m5794a(i);
            this.f29944F.invalidateDrawable(this.f29948J);
        }
        return m5809b();
    }

    /* renamed from: f */
    public T m5798f(@ColorRes int i) {
        m5800e(SmartUtil.m5873a(getContext(), i));
        return m5809b();
    }

    /* renamed from: g */
    public T m5796g(@ColorRes int i) {
        mo5808b(SmartUtil.m5873a(getContext(), i));
        return m5809b();
    }

    /* renamed from: h */
    public T m5795h(int i) {
        this.f29952N = i;
        return m5809b();
    }

    /* renamed from: c */
    public T m5805c(float f) {
        this.f29942D.setTextSize(f);
        RefreshKernel iVar = this.f29946H;
        if (iVar != null) {
            iVar.mo5966a(this);
        }
        return m5809b();
    }

    /* renamed from: d */
    public T m5803d(float f) {
        ImageView imageView = this.f29943E;
        ImageView imageView2 = this.f29944F;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) imageView2.getLayoutParams();
        int a = DensityUtil.m5885a(f);
        marginLayoutParams2.rightMargin = a;
        marginLayoutParams.rightMargin = a;
        imageView.setLayoutParams(marginLayoutParams);
        imageView2.setLayoutParams(marginLayoutParams2);
        return m5809b();
    }

    /* renamed from: e */
    public T m5801e(float f) {
        ImageView imageView = this.f29943E;
        ImageView imageView2 = this.f29944F;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
        int a = DensityUtil.m5885a(f);
        layoutParams2.width = a;
        layoutParams.width = a;
        int a2 = DensityUtil.m5885a(f);
        layoutParams2.height = a2;
        layoutParams.height = a2;
        imageView.setLayoutParams(layoutParams);
        imageView2.setLayoutParams(layoutParams2);
        return m5809b();
    }

    /* renamed from: f */
    public T m5799f(float f) {
        ImageView imageView = this.f29943E;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int a = DensityUtil.m5885a(f);
        layoutParams.width = a;
        layoutParams.height = a;
        imageView.setLayoutParams(layoutParams);
        return m5809b();
    }

    /* renamed from: g */
    public T m5797g(float f) {
        ImageView imageView = this.f29944F;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int a = DensityUtil.m5885a(f);
        layoutParams.width = a;
        layoutParams.height = a;
        imageView.setLayoutParams(layoutParams);
        return m5809b();
    }
}
