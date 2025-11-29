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
import com.google.android.material.internal.C4956n;
import com.google.android.material.theme.p330a.C5108a;
import p006b.p007a.p008k.p009a.C0881a;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2582k;
import p063c.p120j.p121a.p168b.C2583l;
import p063c.p120j.p121a.p168b.p182y.AbstractC2654p;
import p063c.p120j.p121a.p168b.p182y.C2634i;
import p063c.p120j.p121a.p168b.p182y.C2638m;

/* loaded from: classes.dex */
public class MaterialCardView extends CardView implements Checkable, AbstractC2654p {

    /* renamed from: j */
    private static final int[] f18507j = {16842911};

    /* renamed from: k */
    private static final int[] f18508k = {16842912};

    /* renamed from: l */
    private static final int[] f18509l = {C2573b.f10913R};

    /* renamed from: m */
    private static final int f18510m = C2582k.f11201u;

    /* renamed from: n */
    private final C4809a f18511n;

    /* renamed from: o */
    private boolean f18512o;

    /* renamed from: p */
    private boolean f18513p;

    /* renamed from: q */
    private boolean f18514q;

    /* renamed from: r */
    private AbstractC4808a f18515r;

    /* renamed from: com.google.android.material.card.MaterialCardView$a */
    /* loaded from: classes.dex */
    public interface AbstractC4808a {
        /* renamed from: a */
        void m11000a(MaterialCardView materialCardView, boolean z);
    }

    public MaterialCardView(Context context) {
        this(context, null);
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2573b.f10899D);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MaterialCardView(Context context, AttributeSet attributeSet, int i) {
        super(C5108a.m9536c(context, attributeSet, i, r6), attributeSet, i);
        int i2 = f18510m;
        this.f18513p = false;
        this.f18514q = false;
        this.f18512o = true;
        TypedArray m10214h = C4956n.m10214h(getContext(), attributeSet, C2583l.f11708v4, i, i2, new int[0]);
        C4809a c4809a = new C4809a(this, attributeSet, i, i2);
        this.f18511n = c4809a;
        c4809a.m10992H(super.getCardBackgroundColor());
        c4809a.m10979U(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        c4809a.m10995E(m10214h);
        m10214h.recycle();
    }

    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.f18511n.m10959k().getBounds());
        return rectF;
    }

    /* renamed from: j */
    private void m11004j() {
        if (Build.VERSION.SDK_INT > 26) {
            this.f18511n.m10960j();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public ColorStateList getCardBackgroundColor() {
        return this.f18511n.m10958l();
    }

    public ColorStateList getCardForegroundColor() {
        return this.f18511n.m10957m();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.f18511n.m10956n();
    }

    public int getCheckedIconMargin() {
        return this.f18511n.m10955o();
    }

    public int getCheckedIconSize() {
        return this.f18511n.m10954p();
    }

    public ColorStateList getCheckedIconTint() {
        return this.f18511n.m10953q();
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.f18511n.m10999A().bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.f18511n.m10999A().left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.f18511n.m10999A().right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.f18511n.m10999A().top;
    }

    public float getProgress() {
        return this.f18511n.m10949u();
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.f18511n.m10951s();
    }

    public ColorStateList getRippleColor() {
        return this.f18511n.m10948v();
    }

    public C2638m getShapeAppearanceModel() {
        return this.f18511n.m10947w();
    }

    @Deprecated
    public int getStrokeColor() {
        return this.f18511n.m10946x();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.f18511n.m10945y();
    }

    public int getStrokeWidth() {
        return this.f18511n.m10944z();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f18513p;
    }

    /* renamed from: k */
    public boolean m11003k() {
        C4809a c4809a = this.f18511n;
        return c4809a != null && c4809a.m10996D();
    }

    /* renamed from: l */
    public boolean m11002l() {
        return this.f18514q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public void m11001m(int i, int i2, int i3, int i4) {
        super.m26470h(i, i2, i3, i4);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2634i.m17546f(this, this.f18511n.m10959k());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 3);
        if (m11003k()) {
            FrameLayout.mergeDrawableStates(onCreateDrawableState, f18507j);
        }
        if (isChecked()) {
            FrameLayout.mergeDrawableStates(onCreateDrawableState, f18508k);
        }
        if (m11002l()) {
            FrameLayout.mergeDrawableStates(onCreateDrawableState, f18509l);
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
        accessibilityNodeInfo.setCheckable(m11003k());
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(isChecked());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.f18511n.m10994F(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.f18512o) {
            if (!this.f18511n.m10997C()) {
                Log.i("MaterialCardView", "Setting a custom background is not supported.");
                this.f18511n.m10993G(true);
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
        this.f18511n.m10992H(ColorStateList.valueOf(i));
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(ColorStateList colorStateList) {
        this.f18511n.m10992H(colorStateList);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f) {
        super.setCardElevation(f);
        this.f18511n.m10974Z();
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        this.f18511n.m10991I(colorStateList);
    }

    public void setCheckable(boolean z) {
        this.f18511n.m10990J(z);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.f18513p != z) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        this.f18511n.m10989K(drawable);
    }

    public void setCheckedIconMargin(int i) {
        this.f18511n.m10988L(i);
    }

    public void setCheckedIconMarginResource(int i) {
        if (i != -1) {
            this.f18511n.m10988L(getResources().getDimensionPixelSize(i));
        }
    }

    public void setCheckedIconResource(int i) {
        this.f18511n.m10989K(C0881a.m23785d(getContext(), i));
    }

    public void setCheckedIconSize(int i) {
        this.f18511n.m10987M(i);
    }

    public void setCheckedIconSizeResource(int i) {
        if (i != 0) {
            this.f18511n.m10987M(getResources().getDimensionPixelSize(i));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        this.f18511n.m10986N(colorStateList);
    }

    @Override // android.view.View
    public void setClickable(boolean z) {
        super.setClickable(z);
        C4809a c4809a = this.f18511n;
        if (c4809a != null) {
            c4809a.m10976X();
        }
    }

    public void setDragged(boolean z) {
        if (this.f18514q != z) {
            this.f18514q = z;
            refreshDrawableState();
            m11004j();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f) {
        super.setMaxCardElevation(f);
        this.f18511n.m10970b0();
    }

    public void setOnCheckedChangeListener(AbstractC4808a abstractC4808a) {
        this.f18515r = abstractC4808a;
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z) {
        super.setPreventCornerOverlap(z);
        this.f18511n.m10970b0();
        this.f18511n.m10975Y();
    }

    public void setProgress(float f) {
        this.f18511n.m10984P(f);
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f) {
        super.setRadius(f);
        this.f18511n.m10985O(f);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        this.f18511n.m10983Q(colorStateList);
    }

    public void setRippleColorResource(int i) {
        this.f18511n.m10983Q(C0881a.m23786c(getContext(), i));
    }

    @Override // p063c.p120j.p121a.p168b.p182y.AbstractC2654p
    public void setShapeAppearanceModel(C2638m c2638m) {
        if (Build.VERSION.SDK_INT >= 21) {
            setClipToOutline(c2638m.m17522u(getBoundsAsRectF()));
        }
        this.f18511n.m10982R(c2638m);
    }

    public void setStrokeColor(int i) {
        this.f18511n.m10981S(ColorStateList.valueOf(i));
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.f18511n.m10981S(colorStateList);
    }

    public void setStrokeWidth(int i) {
        this.f18511n.m10980T(i);
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z) {
        super.setUseCompatPadding(z);
        this.f18511n.m10970b0();
        this.f18511n.m10975Y();
    }

    @Override // android.widget.Checkable
    public void toggle() {
        if (!m11003k() || !isEnabled()) {
            return;
        }
        this.f18513p = !this.f18513p;
        refreshDrawableState();
        m11004j();
        AbstractC4808a abstractC4808a = this.f18515r;
        if (abstractC4808a == null) {
            return;
        }
        abstractC4808a.m11000a(this, this.f18513p);
    }
}
