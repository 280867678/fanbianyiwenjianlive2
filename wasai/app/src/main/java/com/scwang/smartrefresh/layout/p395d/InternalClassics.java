package com.scwang.smartrefresh.layout.p395d;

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
import com.scwang.smartrefresh.layout.p392a.RefreshInternal;
import com.scwang.smartrefresh.layout.p392a.RefreshKernel;
import com.scwang.smartrefresh.layout.p392a.RefreshLayout;
import com.scwang.smartrefresh.layout.p393b.SpinnerStyle;
import com.scwang.smartrefresh.layout.p395d.InternalClassics;
import com.scwang.smartrefresh.layout.p397f.DensityUtil;

/* renamed from: com.scwang.smartrefresh.layout.d.c */
/* loaded from: classes.dex */
public abstract class InternalClassics<T extends InternalClassics> extends InternalAbstract implements RefreshInternal {

    /* renamed from: A */
    protected int f17744A;

    /* renamed from: B */
    protected int f17745B = 500;

    /* renamed from: C */
    protected int f17746C;

    /* renamed from: D */
    protected int f17747D;

    /* renamed from: o */
    protected TextView f17748o;

    /* renamed from: p */
    protected ImageView f17749p;

    /* renamed from: q */
    protected ImageView f17750q;

    /* renamed from: r */
    protected LinearLayout f17751r;

    /* renamed from: s */
    protected RefreshKernel f17752s;

    /* renamed from: t */
    protected ArrowDrawable f17753t;

    /* renamed from: u */
    protected ProgressDrawable f17754u;

    /* renamed from: y */
    protected Integer f17755y;

    /* renamed from: z */
    protected Integer f17756z;

    /* renamed from: b */
    protected T m6502b() {
        return this;
    }

    public InternalClassics(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f17746C = 20;
        this.f17747D = 20;
        this.f17742w = SpinnerStyle.Translate;
        this.f17749p = new ImageView(context);
        this.f17750q = new ImageView(context);
        this.f17748o = new TextView(context);
        this.f17748o.setTextColor(-10066330);
        this.f17751r = new LinearLayout(context);
        this.f17751r.setGravity(1);
        this.f17751r.setOrientation(1);
        ImageView imageView = this.f17749p;
        TextView textView = this.f17748o;
        ImageView imageView2 = this.f17750q;
        LinearLayout linearLayout = this.f17751r;
        DensityUtil bVar = new DensityUtil();
        textView.setId(1);
        imageView.setId(2);
        imageView2.setId(3);
        linearLayout.setId(16908312);
        linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        addView(linearLayout, layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(bVar.m6488b(20.0f), bVar.m6488b(20.0f));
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
                int b = bVar.m6488b(20.0f);
                this.f17746C = b;
                int paddingRight = getPaddingRight();
                int b2 = bVar.m6488b(20.0f);
                this.f17747D = b2;
                setPadding(paddingLeft, b, paddingRight, b2);
            } else {
                int paddingLeft2 = getPaddingLeft();
                int b3 = bVar.m6488b(20.0f);
                this.f17746C = b3;
                int paddingRight2 = getPaddingRight();
                int paddingBottom = getPaddingBottom();
                this.f17747D = paddingBottom;
                setPadding(paddingLeft2, b3, paddingRight2, paddingBottom);
            }
        } else if (getPaddingBottom() == 0) {
            int paddingLeft3 = getPaddingLeft();
            int paddingTop = getPaddingTop();
            this.f17746C = paddingTop;
            int paddingRight3 = getPaddingRight();
            int b4 = bVar.m6488b(20.0f);
            this.f17747D = b4;
            setPadding(paddingLeft3, paddingTop, paddingRight3, b4);
        } else {
            this.f17746C = getPaddingTop();
            this.f17747D = getPaddingBottom();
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
            setPadding(getPaddingLeft(), 0, getPaddingRight(), 0);
        } else {
            setPadding(getPaddingLeft(), this.f17746C, getPaddingRight(), this.f17747D);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (Build.VERSION.SDK_INT >= 14) {
            ImageView imageView = this.f17749p;
            ImageView imageView2 = this.f17750q;
            imageView.animate().cancel();
            imageView2.animate().cancel();
        }
        Drawable drawable = this.f17750q.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
        }
    }

    @Override // com.scwang.smartrefresh.layout.p395d.InternalAbstract, com.scwang.smartrefresh.layout.p392a.RefreshInternal
    /* renamed from: a */
    public void mo6503a(RefreshKernel hVar, int i, int i2) {
        this.f17752s = hVar;
        this.f17752s.mo6533a(this, this.f17744A);
    }

    @Override // com.scwang.smartrefresh.layout.p395d.InternalAbstract, com.scwang.smartrefresh.layout.p392a.RefreshInternal
    /* renamed from: b */
    public void mo6470b(RefreshLayout iVar, int i, int i2) {
        ImageView imageView = this.f17750q;
        if (imageView.getVisibility() != 0) {
            imageView.setVisibility(0);
            Drawable drawable = this.f17750q.getDrawable();
            if (drawable instanceof Animatable) {
                ((Animatable) drawable).start();
            } else {
                imageView.animate().rotation(36000.0f).setDuration(100000L);
            }
        }
    }

    @Override // com.scwang.smartrefresh.layout.p395d.InternalAbstract, com.scwang.smartrefresh.layout.p392a.RefreshInternal
    /* renamed from: a */
    public void mo6461a(RefreshLayout iVar, int i, int i2) {
        mo6470b(iVar, i, i2);
    }

    @Override // com.scwang.smartrefresh.layout.p395d.InternalAbstract, com.scwang.smartrefresh.layout.p392a.RefreshInternal
    /* renamed from: a */
    public int mo6459a(RefreshLayout iVar, boolean z) {
        ImageView imageView = this.f17750q;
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
        return this.f17745B;
    }

    @Override // com.scwang.smartrefresh.layout.p395d.InternalAbstract, com.scwang.smartrefresh.layout.p392a.RefreshInternal
    @Deprecated
    public void setPrimaryColors(int... iArr) {
        if (iArr.length > 0) {
            if (!(getBackground() instanceof BitmapDrawable) && this.f17756z == null) {
                m6501c(iArr[0]);
                this.f17756z = null;
            }
            if (this.f17755y == null) {
                if (iArr.length > 1) {
                    mo6467b(iArr[1]);
                }
                this.f17755y = null;
            }
        }
    }

    /* renamed from: c */
    public T m6501c(int i) {
        Integer valueOf = Integer.valueOf(i);
        this.f17756z = valueOf;
        this.f17744A = valueOf.intValue();
        RefreshKernel hVar = this.f17752s;
        if (hVar != null) {
            hVar.mo6533a(this, this.f17756z.intValue());
        }
        return m6502b();
    }

    /* renamed from: b */
    public T mo6467b(int i) {
        this.f17755y = Integer.valueOf(i);
        this.f17748o.setTextColor(i);
        ArrowDrawable aVar = this.f17753t;
        if (aVar != null) {
            aVar.m6500a(i);
        }
        ProgressDrawable eVar = this.f17754u;
        if (eVar != null) {
            eVar.m6500a(i);
        }
        return m6502b();
    }
}
