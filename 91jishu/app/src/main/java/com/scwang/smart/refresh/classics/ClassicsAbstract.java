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
import com.scwang.smart.refresh.footer.p349a.C6159a;
import com.scwang.smart.refresh.layout.p351a.AbstractC6185a;
import com.scwang.smart.refresh.layout.p351a.AbstractC6189e;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p352b.C6193c;
import com.scwang.smart.refresh.layout.p355e.animationInterpolatorC6209b;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import p063c.p247m.p248a.p249a.AbstractC3168a;

/* loaded from: classes.dex */
public abstract class ClassicsAbstract<T extends ClassicsAbstract> extends SimpleComponent implements AbstractC6185a {

    /* renamed from: d */
    public static final int f24779d = C6159a.f24816c;

    /* renamed from: e */
    public static final int f24780e = C6159a.f24814a;

    /* renamed from: f */
    public static final int f24781f = C6159a.f24815b;

    /* renamed from: g */
    protected TextView f24782g;

    /* renamed from: h */
    protected ImageView f24783h;

    /* renamed from: i */
    protected ImageView f24784i;

    /* renamed from: j */
    protected AbstractC6189e f24785j;

    /* renamed from: k */
    protected AbstractC3168a f24786k;

    /* renamed from: l */
    protected AbstractC3168a f24787l;

    /* renamed from: m */
    protected boolean f24788m;

    /* renamed from: n */
    protected boolean f24789n;

    /* renamed from: o */
    protected int f24790o;

    /* renamed from: p */
    protected int f24791p = 500;

    /* renamed from: q */
    protected int f24792q = 20;

    /* renamed from: r */
    protected int f24793r = 20;

    /* renamed from: s */
    protected int f24794s = 0;

    public ClassicsAbstract(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f25118b = C6193c.f25058a;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.p351a.AbstractC6185a
    /* renamed from: a */
    public void mo5075a(AbstractC6190f abstractC6190f, int i, int i2) {
        mo5067o(abstractC6190f, i, i2);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.p351a.AbstractC6185a
    /* renamed from: g */
    public int mo5071g(AbstractC6190f abstractC6190f, boolean z) {
        ImageView imageView = this.f24784i;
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
        return this.f24791p;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.p351a.AbstractC6185a
    /* renamed from: j */
    public void mo5069j(AbstractC6189e abstractC6189e, int i, int i2) {
        this.f24785j = abstractC6189e;
        abstractC6189e.mo5106e(this, this.f24790o);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.p351a.AbstractC6185a
    /* renamed from: o */
    public void mo5067o(AbstractC6190f abstractC6190f, int i, int i2) {
        ImageView imageView = this.f24784i;
        if (imageView.getVisibility() != 0) {
            imageView.setVisibility(0);
            Drawable drawable = this.f24784i.getDrawable();
            if (drawable instanceof Animatable) {
                ((Animatable) drawable).start();
            } else {
                imageView.animate().rotation(36000.0f).setDuration(100000L);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageView imageView = this.f24783h;
        ImageView imageView2 = this.f24784i;
        imageView.animate().cancel();
        imageView2.animate().cancel();
        Drawable drawable = this.f24784i.getDrawable();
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
        if (this.f24794s == 0) {
            this.f24792q = getPaddingTop();
            int paddingBottom = getPaddingBottom();
            this.f24793r = paddingBottom;
            if (this.f24792q == 0 || paddingBottom == 0) {
                int paddingLeft = getPaddingLeft();
                int paddingRight = getPaddingRight();
                int i3 = this.f24792q;
                if (i3 == 0) {
                    i3 = animationInterpolatorC6209b.m5084c(20.0f);
                }
                this.f24792q = i3;
                int i4 = this.f24793r;
                if (i4 == 0) {
                    i4 = animationInterpolatorC6209b.m5084c(20.0f);
                }
                this.f24793r = i4;
                setPadding(paddingLeft, this.f24792q, paddingRight, i4);
            }
            setClipToPadding(false);
        }
        if (View.MeasureSpec.getMode(i2) == 1073741824) {
            int size = View.MeasureSpec.getSize(i2);
            int i5 = this.f24794s;
            if (size < i5) {
                int i6 = (size - i5) / 2;
                setPadding(getPaddingLeft(), i6, getPaddingRight(), i6);
            } else {
                setPadding(getPaddingLeft(), 0, getPaddingRight(), 0);
            }
        } else {
            setPadding(getPaddingLeft(), this.f24792q, getPaddingRight(), this.f24793r);
        }
        super.onMeasure(i, i2);
        if (this.f24794s == 0) {
            for (int i7 = 0; i7 < getChildCount(); i7++) {
                int measuredHeight = getChildAt(i7).getMeasuredHeight();
                if (this.f24794s < measuredHeight) {
                    this.f24794s = measuredHeight;
                }
            }
        }
    }

    /* renamed from: p */
    protected T m5155p() {
        return this;
    }

    /* renamed from: q */
    public T mo5153q(int i) {
        this.f24788m = true;
        this.f24782g.setTextColor(i);
        AbstractC3168a abstractC3168a = this.f24786k;
        if (abstractC3168a != null) {
            abstractC3168a.m14905a(i);
            this.f24783h.invalidateDrawable(this.f24786k);
        }
        AbstractC3168a abstractC3168a2 = this.f24787l;
        if (abstractC3168a2 != null) {
            abstractC3168a2.m14905a(i);
            this.f24784i.invalidateDrawable(this.f24787l);
        }
        return m5155p();
    }

    /* renamed from: r */
    public T m5154r(int i) {
        this.f24789n = true;
        this.f24790o = i;
        AbstractC6189e abstractC6189e = this.f24785j;
        if (abstractC6189e != null) {
            abstractC6189e.mo5106e(this, i);
        }
        return m5155p();
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.p351a.AbstractC6185a
    public void setPrimaryColors(int... iArr) {
        if (iArr.length > 0) {
            if (!(getBackground() instanceof BitmapDrawable) && !this.f24789n) {
                m5154r(iArr[0]);
                this.f24789n = false;
            }
            if (this.f24788m) {
                return;
            }
            if (iArr.length > 1) {
                mo5153q(iArr[1]);
            }
            this.f24788m = false;
        }
    }
}
