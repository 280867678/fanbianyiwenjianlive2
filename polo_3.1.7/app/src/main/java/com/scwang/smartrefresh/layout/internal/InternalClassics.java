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
import e.r.a.a.a.h;
import e.r.a.a.a.i;
import e.r.a.a.a.j;
import e.r.a.a.d.b;

/* loaded from: classes.dex */
public abstract class InternalClassics<T extends InternalClassics> extends InternalAbstract implements h {

    /* renamed from: e  reason: collision with root package name */
    public TextView f3030e;

    /* renamed from: f  reason: collision with root package name */
    public ImageView f3031f;

    /* renamed from: g  reason: collision with root package name */
    public ImageView f3032g;

    /* renamed from: h  reason: collision with root package name */
    public i f3033h;

    /* renamed from: i  reason: collision with root package name */
    public b f3034i;
    public b j;
    public boolean k;
    public boolean l;
    public int m;
    public int n = 500;
    public int o = 20;
    public int p = 20;
    public int q = 0;

    public InternalClassics(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f3028c = e.r.a.a.b.b.f11621d;
    }

    public T a() {
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, e.r.a.a.a.h
    public void a(@NonNull i iVar, int i2, int i3) {
        this.f3033h = iVar;
        this.f3033h.a(this, this.m);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, e.r.a.a.a.h
    public void b(@NonNull j jVar, int i2, int i3) {
        a(jVar, i2, i3);
    }

    public T c(@ColorInt int i2) {
        this.l = true;
        this.m = i2;
        i iVar = this.f3033h;
        if (iVar != null) {
            iVar.a(this, i2);
        }
        return a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (Build.VERSION.SDK_INT >= 14) {
            ImageView imageView = this.f3031f;
            ImageView imageView2 = this.f3032g;
            imageView.animate().cancel();
            imageView2.animate().cancel();
        }
        Drawable drawable = this.f3032g.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        if (this.q == 0) {
            this.o = getPaddingTop();
            this.p = getPaddingBottom();
            if (this.o == 0 || this.p == 0) {
                int paddingLeft = getPaddingLeft();
                int paddingRight = getPaddingRight();
                int i4 = this.o;
                if (i4 == 0) {
                    i4 = e.r.a.a.f.b.a(20.0f);
                }
                this.o = i4;
                int i5 = this.p;
                if (i5 == 0) {
                    i5 = e.r.a.a.f.b.a(20.0f);
                }
                this.p = i5;
                setPadding(paddingLeft, this.o, paddingRight, this.p);
            }
            setClipToPadding(false);
        }
        if (View.MeasureSpec.getMode(i3) == 1073741824) {
            int size = View.MeasureSpec.getSize(i3);
            int i6 = this.q;
            if (size < i6) {
                int i7 = (size - i6) / 2;
                setPadding(getPaddingLeft(), i7, getPaddingRight(), i7);
            } else {
                setPadding(getPaddingLeft(), 0, getPaddingRight(), 0);
            }
        } else {
            setPadding(getPaddingLeft(), this.o, getPaddingRight(), this.p);
        }
        super.onMeasure(i2, i3);
        if (this.q == 0) {
            for (int i8 = 0; i8 < getChildCount(); i8++) {
                int measuredHeight = getChildAt(i8).getMeasuredHeight();
                if (this.q < measuredHeight) {
                    this.q = measuredHeight;
                }
            }
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, e.r.a.a.a.h
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0) {
            if (!(getBackground() instanceof BitmapDrawable) && !this.l) {
                c(iArr[0]);
                this.l = false;
            }
            if (!this.k) {
                if (iArr.length > 1) {
                    a(iArr[1]);
                } else {
                    int i2 = -1;
                    if (iArr[0] == -1) {
                        i2 = -10066330;
                    }
                    a(i2);
                }
                this.k = false;
            }
        }
    }

    public T b(@DrawableRes int i2) {
        this.f3034i = null;
        this.f3031f.setImageResource(i2);
        return a();
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, e.r.a.a.a.h
    public void a(@NonNull j jVar, int i2, int i3) {
        ImageView imageView = this.f3032g;
        if (imageView.getVisibility() != 0) {
            imageView.setVisibility(0);
            Drawable drawable = this.f3032g.getDrawable();
            if (drawable instanceof Animatable) {
                ((Animatable) drawable).start();
            } else {
                imageView.animate().rotation(36000.0f).setDuration(100000L);
            }
        }
    }

    public T b(float f2) {
        ImageView imageView = this.f3032g;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int a2 = e.r.a.a.f.b.a(f2);
        layoutParams.width = a2;
        layoutParams.height = a2;
        imageView.setLayoutParams(layoutParams);
        return a();
    }

    public T c(float f2) {
        this.f3030e.setTextSize(f2);
        i iVar = this.f3033h;
        if (iVar != null) {
            iVar.a(this);
        }
        return a();
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, e.r.a.a.a.h
    public int a(@NonNull j jVar, boolean z) {
        ImageView imageView = this.f3032g;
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
        return this.n;
    }

    public T a(@ColorInt int i2) {
        this.k = true;
        this.f3030e.setTextColor(i2);
        b bVar = this.f3034i;
        if (bVar != null) {
            bVar.a(i2);
            this.f3031f.invalidateDrawable(this.f3034i);
        }
        b bVar2 = this.j;
        if (bVar2 != null) {
            bVar2.a(i2);
            this.f3032g.invalidateDrawable(this.j);
        }
        return a();
    }

    public T a(float f2) {
        ImageView imageView = this.f3031f;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int a2 = e.r.a.a.f.b.a(f2);
        layoutParams.width = a2;
        layoutParams.height = a2;
        imageView.setLayoutParams(layoutParams);
        return a();
    }
}
