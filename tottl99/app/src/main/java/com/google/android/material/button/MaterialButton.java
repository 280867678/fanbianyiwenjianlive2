package com.google.android.material.button;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.drawable.C0474a;
import androidx.core.widget.C0496i;
import com.google.android.material.internal.C4859n;
import com.google.android.material.internal.C4865s;
import com.google.android.material.theme.p326a.C5011a;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p006b.p007a.p008k.p009a.C0855a;
import p006b.p028g.p038l.C1132w;
import p006b.p042i.p043a.AbstractC1153a;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2540k;
import p063c.p118i.p119a.p166b.C2541l;
import p063c.p118i.p119a.p166b.p177v.C2569c;
import p063c.p118i.p119a.p166b.p180y.AbstractC2612p;
import p063c.p118i.p119a.p166b.p180y.C2592i;
import p063c.p118i.p119a.p166b.p180y.C2596m;

/* loaded from: classes.dex */
public class MaterialButton extends AppCompatButton implements Checkable, AbstractC2612p {

    /* renamed from: c */
    private static final int[] f18263c = {16842911};

    /* renamed from: d */
    private static final int[] f18264d = {16842912};

    /* renamed from: e */
    private static final int f18265e = C2540k.f11166t;

    /* renamed from: f */
    private final C4712a f18266f;

    /* renamed from: g */
    private final LinkedHashSet<AbstractC4702a> f18267g;

    /* renamed from: h */
    private AbstractC4703b f18268h;

    /* renamed from: i */
    private PorterDuff.Mode f18269i;

    /* renamed from: j */
    private ColorStateList f18270j;

    /* renamed from: k */
    private Drawable f18271k;

    /* renamed from: l */
    private int f18272l;

    /* renamed from: m */
    private int f18273m;

    /* renamed from: n */
    private int f18274n;

    /* renamed from: o */
    private int f18275o;

    /* renamed from: p */
    private boolean f18276p;

    /* renamed from: q */
    private boolean f18277q;

    /* renamed from: r */
    private int f18278r;

    /* renamed from: com.google.android.material.button.MaterialButton$a */
    /* loaded from: classes.dex */
    public interface AbstractC4702a {
        /* renamed from: a */
        void mo16552a(MaterialButton materialButton, boolean z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.button.MaterialButton$b */
    /* loaded from: classes.dex */
    public interface AbstractC4703b {
        /* renamed from: a */
        void mo16553a(MaterialButton materialButton, boolean z);
    }

    /* renamed from: com.google.android.material.button.MaterialButton$c */
    /* loaded from: classes.dex */
    public static class C4704c extends AbstractC1153a {
        public static final Parcelable.Creator<C4704c> CREATOR = new C4705a();

        /* renamed from: c */
        boolean f18279c;

        /* renamed from: com.google.android.material.button.MaterialButton$c$a */
        /* loaded from: classes.dex */
        static class C4705a implements Parcelable.ClassLoaderCreator<C4704c> {
            C4705a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C4704c createFromParcel(Parcel parcel) {
                return new C4704c(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C4704c createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C4704c(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C4704c[] newArray(int i) {
                return new C4704c[i];
            }
        }

        public C4704c(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                C4704c.class.getClassLoader();
            }
            m20757C(parcel);
        }

        public C4704c(Parcelable parcelable) {
            super(parcelable);
        }

        /* renamed from: C */
        private void m20757C(Parcel parcel) {
            boolean z = true;
            if (parcel.readInt() != 1) {
                z = false;
            }
            this.f18279c = z;
        }

        @Override // p006b.p042i.p043a.AbstractC1153a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f18279c ? 1 : 0);
        }
    }

    public MaterialButton(Context context) {
        this(context, null);
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2531b.f10862A);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MaterialButton(Context context, AttributeSet attributeSet, int i) {
        super(C5011a.m22460c(context, attributeSet, i, r6), attributeSet, i);
        int i2 = f18265e;
        this.f18267g = new LinkedHashSet<>();
        boolean z = false;
        this.f18276p = false;
        this.f18277q = false;
        Context context2 = getContext();
        TypedArray m21717h = C4859n.m21717h(context2, attributeSet, C2541l.f11210D3, i, i2, new int[0]);
        this.f18275o = m21717h.getDimensionPixelSize(C2541l.f11342Q3, 0);
        this.f18269i = C4865s.m21739i(m21717h.getInt(C2541l.f11372T3, -1), PorterDuff.Mode.SRC_IN);
        this.f18270j = C2569c.m12773a(getContext(), m21717h, C2541l.f11362S3);
        this.f18271k = C2569c.m12776d(getContext(), m21717h, C2541l.f11322O3);
        this.f18278r = m21717h.getInteger(C2541l.f11332P3, 1);
        this.f18272l = m21717h.getDimensionPixelSize(C2541l.f11352R3, 0);
        C4712a c4712a = new C4712a(this, C2596m.m12908e(context2, attributeSet, i, i2).mo9370m());
        this.f18266f = c4712a;
        c4712a.mo16599q(m21717h);
        m21717h.recycle();
        setCompoundDrawablePadding(this.f18275o);
        m20750j(this.f18271k != null ? true : z);
    }

    /* renamed from: c */
    private boolean m20744c() {
        int i = this.f18278r;
        return i == 3 || i == 4;
    }

    /* renamed from: d */
    private boolean m20745d() {
        int i = this.f18278r;
        return i == 1 || i == 2;
    }

    /* renamed from: e */
    private boolean m20746e() {
        int i = this.f18278r;
        return i == 16 || i == 32;
    }

    /* renamed from: f */
    private boolean m20747f() {
        return C1132w.m6249B(this) == 1;
    }

    /* renamed from: g */
    private boolean m20748g() {
        C4712a c4712a = this.f18266f;
        return c4712a != null && !c4712a.mo16597o();
    }

    private String getA11yClassName() {
        return (mo16498b() ? CompoundButton.class : Button.class).getName();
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

    /* renamed from: i */
    private void m20749i() {
        if (m20745d()) {
            C0496i.m2703l(this, this.f18271k, null, null, null);
        } else if (m20744c()) {
            C0496i.m2703l(this, null, null, this.f18271k, null);
        } else if (!m20746e()) {
        } else {
            C0496i.m2703l(this, null, this.f18271k, null, null);
        }
    }

    /* renamed from: j */
    private void m20750j(boolean z) {
        Drawable drawable = this.f18271k;
        if (drawable != null) {
            Drawable mutate = C0474a.m2578r(drawable).mutate();
            this.f18271k = mutate;
            C0474a.m2575o(mutate, this.f18270j);
            PorterDuff.Mode mode = this.f18269i;
            if (mode != null) {
                C0474a.m2576p(this.f18271k, mode);
            }
            int i = this.f18272l;
            if (i == 0) {
                i = this.f18271k.getIntrinsicWidth();
            }
            int i2 = this.f18272l;
            if (i2 == 0) {
                i2 = this.f18271k.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f18271k;
            int i3 = this.f18273m;
            int i4 = this.f18274n;
            drawable2.setBounds(i3, i4, i + i3, i2 + i4);
        }
        if (z) {
            m20749i();
            return;
        }
        Drawable[] m2692a = C0496i.m2692a(this);
        boolean z2 = false;
        Drawable drawable3 = m2692a[0];
        Drawable drawable4 = m2692a[1];
        Drawable drawable5 = m2692a[2];
        if ((m20745d() && drawable3 != this.f18271k) || ((m20744c() && drawable5 != this.f18271k) || (m20746e() && drawable4 != this.f18271k))) {
            z2 = true;
        }
        if (!z2) {
            return;
        }
        m20749i();
    }

    /* renamed from: k */
    private void m20751k(int i, int i2) {
        if (this.f18271k == null || getLayout() == null) {
            return;
        }
        if (!m20745d() && !m20744c()) {
            if (!m20746e()) {
                return;
            }
            this.f18273m = 0;
            if (this.f18278r == 16) {
                this.f18274n = 0;
                m20750j(false);
                return;
            }
            int i3 = this.f18272l;
            if (i3 == 0) {
                i3 = this.f18271k.getIntrinsicHeight();
            }
            int textHeight = (((((i2 - getTextHeight()) - getPaddingTop()) - i3) - this.f18275o) - getPaddingBottom()) / 2;
            if (this.f18274n == textHeight) {
                return;
            }
            this.f18274n = textHeight;
            m20750j(false);
        }
        this.f18274n = 0;
        int i4 = this.f18278r;
        boolean z = true;
        if (i4 == 1 || i4 == 3) {
            this.f18273m = 0;
            m20750j(false);
            return;
        }
        int i5 = this.f18272l;
        if (i5 == 0) {
            i5 = this.f18271k.getIntrinsicWidth();
        }
        int textWidth = (((((i - getTextWidth()) - C1132w.m6257F(this)) - i5) - this.f18275o) - C1132w.m6259G(this)) / 2;
        boolean m20747f = m20747f();
        if (this.f18278r != 4) {
            z = false;
        }
        if (m20747f != z) {
            textWidth = -textWidth;
        }
        if (this.f18273m == textWidth) {
            return;
        }
        this.f18273m = textWidth;
        m20750j(false);
    }

    /* renamed from: a */
    public void mo16497a(AbstractC4702a abstractC4702a) {
        this.f18267g.add(abstractC4702a);
    }

    /* renamed from: b */
    public boolean mo16498b() {
        C4712a c4712a = this.f18266f;
        return c4712a != null && c4712a.mo16598p();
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
        if (m20748g()) {
            return this.f18266f.mo16586b();
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f18271k;
    }

    public int getIconGravity() {
        return this.f18278r;
    }

    public int getIconPadding() {
        return this.f18275o;
    }

    public int getIconSize() {
        return this.f18272l;
    }

    public ColorStateList getIconTint() {
        return this.f18270j;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f18269i;
    }

    public int getInsetBottom() {
        return this.f18266f.mo16587c();
    }

    public int getInsetTop() {
        return this.f18266f.mo16588d();
    }

    public ColorStateList getRippleColor() {
        if (m20748g()) {
            return this.f18266f.mo16591h();
        }
        return null;
    }

    public C2596m getShapeAppearanceModel() {
        if (m20748g()) {
            return this.f18266f.mo16592i();
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (m20748g()) {
            return this.f18266f.mo16593j();
        }
        return null;
    }

    public int getStrokeWidth() {
        if (m20748g()) {
            return this.f18266f.mo16594k();
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, p006b.p028g.p038l.AbstractC1130u
    public ColorStateList getSupportBackgroundTintList() {
        return m20748g() ? this.f18266f.mo16595l() : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.AppCompatButton, p006b.p028g.p038l.AbstractC1130u
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return m20748g() ? this.f18266f.mo16596m() : super.getSupportBackgroundTintMode();
    }

    /* renamed from: h */
    public void mo16514h(AbstractC4702a abstractC4702a) {
        this.f18267g.remove(abstractC4702a);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f18276p;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (m20748g()) {
            C2592i.m12899f(this, this.f18266f.mo16590f());
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (mo16498b()) {
            Button.mergeDrawableStates(onCreateDrawableState, f18263c);
        }
        if (isChecked()) {
            Button.mergeDrawableStates(onCreateDrawableState, f18264d);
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
        accessibilityNodeInfo.setCheckable(mo16498b());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        C4712a c4712a;
        super.onLayout(z, i, i2, i3, i4);
        if (Build.VERSION.SDK_INT != 21 || (c4712a = this.f18266f) == null) {
            return;
        }
        c4712a.mo16585H(i4 - i2, i3 - i);
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C4704c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C4704c c4704c = (C4704c) parcelable;
        super.onRestoreInstanceState(c4704c.mo6138l());
        setChecked(c4704c.f18279c);
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        C4704c c4704c = new C4704c(super.onSaveInstanceState());
        c4704c.f18279c = this.f18276p;
        return c4704c;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m20751k(i, i2);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        m20751k(getMeasuredWidth(), getMeasuredHeight());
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
        if (m20748g()) {
            this.f18266f.mo16600r(i);
        } else {
            super.setBackgroundColor(i);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (m20748g()) {
            if (drawable == getBackground()) {
                getBackground().setState(drawable.getState());
                return;
            } else {
                Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
                this.f18266f.mo16601s();
            }
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(int i) {
        setBackgroundDrawable(i != 0 ? C0855a.m4860d(getContext(), i) : null);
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
        if (m20748g()) {
            this.f18266f.mo16602t(z);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (!mo16498b() || !isEnabled() || this.f18276p == z) {
            return;
        }
        this.f18276p = z;
        refreshDrawableState();
        if (this.f18277q) {
            return;
        }
        this.f18277q = true;
        Iterator<AbstractC4702a> it = this.f18267g.iterator();
        while (it.hasNext()) {
            it.next().mo16552a(this, this.f18276p);
        }
        this.f18277q = false;
    }

    public void setCornerRadius(int i) {
        if (m20748g()) {
            this.f18266f.mo16603u(i);
        }
    }

    public void setCornerRadiusResource(int i) {
        if (m20748g()) {
            setCornerRadius(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        if (m20748g()) {
            this.f18266f.mo16590f().mo9302Z(f);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f18271k != drawable) {
            this.f18271k = drawable;
            m20750j(true);
            m20751k(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i) {
        if (this.f18278r != i) {
            this.f18278r = i;
            m20751k(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i) {
        if (this.f18275o != i) {
            this.f18275o = i;
            setCompoundDrawablePadding(i);
        }
    }

    public void setIconResource(int i) {
        setIcon(i != 0 ? C0855a.m4860d(getContext(), i) : null);
    }

    public void setIconSize(int i) {
        if (i >= 0) {
            if (this.f18272l == i) {
                return;
            }
            this.f18272l = i;
            m20750j(true);
            return;
        }
        throw new IllegalArgumentException("iconSize cannot be less than 0");
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f18270j != colorStateList) {
            this.f18270j = colorStateList;
            m20750j(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f18269i != mode) {
            this.f18269i = mode;
            m20750j(false);
        }
    }

    public void setIconTintResource(int i) {
        setIconTint(C0855a.m4859c(getContext(), i));
    }

    public void setInsetBottom(int i) {
        this.f18266f.mo16604v(i);
    }

    public void setInsetTop(int i) {
        this.f18266f.mo16605w(i);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    /* renamed from: setOnPressedChangeListenerInternal */
    public void m32969x3df6d7c2(AbstractC4703b abstractC4703b) {
        this.f18268h = abstractC4703b;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        AbstractC4703b abstractC4703b = this.f18268h;
        if (abstractC4703b != null) {
            abstractC4703b.mo16553a(this, z);
        }
        super.setPressed(z);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (m20748g()) {
            this.f18266f.mo16606x(colorStateList);
        }
    }

    public void setRippleColorResource(int i) {
        if (m20748g()) {
            setRippleColor(C0855a.m4859c(getContext(), i));
        }
    }

    @Override // p063c.p118i.p119a.p166b.p180y.AbstractC2612p
    public void setShapeAppearanceModel(C2596m c2596m) {
        if (m20748g()) {
            this.f18266f.mo16607y(c2596m);
            return;
        }
        throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
    }

    /* renamed from: setShouldDrawSurfaceColorStroke */
    public void m32968x49284c07(boolean z) {
        if (m20748g()) {
            this.f18266f.mo16608z(z);
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (m20748g()) {
            this.f18266f.mo16581A(colorStateList);
        }
    }

    public void setStrokeColorResource(int i) {
        if (m20748g()) {
            setStrokeColor(C0855a.m4859c(getContext(), i));
        }
    }

    public void setStrokeWidth(int i) {
        if (m20748g()) {
            this.f18266f.mo16582B(i);
        }
    }

    public void setStrokeWidthResource(int i) {
        if (m20748g()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, p006b.p028g.p038l.AbstractC1130u
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (m20748g()) {
            this.f18266f.mo16583C(colorStateList);
        } else {
            super.setSupportBackgroundTintList(colorStateList);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, p006b.p028g.p038l.AbstractC1130u
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (m20748g()) {
            this.f18266f.mo16584D(mode);
        } else {
            super.setSupportBackgroundTintMode(mode);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f18276p);
    }
}
