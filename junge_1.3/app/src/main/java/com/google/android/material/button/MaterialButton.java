package com.google.android.material.button;

import a.b.i.f;
import a.h.b.g;
import a.h.j.m;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextPaint;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import b.b.a.a.x.g;
import b.b.a.a.x.j;
import b.b.a.a.x.n;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class MaterialButton extends f implements Checkable, n {
    public static final int[] p = {16842911};
    public static final int[] q = {16842912};

    /* renamed from: d  reason: collision with root package name */
    public final b.b.a.a.i.a f2745d;

    /* renamed from: f  reason: collision with root package name */
    public b f2747f;

    /* renamed from: g  reason: collision with root package name */
    public PorterDuff.Mode f2748g;
    public ColorStateList h;
    public Drawable i;
    public int j;
    public int k;
    public int l;
    public int o;

    /* renamed from: e  reason: collision with root package name */
    public final LinkedHashSet<a> f2746e = new LinkedHashSet<>();
    public boolean m = false;
    public boolean n = false;

    /* loaded from: classes.dex */
    public interface a {
        void a(MaterialButton materialButton, boolean z);
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(MaterialButton materialButton, boolean z);
    }

    /* loaded from: classes.dex */
    public static class c extends a.j.a.a {
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* renamed from: d  reason: collision with root package name */
        public boolean f2749d;

        /* loaded from: classes.dex */
        public static class a implements Parcelable.ClassLoaderCreator<c> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new c(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new c[i];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public c createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new c(parcel, classLoader);
            }
        }

        public c(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                c.class.getClassLoader();
            }
            this.f2749d = parcel.readInt() != 1 ? false : true;
        }

        public c(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // a.j.a.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f980b, i);
            parcel.writeInt(this.f2749d ? 1 : 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v9, types: [android.graphics.drawable.LayerDrawable, android.graphics.drawable.RippleDrawable] */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public MaterialButton(android.content.Context r23, android.util.AttributeSet r24) {
        /*
            Method dump skipped, instructions count: 566
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.button.MaterialButton.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private String getA11yClassName() {
        return (a() ? CompoundButton.class : Button.class).getName();
    }

    public boolean a() {
        b.b.a.a.i.a aVar = this.f2745d;
        return aVar != null && aVar.q;
    }

    public final boolean b() {
        b.b.a.a.i.a aVar = this.f2745d;
        return aVar != null && !aVar.o;
    }

    public final void c(boolean z) {
        Drawable drawable = this.i;
        boolean z2 = false;
        if (drawable != null) {
            Drawable mutate = g.f0(drawable).mutate();
            this.i = mutate;
            g.Z(mutate, this.h);
            PorterDuff.Mode mode = this.f2748g;
            if (mode != null) {
                g.a0(this.i, mode);
            }
            int i = this.j;
            if (i == 0) {
                i = this.i.getIntrinsicWidth();
            }
            int i2 = this.j;
            if (i2 == 0) {
                i2 = this.i.getIntrinsicHeight();
            }
            Drawable drawable2 = this.i;
            int i3 = this.k;
            drawable2.setBounds(i3, 0, i + i3, i2);
        }
        int i4 = this.o;
        boolean z3 = i4 == 1 || i4 == 2;
        if (z) {
            Drawable drawable3 = this.i;
            if (z3) {
                g.N(this, drawable3, null, null, null);
            } else {
                g.N(this, null, null, drawable3, null);
            }
        } else {
            Drawable[] v = g.v(this);
            Drawable drawable4 = v[0];
            Drawable drawable5 = v[2];
            if ((z3 && drawable4 != this.i) || (!z3 && drawable5 != this.i)) {
                z2 = true;
            }
            if (z2) {
                Drawable drawable6 = this.i;
                if (z3) {
                    g.N(this, drawable6, null, null, null);
                } else {
                    g.N(this, null, null, drawable6, null);
                }
            }
        }
    }

    public final void d() {
        if (this.i != null && getLayout() != null) {
            int i = this.o;
            boolean z = true;
            if (i == 1 || i == 3) {
                this.k = 0;
                c(false);
                return;
            }
            TextPaint paint = getPaint();
            String charSequence = getText().toString();
            if (getTransformationMethod() != null) {
                charSequence = getTransformationMethod().getTransformation(charSequence, this).toString();
            }
            int min = Math.min((int) paint.measureText(charSequence), getLayout().getEllipsizedWidth());
            int i2 = this.j;
            if (i2 == 0) {
                i2 = this.i.getIntrinsicWidth();
            }
            int measuredWidth = getMeasuredWidth() - min;
            WeakHashMap<View, String> weakHashMap = m.f910a;
            int paddingEnd = ((((measuredWidth - getPaddingEnd()) - i2) - this.l) - getPaddingStart()) / 2;
            boolean z2 = getLayoutDirection() == 1;
            if (this.o != 4) {
                z = false;
            }
            if (z2 != z) {
                paddingEnd = -paddingEnd;
            }
            if (this.k != paddingEnd) {
                this.k = paddingEnd;
                c(false);
            }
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
        if (b()) {
            return this.f2745d.f2124g;
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.i;
    }

    public int getIconGravity() {
        return this.o;
    }

    public int getIconPadding() {
        return this.l;
    }

    public int getIconSize() {
        return this.j;
    }

    public ColorStateList getIconTint() {
        return this.h;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f2748g;
    }

    public ColorStateList getRippleColor() {
        if (b()) {
            return this.f2745d.l;
        }
        return null;
    }

    public j getShapeAppearanceModel() {
        if (b()) {
            return this.f2745d.f2119b;
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (b()) {
            return this.f2745d.k;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (b()) {
            return this.f2745d.h;
        }
        return 0;
    }

    @Override // a.b.i.f, a.h.j.l
    public ColorStateList getSupportBackgroundTintList() {
        if (b()) {
            return this.f2745d.j;
        }
        return super.getSupportBackgroundTintList();
    }

    @Override // a.b.i.f, a.h.j.l
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        if (b()) {
            return this.f2745d.i;
        }
        return super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.m;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (b()) {
            b.b.a.a.a.P(this, this.f2745d.b());
        }
    }

    @Override // android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (a()) {
            Button.mergeDrawableStates(onCreateDrawableState, p);
        }
        if (isChecked()) {
            Button.mergeDrawableStates(onCreateDrawableState, q);
        }
        return onCreateDrawableState;
    }

    @Override // a.b.i.f, android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // a.b.i.f, android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(a());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // a.b.i.f, android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        b.b.a.a.i.a aVar;
        super.onLayout(z, i, i2, i3, i4);
        if (Build.VERSION.SDK_INT == 21 && (aVar = this.f2745d) != null) {
            int i5 = i4 - i2;
            int i6 = i3 - i;
            Drawable drawable = aVar.m;
            if (drawable != null) {
                drawable.setBounds(aVar.f2120c, aVar.f2122e, i6 - aVar.f2121d, i5 - aVar.f2123f);
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        d();
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        c cVar = (c) parcelable;
        super.onRestoreInstanceState(cVar.f980b);
        setChecked(cVar.f2749d);
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        c cVar = new c(super.onSaveInstanceState());
        cVar.f2749d = this.m;
        return cVar;
    }

    @Override // a.b.i.f, android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        d();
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
        if (b()) {
            b.b.a.a.i.a aVar = this.f2745d;
            if (aVar.b() != null) {
                aVar.b().setTint(i);
                return;
            }
            return;
        }
        super.setBackgroundColor(i);
    }

    @Override // a.b.i.f, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (b()) {
            if (drawable != getBackground()) {
                Log.w("MaterialButton", "Do not set the background; MaterialButton manages its own background drawable.");
                b.b.a.a.i.a aVar = this.f2745d;
                aVar.o = true;
                aVar.f2118a.setSupportBackgroundTintList(aVar.j);
                aVar.f2118a.setSupportBackgroundTintMode(aVar.i);
            } else {
                getBackground().setState(drawable.getState());
                return;
            }
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // a.b.i.f, android.view.View
    public void setBackgroundResource(int i) {
        setBackgroundDrawable(i != 0 ? a.b.d.a.a.b(getContext(), i) : null);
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
        if (b()) {
            this.f2745d.q = z;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (a() && isEnabled() && this.m != z) {
            this.m = z;
            refreshDrawableState();
            if (!this.n) {
                this.n = true;
                Iterator<a> it = this.f2746e.iterator();
                while (it.hasNext()) {
                    it.next().a(this, this.m);
                }
                this.n = false;
            }
        }
    }

    public void setCornerRadius(int i) {
        if (b()) {
            b.b.a.a.i.a aVar = this.f2745d;
            if (!aVar.p || aVar.f2124g != i) {
                aVar.f2124g = i;
                aVar.p = true;
                aVar.e(aVar.f2119b.e(i));
            }
        }
    }

    public void setCornerRadiusResource(int i) {
        if (b()) {
            setCornerRadius(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // android.view.View
    public void setElevation(float f2) {
        super.setElevation(f2);
        if (b()) {
            b.b.a.a.x.g b2 = this.f2745d.b();
            g.b bVar = b2.f2342b;
            if (bVar.o != f2) {
                bVar.o = f2;
                b2.w();
            }
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.i != drawable) {
            this.i = drawable;
            c(true);
        }
    }

    public void setIconGravity(int i) {
        if (this.o != i) {
            this.o = i;
            d();
        }
    }

    public void setIconPadding(int i) {
        if (this.l != i) {
            this.l = i;
            setCompoundDrawablePadding(i);
        }
    }

    public void setIconResource(int i) {
        setIcon(i != 0 ? a.b.d.a.a.b(getContext(), i) : null);
    }

    public void setIconSize(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        } else if (this.j != i) {
            this.j = i;
            c(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.h != colorStateList) {
            this.h = colorStateList;
            c(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f2748g != mode) {
            this.f2748g = mode;
            c(false);
        }
    }

    public void setIconTintResource(int i) {
        setIconTint(a.b.d.a.a.a(getContext(), i));
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(b bVar) {
        this.f2747f = bVar;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        b bVar = this.f2747f;
        if (bVar != null) {
            bVar.a(this, z);
        }
        super.setPressed(z);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (b()) {
            b.b.a.a.i.a aVar = this.f2745d;
            if (aVar.l != colorStateList) {
                aVar.l = colorStateList;
                boolean z = b.b.a.a.i.a.s;
                if (z && (aVar.f2118a.getBackground() instanceof RippleDrawable)) {
                    ((RippleDrawable) aVar.f2118a.getBackground()).setColor(b.b.a.a.v.b.b(colorStateList));
                } else if (!z && (aVar.f2118a.getBackground() instanceof b.b.a.a.v.a)) {
                    ((b.b.a.a.v.a) aVar.f2118a.getBackground()).setTintList(b.b.a.a.v.b.b(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(int i) {
        if (b()) {
            setRippleColor(a.b.d.a.a.a(getContext(), i));
        }
    }

    @Override // b.b.a.a.x.n
    public void setShapeAppearanceModel(j jVar) {
        if (b()) {
            this.f2745d.e(jVar);
            return;
        }
        throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
    }

    public void setShouldDrawSurfaceColorStroke(boolean z) {
        if (b()) {
            b.b.a.a.i.a aVar = this.f2745d;
            aVar.n = z;
            aVar.f();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (b()) {
            b.b.a.a.i.a aVar = this.f2745d;
            if (aVar.k != colorStateList) {
                aVar.k = colorStateList;
                aVar.f();
            }
        }
    }

    public void setStrokeColorResource(int i) {
        if (b()) {
            setStrokeColor(a.b.d.a.a.a(getContext(), i));
        }
    }

    public void setStrokeWidth(int i) {
        if (b()) {
            b.b.a.a.i.a aVar = this.f2745d;
            if (aVar.h != i) {
                aVar.h = i;
                aVar.f();
            }
        }
    }

    public void setStrokeWidthResource(int i) {
        if (b()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // a.b.i.f, a.h.j.l
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (b()) {
            b.b.a.a.i.a aVar = this.f2745d;
            if (aVar.j != colorStateList) {
                aVar.j = colorStateList;
                if (aVar.b() != null) {
                    a.h.b.g.Z(aVar.b(), aVar.j);
                    return;
                }
                return;
            }
            return;
        }
        super.setSupportBackgroundTintList(colorStateList);
    }

    @Override // a.b.i.f, a.h.j.l
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (b()) {
            b.b.a.a.i.a aVar = this.f2745d;
            if (aVar.i != mode) {
                aVar.i = mode;
                if (aVar.b() != null && aVar.i != null) {
                    a.h.b.g.a0(aVar.b(), aVar.i);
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
        setChecked(!this.m);
    }
}
