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
import com.google.android.material.internal.C4883n;
import com.google.android.material.internal.C4889s;
import com.google.android.material.theme.p325a.C5035a;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p006b.p007a.p008k.p009a.C0873a;
import p006b.p028g.p038l.C1150w;
import p006b.p042i.p043a.AbstractC1171a;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2558k;
import p063c.p118i.p119a.p166b.C2559l;
import p063c.p118i.p119a.p166b.p177v.C2587c;
import p063c.p118i.p119a.p166b.p180y.AbstractC2630p;
import p063c.p118i.p119a.p166b.p180y.C2610i;
import p063c.p118i.p119a.p166b.p180y.C2614m;

/* loaded from: classes.dex */
public class MaterialButton extends AppCompatButton implements Checkable, AbstractC2630p {

    /* renamed from: c */
    private static final int[] f18276c = {16842911};

    /* renamed from: d */
    private static final int[] f18277d = {16842912};

    /* renamed from: e */
    private static final int f18278e = C2558k.f11172t;

    /* renamed from: f */
    private final C4734a f18279f;

    /* renamed from: g */
    private final LinkedHashSet<AbstractC4724a> f18280g;

    /* renamed from: h */
    private AbstractC4725b f18281h;

    /* renamed from: i */
    private PorterDuff.Mode f18282i;

    /* renamed from: j */
    private ColorStateList f18283j;

    /* renamed from: k */
    private Drawable f18284k;

    /* renamed from: l */
    private int f18285l;

    /* renamed from: m */
    private int f18286m;

    /* renamed from: n */
    private int f18287n;

    /* renamed from: o */
    private int f18288o;

    /* renamed from: p */
    private boolean f18289p;

    /* renamed from: q */
    private boolean f18290q;

    /* renamed from: r */
    private int f18291r;

    /* renamed from: com.google.android.material.button.MaterialButton$a */
    /* loaded from: classes.dex */
    public interface AbstractC4724a {
        /* renamed from: a */
        void mo10139a(MaterialButton materialButton, boolean z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.button.MaterialButton$b */
    /* loaded from: classes.dex */
    public interface AbstractC4725b {
        /* renamed from: a */
        void mo10132a(MaterialButton materialButton, boolean z);
    }

    /* renamed from: com.google.android.material.button.MaterialButton$c */
    /* loaded from: classes.dex */
    public static class C4726c extends AbstractC1171a {
        public static final Parcelable.Creator<C4726c> CREATOR = new C4727a();

        /* renamed from: c */
        boolean f18292c;

        /* renamed from: com.google.android.material.button.MaterialButton$c$a */
        /* loaded from: classes.dex */
        static class C4727a implements Parcelable.ClassLoaderCreator<C4726c> {
            C4727a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C4726c createFromParcel(Parcel parcel) {
                return new C4726c(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C4726c createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C4726c(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C4726c[] newArray(int i) {
                return new C4726c[i];
            }
        }

        public C4726c(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                C4726c.class.getClassLoader();
            }
            m10168C(parcel);
        }

        public C4726c(Parcelable parcelable) {
            super(parcelable);
        }

        /* renamed from: C */
        private void m10168C(Parcel parcel) {
            boolean z = true;
            if (parcel.readInt() != 1) {
                z = false;
            }
            this.f18292c = z;
        }

        @Override // p006b.p042i.p043a.AbstractC1171a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f18292c ? 1 : 0);
        }
    }

    public MaterialButton(Context context) {
        this(context, null);
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2549b.f10868A);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MaterialButton(Context context, AttributeSet attributeSet, int i) {
        super(C5035a.m8626c(context, attributeSet, i, r6), attributeSet, i);
        int i2 = f18278e;
        this.f18280g = new LinkedHashSet<>();
        boolean z = false;
        this.f18289p = false;
        this.f18290q = false;
        Context context2 = getContext();
        TypedArray m9304h = C4883n.m9304h(context2, attributeSet, C2559l.f11216D3, i, i2, new int[0]);
        this.f18288o = m9304h.getDimensionPixelSize(C2559l.f11348Q3, 0);
        this.f18282i = C4889s.m9286i(m9304h.getInt(C2559l.f11378T3, -1), PorterDuff.Mode.SRC_IN);
        this.f18283j = C2587c.m16646a(getContext(), m9304h, C2559l.f11368S3);
        this.f18284k = C2587c.m16643d(getContext(), m9304h, C2559l.f11328O3);
        this.f18291r = m9304h.getInteger(C2559l.f11338P3, 1);
        this.f18285l = m9304h.getDimensionPixelSize(C2559l.f11358R3, 0);
        C4734a c4734a = new C4734a(this, C2614m.m16531e(context2, attributeSet, i, i2).m16488m());
        this.f18279f = c4734a;
        c4734a.m10105q(m9304h);
        m9304h.recycle();
        setCompoundDrawablePadding(this.f18288o);
        m10172j(this.f18284k != null ? true : z);
    }

    /* renamed from: c */
    private boolean m10179c() {
        int i = this.f18291r;
        return i == 3 || i == 4;
    }

    /* renamed from: d */
    private boolean m10178d() {
        int i = this.f18291r;
        return i == 1 || i == 2;
    }

    /* renamed from: e */
    private boolean m10177e() {
        int i = this.f18291r;
        return i == 16 || i == 32;
    }

    /* renamed from: f */
    private boolean m10176f() {
        return C1150w.m21599B(this) == 1;
    }

    /* renamed from: g */
    private boolean m10175g() {
        C4734a c4734a = this.f18279f;
        return c4734a != null && !c4734a.m10107o();
    }

    private String getA11yClassName() {
        return (m10180b() ? CompoundButton.class : Button.class).getName();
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
    private void m10173i() {
        if (m10178d()) {
            C0507i.m24427l(this, this.f18284k, null, null, null);
        } else if (m10179c()) {
            C0507i.m24427l(this, null, null, this.f18284k, null);
        } else if (!m10177e()) {
        } else {
            C0507i.m24427l(this, null, this.f18284k, null, null);
        }
    }

    /* renamed from: j */
    private void m10172j(boolean z) {
        Drawable drawable = this.f18284k;
        if (drawable != null) {
            Drawable mutate = C0485a.m24537r(drawable).mutate();
            this.f18284k = mutate;
            C0485a.m24540o(mutate, this.f18283j);
            PorterDuff.Mode mode = this.f18282i;
            if (mode != null) {
                C0485a.m24539p(this.f18284k, mode);
            }
            int i = this.f18285l;
            if (i == 0) {
                i = this.f18284k.getIntrinsicWidth();
            }
            int i2 = this.f18285l;
            if (i2 == 0) {
                i2 = this.f18284k.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f18284k;
            int i3 = this.f18286m;
            int i4 = this.f18287n;
            drawable2.setBounds(i3, i4, i + i3, i2 + i4);
        }
        if (z) {
            m10173i();
            return;
        }
        Drawable[] m24438a = C0507i.m24438a(this);
        boolean z2 = false;
        Drawable drawable3 = m24438a[0];
        Drawable drawable4 = m24438a[1];
        Drawable drawable5 = m24438a[2];
        if ((m10178d() && drawable3 != this.f18284k) || ((m10179c() && drawable5 != this.f18284k) || (m10177e() && drawable4 != this.f18284k))) {
            z2 = true;
        }
        if (!z2) {
            return;
        }
        m10173i();
    }

    /* renamed from: k */
    private void m10171k(int i, int i2) {
        if (this.f18284k == null || getLayout() == null) {
            return;
        }
        if (!m10178d() && !m10179c()) {
            if (!m10177e()) {
                return;
            }
            this.f18286m = 0;
            if (this.f18291r == 16) {
                this.f18287n = 0;
                m10172j(false);
                return;
            }
            int i3 = this.f18285l;
            if (i3 == 0) {
                i3 = this.f18284k.getIntrinsicHeight();
            }
            int textHeight = (((((i2 - getTextHeight()) - getPaddingTop()) - i3) - this.f18288o) - getPaddingBottom()) / 2;
            if (this.f18287n == textHeight) {
                return;
            }
            this.f18287n = textHeight;
            m10172j(false);
        }
        this.f18287n = 0;
        int i4 = this.f18291r;
        boolean z = true;
        if (i4 == 1 || i4 == 3) {
            this.f18286m = 0;
            m10172j(false);
            return;
        }
        int i5 = this.f18285l;
        if (i5 == 0) {
            i5 = this.f18284k.getIntrinsicWidth();
        }
        int textWidth = (((((i - getTextWidth()) - C1150w.m21591F(this)) - i5) - this.f18288o) - C1150w.m21589G(this)) / 2;
        boolean m10176f = m10176f();
        if (this.f18291r != 4) {
            z = false;
        }
        if (m10176f != z) {
            textWidth = -textWidth;
        }
        if (this.f18286m == textWidth) {
            return;
        }
        this.f18286m = textWidth;
        m10172j(false);
    }

    /* renamed from: a */
    public void m10181a(AbstractC4724a abstractC4724a) {
        this.f18280g.add(abstractC4724a);
    }

    /* renamed from: b */
    public boolean m10180b() {
        C4734a c4734a = this.f18279f;
        return c4734a != null && c4734a.m10106p();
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
        if (m10175g()) {
            return this.f18279f.m10120b();
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f18284k;
    }

    public int getIconGravity() {
        return this.f18291r;
    }

    public int getIconPadding() {
        return this.f18288o;
    }

    public int getIconSize() {
        return this.f18285l;
    }

    public ColorStateList getIconTint() {
        return this.f18283j;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f18282i;
    }

    public int getInsetBottom() {
        return this.f18279f.m10119c();
    }

    public int getInsetTop() {
        return this.f18279f.m10118d();
    }

    public ColorStateList getRippleColor() {
        if (m10175g()) {
            return this.f18279f.m10114h();
        }
        return null;
    }

    public C2614m getShapeAppearanceModel() {
        if (m10175g()) {
            return this.f18279f.m10113i();
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (m10175g()) {
            return this.f18279f.m10112j();
        }
        return null;
    }

    public int getStrokeWidth() {
        if (m10175g()) {
            return this.f18279f.m10111k();
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, p006b.p028g.p038l.AbstractC1148u
    public ColorStateList getSupportBackgroundTintList() {
        return m10175g() ? this.f18279f.m10110l() : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.AppCompatButton, p006b.p028g.p038l.AbstractC1148u
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return m10175g() ? this.f18279f.m10109m() : super.getSupportBackgroundTintMode();
    }

    /* renamed from: h */
    public void m10174h(AbstractC4724a abstractC4724a) {
        this.f18280g.remove(abstractC4724a);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f18289p;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (m10175g()) {
            C2610i.m16539f(this, this.f18279f.m10116f());
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (m10180b()) {
            Button.mergeDrawableStates(onCreateDrawableState, f18276c);
        }
        if (isChecked()) {
            Button.mergeDrawableStates(onCreateDrawableState, f18277d);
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
        accessibilityNodeInfo.setCheckable(m10180b());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        C4734a c4734a;
        super.onLayout(z, i, i2, i3, i4);
        if (Build.VERSION.SDK_INT != 21 || (c4734a = this.f18279f) == null) {
            return;
        }
        c4734a.m10124H(i4 - i2, i3 - i);
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C4726c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C4726c c4726c = (C4726c) parcelable;
        super.onRestoreInstanceState(c4726c.m21450l());
        setChecked(c4726c.f18292c);
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        C4726c c4726c = new C4726c(super.onSaveInstanceState());
        c4726c.f18292c = this.f18289p;
        return c4726c;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m10171k(i, i2);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        m10171k(getMeasuredWidth(), getMeasuredHeight());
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
        if (m10175g()) {
            this.f18279f.m10104r(i);
        } else {
            super.setBackgroundColor(i);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (m10175g()) {
            if (drawable == getBackground()) {
                getBackground().setState(drawable.getState());
                return;
            } else {
                Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
                this.f18279f.m10103s();
            }
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(int i) {
        setBackgroundDrawable(i != 0 ? C0873a.m22740d(getContext(), i) : null);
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
        if (m10175g()) {
            this.f18279f.m10102t(z);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (!m10180b() || !isEnabled() || this.f18289p == z) {
            return;
        }
        this.f18289p = z;
        refreshDrawableState();
        if (this.f18290q) {
            return;
        }
        this.f18290q = true;
        Iterator<AbstractC4724a> it = this.f18280g.iterator();
        while (it.hasNext()) {
            it.next().mo10139a(this, this.f18289p);
        }
        this.f18290q = false;
    }

    public void setCornerRadius(int i) {
        if (m10175g()) {
            this.f18279f.m10101u(i);
        }
    }

    public void setCornerRadiusResource(int i) {
        if (m10175g()) {
            setCornerRadius(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        if (m10175g()) {
            this.f18279f.m10116f().m16586Z(f);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f18284k != drawable) {
            this.f18284k = drawable;
            m10172j(true);
            m10171k(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i) {
        if (this.f18291r != i) {
            this.f18291r = i;
            m10171k(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i) {
        if (this.f18288o != i) {
            this.f18288o = i;
            setCompoundDrawablePadding(i);
        }
    }

    public void setIconResource(int i) {
        setIcon(i != 0 ? C0873a.m22740d(getContext(), i) : null);
    }

    public void setIconSize(int i) {
        if (i >= 0) {
            if (this.f18285l == i) {
                return;
            }
            this.f18285l = i;
            m10172j(true);
            return;
        }
        throw new IllegalArgumentException("iconSize cannot be less than 0");
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f18283j != colorStateList) {
            this.f18283j = colorStateList;
            m10172j(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f18282i != mode) {
            this.f18282i = mode;
            m10172j(false);
        }
    }

    public void setIconTintResource(int i) {
        setIconTint(C0873a.m22741c(getContext(), i));
    }

    public void setInsetBottom(int i) {
        this.f18279f.m10100v(i);
    }

    public void setInsetTop(int i) {
        this.f18279f.m10099w(i);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    /* renamed from: setOnPressedChangeListenerInternal */
    public void m10170x3df6d7c2(AbstractC4725b abstractC4725b) {
        this.f18281h = abstractC4725b;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        AbstractC4725b abstractC4725b = this.f18281h;
        if (abstractC4725b != null) {
            abstractC4725b.mo10132a(this, z);
        }
        super.setPressed(z);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (m10175g()) {
            this.f18279f.m10098x(colorStateList);
        }
    }

    public void setRippleColorResource(int i) {
        if (m10175g()) {
            setRippleColor(C0873a.m22741c(getContext(), i));
        }
    }

    @Override // p063c.p118i.p119a.p166b.p180y.AbstractC2630p
    public void setShapeAppearanceModel(C2614m c2614m) {
        if (m10175g()) {
            this.f18279f.m10097y(c2614m);
            return;
        }
        throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
    }

    /* renamed from: setShouldDrawSurfaceColorStroke */
    public void m10169x49284c07(boolean z) {
        if (m10175g()) {
            this.f18279f.m10096z(z);
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (m10175g()) {
            this.f18279f.m10131A(colorStateList);
        }
    }

    public void setStrokeColorResource(int i) {
        if (m10175g()) {
            setStrokeColor(C0873a.m22741c(getContext(), i));
        }
    }

    public void setStrokeWidth(int i) {
        if (m10175g()) {
            this.f18279f.m10130B(i);
        }
    }

    public void setStrokeWidthResource(int i) {
        if (m10175g()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, p006b.p028g.p038l.AbstractC1148u
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (m10175g()) {
            this.f18279f.m10129C(colorStateList);
        } else {
            super.setSupportBackgroundTintList(colorStateList);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, p006b.p028g.p038l.AbstractC1148u
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (m10175g()) {
            this.f18279f.m10128D(mode);
        } else {
            super.setSupportBackgroundTintMode(mode);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f18289p);
    }
}
