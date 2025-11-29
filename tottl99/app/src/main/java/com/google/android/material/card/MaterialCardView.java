package com.google.android.material.card;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import com.google.android.material.internal.C4859n;
import com.google.android.material.theme.p326a.C5011a;
import p006b.p007a.p008k.p009a.C0855a;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2540k;
import p063c.p118i.p119a.p166b.C2541l;
import p063c.p118i.p119a.p166b.p180y.AbstractC2612p;
import p063c.p118i.p119a.p166b.p180y.C2592i;
import p063c.p118i.p119a.p166b.p180y.C2596m;

/* loaded from: classes.dex */
public class MaterialCardView extends CardView implements Checkable, AbstractC2612p {

    /* renamed from: j */
    private static final int[] f18321j = {16842911};

    /* renamed from: k */
    private static final int[] f18322k = {16842912};

    /* renamed from: l */
    private static final int[] f18323l = {C2531b.f10879R};

    /* renamed from: m */
    private static final int f18324m = C2540k.f11167u;

    /* renamed from: n */
    private final C4714a f18325n;

    /* renamed from: o */
    private boolean f18326o;

    /* renamed from: p */
    private boolean f18327p;

    /* renamed from: q */
    private boolean f18328q;

    /* renamed from: r */
    private AbstractC4713a f18329r;

    /* renamed from: com.google.android.material.card.MaterialCardView$a */
    /* loaded from: classes.dex */
    public interface AbstractC4713a {
        /* renamed from: a */
        void mo16652a(MaterialCardView materialCardView, boolean z);
    }

    public MaterialCardView(Context context) {
        this(context, null);
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2531b.f10865D);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MaterialCardView(Context context, AttributeSet attributeSet, int i) {
        super(C5011a.m22460c(context, attributeSet, i, r6), attributeSet, i);
        int i2 = f18324m;
        this.f18327p = false;
        this.f18328q = false;
        this.f18326o = true;
        TypedArray m21717h = C4859n.m21717h(getContext(), attributeSet, C2541l.f11674v4, i, i2, new int[0]);
        C4714a c4714a = new C4714a(this, attributeSet, i, i2);
        this.f18325n = c4714a;
        c4714a.mo16659H(super.getCardBackgroundColor());
        c4714a.mo16672U(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        c4714a.mo16656E(m21717h);
        m21717h.recycle();
    }

    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.f18325n.mo16679k().getBounds());
        return rectF;
    }

    /* renamed from: j */
    private void m20833j() {
        if (Build.VERSION.SDK_INT > 26) {
            this.f18325n.mo16678j();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public ColorStateList getCardBackgroundColor() {
        return this.f18325n.mo16680l();
    }

    public ColorStateList getCardForegroundColor() {
        return this.f18325n.mo16681m();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.f18325n.mo16682n();
    }

    public int getCheckedIconMargin() {
        return this.f18325n.mo16683o();
    }

    public int getCheckedIconSize() {
        return this.f18325n.mo16684p();
    }

    public ColorStateList getCheckedIconTint() {
        return this.f18325n.mo16685q();
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.f18325n.mo16653A().bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.f18325n.mo16653A().left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.f18325n.mo16653A().right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.f18325n.mo16653A().top;
    }

    public float getProgress() {
        return this.f18325n.mo16687u();
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.f18325n.mo16686s();
    }

    public ColorStateList getRippleColor() {
        return this.f18325n.mo16688v();
    }

    public C2596m getShapeAppearanceModel() {
        return this.f18325n.mo16689w();
    }

    @Deprecated
    public int getStrokeColor() {
        return this.f18325n.mo16690x();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.f18325n.mo16691y();
    }

    public int getStrokeWidth() {
        return this.f18325n.mo16692z();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f18327p;
    }

    /* renamed from: k */
    public boolean mo16622k() {
        C4714a c4714a = this.f18325n;
        return c4714a != null && c4714a.mo16655D();
    }

    /* renamed from: l */
    public boolean mo16623l() {
        return this.f18328q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public void mo16624m(int i, int i2, int i3, int i4) {
        super.mo1960h(i, i2, i3, i4);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2592i.m12899f(this, this.f18325n.mo16679k());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 3);
        if (mo16622k()) {
            FrameLayout.mergeDrawableStates(onCreateDrawableState, f18321j);
        }
        if (isChecked()) {
            FrameLayout.mergeDrawableStates(onCreateDrawableState, f18322k);
        }
        if (mo16623l()) {
            FrameLayout.mergeDrawableStates(onCreateDrawableState, f18323l);
        }
        return onCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        accessibilityNodeInfo.setCheckable(mo16622k());
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(isChecked());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.f18325n.mo16657F(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.f18326o) {
            if (!this.f18325n.mo16654C()) {
                Log.i("MaterialCardView", "Setting a custom background is not supported.");
                this.f18325n.mo16658G(true);
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(int i) {
        this.f18325n.mo16659H(ColorStateList.valueOf(i));
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(ColorStateList colorStateList) {
        this.f18325n.mo16659H(colorStateList);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f) {
        super.setCardElevation(f);
        this.f18325n.mo16675Z();
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        this.f18325n.mo16660I(colorStateList);
    }

    public void setCheckable(boolean z) {
        this.f18325n.mo16661J(z);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.f18327p != z) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        this.f18325n.mo16662K(drawable);
    }

    public void setCheckedIconMargin(int i) {
        this.f18325n.mo16663L(i);
    }

    public void setCheckedIconMarginResource(int i) {
        if (i != -1) {
            this.f18325n.mo16663L(getResources().getDimensionPixelSize(i));
        }
    }

    public void setCheckedIconResource(int i) {
        this.f18325n.mo16662K(C0855a.m4860d(getContext(), i));
    }

    public void setCheckedIconSize(int i) {
        this.f18325n.mo16664M(i);
    }

    public void setCheckedIconSizeResource(int i) {
        if (i != 0) {
            this.f18325n.mo16664M(getResources().getDimensionPixelSize(i));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        this.f18325n.mo16665N(colorStateList);
    }

    @Override // android.view.View
    public void setClickable(boolean z) {
        super.setClickable(z);
        C4714a c4714a = this.f18325n;
        if (c4714a != null) {
            c4714a.mo16673X();
        }
    }

    public void setDragged(boolean z) {
        if (this.f18328q != z) {
            this.f18328q = z;
            refreshDrawableState();
            m20833j();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f) {
        super.setMaxCardElevation(f);
        this.f18325n.mo16676b0();
    }

    public void setOnCheckedChangeListener(AbstractC4713a abstractC4713a) {
        this.f18329r = abstractC4713a;
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z) {
        super.setPreventCornerOverlap(z);
        this.f18325n.mo16676b0();
        this.f18325n.mo16674Y();
    }

    public void setProgress(float f) {
        this.f18325n.mo16667P(f);
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f) {
        super.setRadius(f);
        this.f18325n.mo16666O(f);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        this.f18325n.mo16668Q(colorStateList);
    }

    public void setRippleColorResource(int i) {
        this.f18325n.mo16668Q(C0855a.m4859c(getContext(), i));
    }

    @Override // p063c.p118i.p119a.p166b.p180y.AbstractC2612p
    public void setShapeAppearanceModel(C2596m c2596m) {
        if (Build.VERSION.SDK_INT >= 21) {
            setClipToOutline(c2596m.mo9355u(getBoundsAsRectF()));
        }
        this.f18325n.mo16669R(c2596m);
    }

    public void setStrokeColor(int i) {
        this.f18325n.mo16670S(ColorStateList.valueOf(i));
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.f18325n.mo16670S(colorStateList);
    }

    public void setStrokeWidth(int i) {
        this.f18325n.mo16671T(i);
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z) {
        super.setUseCompatPadding(z);
        this.f18325n.mo16676b0();
        this.f18325n.mo16674Y();
    }

    @Override // android.widget.Checkable
    public void toggle() {
        if (!mo16622k() || !isEnabled()) {
            return;
        }
        this.f18327p = !this.f18327p;
        refreshDrawableState();
        m20833j();
        AbstractC4713a abstractC4713a = this.f18329r;
        if (abstractC4713a == null) {
            return;
        }
        abstractC4713a.mo16652a(this, this.f18327p);
    }
}
