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
import com.scwang.smart.refresh.footer.p350a.C6132a;
import com.scwang.smart.refresh.layout.p352a.AbstractC6158a;
import com.scwang.smart.refresh.layout.p352a.AbstractC6162e;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p353b.C6166c;
import com.scwang.smart.refresh.layout.p356e.animationInterpolatorC6182b;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import p063c.p247m.p248a.p249a.AbstractC3150a;

/* loaded from: classes.dex */
public abstract class ClassicsAbstract<T extends ClassicsAbstract> extends SimpleComponent implements AbstractC6158a {

    /* renamed from: d */
    public static final int f22627d = C6132a.f22664c;

    /* renamed from: e */
    public static final int f22628e = C6132a.f22662a;

    /* renamed from: f */
    public static final int f22629f = C6132a.f22663b;

    /* renamed from: g */
    protected TextView f22630g;

    /* renamed from: h */
    protected ImageView f22631h;

    /* renamed from: i */
    protected ImageView f22632i;

    /* renamed from: j */
    protected AbstractC6162e f22633j;

    /* renamed from: k */
    protected AbstractC3150a f22634k;

    /* renamed from: l */
    protected AbstractC3150a f22635l;

    /* renamed from: m */
    protected boolean f22636m;

    /* renamed from: n */
    protected boolean f22637n;

    /* renamed from: o */
    protected int f22638o;

    /* renamed from: p */
    protected int f22639p = 500;

    /* renamed from: q */
    protected int f22640q = 20;

    /* renamed from: r */
    protected int f22641r = 20;

    /* renamed from: s */
    protected int f22642s = 0;

    public ClassicsAbstract(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f22966b = C6166c.f22906a;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.p352a.AbstractC6158a
    /* renamed from: a */
    public void mo12531a(AbstractC6163f abstractC6163f, int i, int i2) {
        mo12540o(abstractC6163f, i, i2);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.p352a.AbstractC6158a
    /* renamed from: g */
    public int mo12534g(AbstractC6163f abstractC6163f, boolean z) {
        ImageView imageView = this.f22632i;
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
        return this.f22639p;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.p352a.AbstractC6158a
    /* renamed from: j */
    public void mo12538j(AbstractC6162e abstractC6162e, int i, int i2) {
        this.f22633j = abstractC6162e;
        abstractC6162e.mo22416e(this, this.f22638o);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.p352a.AbstractC6158a
    /* renamed from: o */
    public void mo12540o(AbstractC6163f abstractC6163f, int i, int i2) {
        ImageView imageView = this.f22632i;
        if (imageView.getVisibility() != 0) {
            imageView.setVisibility(0);
            Drawable drawable = this.f22632i.getDrawable();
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
        ImageView imageView = this.f22631h;
        ImageView imageView2 = this.f22632i;
        imageView.animate().cancel();
        imageView2.animate().cancel();
        Drawable drawable = this.f22632i.getDrawable();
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
        if (this.f22642s == 0) {
            this.f22640q = getPaddingTop();
            int paddingBottom = getPaddingBottom();
            this.f22641r = paddingBottom;
            if (this.f22640q == 0 || paddingBottom == 0) {
                int paddingLeft = getPaddingLeft();
                int paddingRight = getPaddingRight();
                int i3 = this.f22640q;
                if (i3 == 0) {
                    i3 = animationInterpolatorC6182b.m26903c(20.0f);
                }
                this.f22640q = i3;
                int i4 = this.f22641r;
                if (i4 == 0) {
                    i4 = animationInterpolatorC6182b.m26903c(20.0f);
                }
                this.f22641r = i4;
                setPadding(paddingLeft, this.f22640q, paddingRight, i4);
            }
            setClipToPadding(false);
        }
        if (View.MeasureSpec.getMode(i2) == 1073741824) {
            int size = View.MeasureSpec.getSize(i2);
            int i5 = this.f22642s;
            if (size < i5) {
                int i6 = (size - i5) / 2;
                setPadding(getPaddingLeft(), i6, getPaddingRight(), i6);
            } else {
                setPadding(getPaddingLeft(), 0, getPaddingRight(), 0);
            }
        } else {
            setPadding(getPaddingLeft(), this.f22640q, getPaddingRight(), this.f22641r);
        }
        super.onMeasure(i, i2);
        if (this.f22642s == 0) {
            for (int i7 = 0; i7 < getChildCount(); i7++) {
                int measuredHeight = getChildAt(i7).getMeasuredHeight();
                if (this.f22642s < measuredHeight) {
                    this.f22642s = measuredHeight;
                }
            }
        }
    }

    /* renamed from: p */
    protected T mo22335p() {
        return this;
    }

    /* renamed from: q */
    public T mo22336q(int i) {
        this.f22636m = true;
        this.f22630g.setTextColor(i);
        AbstractC3150a abstractC3150a = this.f22634k;
        if (abstractC3150a != null) {
            abstractC3150a.mo10622a(i);
            this.f22631h.invalidateDrawable(this.f22634k);
        }
        AbstractC3150a abstractC3150a2 = this.f22635l;
        if (abstractC3150a2 != null) {
            abstractC3150a2.mo10622a(i);
            this.f22632i.invalidateDrawable(this.f22635l);
        }
        return mo22335p();
    }

    /* renamed from: r */
    public T mo22337r(int i) {
        this.f22637n = true;
        this.f22638o = i;
        AbstractC6162e abstractC6162e = this.f22633j;
        if (abstractC6162e != null) {
            abstractC6162e.mo22416e(this, i);
        }
        return mo22335p();
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.p352a.AbstractC6158a
    public void setPrimaryColors(int... iArr) {
        if (iArr.length > 0) {
            if (!(getBackground() instanceof BitmapDrawable) && !this.f22637n) {
                mo22337r(iArr[0]);
                this.f22637n = false;
            }
            if (this.f22636m) {
                return;
            }
            if (iArr.length > 1) {
                mo22336q(iArr[1]);
            }
            this.f22636m = false;
        }
    }
}
