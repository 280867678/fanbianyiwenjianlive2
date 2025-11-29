package com.google.android.material.card;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import com.qq.ssw6.R;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p091c8.MaterialCardViewHelper;
import tencent.p333k.AppCompatResources;
import tencent.p342k8.ThemeEnforcement;
import tencent.p458o0.ViewCompat;
import tencent.p559r8.MaterialShapeDrawable;
import tencent.p559r8.ShapeAppearanceModel;
import tencent.p559r8.Shapeable;
import tencent.p651u7.C5582a;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p745x8.MaterialThemeOverlay;

/* loaded from: classes.dex */
public class MaterialCardView extends CardView implements Checkable, Shapeable {

    /* renamed from: o */
    public static final int[] f2141o = {16842911};

    /* renamed from: p */
    public static final int[] f2142p = {16842912};

    /* renamed from: q */
    public static final int[] f2143q = {R.attr.state_dragged};

    /* renamed from: j */
    public final MaterialCardViewHelper f2144j;

    /* renamed from: k */
    public boolean f2145k;

    /* renamed from: l */
    public boolean f2146l;

    /* renamed from: m */
    public boolean f2147m;

    /* renamed from: n */
    public AbstractC0376a f2148n;

    /* renamed from: com.google.android.material.card.MaterialCardView$a */
    /* loaded from: classes.dex */
    public interface AbstractC0376a {
        /* renamed from: a */
        void m11803a(MaterialCardView materialCardView, boolean z);
    }

    public MaterialCardView(Context context) {
        this(context, null);
    }

    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.f2144j.f6641c.getBounds());
        return rectF;
    }

    /* renamed from: f */
    public final void m11805f() {
        MaterialCardViewHelper aVar;
        Drawable drawable;
        if (Build.VERSION.SDK_INT > 26 && (drawable = (aVar = this.f2144j).f6652n) != null) {
            Rect bounds = drawable.getBounds();
            int i = bounds.bottom;
            aVar.f6652n.setBounds(bounds.left, bounds.top, bounds.right, i - 1);
            aVar.f6652n.setBounds(bounds.left, bounds.top, bounds.right, i);
        }
    }

    /* renamed from: g */
    public boolean m11804g() {
        MaterialCardViewHelper aVar = this.f2144j;
        return aVar != null && aVar.f6657s;
    }

    @Override // androidx.cardview.widget.CardView
    public ColorStateList getCardBackgroundColor() {
        return this.f2144j.f6641c.f19615a.f19640d;
    }

    public ColorStateList getCardForegroundColor() {
        return this.f2144j.f6642d.f19615a.f19640d;
    }

    public float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.f2144j.f6647i;
    }

    public int getCheckedIconMargin() {
        return this.f2144j.f6643e;
    }

    public int getCheckedIconSize() {
        return this.f2144j.f6644f;
    }

    public ColorStateList getCheckedIconTint() {
        return this.f2144j.f6649k;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.f2144j.f6640b.bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.f2144j.f6640b.left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.f2144j.f6640b.right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.f2144j.f6640b.top;
    }

    public float getProgress() {
        return this.f2144j.f6641c.f19615a.f19647k;
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.f2144j.f6641c.m3867l();
    }

    public ColorStateList getRippleColor() {
        return this.f2144j.f6648j;
    }

    public ShapeAppearanceModel getShapeAppearanceModel() {
        return this.f2144j.f6650l;
    }

    @Deprecated
    public int getStrokeColor() {
        ColorStateList colorStateList = this.f2144j.f6651m;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.f2144j.f6651m;
    }

    public int getStrokeWidth() {
        return this.f2144j.f6645g;
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f2146l;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        AnimatorSetCompat.m2321q0(this, this.f2144j.f6641c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 3);
        if (m11804g()) {
            FrameLayout.mergeDrawableStates(onCreateDrawableState, f2141o);
        }
        if (isChecked()) {
            FrameLayout.mergeDrawableStates(onCreateDrawableState, f2142p);
        }
        if (this.f2147m) {
            FrameLayout.mergeDrawableStates(onCreateDrawableState, f2143q);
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
        accessibilityNodeInfo.setCheckable(m11804g());
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(isChecked());
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        super.onMeasure(i, i2);
        MaterialCardViewHelper aVar = this.f2144j;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (aVar.f6653o != null) {
            int i5 = aVar.f6643e;
            int i6 = aVar.f6644f;
            int i7 = (measuredWidth - i5) - i6;
            int i8 = (measuredHeight - i5) - i6;
            if (aVar.f6639a.getUseCompatPadding()) {
                i8 -= (int) Math.ceil(aVar.m9484d() * 2.0f);
                i7 -= (int) Math.ceil(aVar.m9485c() * 2.0f);
            }
            int i9 = i8;
            int i10 = aVar.f6643e;
            MaterialCardView materialCardView = aVar.f6639a;
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            if (materialCardView.getLayoutDirection() == 1) {
                i3 = i7;
                i4 = i10;
            } else {
                i4 = i7;
                i3 = i10;
            }
            aVar.f6653o.setLayerInset(2, i4, aVar.f6643e, i3, i9);
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.f2145k) {
            if (!this.f2144j.f6656r) {
                Log.i("MaterialCardView", "Setting a custom background is not supported.");
                this.f2144j.f6656r = true;
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(int i) {
        MaterialCardViewHelper aVar = this.f2144j;
        aVar.f6641c.m3862q(ColorStateList.valueOf(i));
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f) {
        super.setCardElevation(f);
        MaterialCardViewHelper aVar = this.f2144j;
        aVar.f6641c.m3863p(aVar.f6639a.getCardElevation());
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        MaterialShapeDrawable hVar = this.f2144j.f6642d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        hVar.m3862q(colorStateList);
    }

    public void setCheckable(boolean z) {
        this.f2144j.f6657s = z;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.f2146l != z) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        this.f2144j.m9481g(drawable);
    }

    public void setCheckedIconMargin(int i) {
        this.f2144j.f6643e = i;
    }

    public void setCheckedIconMarginResource(int i) {
        if (i != -1) {
            this.f2144j.f6643e = getResources().getDimensionPixelSize(i);
        }
    }

    public void setCheckedIconResource(int i) {
        this.f2144j.m9481g(AppCompatResources.m7561a(getContext(), i));
    }

    public void setCheckedIconSize(int i) {
        this.f2144j.f6644f = i;
    }

    public void setCheckedIconSizeResource(int i) {
        if (i != 0) {
            this.f2144j.f6644f = getResources().getDimensionPixelSize(i);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        MaterialCardViewHelper aVar = this.f2144j;
        aVar.f6649k = colorStateList;
        Drawable drawable = aVar.f6647i;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        }
    }

    @Override // android.view.View
    public void setClickable(boolean z) {
        super.setClickable(z);
        MaterialCardViewHelper aVar = this.f2144j;
        if (aVar != null) {
            Drawable drawable = aVar.f6646h;
            Drawable e = aVar.f6639a.isClickable() ? aVar.m9483e() : aVar.f6642d;
            aVar.f6646h = e;
            if (drawable == e) {
                return;
            }
            if (aVar.f6639a.getForeground() instanceof InsetDrawable) {
                ((InsetDrawable) aVar.f6639a.getForeground()).setDrawable(e);
            } else {
                aVar.f6639a.setForeground(aVar.m9482f(e));
            }
        }
    }

    public void setDragged(boolean z) {
        if (this.f2147m != z) {
            this.f2147m = z;
            refreshDrawableState();
            m11805f();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f) {
        super.setMaxCardElevation(f);
        this.f2144j.m9476l();
    }

    public void setOnCheckedChangeListener(AbstractC0376a aVar) {
        this.f2148n = aVar;
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z) {
        super.setPreventCornerOverlap(z);
        this.f2144j.m9476l();
        this.f2144j.m9477k();
    }

    public void setProgress(float f) {
        MaterialCardViewHelper aVar = this.f2144j;
        aVar.f6641c.m3861r(f);
        MaterialShapeDrawable hVar = aVar.f6642d;
        if (hVar != null) {
            hVar.m3861r(f);
        }
        MaterialShapeDrawable hVar2 = aVar.f6655q;
        if (hVar2 != null) {
            hVar2.m3861r(f);
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f) {
        super.setRadius(f);
        MaterialCardViewHelper aVar = this.f2144j;
        aVar.m9480h(aVar.f6650l.m3845e(f));
        aVar.f6646h.invalidateSelf();
        if (aVar.m9478j() || aVar.m9479i()) {
            aVar.m9477k();
        }
        if (aVar.m9478j()) {
            aVar.m9476l();
        }
    }

    public void setRippleColor(ColorStateList colorStateList) {
        MaterialCardViewHelper aVar = this.f2144j;
        aVar.f6648j = colorStateList;
        aVar.m9475m();
    }

    public void setRippleColorResource(int i) {
        MaterialCardViewHelper aVar = this.f2144j;
        Context context = getContext();
        ThreadLocal<TypedValue> threadLocal = AppCompatResources.f12326a;
        aVar.f6648j = context.getColorStateList(i);
        aVar.m9475m();
    }

    @Override // tencent.p559r8.Shapeable
    public void setShapeAppearanceModel(ShapeAppearanceModel lVar) {
        setClipToOutline(lVar.m3846d(getBoundsAsRectF()));
        this.f2144j.m9480h(lVar);
    }

    public void setStrokeColor(int i) {
        MaterialCardViewHelper aVar = this.f2144j;
        ColorStateList valueOf = ColorStateList.valueOf(i);
        if (aVar.f6651m != valueOf) {
            aVar.f6651m = valueOf;
            aVar.m9474n();
        }
    }

    public void setStrokeWidth(int i) {
        MaterialCardViewHelper aVar = this.f2144j;
        if (i != aVar.f6645g) {
            aVar.f6645g = i;
            aVar.m9474n();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z) {
        super.setUseCompatPadding(z);
        this.f2144j.m9476l();
        this.f2144j.m9477k();
    }

    @Override // android.widget.Checkable
    public void toggle() {
        if (m11804g() && isEnabled()) {
            this.f2146l = !this.f2146l;
            refreshDrawableState();
            m11805f();
            AbstractC0376a aVar = this.f2148n;
            if (aVar != null) {
                aVar.m11803a(this, this.f2146l);
            }
        }
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialCardViewStyle);
    }

    public MaterialCardView(Context context, AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m1260a(context, attributeSet, i, 2131755757), attributeSet, i);
        this.f2146l = false;
        this.f2147m = false;
        this.f2145k = true;
        TypedArray d = ThemeEnforcement.m7401d(getContext(), attributeSet, C5582a.f21213C, i, 2131755757, new int[0]);
        MaterialCardViewHelper aVar = new MaterialCardViewHelper(this, attributeSet, i, 2131755757);
        this.f2144j = aVar;
        aVar.f6641c.m3862q(super.getCardBackgroundColor());
        aVar.f6640b.set(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        aVar.m9477k();
        ColorStateList M = AnimatorSetCompat.m2368M(aVar.f6639a.getContext(), d, 10);
        aVar.f6651m = M;
        if (M == null) {
            aVar.f6651m = ColorStateList.valueOf(-1);
        }
        aVar.f6645g = d.getDimensionPixelSize(11, 0);
        boolean z = d.getBoolean(0, false);
        aVar.f6657s = z;
        aVar.f6639a.setLongClickable(z);
        aVar.f6649k = AnimatorSetCompat.m2368M(aVar.f6639a.getContext(), d, 5);
        aVar.m9481g(AnimatorSetCompat.m2363R(aVar.f6639a.getContext(), d, 2));
        aVar.f6644f = d.getDimensionPixelSize(4, 0);
        aVar.f6643e = d.getDimensionPixelSize(3, 0);
        ColorStateList M2 = AnimatorSetCompat.m2368M(aVar.f6639a.getContext(), d, 6);
        aVar.f6648j = M2;
        if (M2 == null) {
            aVar.f6648j = ColorStateList.valueOf(AnimatorSetCompat.m2369L(aVar.f6639a, R.attr.colorControlHighlight));
        }
        ColorStateList M3 = AnimatorSetCompat.m2368M(aVar.f6639a.getContext(), d, 1);
        aVar.f6642d.m3862q(M3 == null ? ColorStateList.valueOf(0) : M3);
        aVar.m9475m();
        aVar.f6641c.m3863p(aVar.f6639a.getCardElevation());
        aVar.m9474n();
        aVar.f6639a.setBackgroundInternal(aVar.m9482f(aVar.f6641c));
        Drawable e = aVar.f6639a.isClickable() ? aVar.m9483e() : aVar.f6642d;
        aVar.f6646h = e;
        aVar.f6639a.setForeground(aVar.m9482f(e));
        d.recycle();
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(ColorStateList colorStateList) {
        this.f2144j.f6641c.m3862q(colorStateList);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        MaterialCardViewHelper aVar = this.f2144j;
        if (aVar.f6651m != colorStateList) {
            aVar.f6651m = colorStateList;
            aVar.m9474n();
        }
    }
}
