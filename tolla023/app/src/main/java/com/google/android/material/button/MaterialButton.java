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
import androidx.core.graphics.drawable.C0485a;
import androidx.core.widget.C0507i;
import com.google.android.material.internal.C4956n;
import com.google.android.material.internal.C4962s;
import com.google.android.material.theme.p330a.C5108a;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p006b.p007a.p008k.p009a.C0881a;
import p006b.p028g.p038l.C1158w;
import p006b.p042i.p043a.AbstractC1179a;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2582k;
import p063c.p120j.p121a.p168b.C2583l;
import p063c.p120j.p121a.p168b.p179v.C2611c;
import p063c.p120j.p121a.p168b.p182y.AbstractC2654p;
import p063c.p120j.p121a.p168b.p182y.C2634i;
import p063c.p120j.p121a.p168b.p182y.C2638m;

/* loaded from: classes.dex */
public class MaterialButton extends AppCompatButton implements Checkable, AbstractC2654p {

    /* renamed from: c */
    private static final int[] f18449c = {16842911};

    /* renamed from: d */
    private static final int[] f18450d = {16842912};

    /* renamed from: e */
    private static final int f18451e = C2582k.f11200t;

    /* renamed from: f */
    private final C4807a f18452f;

    /* renamed from: g */
    private final LinkedHashSet<AbstractC4797a> f18453g;

    /* renamed from: h */
    private AbstractC4798b f18454h;

    /* renamed from: i */
    private PorterDuff.Mode f18455i;

    /* renamed from: j */
    private ColorStateList f18456j;

    /* renamed from: k */
    private Drawable f18457k;

    /* renamed from: l */
    private int f18458l;

    /* renamed from: m */
    private int f18459m;

    /* renamed from: n */
    private int f18460n;

    /* renamed from: o */
    private int f18461o;

    /* renamed from: p */
    private boolean f18462p;

    /* renamed from: q */
    private boolean f18463q;

    /* renamed from: r */
    private int f18464r;

    /* renamed from: com.google.android.material.button.MaterialButton$a */
    /* loaded from: classes.dex */
    public interface AbstractC4797a {
        /* renamed from: a */
        void mo11049a(MaterialButton materialButton, boolean z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.button.MaterialButton$b */
    /* loaded from: classes.dex */
    public interface AbstractC4798b {
        /* renamed from: a */
        void mo11042a(MaterialButton materialButton, boolean z);
    }

    /* renamed from: com.google.android.material.button.MaterialButton$c */
    /* loaded from: classes.dex */
    public static class C4799c extends AbstractC1179a {
        public static final Parcelable.Creator<C4799c> CREATOR = new C4800a();

        /* renamed from: c */
        boolean f18465c;

        /* renamed from: com.google.android.material.button.MaterialButton$c$a */
        /* loaded from: classes.dex */
        static class C4800a implements Parcelable.ClassLoaderCreator<C4799c> {
            C4800a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C4799c createFromParcel(Parcel parcel) {
                return new C4799c(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C4799c createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C4799c(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C4799c[] newArray(int i) {
                return new C4799c[i];
            }
        }

        public C4799c(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                C4799c.class.getClassLoader();
            }
            m11078C(parcel);
        }

        public C4799c(Parcelable parcelable) {
            super(parcelable);
        }

        /* renamed from: C */
        private void m11078C(Parcel parcel) {
            boolean z = true;
            if (parcel.readInt() != 1) {
                z = false;
            }
            this.f18465c = z;
        }

        @Override // p006b.p042i.p043a.AbstractC1179a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f18465c ? 1 : 0);
        }
    }

    public MaterialButton(Context context) {
        this(context, null);
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2573b.f10896A);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MaterialButton(Context context, AttributeSet attributeSet, int i) {
        super(C5108a.m9536c(context, attributeSet, i, r6), attributeSet, i);
        int i2 = f18451e;
        this.f18453g = new LinkedHashSet<>();
        boolean z = false;
        this.f18462p = false;
        this.f18463q = false;
        Context context2 = getContext();
        TypedArray m10214h = C4956n.m10214h(context2, attributeSet, C2583l.f11244D3, i, i2, new int[0]);
        this.f18461o = m10214h.getDimensionPixelSize(C2583l.f11376Q3, 0);
        this.f18455i = C4962s.m10196i(m10214h.getInt(C2583l.f11406T3, -1), PorterDuff.Mode.SRC_IN);
        this.f18456j = C2611c.m17653a(getContext(), m10214h, C2583l.f11396S3);
        this.f18457k = C2611c.m17650d(getContext(), m10214h, C2583l.f11356O3);
        this.f18464r = m10214h.getInteger(C2583l.f11366P3, 1);
        this.f18458l = m10214h.getDimensionPixelSize(C2583l.f11386R3, 0);
        C4807a c4807a = new C4807a(this, C2638m.m17538e(context2, attributeSet, i, i2).m17495m());
        this.f18452f = c4807a;
        c4807a.m11015q(m10214h);
        m10214h.recycle();
        setCompoundDrawablePadding(this.f18461o);
        m11082j(this.f18457k != null ? true : z);
    }

    /* renamed from: c */
    private boolean m11089c() {
        int i = this.f18464r;
        return i == 3 || i == 4;
    }

    /* renamed from: d */
    private boolean m11088d() {
        int i = this.f18464r;
        return i == 1 || i == 2;
    }

    /* renamed from: e */
    private boolean m11087e() {
        int i = this.f18464r;
        return i == 16 || i == 32;
    }

    /* renamed from: f */
    private boolean m11086f() {
        return C1158w.m22644B(this) == 1;
    }

    /* renamed from: g */
    private boolean m11085g() {
        C4807a c4807a = this.f18452f;
        return c4807a != null && !c4807a.m11017o();
    }

    private String getA11yClassName() {
        return (m11090b() ? CompoundButton.class : Button.class).getName();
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
    private void m11083i() {
        if (m11088d()) {
            C0507i.m25462l(this, this.f18457k, null, null, null);
        } else if (m11089c()) {
            C0507i.m25462l(this, null, null, this.f18457k, null);
        } else if (!m11087e()) {
        } else {
            C0507i.m25462l(this, null, this.f18457k, null, null);
        }
    }

    /* renamed from: j */
    private void m11082j(boolean z) {
        Drawable drawable = this.f18457k;
        if (drawable != null) {
            Drawable mutate = C0485a.m25572r(drawable).mutate();
            this.f18457k = mutate;
            C0485a.m25575o(mutate, this.f18456j);
            PorterDuff.Mode mode = this.f18455i;
            if (mode != null) {
                C0485a.m25574p(this.f18457k, mode);
            }
            int i = this.f18458l;
            if (i == 0) {
                i = this.f18457k.getIntrinsicWidth();
            }
            int i2 = this.f18458l;
            if (i2 == 0) {
                i2 = this.f18457k.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f18457k;
            int i3 = this.f18459m;
            int i4 = this.f18460n;
            drawable2.setBounds(i3, i4, i + i3, i2 + i4);
        }
        if (z) {
            m11083i();
            return;
        }
        Drawable[] m25473a = C0507i.m25473a(this);
        boolean z2 = false;
        Drawable drawable3 = m25473a[0];
        Drawable drawable4 = m25473a[1];
        Drawable drawable5 = m25473a[2];
        if ((m11088d() && drawable3 != this.f18457k) || ((m11089c() && drawable5 != this.f18457k) || (m11087e() && drawable4 != this.f18457k))) {
            z2 = true;
        }
        if (!z2) {
            return;
        }
        m11083i();
    }

    /* renamed from: k */
    private void m11081k(int i, int i2) {
        if (this.f18457k == null || getLayout() == null) {
            return;
        }
        if (!m11088d() && !m11089c()) {
            if (!m11087e()) {
                return;
            }
            this.f18459m = 0;
            if (this.f18464r == 16) {
                this.f18460n = 0;
                m11082j(false);
                return;
            }
            int i3 = this.f18458l;
            if (i3 == 0) {
                i3 = this.f18457k.getIntrinsicHeight();
            }
            int textHeight = (((((i2 - getTextHeight()) - getPaddingTop()) - i3) - this.f18461o) - getPaddingBottom()) / 2;
            if (this.f18460n == textHeight) {
                return;
            }
            this.f18460n = textHeight;
            m11082j(false);
        }
        this.f18460n = 0;
        int i4 = this.f18464r;
        boolean z = true;
        if (i4 == 1 || i4 == 3) {
            this.f18459m = 0;
            m11082j(false);
            return;
        }
        int i5 = this.f18458l;
        if (i5 == 0) {
            i5 = this.f18457k.getIntrinsicWidth();
        }
        int textWidth = (((((i - getTextWidth()) - C1158w.m22636F(this)) - i5) - this.f18461o) - C1158w.m22634G(this)) / 2;
        boolean m11086f = m11086f();
        if (this.f18464r != 4) {
            z = false;
        }
        if (m11086f != z) {
            textWidth = -textWidth;
        }
        if (this.f18459m == textWidth) {
            return;
        }
        this.f18459m = textWidth;
        m11082j(false);
    }

    /* renamed from: a */
    public void m11091a(AbstractC4797a abstractC4797a) {
        this.f18453g.add(abstractC4797a);
    }

    /* renamed from: b */
    public boolean m11090b() {
        C4807a c4807a = this.f18452f;
        return c4807a != null && c4807a.m11016p();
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
        if (m11085g()) {
            return this.f18452f.m11030b();
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f18457k;
    }

    public int getIconGravity() {
        return this.f18464r;
    }

    public int getIconPadding() {
        return this.f18461o;
    }

    public int getIconSize() {
        return this.f18458l;
    }

    public ColorStateList getIconTint() {
        return this.f18456j;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f18455i;
    }

    public int getInsetBottom() {
        return this.f18452f.m11029c();
    }

    public int getInsetTop() {
        return this.f18452f.m11028d();
    }

    public ColorStateList getRippleColor() {
        if (m11085g()) {
            return this.f18452f.m11024h();
        }
        return null;
    }

    public C2638m getShapeAppearanceModel() {
        if (m11085g()) {
            return this.f18452f.m11023i();
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (m11085g()) {
            return this.f18452f.m11022j();
        }
        return null;
    }

    public int getStrokeWidth() {
        if (m11085g()) {
            return this.f18452f.m11021k();
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, p006b.p028g.p038l.AbstractC1156u
    public ColorStateList getSupportBackgroundTintList() {
        return m11085g() ? this.f18452f.m11020l() : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.AppCompatButton, p006b.p028g.p038l.AbstractC1156u
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return m11085g() ? this.f18452f.m11019m() : super.getSupportBackgroundTintMode();
    }

    /* renamed from: h */
    public void m11084h(AbstractC4797a abstractC4797a) {
        this.f18453g.remove(abstractC4797a);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f18462p;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (m11085g()) {
            C2634i.m17546f(this, this.f18452f.m11026f());
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (m11090b()) {
            Button.mergeDrawableStates(onCreateDrawableState, f18449c);
        }
        if (isChecked()) {
            Button.mergeDrawableStates(onCreateDrawableState, f18450d);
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
        accessibilityNodeInfo.setCheckable(m11090b());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        C4807a c4807a;
        super.onLayout(z, i, i2, i3, i4);
        if (Build.VERSION.SDK_INT != 21 || (c4807a = this.f18452f) == null) {
            return;
        }
        c4807a.m11034H(i4 - i2, i3 - i);
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C4799c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C4799c c4799c = (C4799c) parcelable;
        super.onRestoreInstanceState(c4799c.m22495n());
        setChecked(c4799c.f18465c);
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        C4799c c4799c = new C4799c(super.onSaveInstanceState());
        c4799c.f18465c = this.f18462p;
        return c4799c;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m11081k(i, i2);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        m11081k(getMeasuredWidth(), getMeasuredHeight());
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
        if (m11085g()) {
            this.f18452f.m11014r(i);
        } else {
            super.setBackgroundColor(i);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (m11085g()) {
            if (drawable == getBackground()) {
                getBackground().setState(drawable.getState());
                return;
            } else {
                Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
                this.f18452f.m11013s();
            }
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(int i) {
        setBackgroundDrawable(i != 0 ? C0881a.m23785d(getContext(), i) : null);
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
        if (m11085g()) {
            this.f18452f.m11012t(z);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (!m11090b() || !isEnabled() || this.f18462p == z) {
            return;
        }
        this.f18462p = z;
        refreshDrawableState();
        if (this.f18463q) {
            return;
        }
        this.f18463q = true;
        Iterator<AbstractC4797a> it = this.f18453g.iterator();
        while (it.hasNext()) {
            it.next().mo11049a(this, this.f18462p);
        }
        this.f18463q = false;
    }

    public void setCornerRadius(int i) {
        if (m11085g()) {
            this.f18452f.m11011u(i);
        }
    }

    public void setCornerRadiusResource(int i) {
        if (m11085g()) {
            setCornerRadius(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        if (m11085g()) {
            this.f18452f.m11026f().m17593Z(f);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f18457k != drawable) {
            this.f18457k = drawable;
            m11082j(true);
            m11081k(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i) {
        if (this.f18464r != i) {
            this.f18464r = i;
            m11081k(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i) {
        if (this.f18461o != i) {
            this.f18461o = i;
            setCompoundDrawablePadding(i);
        }
    }

    public void setIconResource(int i) {
        setIcon(i != 0 ? C0881a.m23785d(getContext(), i) : null);
    }

    public void setIconSize(int i) {
        if (i >= 0) {
            if (this.f18458l == i) {
                return;
            }
            this.f18458l = i;
            m11082j(true);
            return;
        }
        throw new IllegalArgumentException("iconSize cannot be less than 0");
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f18456j != colorStateList) {
            this.f18456j = colorStateList;
            m11082j(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f18455i != mode) {
            this.f18455i = mode;
            m11082j(false);
        }
    }

    public void setIconTintResource(int i) {
        setIconTint(C0881a.m23786c(getContext(), i));
    }

    public void setInsetBottom(int i) {
        this.f18452f.m11010v(i);
    }

    public void setInsetTop(int i) {
        this.f18452f.m11009w(i);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    /* renamed from: setOnPressedChangeListenerInternal */
    public void m11080x3df6d7c2(AbstractC4798b abstractC4798b) {
        this.f18454h = abstractC4798b;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        AbstractC4798b abstractC4798b = this.f18454h;
        if (abstractC4798b != null) {
            abstractC4798b.mo11042a(this, z);
        }
        super.setPressed(z);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (m11085g()) {
            this.f18452f.m11008x(colorStateList);
        }
    }

    public void setRippleColorResource(int i) {
        if (m11085g()) {
            setRippleColor(C0881a.m23786c(getContext(), i));
        }
    }

    @Override // p063c.p120j.p121a.p168b.p182y.AbstractC2654p
    public void setShapeAppearanceModel(C2638m c2638m) {
        if (m11085g()) {
            this.f18452f.m11007y(c2638m);
            return;
        }
        throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
    }

    /* renamed from: setShouldDrawSurfaceColorStroke */
    public void m11079x49284c07(boolean z) {
        if (m11085g()) {
            this.f18452f.m11006z(z);
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (m11085g()) {
            this.f18452f.m11041A(colorStateList);
        }
    }

    public void setStrokeColorResource(int i) {
        if (m11085g()) {
            setStrokeColor(C0881a.m23786c(getContext(), i));
        }
    }

    public void setStrokeWidth(int i) {
        if (m11085g()) {
            this.f18452f.m11040B(i);
        }
    }

    public void setStrokeWidthResource(int i) {
        if (m11085g()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, p006b.p028g.p038l.AbstractC1156u
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (m11085g()) {
            this.f18452f.m11039C(colorStateList);
        } else {
            super.setSupportBackgroundTintList(colorStateList);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, p006b.p028g.p038l.AbstractC1156u
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (m11085g()) {
            this.f18452f.m11038D(mode);
        } else {
            super.setSupportBackgroundTintMode(mode);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f18462p);
    }
}
