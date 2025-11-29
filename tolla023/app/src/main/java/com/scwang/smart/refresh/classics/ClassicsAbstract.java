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
import com.scwang.smart.refresh.footer.p354a.C6501a;
import com.scwang.smart.refresh.layout.p356a.AbstractC6527a;
import com.scwang.smart.refresh.layout.p356a.AbstractC6531e;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p357b.C6535c;
import com.scwang.smart.refresh.layout.p360e.animationInterpolatorC6551b;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import p063c.p251n.p252a.p253a.AbstractC3197a;

/* loaded from: classes.dex */
public abstract class ClassicsAbstract<T extends ClassicsAbstract> extends SimpleComponent implements AbstractC6527a {

    /* renamed from: d */
    public static final int f25537d = C6501a.f25574c;

    /* renamed from: e */
    public static final int f25538e = C6501a.f25572a;

    /* renamed from: f */
    public static final int f25539f = C6501a.f25573b;

    /* renamed from: g */
    protected TextView f25540g;

    /* renamed from: h */
    protected ImageView f25541h;

    /* renamed from: i */
    protected ImageView f25542i;

    /* renamed from: j */
    protected AbstractC6531e f25543j;

    /* renamed from: k */
    protected AbstractC3197a f25544k;

    /* renamed from: l */
    protected AbstractC3197a f25545l;

    /* renamed from: m */
    protected boolean f25546m;

    /* renamed from: n */
    protected boolean f25547n;

    /* renamed from: o */
    protected int f25548o;

    /* renamed from: p */
    protected int f25549p = 500;

    /* renamed from: q */
    protected int f25550q = 20;

    /* renamed from: r */
    protected int f25551r = 20;

    /* renamed from: s */
    protected int f25552s = 0;

    public ClassicsAbstract(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f25876b = C6535c.f25816a;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.p356a.AbstractC6527a
    /* renamed from: a */
    public void mo5202a(AbstractC6532f abstractC6532f, int i, int i2) {
        mo5194j(abstractC6532f, i, i2);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.p356a.AbstractC6527a
    /* renamed from: e */
    public int mo5198e(AbstractC6532f abstractC6532f, boolean z) {
        ImageView imageView = this.f25542i;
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
        return this.f25549p;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.p356a.AbstractC6527a
    /* renamed from: h */
    public void mo5196h(AbstractC6531e abstractC6531e, int i, int i2) {
        this.f25543j = abstractC6531e;
        abstractC6531e.mo5233e(this, this.f25548o);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.p356a.AbstractC6527a
    /* renamed from: j */
    public void mo5194j(AbstractC6532f abstractC6532f, int i, int i2) {
        ImageView imageView = this.f25542i;
        if (imageView.getVisibility() != 0) {
            imageView.setVisibility(0);
            Drawable drawable = this.f25542i.getDrawable();
            if (drawable instanceof Animatable) {
                ((Animatable) drawable).start();
            } else {
                imageView.animate().rotation(36000.0f).setDuration(100000L);
            }
        }
    }

    /* renamed from: k */
    protected T m5282k() {
        return this;
    }

    /* renamed from: l */
    public T mo5280l(int i) {
        this.f25546m = true;
        this.f25540g.setTextColor(i);
        AbstractC3197a abstractC3197a = this.f25544k;
        if (abstractC3197a != null) {
            abstractC3197a.m15892a(i);
            this.f25541h.invalidateDrawable(this.f25544k);
        }
        AbstractC3197a abstractC3197a2 = this.f25545l;
        if (abstractC3197a2 != null) {
            abstractC3197a2.m15892a(i);
            this.f25542i.invalidateDrawable(this.f25545l);
        }
        return m5282k();
    }

    /* renamed from: m */
    public T m5281m(int i) {
        this.f25547n = true;
        this.f25548o = i;
        AbstractC6531e abstractC6531e = this.f25543j;
        if (abstractC6531e != null) {
            abstractC6531e.mo5233e(this, i);
        }
        return m5282k();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageView imageView = this.f25541h;
        ImageView imageView2 = this.f25542i;
        imageView.animate().cancel();
        imageView2.animate().cancel();
        Drawable drawable = this.f25542i.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (!animatable.isRunning()) {
                return;
            }
            animatable.stop();
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.f25552s == 0) {
            this.f25550q = getPaddingTop();
            int paddingBottom = getPaddingBottom();
            this.f25551r = paddingBottom;
            if (this.f25550q == 0 || paddingBottom == 0) {
                int paddingLeft = getPaddingLeft();
                int paddingRight = getPaddingRight();
                int i3 = this.f25550q;
                if (i3 == 0) {
                    i3 = animationInterpolatorC6551b.m5211c(20.0f);
                }
                this.f25550q = i3;
                int i4 = this.f25551r;
                if (i4 == 0) {
                    i4 = animationInterpolatorC6551b.m5211c(20.0f);
                }
                this.f25551r = i4;
                setPadding(paddingLeft, this.f25550q, paddingRight, i4);
            }
            setClipToPadding(false);
        }
        if (View.MeasureSpec.getMode(i2) == 1073741824) {
            int size = View.MeasureSpec.getSize(i2);
            int i5 = this.f25552s;
            if (size < i5) {
                int i6 = (size - i5) / 2;
                setPadding(getPaddingLeft(), i6, getPaddingRight(), i6);
            } else {
                setPadding(getPaddingLeft(), 0, getPaddingRight(), 0);
            }
        } else {
            setPadding(getPaddingLeft(), this.f25550q, getPaddingRight(), this.f25551r);
        }
        super.onMeasure(i, i2);
        if (this.f25552s == 0) {
            for (int i7 = 0; i7 < getChildCount(); i7++) {
                int measuredHeight = getChildAt(i7).getMeasuredHeight();
                if (this.f25552s < measuredHeight) {
                    this.f25552s = measuredHeight;
                }
            }
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.p356a.AbstractC6527a
    public void setPrimaryColors(int... iArr) {
        if (iArr.length > 0) {
            if (!(getBackground() instanceof BitmapDrawable) && !this.f25547n) {
                m5281m(iArr[0]);
                this.f25547n = false;
            }
            if (this.f25546m) {
                return;
            }
            if (iArr.length > 1) {
                mo5280l(iArr[1]);
            }
            this.f25546m = false;
        }
    }
}
