package com.scwang.smart.refresh.classics;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.scwang.smart.refresh.classics.ClassicsAbstract;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import tencent.p179f0.ContextCompat;
import tencent.p298iq.PaintDrawable;
import tencent.p453nq.RefreshComponent;
import tencent.p453nq.RefreshKernel;
import tencent.p453nq.RefreshLayout;
import tencent.p484oq.SpinnerStyle;
import tencent.p608sq.SmartUtil;

/* loaded from: classes.dex */
public abstract class ClassicsAbstract<T extends ClassicsAbstract> extends SimpleComponent implements RefreshComponent {

    /* renamed from: d */
    public TextView f3215d;

    /* renamed from: e */
    public ImageView f3216e;

    /* renamed from: f */
    public ImageView f3217f;

    /* renamed from: g */
    public RefreshKernel f3218g;

    /* renamed from: h */
    public PaintDrawable f3219h;

    /* renamed from: i */
    public PaintDrawable f3220i;

    /* renamed from: j */
    public boolean f3221j;

    /* renamed from: k */
    public boolean f3222k;

    /* renamed from: l */
    public int f3223l;

    /* renamed from: m */
    public int f3224m = 500;

    /* renamed from: n */
    public int f3225n = 20;

    /* renamed from: o */
    public int f3226o = 20;

    /* renamed from: p */
    public int f3227p = 0;

    public ClassicsAbstract(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f3376b = SpinnerStyle.f16580d;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, tencent.p453nq.RefreshComponent
    /* renamed from: a */
    public void mo6711a(RefreshLayout fVar, int i, int i2) {
        mo6705i(fVar, i, i2);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, tencent.p453nq.RefreshComponent
    /* renamed from: d */
    public int mo6709d(RefreshLayout fVar, boolean z) {
        ImageView imageView = this.f3217f;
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
        return this.f3224m;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, tencent.p453nq.RefreshComponent
    /* renamed from: f */
    public void mo6707f(RefreshKernel eVar, int i, int i2) {
        this.f3218g = eVar;
        ((SmartRefreshLayout.C0561l) eVar).m11317c(this, this.f3223l);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, tencent.p453nq.RefreshComponent
    /* renamed from: i */
    public void mo6705i(RefreshLayout fVar, int i, int i2) {
        ImageView imageView = this.f3217f;
        if (imageView.getVisibility() != 0) {
            imageView.setVisibility(0);
            Drawable drawable = this.f3217f.getDrawable();
            if (drawable instanceof Animatable) {
                ((Animatable) drawable).start();
            } else {
                imageView.animate().rotation(36000.0f).setDuration(100000L);
            }
        }
    }

    /* renamed from: j */
    public T mo11344j(int i) {
        this.f3221j = true;
        this.f3215d.setTextColor(i);
        PaintDrawable aVar = this.f3219h;
        if (aVar != null) {
            aVar.f10966a.setColor(i);
            this.f3216e.invalidateDrawable(this.f3219h);
        }
        PaintDrawable aVar2 = this.f3220i;
        if (aVar2 != null) {
            aVar2.f10966a.setColor(i);
            this.f3217f.invalidateDrawable(this.f3220i);
        }
        return this;
    }

    /* renamed from: k */
    public T m11347k(int i) {
        Context context = getContext();
        Object obj = ContextCompat.f8603a;
        mo11344j(context.getColor(i));
        return this;
    }

    /* renamed from: l */
    public T m11346l(int i) {
        this.f3222k = true;
        this.f3223l = i;
        RefreshKernel eVar = this.f3218g;
        if (eVar != null) {
            ((SmartRefreshLayout.C0561l) eVar).m11317c(this, i);
        }
        return this;
    }

    /* renamed from: m */
    public T m11345m(int i) {
        Context context = getContext();
        Object obj = ContextCompat.f8603a;
        m11346l(context.getColor(i));
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageView imageView = this.f3216e;
        ImageView imageView2 = this.f3217f;
        imageView.animate().cancel();
        imageView2.animate().cancel();
        Drawable drawable = this.f3217f.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.f3227p == 0) {
            this.f3225n = getPaddingTop();
            int paddingBottom = getPaddingBottom();
            this.f3226o = paddingBottom;
            if (this.f3225n == 0 || paddingBottom == 0) {
                int paddingLeft = getPaddingLeft();
                int paddingRight = getPaddingRight();
                int i3 = this.f3225n;
                if (i3 == 0) {
                    i3 = SmartUtil.m3442c(20.0f);
                }
                this.f3225n = i3;
                int i4 = this.f3226o;
                if (i4 == 0) {
                    i4 = SmartUtil.m3442c(20.0f);
                }
                this.f3226o = i4;
                setPadding(paddingLeft, this.f3225n, paddingRight, i4);
            }
            setClipToPadding(false);
        }
        if (View.MeasureSpec.getMode(i2) == 1073741824) {
            int size = View.MeasureSpec.getSize(i2);
            int i5 = this.f3227p;
            if (size < i5) {
                int i6 = (size - i5) / 2;
                setPadding(getPaddingLeft(), i6, getPaddingRight(), i6);
            } else {
                setPadding(getPaddingLeft(), 0, getPaddingRight(), 0);
            }
        } else {
            setPadding(getPaddingLeft(), this.f3225n, getPaddingRight(), this.f3226o);
        }
        super.onMeasure(i, i2);
        if (this.f3227p == 0) {
            for (int i7 = 0; i7 < getChildCount(); i7++) {
                int measuredHeight = getChildAt(i7).getMeasuredHeight();
                if (this.f3227p < measuredHeight) {
                    this.f3227p = measuredHeight;
                }
            }
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, tencent.p453nq.RefreshComponent
    public void setPrimaryColors(int... iArr) {
        if (iArr.length > 0) {
            if (!(getBackground() instanceof BitmapDrawable) && !this.f3222k) {
                m11346l(iArr[0]);
                this.f3222k = false;
            }
            if (!this.f3221j) {
                if (iArr.length > 1) {
                    mo11344j(iArr[1]);
                }
                this.f3221j = false;
            }
        }
    }
}
