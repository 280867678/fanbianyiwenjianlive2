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
import com.google.android.material.internal.C4883n;
import com.google.android.material.theme.p325a.C5035a;
import p006b.p007a.p008k.p009a.C0873a;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2558k;
import p063c.p118i.p119a.p166b.C2559l;
import p063c.p118i.p119a.p166b.p180y.AbstractC2630p;
import p063c.p118i.p119a.p166b.p180y.C2610i;
import p063c.p118i.p119a.p166b.p180y.C2614m;

/* loaded from: classes.dex */
public class MaterialCardView extends CardView implements Checkable, AbstractC2630p {

    /* renamed from: j */
    private static final int[] f18334j = {16842911};

    /* renamed from: k */
    private static final int[] f18335k = {16842912};

    /* renamed from: l */
    private static final int[] f18336l = {C2549b.f10885R};

    /* renamed from: m */
    private static final int f18337m = C2558k.f11173u;

    /* renamed from: n */
    private final C4736a f18338n;

    /* renamed from: o */
    private boolean f18339o;

    /* renamed from: p */
    private boolean f18340p;

    /* renamed from: q */
    private boolean f18341q;

    /* renamed from: r */
    private AbstractC4735a f18342r;

    /* renamed from: com.google.android.material.card.MaterialCardView$a */
    /* loaded from: classes.dex */
    public interface AbstractC4735a {
        /* renamed from: a */
        void m10090a(MaterialCardView materialCardView, boolean z);
    }

    public MaterialCardView(Context context) {
        this(context, null);
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2549b.f10871D);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MaterialCardView(Context context, AttributeSet attributeSet, int i) {
        super(C5035a.m8626c(context, attributeSet, i, r6), attributeSet, i);
        int i2 = f18337m;
        this.f18340p = false;
        this.f18341q = false;
        this.f18339o = true;
        TypedArray m9304h = C4883n.m9304h(getContext(), attributeSet, C2559l.f11680v4, i, i2, new int[0]);
        C4736a c4736a = new C4736a(this, attributeSet, i, i2);
        this.f18338n = c4736a;
        c4736a.m10082H(super.getCardBackgroundColor());
        c4736a.m10069U(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        c4736a.m10085E(m9304h);
        m9304h.recycle();
    }

    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.f18338n.m10049k().getBounds());
        return rectF;
    }

    /* renamed from: j */
    private void m10094j() {
        if (Build.VERSION.SDK_INT > 26) {
            this.f18338n.m10050j();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public ColorStateList getCardBackgroundColor() {
        return this.f18338n.m10048l();
    }

    public ColorStateList getCardForegroundColor() {
        return this.f18338n.m10047m();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.f18338n.m10046n();
    }

    public int getCheckedIconMargin() {
        return this.f18338n.m10045o();
    }

    public int getCheckedIconSize() {
        return this.f18338n.m10044p();
    }

    public ColorStateList getCheckedIconTint() {
        return this.f18338n.m10043q();
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.f18338n.m10089A().bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.f18338n.m10089A().left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.f18338n.m10089A().right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.f18338n.m10089A().top;
    }

    public float getProgress() {
        return this.f18338n.m10039u();
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.f18338n.m10041s();
    }

    public ColorStateList getRippleColor() {
        return this.f18338n.m10038v();
    }

    public C2614m getShapeAppearanceModel() {
        return this.f18338n.m10037w();
    }

    @Deprecated
    public int getStrokeColor() {
        return this.f18338n.m10036x();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.f18338n.m10035y();
    }

    public int getStrokeWidth() {
        return this.f18338n.m10034z();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f18340p;
    }

    /* renamed from: k */
    public boolean m10093k() {
        C4736a c4736a = this.f18338n;
        return c4736a != null && c4736a.m10086D();
    }

    /* renamed from: l */
    public boolean m10092l() {
        return this.f18341q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public void m10091m(int i, int i2, int i3, int i4) {
        super.m25435h(i, i2, i3, i4);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2610i.m16539f(this, this.f18338n.m10049k());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 3);
        if (m10093k()) {
            FrameLayout.mergeDrawableStates(onCreateDrawableState, f18334j);
        }
        if (isChecked()) {
            FrameLayout.mergeDrawableStates(onCreateDrawableState, f18335k);
        }
        if (m10092l()) {
            FrameLayout.mergeDrawableStates(onCreateDrawableState, f18336l);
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
        accessibilityNodeInfo.setCheckable(m10093k());
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(isChecked());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.f18338n.m10084F(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.f18339o) {
            if (!this.f18338n.m10087C()) {
                Log.i("MaterialCardView", "Setting a custom background is not supported.");
                this.f18338n.m10083G(true);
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
        this.f18338n.m10082H(ColorStateList.valueOf(i));
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(ColorStateList colorStateList) {
        this.f18338n.m10082H(colorStateList);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f) {
        super.setCardElevation(f);
        this.f18338n.m10064Z();
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        this.f18338n.m10081I(colorStateList);
    }

    public void setCheckable(boolean z) {
        this.f18338n.m10080J(z);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.f18340p != z) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        this.f18338n.m10079K(drawable);
    }

    public void setCheckedIconMargin(int i) {
        this.f18338n.m10078L(i);
    }

    public void setCheckedIconMarginResource(int i) {
        if (i != -1) {
            this.f18338n.m10078L(getResources().getDimensionPixelSize(i));
        }
    }

    public void setCheckedIconResource(int i) {
        this.f18338n.m10079K(C0873a.m22740d(getContext(), i));
    }

    public void setCheckedIconSize(int i) {
        this.f18338n.m10077M(i);
    }

    public void setCheckedIconSizeResource(int i) {
        if (i != 0) {
            this.f18338n.m10077M(getResources().getDimensionPixelSize(i));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        this.f18338n.m10076N(colorStateList);
    }

    @Override // android.view.View
    public void setClickable(boolean z) {
        super.setClickable(z);
        C4736a c4736a = this.f18338n;
        if (c4736a != null) {
            c4736a.m10066X();
        }
    }

    public void setDragged(boolean z) {
        if (this.f18341q != z) {
            this.f18341q = z;
            refreshDrawableState();
            m10094j();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f) {
        super.setMaxCardElevation(f);
        this.f18338n.m10060b0();
    }

    public void setOnCheckedChangeListener(AbstractC4735a abstractC4735a) {
        this.f18342r = abstractC4735a;
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z) {
        super.setPreventCornerOverlap(z);
        this.f18338n.m10060b0();
        this.f18338n.m10065Y();
    }

    public void setProgress(float f) {
        this.f18338n.m10074P(f);
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f) {
        super.setRadius(f);
        this.f18338n.m10075O(f);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        this.f18338n.m10073Q(colorStateList);
    }

    public void setRippleColorResource(int i) {
        this.f18338n.m10073Q(C0873a.m22741c(getContext(), i));
    }

    @Override // p063c.p118i.p119a.p166b.p180y.AbstractC2630p
    public void setShapeAppearanceModel(C2614m c2614m) {
        if (Build.VERSION.SDK_INT >= 21) {
            setClipToOutline(c2614m.m16515u(getBoundsAsRectF()));
        }
        this.f18338n.m10072R(c2614m);
    }

    public void setStrokeColor(int i) {
        this.f18338n.m10071S(ColorStateList.valueOf(i));
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.f18338n.m10071S(colorStateList);
    }

    public void setStrokeWidth(int i) {
        this.f18338n.m10070T(i);
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z) {
        super.setUseCompatPadding(z);
        this.f18338n.m10060b0();
        this.f18338n.m10065Y();
    }

    @Override // android.widget.Checkable
    public void toggle() {
        if (!m10093k() || !isEnabled()) {
            return;
        }
        this.f18340p = !this.f18340p;
        refreshDrawableState();
        m10094j();
        AbstractC4735a abstractC4735a = this.f18342r;
        if (abstractC4735a == null) {
            return;
        }
        abstractC4735a.m10090a(this, this.f18340p);
    }
}
