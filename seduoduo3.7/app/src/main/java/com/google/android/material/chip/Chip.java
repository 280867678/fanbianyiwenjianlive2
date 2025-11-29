package com.google.android.material.chip;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.AbstractC0070Px;
import androidx.annotation.AnimatorRes;
import androidx.annotation.BoolRes;
import androidx.annotation.CallSuper;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.google.android.material.C3162R;
import com.google.android.material.animation.MotionSpec;
import com.google.android.material.chip.ChipDrawable;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.resources.TextAppearance;
import com.google.android.material.resources.TextAppearanceFontCallback;
import com.google.android.material.ripple.RippleUtils;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.Shapeable;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import com.p380ut.device.AidConstants;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;

/* loaded from: classes.dex */
public class Chip extends AppCompatCheckBox implements ChipDrawable.Delegate, Shapeable {

    /* renamed from: d */
    public static final int f22529d = C3162R.C3169style.Widget_MaterialComponents_Chip_Action;

    /* renamed from: e */
    public static final Rect f22530e = new Rect();

    /* renamed from: f */
    public static final int[] f22531f = {16842913};

    /* renamed from: g */
    public static final int[] f22532g = {16842911};
    @Nullable

    /* renamed from: h */
    public ChipDrawable f22533h;
    @Nullable

    /* renamed from: i */
    public InsetDrawable f22534i;
    @Nullable

    /* renamed from: j */
    public RippleDrawable f22535j;
    @Nullable

    /* renamed from: k */
    public View.OnClickListener f22536k;
    @Nullable

    /* renamed from: l */
    public CompoundButton.OnCheckedChangeListener f22537l;

    /* renamed from: m */
    public boolean f22538m;

    /* renamed from: n */
    public boolean f22539n;

    /* renamed from: o */
    public boolean f22540o;

    /* renamed from: p */
    public boolean f22541p;

    /* renamed from: q */
    public boolean f22542q;

    /* renamed from: r */
    public int f22543r;

    /* renamed from: s */
    public int f22544s;
    @NonNull

    /* renamed from: t */
    public final ChipTouchHelper f22545t;

    /* renamed from: u */
    public final Rect f22546u;

    /* renamed from: v */
    public final RectF f22547v;

    /* renamed from: w */
    public final TextAppearanceFontCallback f22548w;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class ChipTouchHelper extends ExploreByTouchHelper {
        public ChipTouchHelper(Chip chip) {
            super(chip);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        /* renamed from: a */
        public int mo19937a(float f, float f2) {
            return (!Chip.this.m21261e() || !Chip.this.getCloseIconTouchBounds().contains(f, f2)) ? 0 : 1;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        /* renamed from: a */
        public void mo19934a(@NonNull List<Integer> list) {
            list.add(0);
            if (Chip.this.m21261e() && Chip.this.m21257h() && Chip.this.f22536k != null) {
                list.add(1);
            }
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        /* renamed from: a */
        public void mo21248a(int i, boolean z) {
            if (i == 1) {
                Chip.this.f22541p = z;
                Chip.this.refreshDrawableState();
            }
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        /* renamed from: a */
        public void mo19935a(int i, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            if (i == 1) {
                CharSequence closeIconContentDescription = Chip.this.getCloseIconContentDescription();
                if (closeIconContentDescription != null) {
                    accessibilityNodeInfoCompat.m39401c(closeIconContentDescription);
                } else {
                    CharSequence text = Chip.this.getText();
                    Context context = Chip.this.getContext();
                    int i2 = C3162R.string.mtrl_chip_close_icon_content_description;
                    Object[] objArr = new Object[1];
                    if (TextUtils.isEmpty(text)) {
                        text = "";
                    }
                    objArr[0] = text;
                    accessibilityNodeInfoCompat.m39401c(context.getString(i2, objArr).trim());
                }
                accessibilityNodeInfoCompat.m39404c(Chip.this.getCloseIconTouchBoundsInt());
                accessibilityNodeInfoCompat.m39423a(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f3722e);
                accessibilityNodeInfoCompat.m39381g(Chip.this.isEnabled());
                return;
            }
            accessibilityNodeInfoCompat.m39401c("");
            accessibilityNodeInfoCompat.m39404c(Chip.f22530e);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        /* renamed from: a */
        public void mo21247a(@NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            accessibilityNodeInfoCompat.m39400c(Chip.this.m21258g());
            accessibilityNodeInfoCompat.m39389e(Chip.this.isClickable());
            if (Chip.this.m21258g() || Chip.this.isClickable()) {
                accessibilityNodeInfoCompat.m39409b((CharSequence) (Chip.this.m21258g() ? "android.widget.CompoundButton" : "android.widget.Button"));
            } else {
                accessibilityNodeInfoCompat.m39409b("android.view.View");
            }
            CharSequence text = Chip.this.getText();
            if (Build.VERSION.SDK_INT >= 23) {
                accessibilityNodeInfoCompat.m39372j(text);
            } else {
                accessibilityNodeInfoCompat.m39401c(text);
            }
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        /* renamed from: a */
        public boolean mo19936a(int i, int i2, Bundle bundle) {
            if (i2 != 16) {
                return false;
            }
            if (i == 0) {
                return Chip.this.performClick();
            }
            if (i == 1) {
                return Chip.this.m21256i();
            }
            return false;
        }
    }

    public Chip(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public RectF getCloseIconTouchBounds() {
        this.f22547v.setEmpty();
        if (m21261e() && this.f22536k != null) {
            this.f22533h.m21212a(this.f22547v);
        }
        return this.f22547v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.f22546u.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.f22546u;
    }

    @Nullable
    private TextAppearance getTextAppearance() {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            return chipDrawable.m21145ka();
        }
        return null;
    }

    private void setCloseIconHovered(boolean z) {
        if (this.f22540o != z) {
            this.f22540o = z;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z) {
        if (this.f22539n != z) {
            this.f22539n = z;
            refreshDrawableState();
        }
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(@NonNull MotionEvent motionEvent) {
        return m21272a(motionEvent) || this.f22545t.m39142a(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f22545t.m39143a(keyEvent) || this.f22545t.m39124f() == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        ChipDrawable chipDrawable = this.f22533h;
        if ((chipDrawable == null || !chipDrawable.m21127qa()) ? false : this.f22533h.m21194b(m21265c())) {
            invalidate();
        }
    }

    /* renamed from: f */
    public final void m21259f() {
        if (Build.VERSION.SDK_INT >= 21) {
            setOutlineProvider(new ViewOutlineProvider() { // from class: com.google.android.material.chip.Chip.2
                @Override // android.view.ViewOutlineProvider
                @TargetApi(21)
                public void getOutline(View view, @NonNull Outline outline) {
                    if (Chip.this.f22533h != null) {
                        Chip.this.f22533h.getOutline(outline);
                    } else {
                        outline.setAlpha(0.0f);
                    }
                }
            });
        }
    }

    /* renamed from: g */
    public boolean m21258g() {
        ChipDrawable chipDrawable = this.f22533h;
        return chipDrawable != null && chipDrawable.m21130pa();
    }

    @Nullable
    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f22534i;
        return insetDrawable == null ? this.f22533h : insetDrawable;
    }

    @Nullable
    public Drawable getCheckedIcon() {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            return chipDrawable.m21234I();
        }
        return null;
    }

    @Nullable
    public ColorStateList getCheckedIconTint() {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            return chipDrawable.m21233J();
        }
        return null;
    }

    @Nullable
    public ColorStateList getChipBackgroundColor() {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            return chipDrawable.m21232K();
        }
        return null;
    }

    public float getChipCornerRadius() {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            return Math.max(0.0f, chipDrawable.m21231L());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f22533h;
    }

    public float getChipEndPadding() {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            return chipDrawable.m21230M();
        }
        return 0.0f;
    }

    @Nullable
    public Drawable getChipIcon() {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            return chipDrawable.m21229N();
        }
        return null;
    }

    public float getChipIconSize() {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            return chipDrawable.m21228O();
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getChipIconTint() {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            return chipDrawable.m21227P();
        }
        return null;
    }

    public float getChipMinHeight() {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            return chipDrawable.m21226Q();
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            return chipDrawable.m21225R();
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getChipStrokeColor() {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            return chipDrawable.m21224S();
        }
        return null;
    }

    public float getChipStrokeWidth() {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            return chipDrawable.m21223T();
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    @Nullable
    public Drawable getCloseIcon() {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            return chipDrawable.m21222U();
        }
        return null;
    }

    @Nullable
    public CharSequence getCloseIconContentDescription() {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            return chipDrawable.m21221V();
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            return chipDrawable.m21220W();
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            return chipDrawable.m21219X();
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            return chipDrawable.m21218Y();
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getCloseIconTint() {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            return chipDrawable.m21202aa();
        }
        return null;
    }

    @Override // android.widget.TextView
    @Nullable
    public TextUtils.TruncateAt getEllipsize() {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            return chipDrawable.m21181da();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(@NonNull Rect rect) {
        if (this.f22545t.m39124f() == 1 || this.f22545t.m39129d() == 1) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    @Nullable
    public MotionSpec getHideMotionSpec() {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            return chipDrawable.m21175ea();
        }
        return null;
    }

    public float getIconEndPadding() {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            return chipDrawable.m21168fa();
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            return chipDrawable.m21162ga();
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getRippleColor() {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            return chipDrawable.m21157ha();
        }
        return null;
    }

    @Override // com.google.android.material.shape.Shapeable
    @NonNull
    public ShapeAppearanceModel getShapeAppearanceModel() {
        return this.f22533h.getShapeAppearanceModel();
    }

    @Nullable
    public MotionSpec getShowMotionSpec() {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            return chipDrawable.m21152ia();
        }
        return null;
    }

    public float getTextEndPadding() {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            return chipDrawable.m21142la();
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            return chipDrawable.m21139ma();
        }
        return 0.0f;
    }

    /* renamed from: h */
    public boolean m21257h() {
        ChipDrawable chipDrawable = this.f22533h;
        return chipDrawable != null && chipDrawable.m21124ra();
    }

    @CallSuper
    /* renamed from: i */
    public boolean m21256i() {
        boolean z = false;
        playSoundEffect(0);
        View.OnClickListener onClickListener = this.f22536k;
        if (onClickListener != null) {
            onClickListener.onClick(this);
            z = true;
        }
        this.f22545t.m39127d(1, 1);
        return z;
    }

    /* renamed from: j */
    public final void m21255j() {
        if (this.f22534i != null) {
            this.f22534i = null;
            setMinWidth(0);
            setMinHeight((int) getChipMinHeight());
            m21252m();
        }
    }

    /* renamed from: k */
    public boolean m21254k() {
        return this.f22542q;
    }

    /* renamed from: l */
    public final void m21253l() {
        if (!m21261e() || !m21257h() || this.f22536k == null) {
            ViewCompat.m39642a(this, (AccessibilityDelegateCompat) null);
        } else {
            ViewCompat.m39642a(this, this.f22545t);
        }
    }

    /* renamed from: m */
    public final void m21252m() {
        if (RippleUtils.f23320a) {
            m21251n();
            return;
        }
        this.f22533h.m21163g(true);
        ViewCompat.m39644a(this, getBackgroundDrawable());
        m21250o();
        m21263d();
    }

    /* renamed from: n */
    public final void m21251n() {
        this.f22535j = new RippleDrawable(RippleUtils.m20228b(this.f22533h.m21157ha()), getBackgroundDrawable(), null);
        this.f22533h.m21163g(false);
        ViewCompat.m39644a(this, this.f22535j);
        m21250o();
    }

    /* renamed from: o */
    public final void m21250o() {
        ChipDrawable chipDrawable;
        if (!TextUtils.isEmpty(getText()) && (chipDrawable = this.f22533h) != null) {
            int M = (int) (chipDrawable.m21230M() + this.f22533h.m21142la() + this.f22533h.m21240F());
            int R = (int) (this.f22533h.m21225R() + this.f22533h.m21139ma() + this.f22533h.m21242E());
            if (this.f22534i != null) {
                Rect rect = new Rect();
                this.f22534i.getPadding(rect);
                R += rect.left;
                M += rect.right;
            }
            ViewCompat.m39623b(this, R, getPaddingTop(), M, getPaddingBottom());
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        MaterialShapeUtils.m20141a(this, this.f22533h);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (isChecked()) {
            CheckBox.mergeDrawableStates(onCreateDrawableState, f22531f);
        }
        if (m21258g()) {
            CheckBox.mergeDrawableStates(onCreateDrawableState, f22532g);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        this.f22545t.m39139a(z, i, rect);
    }

    @Override // android.view.View
    public boolean onHoverEvent(@NonNull MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (m21258g() || isClickable()) {
            accessibilityNodeInfo.setClassName(m21258g() ? "android.widget.CompoundButton" : "android.widget.Button");
        } else {
            accessibilityNodeInfo.setClassName("android.view.View");
        }
        accessibilityNodeInfo.setCheckable(m21258g());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            AccessibilityNodeInfoCompat.m39424a(accessibilityNodeInfo).m39408b(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.m39342a(chipGroup.m20584a(this), 1, chipGroup.mo20587a() ? chipGroup.m21100b(this) : -1, 1, false, isChecked()));
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    @Nullable
    @TargetApi(24)
    public PointerIcon onResolvePointerIcon(@NonNull MotionEvent motionEvent, int i) {
        if (!getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) || !isEnabled()) {
            return null;
        }
        return PointerIcon.getSystemIcon(getContext(), AidConstants.EVENT_REQUEST_FAILED);
    }

    @Override // android.widget.TextView, android.view.View
    @TargetApi(17)
    public void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        if (this.f22543r != i) {
            this.f22543r = i;
            m21250o();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
        if (r0 != 3) goto L21;
     */
    @Override // android.widget.TextView, android.view.View
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(@androidx.annotation.NonNull android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getActionMasked()
            android.graphics.RectF r1 = r5.getCloseIconTouchBounds()
            float r2 = r6.getX()
            float r3 = r6.getY()
            boolean r1 = r1.contains(r2, r3)
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L39
            if (r0 == r3) goto L2b
            r4 = 2
            if (r0 == r4) goto L21
            r1 = 3
            if (r0 == r1) goto L34
            goto L40
        L21:
            boolean r0 = r5.f22539n
            if (r0 == 0) goto L40
            if (r1 != 0) goto L3e
            r5.setCloseIconPressed(r2)
            goto L3e
        L2b:
            boolean r0 = r5.f22539n
            if (r0 == 0) goto L34
            r5.m21256i()
            r0 = 1
            goto L35
        L34:
            r0 = 0
        L35:
            r5.setCloseIconPressed(r2)
            goto L41
        L39:
            if (r1 == 0) goto L40
            r5.setCloseIconPressed(r3)
        L3e:
            r0 = 1
            goto L41
        L40:
            r0 = 0
        L41:
            if (r0 != 0) goto L49
            boolean r6 = super.onTouchEvent(r6)
            if (r6 == 0) goto L4a
        L49:
            r2 = 1
        L4a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* renamed from: p */
    public final void m21249p() {
        TextPaint paint = getPaint();
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            paint.drawableState = chipDrawable.getState();
        }
        TextAppearance textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.m20239b(getContext(), paint, this.f22548w);
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f22535j) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f22535j) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundResource(int i) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21195b(z);
        }
    }

    public void setCheckableResource(@BoolRes int i) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21173f(i);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable == null) {
            this.f22538m = z;
        } else if (chipDrawable.m21130pa()) {
            boolean isChecked = isChecked();
            super.setChecked(z);
            if (isChecked != z && (onCheckedChangeListener = this.f22537l) != null) {
                onCheckedChangeListener.onCheckedChanged(this, z);
            }
        }
    }

    public void setCheckedIcon(@Nullable Drawable drawable) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21189c(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z) {
        setCheckedIconVisible(z);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(@BoolRes int i) {
        setCheckedIconVisible(i);
    }

    public void setCheckedIconResource(@DrawableRes int i) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21166g(i);
        }
    }

    public void setCheckedIconTint(@Nullable ColorStateList colorStateList) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21186d(colorStateList);
        }
    }

    public void setCheckedIconTintResource(@ColorRes int i) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21160h(i);
        }
    }

    public void setCheckedIconVisible(@BoolRes int i) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21155i(i);
        }
    }

    public void setChipBackgroundColor(@Nullable ColorStateList colorStateList) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21180e(colorStateList);
        }
    }

    public void setChipBackgroundColorResource(@ColorRes int i) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21150j(i);
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21174f(f);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(@DimenRes int i) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21146k(i);
        }
    }

    public void setChipDrawable(@NonNull ChipDrawable chipDrawable) {
        ChipDrawable chipDrawable2 = this.f22533h;
        if (chipDrawable2 != chipDrawable) {
            m21266b(chipDrawable2);
            this.f22533h = chipDrawable;
            this.f22533h.m21169f(false);
            m21269a(this.f22533h);
            m21276a(this.f22544s);
        }
    }

    public void setChipEndPadding(float f) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21167g(f);
        }
    }

    public void setChipEndPaddingResource(@DimenRes int i) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21143l(i);
        }
    }

    public void setChipIcon(@Nullable Drawable drawable) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21183d(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z) {
        setChipIconVisible(z);
    }

    @Deprecated
    public void setChipIconEnabledResource(@BoolRes int i) {
        setChipIconVisible(i);
    }

    public void setChipIconResource(@DrawableRes int i) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21140m(i);
        }
    }

    public void setChipIconSize(float f) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21161h(f);
        }
    }

    public void setChipIconSizeResource(@DimenRes int i) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21137n(i);
        }
    }

    public void setChipIconTint(@Nullable ColorStateList colorStateList) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21172f(colorStateList);
        }
    }

    public void setChipIconTintResource(@ColorRes int i) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21134o(i);
        }
    }

    public void setChipIconVisible(@BoolRes int i) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21131p(i);
        }
    }

    public void setChipMinHeight(float f) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21156i(f);
        }
    }

    public void setChipMinHeightResource(@DimenRes int i) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21128q(i);
        }
    }

    public void setChipStartPadding(float f) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21151j(f);
        }
    }

    public void setChipStartPaddingResource(@DimenRes int i) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21125r(i);
        }
    }

    public void setChipStrokeColor(@Nullable ColorStateList colorStateList) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21165g(colorStateList);
        }
    }

    public void setChipStrokeColorResource(@ColorRes int i) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21123s(i);
        }
    }

    public void setChipStrokeWidth(float f) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21147k(f);
        }
    }

    public void setChipStrokeWidthResource(@DimenRes int i) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21121t(i);
        }
    }

    @Deprecated
    public void setChipText(@Nullable CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(@StringRes int i) {
        setText(getResources().getString(i));
    }

    public void setCloseIcon(@Nullable Drawable drawable) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21177e(drawable);
        }
        m21253l();
    }

    public void setCloseIconContentDescription(@Nullable CharSequence charSequence) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21205a(charSequence);
        }
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z) {
        setCloseIconVisible(z);
    }

    @Deprecated
    public void setCloseIconEnabledResource(@BoolRes int i) {
        setCloseIconVisible(i);
    }

    public void setCloseIconEndPadding(float f) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21144l(f);
        }
    }

    public void setCloseIconEndPaddingResource(@DimenRes int i) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21119u(i);
        }
    }

    public void setCloseIconResource(@DrawableRes int i) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21117v(i);
        }
        m21253l();
    }

    public void setCloseIconSize(float f) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21141m(f);
        }
    }

    public void setCloseIconSizeResource(@DimenRes int i) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21115w(i);
        }
    }

    public void setCloseIconStartPadding(float f) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21138n(f);
        }
    }

    public void setCloseIconStartPaddingResource(@DimenRes int i) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21113x(i);
        }
    }

    public void setCloseIconTint(@Nullable ColorStateList colorStateList) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21154i(colorStateList);
        }
    }

    public void setCloseIconTintResource(@ColorRes int i) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21111y(i);
        }
    }

    public void setCloseIconVisible(@BoolRes int i) {
        setCloseIconVisible(getResources().getBoolean(i));
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (i3 == 0) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(i, i2, i3, i4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (i3 == 0) {
            super.setCompoundDrawablesWithIntrinsicBounds(i, i2, i3, i4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m20185b(f);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f22533h != null) {
            if (truncateAt != TextUtils.TruncateAt.MARQUEE) {
                super.setEllipsize(truncateAt);
                ChipDrawable chipDrawable = this.f22533h;
                if (chipDrawable != null) {
                    chipDrawable.m21210a(truncateAt);
                    return;
                }
                return;
            }
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        this.f22542q = z;
        m21276a(this.f22544s);
    }

    @Override // android.widget.TextView
    public void setGravity(int i) {
        if (i != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i);
        }
    }

    public void setHideMotionSpec(@Nullable MotionSpec motionSpec) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21208a(motionSpec);
        }
    }

    public void setHideMotionSpecResource(@AnimatorRes int i) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21109z(i);
        }
    }

    public void setIconEndPadding(float f) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21135o(f);
        }
    }

    public void setIconEndPaddingResource(@DimenRes int i) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21246A(i);
        }
    }

    public void setIconStartPadding(float f) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21132p(f);
        }
    }

    public void setIconStartPaddingResource(@DimenRes int i) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21245B(i);
        }
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        if (this.f22533h != null && Build.VERSION.SDK_INT >= 17) {
            super.setLayoutDirection(i);
        }
    }

    @Override // android.widget.TextView
    public void setLines(int i) {
        if (i <= 1) {
            super.setLines(i);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        if (i <= 1) {
            super.setMaxLines(i);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    @Override // android.widget.TextView
    public void setMaxWidth(@AbstractC0070Px int i) {
        super.setMaxWidth(i);
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21244C(i);
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i) {
        if (i <= 1) {
            super.setMinLines(i);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    public void setOnCheckedChangeListenerInternal(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f22537l = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f22536k = onClickListener;
        m21253l();
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21149j(colorStateList);
        }
        if (!this.f22533h.m21133oa()) {
            m21251n();
        }
    }

    public void setRippleColorResource(@ColorRes int i) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21243D(i);
            if (!this.f22533h.m21133oa()) {
                m21251n();
            }
        }
    }

    @Override // com.google.android.material.shape.Shapeable
    public void setShapeAppearanceModel(@NonNull ShapeAppearanceModel shapeAppearanceModel) {
        this.f22533h.setShapeAppearanceModel(shapeAppearanceModel);
    }

    public void setShowMotionSpec(@Nullable MotionSpec motionSpec) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21198b(motionSpec);
        }
    }

    public void setShowMotionSpecResource(@AnimatorRes int i) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21241E(i);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z) {
        if (z) {
            super.setSingleLine(z);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        if (this.f22533h != null) {
            if (charSequence == null) {
                charSequence = "";
            }
            super.setText(this.f22533h.m21120ta() ? null : charSequence, bufferType);
            ChipDrawable chipDrawable = this.f22533h;
            if (chipDrawable != null) {
                chipDrawable.m21196b(charSequence);
            }
        }
    }

    public void setTextAppearance(@Nullable TextAppearance textAppearance) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21197b(textAppearance);
        }
        m21249p();
    }

    public void setTextAppearanceResource(@StyleRes int i) {
        setTextAppearance(getContext(), i);
    }

    public void setTextEndPadding(float f) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21129q(f);
        }
    }

    public void setTextEndPaddingResource(@DimenRes int i) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21237G(i);
        }
    }

    public void setTextStartPadding(float f) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21126r(f);
        }
    }

    public void setTextStartPaddingResource(@DimenRes int i) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21235H(i);
        }
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C3162R.attr.chipStyle);
    }

    @NonNull
    /* renamed from: c */
    public final int[] m21265c() {
        int i = 0;
        int i2 = isEnabled() ? 1 : 0;
        if (this.f22541p) {
            i2++;
        }
        if (this.f22540o) {
            i2++;
        }
        if (this.f22539n) {
            i2++;
        }
        if (isChecked()) {
            i2++;
        }
        int[] iArr = new int[i2];
        if (isEnabled()) {
            iArr[0] = 16842910;
            i = 1;
        }
        if (this.f22541p) {
            iArr[i] = 16842908;
            i++;
        }
        if (this.f22540o) {
            iArr[i] = 16843623;
            i++;
        }
        if (this.f22539n) {
            iArr[i] = 16842919;
            i++;
        }
        if (isChecked()) {
            iArr[i] = 16842913;
        }
        return iArr;
    }

    /* renamed from: d */
    public final void m21263d() {
        if (getBackgroundDrawable() == this.f22534i && this.f22533h.getCallback() == null) {
            this.f22533h.setCallback(this.f22534i);
        }
    }

    /* renamed from: e */
    public final boolean m21261e() {
        ChipDrawable chipDrawable = this.f22533h;
        return (chipDrawable == null || chipDrawable.m21222U() == null) ? false : true;
    }

    public void setCloseIconVisible(boolean z) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21176e(z);
        }
        m21253l();
    }

    public Chip(Context context, AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m19522b(context, attributeSet, i, f22529d), attributeSet, i);
        this.f22546u = new Rect();
        this.f22547v = new RectF();
        this.f22548w = new TextAppearanceFontCallback() { // from class: com.google.android.material.chip.Chip.1
            @Override // com.google.android.material.resources.TextAppearanceFontCallback
            /* renamed from: a */
            public void mo20234a(int i2) {
            }

            @Override // com.google.android.material.resources.TextAppearanceFontCallback
            /* renamed from: a */
            public void mo20233a(@NonNull Typeface typeface, boolean z) {
                Chip chip = Chip.this;
                chip.setText(chip.f22533h.m21120ta() ? Chip.this.f22533h.m21148ja() : Chip.this.getText());
                Chip.this.requestLayout();
                Chip.this.invalidate();
            }
        };
        Context context2 = getContext();
        m21273a(attributeSet);
        ChipDrawable a = ChipDrawable.m21216a(context2, attributeSet, i, f22529d);
        m21274a(context2, attributeSet, i);
        setChipDrawable(a);
        a.m20185b(ViewCompat.m39596m(this));
        TypedArray c = ThemeEnforcement.m20497c(context2, attributeSet, C3162R.styleable.Chip, i, f22529d, new int[0]);
        if (Build.VERSION.SDK_INT < 23) {
            setTextColor(MaterialResources.m20256a(context2, c, C3162R.styleable.Chip_android_textColor));
        }
        boolean hasValue = c.hasValue(C3162R.styleable.Chip_shapeAppearance);
        c.recycle();
        this.f22545t = new ChipTouchHelper(this);
        m21253l();
        if (!hasValue) {
            m21259f();
        }
        setChecked(this.f22538m);
        setText(a.m21148ja());
        setEllipsize(a.m21181da());
        m21249p();
        if (!this.f22533h.m21120ta()) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        m21250o();
        if (m21254k()) {
            setMinHeight(this.f22544s);
        }
        this.f22543r = ViewCompat.m39591r(this);
    }

    /* renamed from: a */
    public final void m21274a(Context context, @Nullable AttributeSet attributeSet, int i) {
        TypedArray c = ThemeEnforcement.m20497c(context, attributeSet, C3162R.styleable.Chip, i, f22529d, new int[0]);
        this.f22542q = c.getBoolean(C3162R.styleable.Chip_ensureMinTouchTargetSize, false);
        this.f22544s = (int) Math.ceil(c.getDimension(C3162R.styleable.Chip_chipMinTouchTargetSize, (float) Math.ceil(ViewUtils.m20481a(getContext(), 48))));
        c.recycle();
    }

    /* renamed from: b */
    public final void m21266b(@Nullable ChipDrawable chipDrawable) {
        if (chipDrawable != null) {
            chipDrawable.m21207a((ChipDrawable.Delegate) null);
        }
    }

    public void setCheckedIconVisible(boolean z) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21188c(z);
        }
    }

    public void setChipIconVisible(boolean z) {
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21182d(z);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21239F(i);
        }
        m21249p();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i) {
        super.setTextAppearance(i);
        ChipDrawable chipDrawable = this.f22533h;
        if (chipDrawable != null) {
            chipDrawable.m21239F(i);
        }
        m21249p();
    }

    /* renamed from: a */
    public final void m21273a(@Nullable AttributeSet attributeSet) {
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
                Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            } else if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
                throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
            } else if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            } else if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            } else if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
                throw new UnsupportedOperationException("Chip does not support multi-line text");
            } else if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
                Log.w("Chip", "Chip text must be vertically center and start aligned");
            }
        }
    }

    /* renamed from: a */
    public final void m21269a(@NonNull ChipDrawable chipDrawable) {
        chipDrawable.m21207a(this);
    }

    @Override // com.google.android.material.chip.ChipDrawable.Delegate
    /* renamed from: a */
    public void mo21108a() {
        m21276a(this.f22544s);
        requestLayout();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    @SuppressLint({"PrivateApi"})
    /* renamed from: a */
    public final boolean m21272a(@NonNull MotionEvent motionEvent) {
        if (motionEvent.getAction() == 10) {
            try {
                Field declaredField = ExploreByTouchHelper.class.getDeclaredField("p");
                declaredField.setAccessible(true);
                if (((Integer) declaredField.get(this.f22545t)).intValue() != Integer.MIN_VALUE) {
                    Method declaredMethod = ExploreByTouchHelper.class.getDeclaredMethod("j", Integer.TYPE);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(this.f22545t, Integer.MIN_VALUE);
                    return true;
                }
            } catch (IllegalAccessException e) {
                Log.e("Chip", "Unable to send Accessibility Exit event", e);
            } catch (NoSuchFieldException e2) {
                Log.e("Chip", "Unable to send Accessibility Exit event", e2);
            } catch (NoSuchMethodException e3) {
                Log.e("Chip", "Unable to send Accessibility Exit event", e3);
            } catch (InvocationTargetException e4) {
                Log.e("Chip", "Unable to send Accessibility Exit event", e4);
            }
        }
        return false;
    }

    /* renamed from: a */
    public boolean m21276a(@Dimension int i) {
        this.f22544s = i;
        int i2 = 0;
        if (!m21254k()) {
            if (this.f22534i != null) {
                m21255j();
            } else {
                m21252m();
            }
            return false;
        }
        int max = Math.max(0, i - this.f22533h.getIntrinsicHeight());
        int max2 = Math.max(0, i - this.f22533h.getIntrinsicWidth());
        if (max2 > 0 || max > 0) {
            int i3 = max2 > 0 ? max2 / 2 : 0;
            if (max > 0) {
                i2 = max / 2;
            }
            if (this.f22534i != null) {
                Rect rect = new Rect();
                this.f22534i.getPadding(rect);
                if (rect.top == i2 && rect.bottom == i2 && rect.left == i3 && rect.right == i3) {
                    m21252m();
                    return true;
                }
            }
            if (Build.VERSION.SDK_INT >= 16) {
                if (getMinHeight() != i) {
                    setMinHeight(i);
                }
                if (getMinWidth() != i) {
                    setMinWidth(i);
                }
            } else {
                setMinHeight(i);
                setMinWidth(i);
            }
            m21275a(i3, i2, i3, i2);
            m21252m();
            return true;
        }
        if (this.f22534i != null) {
            m21255j();
        } else {
            m21252m();
        }
        return false;
    }

    /* renamed from: a */
    public final void m21275a(int i, int i2, int i3, int i4) {
        this.f22534i = new InsetDrawable((Drawable) this.f22533h, i, i2, i3, i4);
    }
}
