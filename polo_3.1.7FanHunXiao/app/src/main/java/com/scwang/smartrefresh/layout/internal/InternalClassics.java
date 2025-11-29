package com.scwang.smartrefresh.layout.internal;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.annotation.ColorInt;
import android.support.annotation.DrawableRes;
import android.support.annotation.NonNull;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.scwang.smartrefresh.layout.internal.InternalClassics;
import p067e.p282r.p283a.p284a.p285a.RefreshInternal;
import p067e.p282r.p283a.p284a.p285a.RefreshKernel;
import p067e.p282r.p283a.p284a.p285a.RefreshLayout;
import p067e.p282r.p283a.p284a.p286b.SpinnerStyle;
import p067e.p282r.p283a.p284a.p288d.PaintDrawable;
import p067e.p282r.p283a.p284a.p290f.SmartUtil;

/* loaded from: classes.dex */
public abstract class InternalClassics<T extends InternalClassics> extends InternalAbstract implements RefreshInternal {

    /* renamed from: e */
    public TextView f4496e;

    /* renamed from: f */
    public ImageView f4497f;

    /* renamed from: g */
    public ImageView f4498g;

    /* renamed from: h */
    public RefreshKernel f4499h;

    /* renamed from: i */
    public PaintDrawable f4500i;

    /* renamed from: j */
    public PaintDrawable f4501j;

    /* renamed from: k */
    public boolean f4502k;

    /* renamed from: l */
    public boolean f4503l;

    /* renamed from: m */
    public int f4504m;

    /* renamed from: n */
    public int f4505n = 500;

    /* renamed from: o */
    public int f4506o = 20;

    /* renamed from: p */
    public int f4507p = 20;

    /* renamed from: q */
    public int f4508q = 0;

    public InternalClassics(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f4494c = SpinnerStyle.f17375d;
    }

    /* renamed from: a */
    public T m18498a() {
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, p067e.p282r.p283a.p284a.p285a.RefreshInternal
    /* renamed from: a */
    public void mo4748a(@NonNull RefreshKernel iVar, int i, int i2) {
        this.f4499h = iVar;
        this.f4499h.mo4741a(this, this.f4504m);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, p067e.p282r.p283a.p284a.p285a.RefreshInternal
    /* renamed from: b */
    public void mo4745b(@NonNull RefreshLayout jVar, int i, int i2) {
        mo4747a(jVar, i, i2);
    }

    /* renamed from: c */
    public T m18492c(@ColorInt int i) {
        this.f4503l = true;
        this.f4504m = i;
        RefreshKernel iVar = this.f4499h;
        if (iVar != null) {
            iVar.mo4741a(this, i);
        }
        return m18498a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (Build.VERSION.SDK_INT >= 14) {
            ImageView imageView = this.f4497f;
            ImageView imageView2 = this.f4498g;
            imageView.animate().cancel();
            imageView2.animate().cancel();
        }
        Drawable drawable = this.f4498g.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.f4508q == 0) {
            this.f4506o = getPaddingTop();
            this.f4507p = getPaddingBottom();
            if (this.f4506o == 0 || this.f4507p == 0) {
                int paddingLeft = getPaddingLeft();
                int paddingRight = getPaddingRight();
                int i3 = this.f4506o;
                if (i3 == 0) {
                    i3 = SmartUtil.m4718a(20.0f);
                }
                this.f4506o = i3;
                int i4 = this.f4507p;
                if (i4 == 0) {
                    i4 = SmartUtil.m4718a(20.0f);
                }
                this.f4507p = i4;
                setPadding(paddingLeft, this.f4506o, paddingRight, this.f4507p);
            }
            setClipToPadding(false);
        }
        if (View.MeasureSpec.getMode(i2) == 1073741824) {
            int size = View.MeasureSpec.getSize(i2);
            int i5 = this.f4508q;
            if (size < i5) {
                int i6 = (size - i5) / 2;
                setPadding(getPaddingLeft(), i6, getPaddingRight(), i6);
            } else {
                setPadding(getPaddingLeft(), 0, getPaddingRight(), 0);
            }
        } else {
            setPadding(getPaddingLeft(), this.f4506o, getPaddingRight(), this.f4507p);
        }
        super.onMeasure(i, i2);
        if (this.f4508q == 0) {
            for (int i7 = 0; i7 < getChildCount(); i7++) {
                int measuredHeight = getChildAt(i7).getMeasuredHeight();
                if (this.f4508q < measuredHeight) {
                    this.f4508q = measuredHeight;
                }
            }
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, p067e.p282r.p283a.p284a.p285a.RefreshInternal
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0) {
            if (!(getBackground() instanceof BitmapDrawable) && !this.f4503l) {
                m18492c(iArr[0]);
                this.f4503l = false;
            }
            if (!this.f4502k) {
                if (iArr.length > 1) {
                    mo18496a(iArr[1]);
                } else {
                    int i = -1;
                    if (iArr[0] == -1) {
                        i = -10066330;
                    }
                    mo18496a(i);
                }
                this.f4502k = false;
            }
        }
    }

    /* renamed from: b */
    public T m18494b(@DrawableRes int i) {
        this.f4500i = null;
        this.f4497f.setImageResource(i);
        return m18498a();
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, p067e.p282r.p283a.p284a.p285a.RefreshInternal
    /* renamed from: a */
    public void mo4747a(@NonNull RefreshLayout jVar, int i, int i2) {
        ImageView imageView = this.f4498g;
        if (imageView.getVisibility() != 0) {
            imageView.setVisibility(0);
            Drawable drawable = this.f4498g.getDrawable();
            if (drawable instanceof Animatable) {
                ((Animatable) drawable).start();
            } else {
                imageView.animate().rotation(36000.0f).setDuration(100000L);
            }
        }
    }

    /* renamed from: b */
    public T m18495b(float f) {
        ImageView imageView = this.f4498g;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int a = SmartUtil.m4718a(f);
        layoutParams.width = a;
        layoutParams.height = a;
        imageView.setLayoutParams(layoutParams);
        return m18498a();
    }

    /* renamed from: c */
    public T m18493c(float f) {
        this.f4496e.setTextSize(f);
        RefreshKernel iVar = this.f4499h;
        if (iVar != null) {
            iVar.mo4742a(this);
        }
        return m18498a();
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, p067e.p282r.p283a.p284a.p285a.RefreshInternal
    /* renamed from: a */
    public int mo4746a(@NonNull RefreshLayout jVar, boolean z) {
        ImageView imageView = this.f4498g;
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
        return this.f4505n;
    }

    /* renamed from: a */
    public T mo18496a(@ColorInt int i) {
        this.f4502k = true;
        this.f4496e.setTextColor(i);
        PaintDrawable bVar = this.f4500i;
        if (bVar != null) {
            bVar.m4731a(i);
            this.f4497f.invalidateDrawable(this.f4500i);
        }
        PaintDrawable bVar2 = this.f4501j;
        if (bVar2 != null) {
            bVar2.m4731a(i);
            this.f4498g.invalidateDrawable(this.f4501j);
        }
        return m18498a();
    }

    /* renamed from: a */
    public T m18497a(float f) {
        ImageView imageView = this.f4497f;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int a = SmartUtil.m4718a(f);
        layoutParams.width = a;
        layoutParams.height = a;
        imageView.setLayoutParams(layoutParams);
        return m18498a();
    }
}
