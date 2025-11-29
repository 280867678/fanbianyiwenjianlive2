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
import com.scwang.smartrefresh.layout.p317a.RefreshInternal;
import com.scwang.smartrefresh.layout.p317a.RefreshKernel;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p319c.C6692b;
import com.scwang.smartrefresh.layout.p319c.SmartUtil;
import com.yalantis.ucrop.view.CropImageView;

/* loaded from: classes2.dex */
public abstract class InternalClassics<T extends InternalClassics> extends InternalAbstract implements RefreshInternal {

    /* renamed from: x */
    public static final byte f33572x = 1;

    /* renamed from: y */
    public static final byte f33573y = 2;

    /* renamed from: z */
    public static final byte f33574z = 3;

    /* renamed from: D */
    protected TextView f33575D;

    /* renamed from: E */
    protected ImageView f33576E;

    /* renamed from: F */
    protected ImageView f33577F;

    /* renamed from: G */
    protected LinearLayout f33578G;

    /* renamed from: H */
    protected RefreshKernel f33579H;

    /* renamed from: I */
    protected PaintDrawable f33580I;

    /* renamed from: J */
    protected PaintDrawable f33581J;

    /* renamed from: K */
    protected Integer f33582K;

    /* renamed from: L */
    protected Integer f33583L;

    /* renamed from: M */
    protected int f33584M;

    /* renamed from: O */
    protected int f33586O;

    /* renamed from: P */
    protected int f33587P;

    /* renamed from: N */
    protected int f33585N = CropImageView.f35066b;

    /* renamed from: Q */
    protected int f33588Q = 0;

    /* renamed from: b */
    protected T m5730b() {
        return this;
    }

    public InternalClassics(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f33586O = 20;
        this.f33587P = 20;
        this.f33570B = SpinnerStyle.Translate;
        this.f33576E = new ImageView(context);
        this.f33577F = new ImageView(context);
        this.f33575D = new TextView(context);
        this.f33575D.setTextColor(-10066330);
        this.f33578G = new LinearLayout(context);
        this.f33578G.setGravity(1);
        this.f33578G.setOrientation(1);
        ImageView imageView = this.f33576E;
        TextView textView = this.f33575D;
        ImageView imageView2 = this.f33577F;
        LinearLayout linearLayout = this.f33578G;
        C6692b bVar = new C6692b();
        textView.setId(1);
        imageView.setId(2);
        imageView2.setId(3);
        linearLayout.setId(16908312);
        linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        addView(linearLayout, layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(bVar.m5804b(20.0f), bVar.m5804b(20.0f));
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
                int b = bVar.m5804b(20.0f);
                this.f33586O = b;
                int paddingRight = getPaddingRight();
                int b2 = bVar.m5804b(20.0f);
                this.f33587P = b2;
                setPadding(paddingLeft, b, paddingRight, b2);
            } else {
                int paddingLeft2 = getPaddingLeft();
                int b3 = bVar.m5804b(20.0f);
                this.f33586O = b3;
                int paddingRight2 = getPaddingRight();
                int paddingBottom = getPaddingBottom();
                this.f33587P = paddingBottom;
                setPadding(paddingLeft2, b3, paddingRight2, paddingBottom);
            }
        } else if (getPaddingBottom() == 0) {
            int paddingLeft3 = getPaddingLeft();
            int paddingTop = getPaddingTop();
            this.f33586O = paddingTop;
            int paddingRight3 = getPaddingRight();
            int b4 = bVar.m5804b(20.0f);
            this.f33587P = b4;
            setPadding(paddingLeft3, paddingTop, paddingRight3, b4);
        } else {
            this.f33586O = getPaddingTop();
            this.f33587P = getPaddingBottom();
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
            int i3 = this.f33588Q;
            if (size < i3) {
                int i4 = (size - i3) / 2;
                setPadding(getPaddingLeft(), i4, getPaddingRight(), i4);
            } else {
                setPadding(getPaddingLeft(), 0, getPaddingRight(), 0);
            }
        } else {
            setPadding(getPaddingLeft(), this.f33586O, getPaddingRight(), this.f33587P);
        }
        super.onMeasure(i, i2);
        if (this.f33588Q == 0) {
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                int measuredHeight = getChildAt(i5).getMeasuredHeight();
                if (this.f33588Q < measuredHeight) {
                    this.f33588Q = measuredHeight;
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (Build.VERSION.SDK_INT >= 14) {
            ImageView imageView = this.f33576E;
            ImageView imageView2 = this.f33577F;
            imageView.animate().cancel();
            imageView2.animate().cancel();
        }
        Drawable drawable = this.f33577F.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p317a.RefreshInternal
    /* renamed from: a */
    public void mo5734a(@NonNull RefreshKernel iVar, int i, int i2) {
        this.f33579H = iVar;
        this.f33579H.mo5886a(this, this.f33584M);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p317a.RefreshInternal
    /* renamed from: b */
    public void mo5727b(@NonNull RefreshLayout jVar, int i, int i2) {
        ImageView imageView = this.f33577F;
        if (imageView.getVisibility() != 0) {
            imageView.setVisibility(0);
            Drawable drawable = this.f33577F.getDrawable();
            if (drawable instanceof Animatable) {
                ((Animatable) drawable).start();
            } else {
                imageView.animate().rotation(36000.0f).setDuration(100000L);
            }
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p317a.RefreshInternal
    /* renamed from: a */
    public void mo5733a(@NonNull RefreshLayout jVar, int i, int i2) {
        mo5727b(jVar, i, i2);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p317a.RefreshInternal
    /* renamed from: a */
    public int mo5732a(@NonNull RefreshLayout jVar, boolean z) {
        ImageView imageView = this.f33577F;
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
        return this.f33585N;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p317a.RefreshInternal
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0) {
            if (!(getBackground() instanceof BitmapDrawable) && this.f33583L == null) {
                m5721e(iArr[0]);
                this.f33583L = null;
            }
            if (this.f33582K == null) {
                if (iArr.length > 1) {
                    mo5729b(iArr[1]);
                }
                this.f33582K = null;
            }
        }
    }

    /* renamed from: a */
    public T m5735a(Drawable drawable) {
        this.f33581J = null;
        this.f33577F.setImageDrawable(drawable);
        return m5730b();
    }

    /* renamed from: c */
    public T m5725c(@DrawableRes int i) {
        this.f33581J = null;
        this.f33577F.setImageResource(i);
        return m5730b();
    }

    /* renamed from: b */
    public T m5728b(Drawable drawable) {
        this.f33580I = null;
        this.f33576E.setImageDrawable(drawable);
        return m5730b();
    }

    /* renamed from: d */
    public T m5723d(@DrawableRes int i) {
        this.f33580I = null;
        this.f33576E.setImageResource(i);
        return m5730b();
    }

    /* renamed from: a */
    public T m5731a(SpinnerStyle spinnerStyle) {
        this.f33570B = spinnerStyle;
        return m5730b();
    }

    /* renamed from: e */
    public T m5721e(@ColorInt int i) {
        Integer valueOf = Integer.valueOf(i);
        this.f33583L = valueOf;
        this.f33584M = valueOf.intValue();
        RefreshKernel iVar = this.f33579H;
        if (iVar != null) {
            iVar.mo5886a(this, this.f33583L.intValue());
        }
        return m5730b();
    }

    /* renamed from: b */
    public T mo5729b(@ColorInt int i) {
        this.f33582K = Integer.valueOf(i);
        this.f33575D.setTextColor(i);
        PaintDrawable bVar = this.f33580I;
        if (bVar != null) {
            bVar.m5715a(i);
            this.f33576E.invalidateDrawable(this.f33580I);
        }
        PaintDrawable bVar2 = this.f33581J;
        if (bVar2 != null) {
            bVar2.m5715a(i);
            this.f33577F.invalidateDrawable(this.f33581J);
        }
        return m5730b();
    }

    /* renamed from: f */
    public T m5719f(@ColorRes int i) {
        m5721e(SmartUtil.m5794a(getContext(), i));
        return m5730b();
    }

    /* renamed from: g */
    public T m5717g(@ColorRes int i) {
        mo5729b(SmartUtil.m5794a(getContext(), i));
        return m5730b();
    }

    /* renamed from: h */
    public T m5716h(int i) {
        this.f33585N = i;
        return m5730b();
    }

    /* renamed from: c */
    public T m5726c(float f) {
        this.f33575D.setTextSize(f);
        RefreshKernel iVar = this.f33579H;
        if (iVar != null) {
            iVar.mo5887a(this);
        }
        return m5730b();
    }

    /* renamed from: d */
    public T m5724d(float f) {
        ImageView imageView = this.f33576E;
        ImageView imageView2 = this.f33577F;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) imageView2.getLayoutParams();
        int a = C6692b.m5806a(f);
        marginLayoutParams2.rightMargin = a;
        marginLayoutParams.rightMargin = a;
        imageView.setLayoutParams(marginLayoutParams);
        imageView2.setLayoutParams(marginLayoutParams2);
        return m5730b();
    }

    /* renamed from: e */
    public T m5722e(float f) {
        ImageView imageView = this.f33576E;
        ImageView imageView2 = this.f33577F;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
        int a = C6692b.m5806a(f);
        layoutParams2.width = a;
        layoutParams.width = a;
        int a2 = C6692b.m5806a(f);
        layoutParams2.height = a2;
        layoutParams.height = a2;
        imageView.setLayoutParams(layoutParams);
        imageView2.setLayoutParams(layoutParams2);
        return m5730b();
    }

    /* renamed from: f */
    public T m5720f(float f) {
        ImageView imageView = this.f33576E;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int a = C6692b.m5806a(f);
        layoutParams.width = a;
        layoutParams.height = a;
        imageView.setLayoutParams(layoutParams);
        return m5730b();
    }

    /* renamed from: g */
    public T m5718g(float f) {
        ImageView imageView = this.f33577F;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int a = C6692b.m5806a(f);
        layoutParams.width = a;
        layoutParams.height = a;
        imageView.setLayoutParams(layoutParams);
        return m5730b();
    }
}
