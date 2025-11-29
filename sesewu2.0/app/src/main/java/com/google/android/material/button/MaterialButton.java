package com.google.android.material.button;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatButton;
import com.qq.ssw6.R;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p059b8.MaterialButtonHelper;
import tencent.p333k.AppCompatResources;
import tencent.p342k8.ThemeEnforcement;
import tencent.p458o0.ViewCompat;
import tencent.p497p8.RippleUtils;
import tencent.p559r8.AbsoluteCornerSize;
import tencent.p559r8.MaterialShapeDrawable;
import tencent.p559r8.ShapeAppearanceModel;
import tencent.p559r8.Shapeable;
import tencent.p613t0.AbsSavedState;
import tencent.p651u7.C5582a;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p745x8.MaterialThemeOverlay;

/* loaded from: classes.dex */
public class MaterialButton extends AppCompatButton implements Checkable, Shapeable {

    /* renamed from: p */
    public static final int[] f2109p = {16842911};

    /* renamed from: q */
    public static final int[] f2110q = {16842912};

    /* renamed from: c */
    public final MaterialButtonHelper f2111c;

    /* renamed from: d */
    public final LinkedHashSet<AbstractC0366a> f2112d;

    /* renamed from: e */
    public AbstractC0367b f2113e;

    /* renamed from: f */
    public PorterDuff.Mode f2114f;

    /* renamed from: g */
    public ColorStateList f2115g;

    /* renamed from: h */
    public Drawable f2116h;

    /* renamed from: i */
    public int f2117i;

    /* renamed from: j */
    public int f2118j;

    /* renamed from: k */
    public int f2119k;

    /* renamed from: l */
    public int f2120l;

    /* renamed from: m */
    public boolean f2121m;

    /* renamed from: n */
    public boolean f2122n;

    /* renamed from: o */
    public int f2123o;

    /* renamed from: com.google.android.material.button.MaterialButton$a */
    /* loaded from: classes.dex */
    public interface AbstractC0366a {
        /* renamed from: a */
        void mo11806a(MaterialButton materialButton, boolean z);
    }

    /* renamed from: com.google.android.material.button.MaterialButton$b */
    /* loaded from: classes.dex */
    public interface AbstractC0367b {
    }

    /* renamed from: com.google.android.material.button.MaterialButton$c */
    /* loaded from: classes.dex */
    public static class C0368c extends AbsSavedState {
        public static final Parcelable.Creator<C0368c> CREATOR = new C0369a();

        /* renamed from: c */
        public boolean f2124c;

        /* renamed from: com.google.android.material.button.MaterialButton$c$a */
        /* loaded from: classes.dex */
        public static class C0369a implements Parcelable.ClassLoaderCreator<C0368c> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public C0368c createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0368c(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new C0368c[i];
            }

            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new C0368c(parcel, null);
            }
        }

        public C0368c(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // tencent.p613t0.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f20428a, i);
            parcel.writeInt(this.f2124c ? 1 : 0);
        }

        public C0368c(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                C0368c.class.getClassLoader();
            }
            this.f2124c = parcel.readInt() != 1 ? false : true;
        }
    }

    public MaterialButton(Context context) {
        this(context, null);
    }

    private String getA11yClassName() {
        return (m11821a() ? CompoundButton.class : Button.class).getName();
    }

    private int getTextHeight() {
        TextPaint paint = getPaint();
        String charSequence = getText().toString();
        if (getTransformationMethod() != null) {
            charSequence = getTransformationMethod().getTransformation(charSequence, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(charSequence, 0, charSequence.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextWidth() {
        TextPaint paint = getPaint();
        String charSequence = getText().toString();
        if (getTransformationMethod() != null) {
            charSequence = getTransformationMethod().getTransformation(charSequence, this).toString();
        }
        return Math.min((int) paint.measureText(charSequence), getLayout().getEllipsizedWidth());
    }

    /* renamed from: a */
    public boolean m11821a() {
        MaterialButtonHelper aVar = this.f2111c;
        return aVar != null && aVar.f5961q;
    }

    /* renamed from: b */
    public final boolean m11820b() {
        int i = this.f2123o;
        return i == 3 || i == 4;
    }

    /* renamed from: c */
    public final boolean m11819c() {
        int i = this.f2123o;
        return i == 1 || i == 2;
    }

    /* renamed from: d */
    public final boolean m11818d() {
        int i = this.f2123o;
        return i == 16 || i == 32;
    }

    /* renamed from: e */
    public final boolean m11817e() {
        MaterialButtonHelper aVar = this.f2111c;
        return aVar != null && !aVar.f5959o;
    }

    /* renamed from: f */
    public final void m11816f() {
        if (m11819c()) {
            setCompoundDrawablesRelative(this.f2116h, null, null, null);
        } else if (m11820b()) {
            setCompoundDrawablesRelative(null, null, this.f2116h, null);
        } else if (m11818d()) {
            setCompoundDrawablesRelative(null, this.f2116h, null, null);
        }
    }

    /* renamed from: g */
    public final void m11815g(boolean z) {
        Drawable drawable = this.f2116h;
        if (drawable != null) {
            Drawable mutate = drawable.mutate();
            this.f2116h = mutate;
            mutate.setTintList(this.f2115g);
            PorterDuff.Mode mode = this.f2114f;
            if (mode != null) {
                this.f2116h.setTintMode(mode);
            }
            int i = this.f2117i;
            if (i == 0) {
                i = this.f2116h.getIntrinsicWidth();
            }
            int i2 = this.f2117i;
            if (i2 == 0) {
                i2 = this.f2116h.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f2116h;
            int i3 = this.f2118j;
            int i4 = this.f2119k;
            drawable2.setBounds(i3, i4, i + i3, i2 + i4);
        }
        if (z) {
            m11816f();
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        boolean z2 = false;
        Drawable drawable3 = compoundDrawablesRelative[0];
        Drawable drawable4 = compoundDrawablesRelative[1];
        Drawable drawable5 = compoundDrawablesRelative[2];
        if ((m11819c() && drawable3 != this.f2116h) || ((m11820b() && drawable5 != this.f2116h) || (m11818d() && drawable4 != this.f2116h))) {
            z2 = true;
        }
        if (z2) {
            m11816f();
        }
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (m11817e()) {
            return this.f2111c.f5951g;
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f2116h;
    }

    public int getIconGravity() {
        return this.f2123o;
    }

    public int getIconPadding() {
        return this.f2120l;
    }

    public int getIconSize() {
        return this.f2117i;
    }

    public ColorStateList getIconTint() {
        return this.f2115g;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f2114f;
    }

    public int getInsetBottom() {
        return this.f2111c.f5950f;
    }

    public int getInsetTop() {
        return this.f2111c.f5949e;
    }

    public ColorStateList getRippleColor() {
        if (m11817e()) {
            return this.f2111c.f5956l;
        }
        return null;
    }

    public ShapeAppearanceModel getShapeAppearanceModel() {
        if (m11817e()) {
            return this.f2111c.f5946b;
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (m11817e()) {
            return this.f2111c.f5955k;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (m11817e()) {
            return this.f2111c.f5952h;
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public ColorStateList getSupportBackgroundTintList() {
        if (m11817e()) {
            return this.f2111c.f5954j;
        }
        return super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        if (m11817e()) {
            return this.f2111c.f5953i;
        }
        return super.getSupportBackgroundTintMode();
    }

    /* renamed from: h */
    public final void m11814h(int i, int i2) {
        if (this.f2116h != null && getLayout() != null) {
            if (m11819c() || m11820b()) {
                this.f2119k = 0;
                int i3 = this.f2123o;
                boolean z = true;
                if (i3 == 1 || i3 == 3) {
                    this.f2118j = 0;
                    m11815g(false);
                    return;
                }
                int i4 = this.f2117i;
                if (i4 == 0) {
                    i4 = this.f2116h.getIntrinsicWidth();
                }
                int textWidth = i - getTextWidth();
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                int paddingEnd = ((((textWidth - getPaddingEnd()) - i4) - this.f2120l) - getPaddingStart()) / 2;
                boolean z2 = getLayoutDirection() == 1;
                if (this.f2123o != 4) {
                    z = false;
                }
                if (z2 != z) {
                    paddingEnd = -paddingEnd;
                }
                if (this.f2118j != paddingEnd) {
                    this.f2118j = paddingEnd;
                    m11815g(false);
                }
            } else if (m11818d()) {
                this.f2118j = 0;
                if (this.f2123o == 16) {
                    this.f2119k = 0;
                    m11815g(false);
                    return;
                }
                int i5 = this.f2117i;
                if (i5 == 0) {
                    i5 = this.f2116h.getIntrinsicHeight();
                }
                int textHeight = (((((i2 - getTextHeight()) - getPaddingTop()) - i5) - this.f2120l) - getPaddingBottom()) / 2;
                if (this.f2119k != textHeight) {
                    this.f2119k = textHeight;
                    m11815g(false);
                }
            }
        }
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f2121m;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (m11817e()) {
            AnimatorSetCompat.m2321q0(this, this.f2111c.m9715b());
        }
    }

    @Override // android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (m11821a()) {
            Button.mergeDrawableStates(onCreateDrawableState, f2109p);
        }
        if (isChecked()) {
            Button.mergeDrawableStates(onCreateDrawableState, f2110q);
        }
        return onCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(m11821a());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0368c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0368c cVar = (C0368c) parcelable;
        super.onRestoreInstanceState(cVar.f20428a);
        setChecked(cVar.f2124c);
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        C0368c cVar = new C0368c(super.onSaveInstanceState());
        cVar.f2124c = this.f2121m;
        return cVar;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m11814h(i, i2);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        m11814h(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public boolean performClick() {
        toggle();
        return super.performClick();
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (m11817e()) {
            MaterialButtonHelper aVar = this.f2111c;
            if (aVar.m9715b() != null) {
                aVar.m9715b().setTint(i);
                return;
            }
            return;
        }
        super.setBackgroundColor(i);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!m11817e()) {
            super.setBackgroundDrawable(drawable);
        } else if (drawable != getBackground()) {
            Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
            MaterialButtonHelper aVar = this.f2111c;
            aVar.f5959o = true;
            aVar.f5945a.setSupportBackgroundTintList(aVar.f5954j);
            aVar.f5945a.setSupportBackgroundTintMode(aVar.f5953i);
            super.setBackgroundDrawable(drawable);
        } else {
            getBackground().setState(drawable.getState());
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(int i) {
        setBackgroundDrawable(i != 0 ? AppCompatResources.m7561a(getContext(), i) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z) {
        if (m11817e()) {
            this.f2111c.f5961q = z;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (m11821a() && isEnabled() && this.f2121m != z) {
            this.f2121m = z;
            refreshDrawableState();
            if (!this.f2122n) {
                this.f2122n = true;
                Iterator<AbstractC0366a> it = this.f2112d.iterator();
                while (it.hasNext()) {
                    it.next().mo11806a(this, this.f2121m);
                }
                this.f2122n = false;
            }
        }
    }

    public void setCornerRadius(int i) {
        if (m11817e()) {
            MaterialButtonHelper aVar = this.f2111c;
            if (!aVar.f5960p || aVar.f5951g != i) {
                aVar.f5951g = i;
                aVar.f5960p = true;
                aVar.m9712e(aVar.f5946b.m3845e(i));
            }
        }
    }

    public void setCornerRadiusResource(int i) {
        if (m11817e()) {
            setCornerRadius(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        if (m11817e()) {
            MaterialShapeDrawable b = this.f2111c.m9715b();
            MaterialShapeDrawable.C5077b bVar = b.f19615a;
            if (bVar.f19651o != f) {
                bVar.f19651o = f;
                b.m3878B();
            }
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f2116h != drawable) {
            this.f2116h = drawable;
            m11815g(true);
            m11814h(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i) {
        if (this.f2123o != i) {
            this.f2123o = i;
            m11814h(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i) {
        if (this.f2120l != i) {
            this.f2120l = i;
            setCompoundDrawablePadding(i);
        }
    }

    public void setIconResource(int i) {
        setIcon(i != 0 ? AppCompatResources.m7561a(getContext(), i) : null);
    }

    public void setIconSize(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        } else if (this.f2117i != i) {
            this.f2117i = i;
            m11815g(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f2115g != colorStateList) {
            this.f2115g = colorStateList;
            m11815g(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f2114f != mode) {
            this.f2114f = mode;
            m11815g(false);
        }
    }

    public void setIconTintResource(int i) {
        Context context = getContext();
        ThreadLocal<TypedValue> threadLocal = AppCompatResources.f12326a;
        setIconTint(context.getColorStateList(i));
    }

    public void setInsetBottom(int i) {
        MaterialButtonHelper aVar = this.f2111c;
        aVar.m9711f(aVar.f5949e, i);
    }

    public void setInsetTop(int i) {
        MaterialButtonHelper aVar = this.f2111c;
        aVar.m9711f(i, aVar.f5950f);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(AbstractC0367b bVar) {
        this.f2113e = bVar;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        AbstractC0367b bVar = this.f2113e;
        if (bVar != null) {
            MaterialButtonToggleGroup.this.invalidate();
        }
        super.setPressed(z);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (m11817e()) {
            MaterialButtonHelper aVar = this.f2111c;
            if (aVar.f5956l != colorStateList) {
                aVar.f5956l = colorStateList;
                if (aVar.f5945a.getBackground() instanceof RippleDrawable) {
                    ((RippleDrawable) aVar.f5945a.getBackground()).setColor(RippleUtils.m4939c(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(int i) {
        if (m11817e()) {
            Context context = getContext();
            ThreadLocal<TypedValue> threadLocal = AppCompatResources.f12326a;
            setRippleColor(context.getColorStateList(i));
        }
    }

    @Override // tencent.p559r8.Shapeable
    public void setShapeAppearanceModel(ShapeAppearanceModel lVar) {
        if (m11817e()) {
            this.f2111c.m9712e(lVar);
            return;
        }
        throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
    }

    public void setShouldDrawSurfaceColorStroke(boolean z) {
        if (m11817e()) {
            MaterialButtonHelper aVar = this.f2111c;
            aVar.f5958n = z;
            aVar.m9709h();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (m11817e()) {
            MaterialButtonHelper aVar = this.f2111c;
            if (aVar.f5955k != colorStateList) {
                aVar.f5955k = colorStateList;
                aVar.m9709h();
            }
        }
    }

    public void setStrokeColorResource(int i) {
        if (m11817e()) {
            Context context = getContext();
            ThreadLocal<TypedValue> threadLocal = AppCompatResources.f12326a;
            setStrokeColor(context.getColorStateList(i));
        }
    }

    public void setStrokeWidth(int i) {
        if (m11817e()) {
            MaterialButtonHelper aVar = this.f2111c;
            if (aVar.f5952h != i) {
                aVar.f5952h = i;
                aVar.m9709h();
            }
        }
    }

    public void setStrokeWidthResource(int i) {
        if (m11817e()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (m11817e()) {
            MaterialButtonHelper aVar = this.f2111c;
            if (aVar.f5954j != colorStateList) {
                aVar.f5954j = colorStateList;
                if (aVar.m9715b() != null) {
                    aVar.m9715b().setTintList(aVar.f5954j);
                    return;
                }
                return;
            }
            return;
        }
        super.setSupportBackgroundTintList(colorStateList);
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (m11817e()) {
            MaterialButtonHelper aVar = this.f2111c;
            if (aVar.f5953i != mode) {
                aVar.f5953i = mode;
                if (aVar.m9715b() != null && aVar.f5953i != null) {
                    aVar.m9715b().setTintMode(aVar.f5953i);
                    return;
                }
                return;
            }
            return;
        }
        super.setSupportBackgroundTintMode(mode);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f2121m);
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialButtonStyle);
    }

    public MaterialButton(Context context, AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m1260a(context, attributeSet, i, 2131755745), attributeSet, i);
        this.f2112d = new LinkedHashSet<>();
        boolean z = false;
        this.f2121m = false;
        this.f2122n = false;
        Context context2 = getContext();
        TypedArray d = ThemeEnforcement.m7401d(context2, attributeSet, C5582a.f21263y, i, 2131755745, new int[0]);
        this.f2120l = d.getDimensionPixelSize(12, 0);
        this.f2114f = AnimatorSetCompat.m2335j0(d.getInt(15, -1), PorterDuff.Mode.SRC_IN);
        this.f2115g = AnimatorSetCompat.m2368M(getContext(), d, 14);
        this.f2116h = AnimatorSetCompat.m2363R(getContext(), d, 10);
        this.f2123o = d.getInteger(11, 1);
        this.f2117i = d.getDimensionPixelSize(13, 0);
        MaterialButtonHelper aVar = new MaterialButtonHelper(this, ShapeAppearanceModel.m3848b(context2, attributeSet, i, 2131755745, new AbsoluteCornerSize(0)).m3844a());
        this.f2111c = aVar;
        Objects.requireNonNull(aVar);
        aVar.f5947c = d.getDimensionPixelOffset(1, 0);
        aVar.f5948d = d.getDimensionPixelOffset(2, 0);
        aVar.f5949e = d.getDimensionPixelOffset(3, 0);
        aVar.f5950f = d.getDimensionPixelOffset(4, 0);
        if (d.hasValue(8)) {
            int dimensionPixelSize = d.getDimensionPixelSize(8, -1);
            aVar.f5951g = dimensionPixelSize;
            aVar.m9712e(aVar.f5946b.m3845e(dimensionPixelSize));
            aVar.f5960p = true;
        }
        aVar.f5952h = d.getDimensionPixelSize(20, 0);
        aVar.f5953i = AnimatorSetCompat.m2335j0(d.getInt(7, -1), PorterDuff.Mode.SRC_IN);
        aVar.f5954j = AnimatorSetCompat.m2368M(aVar.f5945a.getContext(), d, 6);
        aVar.f5955k = AnimatorSetCompat.m2368M(aVar.f5945a.getContext(), d, 19);
        aVar.f5956l = AnimatorSetCompat.m2368M(aVar.f5945a.getContext(), d, 16);
        aVar.f5961q = d.getBoolean(5, false);
        aVar.f5963s = d.getDimensionPixelSize(9, 0);
        MaterialButton materialButton = aVar.f5945a;
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        int paddingStart = materialButton.getPaddingStart();
        int paddingTop = aVar.f5945a.getPaddingTop();
        int paddingEnd = aVar.f5945a.getPaddingEnd();
        int paddingBottom = aVar.f5945a.getPaddingBottom();
        if (d.hasValue(0)) {
            aVar.f5959o = true;
            aVar.f5945a.setSupportBackgroundTintList(aVar.f5954j);
            aVar.f5945a.setSupportBackgroundTintMode(aVar.f5953i);
        } else {
            aVar.m9710g();
        }
        aVar.f5945a.setPaddingRelative(paddingStart + aVar.f5947c, paddingTop + aVar.f5949e, paddingEnd + aVar.f5948d, paddingBottom + aVar.f5950f);
        d.recycle();
        setCompoundDrawablePadding(this.f2120l);
        m11815g(this.f2116h != null ? true : z);
    }
}
