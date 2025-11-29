package com.scwang.smartrefresh.layout.internal;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0237k;
import android.support.annotation.AbstractC0239m;
import android.support.annotation.AbstractC0242p;
import android.support.p019v4.content.ContextCompat;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.scwang.smartrefresh.layout.C11503R;
import com.scwang.smartrefresh.layout.constant.C11549b;
import com.scwang.smartrefresh.layout.internal.InternalClassics;
import com.scwang.smartrefresh.layout.p316a.AbstractC11534h;
import com.scwang.smartrefresh.layout.p316a.AbstractC11535i;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p318c.animationInterpolatorC11547b;

/* loaded from: classes4.dex */
public abstract class InternalClassics<T extends InternalClassics> extends InternalAbstract implements AbstractC11534h {

    /* renamed from: x */
    public static final int f39637x = C11503R.C11504id.srl_classics_title;

    /* renamed from: y */
    public static final int f39638y = C11503R.C11504id.srl_classics_arrow;

    /* renamed from: z */
    public static final int f39639z = C11503R.C11504id.srl_classics_progress;

    /* renamed from: A */
    protected TextView f39640A;

    /* renamed from: E */
    protected ImageView f39641E;

    /* renamed from: F */
    protected ImageView f39642F;

    /* renamed from: G */
    protected AbstractC11535i f39643G;

    /* renamed from: H */
    protected AbstractC11558b f39644H;

    /* renamed from: I */
    protected AbstractC11558b f39645I;

    /* renamed from: J */
    protected boolean f39646J;

    /* renamed from: K */
    protected boolean f39647K;

    /* renamed from: L */
    protected int f39648L;

    /* renamed from: M */
    protected int f39649M = 500;

    /* renamed from: N */
    protected int f39650N = 20;

    /* renamed from: O */
    protected int f39651O = 20;

    /* renamed from: P */
    protected int f39652P = 0;

    /* renamed from: b */
    protected T m33244b() {
        return this;
    }

    public InternalClassics(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f39635C = C11549b.f39518a;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.f39652P == 0) {
            this.f39650N = getPaddingTop();
            this.f39651O = getPaddingBottom();
            if (this.f39650N == 0 || this.f39651O == 0) {
                int paddingLeft = getPaddingLeft();
                int paddingRight = getPaddingRight();
                int i3 = this.f39650N;
                if (i3 == 0) {
                    i3 = animationInterpolatorC11547b.m33316a(20.0f);
                }
                this.f39650N = i3;
                int i4 = this.f39651O;
                if (i4 == 0) {
                    i4 = animationInterpolatorC11547b.m33316a(20.0f);
                }
                this.f39651O = i4;
                setPadding(paddingLeft, this.f39650N, paddingRight, this.f39651O);
            }
            setClipToPadding(false);
        }
        if (View.MeasureSpec.getMode(i2) == 1073741824) {
            int size = View.MeasureSpec.getSize(i2);
            int i5 = this.f39652P;
            if (size < i5) {
                int i6 = (size - i5) / 2;
                setPadding(getPaddingLeft(), i6, getPaddingRight(), i6);
            } else {
                setPadding(getPaddingLeft(), 0, getPaddingRight(), 0);
            }
        } else {
            setPadding(getPaddingLeft(), this.f39650N, getPaddingRight(), this.f39651O);
        }
        super.onMeasure(i, i2);
        if (this.f39652P == 0) {
            for (int i7 = 0; i7 < getChildCount(); i7++) {
                int measuredHeight = getChildAt(i7).getMeasuredHeight();
                if (this.f39652P < measuredHeight) {
                    this.f39652P = measuredHeight;
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (Build.VERSION.SDK_INT >= 14) {
            ImageView imageView = this.f39641E;
            ImageView imageView2 = this.f39642F;
            imageView.animate().cancel();
            imageView2.animate().cancel();
        }
        Drawable drawable = this.f39642F.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p316a.AbstractC11534h
    /* renamed from: a */
    public void mo33248a(@AbstractC0208af AbstractC11535i iVar, int i, int i2) {
        this.f39643G = iVar;
        this.f39643G.mo33395a(this, this.f39648L);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p316a.AbstractC11534h
    /* renamed from: b */
    public void mo33241b(@AbstractC0208af AbstractC11536j jVar, int i, int i2) {
        ImageView imageView = this.f39642F;
        if (imageView.getVisibility() != 0) {
            imageView.setVisibility(0);
            Drawable drawable = this.f39642F.getDrawable();
            if (drawable instanceof Animatable) {
                ((Animatable) drawable).start();
            } else {
                imageView.animate().rotation(36000.0f).setDuration(100000L);
            }
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p316a.AbstractC11534h
    /* renamed from: a */
    public void mo33247a(@AbstractC0208af AbstractC11536j jVar, int i, int i2) {
        mo33241b(jVar, i, i2);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p316a.AbstractC11534h
    /* renamed from: a */
    public int mo33246a(@AbstractC0208af AbstractC11536j jVar, boolean z) {
        ImageView imageView = this.f39642F;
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
        return this.f39649M;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p316a.AbstractC11534h
    public void setPrimaryColors(@AbstractC0237k int... iArr) {
        if (iArr.length > 0) {
            if (!(getBackground() instanceof BitmapDrawable) && !this.f39647K) {
                m33235e(iArr[0]);
                this.f39647K = false;
            }
            if (!this.f39646J) {
                if (iArr.length > 1) {
                    mo33243b(iArr[1]);
                } else {
                    int i = -1;
                    if (iArr[0] == -1) {
                        i = -10066330;
                    }
                    mo33243b(i);
                }
                this.f39646J = false;
            }
        }
    }

    /* renamed from: a */
    public T m33249a(Drawable drawable) {
        this.f39645I = null;
        this.f39642F.setImageDrawable(drawable);
        return m33244b();
    }

    /* renamed from: c */
    public T m33239c(@AbstractC0242p int i) {
        this.f39645I = null;
        this.f39642F.setImageResource(i);
        return m33244b();
    }

    /* renamed from: b */
    public T m33242b(Drawable drawable) {
        this.f39644H = null;
        this.f39641E.setImageDrawable(drawable);
        return m33244b();
    }

    /* renamed from: d */
    public T m33237d(@AbstractC0242p int i) {
        this.f39644H = null;
        this.f39641E.setImageResource(i);
        return m33244b();
    }

    /* renamed from: a */
    public T m33245a(C11549b bVar) {
        this.f39635C = bVar;
        return m33244b();
    }

    /* renamed from: e */
    public T m33235e(@AbstractC0237k int i) {
        this.f39647K = true;
        this.f39648L = i;
        AbstractC11535i iVar = this.f39643G;
        if (iVar != null) {
            iVar.mo33395a(this, i);
        }
        return m33244b();
    }

    /* renamed from: b */
    public T mo33243b(@AbstractC0237k int i) {
        this.f39646J = true;
        this.f39640A.setTextColor(i);
        AbstractC11558b bVar = this.f39644H;
        if (bVar != null) {
            bVar.m33229a(i);
            this.f39641E.invalidateDrawable(this.f39644H);
        }
        AbstractC11558b bVar2 = this.f39645I;
        if (bVar2 != null) {
            bVar2.m33229a(i);
            this.f39642F.invalidateDrawable(this.f39645I);
        }
        return m33244b();
    }

    /* renamed from: f */
    public T m33233f(@AbstractC0239m int i) {
        m33235e(ContextCompat.getColor(getContext(), i));
        return m33244b();
    }

    /* renamed from: g */
    public T m33231g(@AbstractC0239m int i) {
        mo33243b(ContextCompat.getColor(getContext(), i));
        return m33244b();
    }

    /* renamed from: h */
    public T m33230h(int i) {
        this.f39649M = i;
        return m33244b();
    }

    /* renamed from: c */
    public T m33240c(float f) {
        this.f39640A.setTextSize(f);
        AbstractC11535i iVar = this.f39643G;
        if (iVar != null) {
            iVar.mo33396a(this);
        }
        return m33244b();
    }

    /* renamed from: d */
    public T m33238d(float f) {
        ImageView imageView = this.f39641E;
        ImageView imageView2 = this.f39642F;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) imageView2.getLayoutParams();
        int a = animationInterpolatorC11547b.m33316a(f);
        marginLayoutParams2.rightMargin = a;
        marginLayoutParams.rightMargin = a;
        imageView.setLayoutParams(marginLayoutParams);
        imageView2.setLayoutParams(marginLayoutParams2);
        return m33244b();
    }

    /* renamed from: e */
    public T m33236e(float f) {
        ImageView imageView = this.f39641E;
        ImageView imageView2 = this.f39642F;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
        int a = animationInterpolatorC11547b.m33316a(f);
        layoutParams2.width = a;
        layoutParams.width = a;
        int a2 = animationInterpolatorC11547b.m33316a(f);
        layoutParams2.height = a2;
        layoutParams.height = a2;
        imageView.setLayoutParams(layoutParams);
        imageView2.setLayoutParams(layoutParams2);
        return m33244b();
    }

    /* renamed from: f */
    public T m33234f(float f) {
        ImageView imageView = this.f39641E;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int a = animationInterpolatorC11547b.m33316a(f);
        layoutParams.width = a;
        layoutParams.height = a;
        imageView.setLayoutParams(layoutParams);
        return m33244b();
    }

    /* renamed from: g */
    public T m33232g(float f) {
        ImageView imageView = this.f39642F;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int a = animationInterpolatorC11547b.m33316a(f);
        layoutParams.width = a;
        layoutParams.height = a;
        imageView.setLayoutParams(layoutParams);
        return m33244b();
    }
}
