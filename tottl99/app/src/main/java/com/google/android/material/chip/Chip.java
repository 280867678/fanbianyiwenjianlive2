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
import androidx.appcompat.widget.AppCompatCheckBox;
import com.google.android.material.chip.C4724a;
import com.google.android.material.internal.C4859n;
import com.google.android.material.internal.C4865s;
import com.google.android.material.theme.p326a.C5011a;
import com.umeng.analytics.pro.C6448am;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import p006b.p028g.p038l.C1132w;
import p006b.p028g.p038l.p039f0.C1098c;
import p006b.p042i.p044b.AbstractC1156a;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2539j;
import p063c.p118i.p119a.p166b.C2540k;
import p063c.p118i.p119a.p166b.C2541l;
import p063c.p118i.p119a.p166b.p168m.C2549h;
import p063c.p118i.p119a.p166b.p177v.AbstractC2574f;
import p063c.p118i.p119a.p166b.p177v.C2569c;
import p063c.p118i.p119a.p166b.p177v.C2570d;
import p063c.p118i.p119a.p166b.p178w.C2578b;
import p063c.p118i.p119a.p166b.p180y.AbstractC2612p;
import p063c.p118i.p119a.p166b.p180y.C2592i;
import p063c.p118i.p119a.p166b.p180y.C2596m;

/* loaded from: classes.dex */
public class Chip extends AppCompatCheckBox implements C4724a.AbstractC4725a, AbstractC2612p {

    /* renamed from: d */
    private static final int f18356d = C2540k.f11169w;

    /* renamed from: e */
    private static final Rect f18357e = new Rect();

    /* renamed from: f */
    private static final int[] f18358f = {16842913};

    /* renamed from: g */
    private static final int[] f18359g = {16842911};

    /* renamed from: h */
    private C4724a f18360h;

    /* renamed from: i */
    private InsetDrawable f18361i;

    /* renamed from: j */
    private RippleDrawable f18362j;

    /* renamed from: k */
    private View.OnClickListener f18363k;

    /* renamed from: l */
    private CompoundButton.OnCheckedChangeListener f18364l;

    /* renamed from: m */
    private boolean f18365m;

    /* renamed from: n */
    private boolean f18366n;

    /* renamed from: o */
    private boolean f18367o;

    /* renamed from: p */
    private boolean f18368p;

    /* renamed from: q */
    private boolean f18369q;

    /* renamed from: r */
    private int f18370r;

    /* renamed from: s */
    private int f18371s;

    /* renamed from: t */
    private final C4718c f18372t;

    /* renamed from: u */
    private final Rect f18373u;

    /* renamed from: v */
    private final RectF f18374v;

    /* renamed from: w */
    private final AbstractC2574f f18375w;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.chip.Chip$a */
    /* loaded from: classes.dex */
    public class C4716a extends AbstractC2574f {
        C4716a() {
            Chip.this = r1;
        }

        @Override // p063c.p118i.p119a.p166b.p177v.AbstractC2574f
        /* renamed from: a */
        public void mo9244a(int i) {
        }

        @Override // p063c.p118i.p119a.p166b.p177v.AbstractC2574f
        /* renamed from: b */
        public void mo9245b(Typeface typeface, boolean z) {
            Chip chip = Chip.this;
            chip.setText(chip.f18360h.mo16918R2() ? Chip.this.f18360h.mo16963n1() : Chip.this.getText());
            Chip.this.requestLayout();
            Chip.this.invalidate();
        }
    }

    /* renamed from: com.google.android.material.chip.Chip$b */
    /* loaded from: classes.dex */
    public class C4717b extends ViewOutlineProvider {
        C4717b() {
            Chip.this = r1;
        }

        @Override // android.view.ViewOutlineProvider
        @TargetApi(21)
        public void getOutline(View view, Outline outline) {
            if (Chip.this.f18360h != null) {
                Chip.this.f18360h.getOutline(outline);
            } else {
                outline.setAlpha(0.0f);
            }
        }
    }

    /* renamed from: com.google.android.material.chip.Chip$c */
    /* loaded from: classes.dex */
    public class C4718c extends AbstractC1156a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4718c(Chip chip) {
            super(chip);
            Chip.this = r1;
        }

        @Override // p006b.p042i.p044b.AbstractC1156a
        /* renamed from: B */
        protected int mo6146B(float f, float f2) {
            return (!Chip.this.m20908n() || !Chip.this.getCloseIconTouchBounds().contains(f, f2)) ? 0 : 1;
        }

        @Override // p006b.p042i.p044b.AbstractC1156a
        /* renamed from: C */
        protected void mo6147C(List<Integer> list) {
            list.add(0);
            if (!Chip.this.m20908n() || !Chip.this.mo16742s() || Chip.this.f18363k == null) {
                return;
            }
            list.add(1);
        }

        @Override // p006b.p042i.p044b.AbstractC1156a
        /* renamed from: L */
        protected boolean mo6152L(int i, int i2, Bundle bundle) {
            if (i2 == 16) {
                if (i == 0) {
                    return Chip.this.performClick();
                }
                if (i != 1) {
                    return false;
                }
                return Chip.this.mo16837t();
            }
            return false;
        }

        @Override // p006b.p042i.p044b.AbstractC1156a
        /* renamed from: O */
        protected void mo6155O(C1098c c1098c) {
            c1098c.mo6014a0(Chip.this.mo16741r());
            c1098c.mo6020d0(Chip.this.isClickable());
            c1098c.mo6018c0((Chip.this.mo16741r() || Chip.this.isClickable()) ? Chip.this.mo16741r() ? "android.widget.CompoundButton" : "android.widget.Button" : "android.view.View");
            CharSequence text = Chip.this.getText();
            if (Build.VERSION.SDK_INT >= 23) {
                c1098c.mo5992D0(text);
            } else {
                c1098c.mo6025g0(text);
            }
        }

        @Override // p006b.p042i.p044b.AbstractC1156a
        /* renamed from: P */
        protected void mo6156P(int i, C1098c c1098c) {
            CharSequence charSequence = "";
            if (i != 1) {
                c1098c.mo6025g0(charSequence);
                c1098c.mo6010X(Chip.f18357e);
                return;
            }
            CharSequence closeIconContentDescription = Chip.this.getCloseIconContentDescription();
            if (closeIconContentDescription == null) {
                CharSequence text = Chip.this.getText();
                Context context = Chip.this.getContext();
                int i2 = C2539j.f11128t;
                Object[] objArr = new Object[1];
                if (!TextUtils.isEmpty(text)) {
                    charSequence = text;
                }
                objArr[0] = charSequence;
                closeIconContentDescription = context.getString(i2, objArr).trim();
            }
            c1098c.mo6025g0(closeIconContentDescription);
            c1098c.mo6010X(Chip.this.getCloseIconTouchBoundsInt());
            c1098c.mo6015b(C1098c.C1099a.f5731e);
            c1098c.mo6029i0(Chip.this.isEnabled());
        }

        @Override // p006b.p042i.p044b.AbstractC1156a
        /* renamed from: Q */
        protected void mo6157Q(int i, boolean z) {
            if (i == 1) {
                Chip.this.f18368p = z;
                Chip.this.refreshDrawableState();
            }
        }
    }

    public Chip(Context context) {
        this(context, null);
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2531b.f10898j);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Chip(Context context, AttributeSet attributeSet, int i) {
        super(C5011a.m22460c(context, attributeSet, i, r4), attributeSet, i);
        int i2 = f18356d;
        this.f18373u = new Rect();
        this.f18374v = new RectF();
        this.f18375w = new C4716a();
        Context context2 = getContext();
        m20896C(attributeSet);
        C4724a m20950B0 = C4724a.m20950B0(context2, attributeSet, i, i2);
        m20909o(context2, attributeSet, i);
        setChipDrawable(m20950B0);
        m20950B0.mo9302Z(C1132w.m6336w(this));
        TypedArray m21717h = C4859n.m21717h(context2, attributeSet, C2541l.f11259I0, i, i2, new int[0]);
        if (Build.VERSION.SDK_INT < 23) {
            setTextColor(C2569c.m12773a(context2, m21717h, C2541l.f11289L0));
        }
        boolean hasValue = m21717h.hasValue(C2541l.f11660u1);
        m21717h.recycle();
        this.f18372t = new C4718c(this);
        m20914x();
        if (!hasValue) {
            m20910p();
        }
        setChecked(this.f18365m);
        setText(m20950B0.mo16963n1());
        setEllipsize(m20950B0.mo16951h1());
        m20895B();
        if (!this.f18360h.mo16918R2()) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        m20894A();
        if (mo16838v()) {
            setMinHeight(this.f18371s);
        }
        this.f18370r = C1132w.m6249B(this);
    }

    /* renamed from: A */
    private void m20894A() {
        C4724a c4724a;
        if (TextUtils.isEmpty(getText()) || (c4724a = this.f18360h) == null) {
            return;
        }
        int mo16910P0 = (int) (c4724a.mo16910P0() + this.f18360h.mo16969p1() + this.f18360h.mo16985w0());
        int mo16923U0 = (int) (this.f18360h.mo16923U0() + this.f18360h.mo16971q1() + this.f18360h.mo16974s0());
        if (this.f18361i != null) {
            Rect rect = new Rect();
            this.f18361i.getPadding(rect);
            mo16923U0 += rect.left;
            mo16910P0 += rect.right;
        }
        C1132w.m6252C0(this, mo16923U0, getPaddingTop(), mo16910P0, getPaddingBottom());
    }

    /* renamed from: B */
    private void m20895B() {
        TextPaint paint = getPaint();
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            paint.drawableState = c4724a.getState();
        }
        C2570d textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.mo9252j(getContext(), paint, this.f18375w);
        }
    }

    /* renamed from: C */
    private void m20896C(AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) == 8388627) {
            return;
        }
        Log.w("Chip", "Chip text must be vertically center and start aligned");
    }

    public RectF getCloseIconTouchBounds() {
        this.f18374v.setEmpty();
        if (m20908n() && this.f18363k != null) {
            this.f18360h.mo16943e1(this.f18374v);
        }
        return this.f18374v;
    }

    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.f18373u.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.f18373u;
    }

    private C2570d getTextAppearance() {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            return c4724a.mo16965o1();
        }
        return null;
    }

    /* renamed from: i */
    private void m20904i(C4724a c4724a) {
        c4724a.mo16984v2(this);
    }

    /* renamed from: j */
    private int[] m20905j() {
        int i = 0;
        int i2 = isEnabled() ? 1 : 0;
        if (this.f18368p) {
            i2++;
        }
        if (this.f18367o) {
            i2++;
        }
        if (this.f18366n) {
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
        if (this.f18368p) {
            iArr[i] = 16842908;
            i++;
        }
        if (this.f18367o) {
            iArr[i] = 16843623;
            i++;
        }
        if (this.f18366n) {
            iArr[i] = 16842919;
            i++;
        }
        if (isChecked()) {
            iArr[i] = 16842913;
        }
        return iArr;
    }

    /* renamed from: l */
    private void m20906l() {
        if (getBackgroundDrawable() == this.f18361i && this.f18360h.getCallback() == null) {
            this.f18360h.setCallback(this.f18361i);
        }
    }

    @SuppressLint({"PrivateApi"})
    /* renamed from: m */
    private boolean m20907m(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 10) {
            try {
                Field declaredField = AbstractC1156a.class.getDeclaredField(C6448am.f24021ax);
                declaredField.setAccessible(true);
                if (((Integer) declaredField.get(this.f18372t)).intValue() != Integer.MIN_VALUE) {
                    Method declaredMethod = AbstractC1156a.class.getDeclaredMethod("X", Integer.TYPE);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(this.f18372t, Integer.MIN_VALUE);
                    return true;
                }
            } catch (IllegalAccessException | NoSuchFieldException | NoSuchMethodException | InvocationTargetException e) {
                Log.e("Chip", "Unable to send Accessibility Exit event", e);
            }
        }
        return false;
    }

    /* renamed from: n */
    public boolean m20908n() {
        C4724a c4724a = this.f18360h;
        return (c4724a == null || c4724a.mo16929X0() == null) ? false : true;
    }

    /* renamed from: o */
    private void m20909o(Context context, AttributeSet attributeSet, int i) {
        TypedArray m21717h = C4859n.m21717h(context, attributeSet, C2541l.f11259I0, i, f18356d, new int[0]);
        this.f18369q = m21717h.getBoolean(C2541l.f11605p1, false);
        this.f18371s = (int) Math.ceil(m21717h.getDimension(C2541l.f11473d1, (float) Math.ceil(C4865s.m21733c(getContext(), 48))));
        m21717h.recycle();
    }

    /* renamed from: p */
    private void m20910p() {
        if (Build.VERSION.SDK_INT >= 21) {
            setOutlineProvider(new C4717b());
        }
    }

    /* renamed from: q */
    private void m20911q(int i, int i2, int i3, int i4) {
        this.f18361i = new InsetDrawable((Drawable) this.f18360h, i, i2, i3, i4);
    }

    private void setCloseIconHovered(boolean z) {
        if (this.f18367o != z) {
            this.f18367o = z;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z) {
        if (this.f18366n != z) {
            this.f18366n = z;
            refreshDrawableState();
        }
    }

    /* renamed from: u */
    private void m20912u() {
        if (this.f18361i != null) {
            this.f18361i = null;
            setMinWidth(0);
            setMinHeight((int) getChipMinHeight());
            m20915y();
        }
    }

    /* renamed from: w */
    private void m20913w(C4724a c4724a) {
        if (c4724a != null) {
            c4724a.mo16984v2(null);
        }
    }

    /* renamed from: x */
    private void m20914x() {
        C1132w.m6319n0(this, (!m20908n() || !mo16742s() || this.f18363k == null) ? null : this.f18372t);
    }

    /* renamed from: y */
    private void m20915y() {
        if (C2578b.f11821a) {
            m20916z();
            return;
        }
        this.f18360h.mo16915Q2(true);
        C1132w.m6327r0(this, getBackgroundDrawable());
        m20894A();
        m20906l();
    }

    /* renamed from: z */
    private void m20916z() {
        this.f18362j = new RippleDrawable(C2578b.m12805d(this.f18360h.mo16959l1()), getBackgroundDrawable(), null);
        this.f18360h.mo16915Q2(false);
        C1132w.m6327r0(this, this.f18362j);
        m20894A();
    }

    @Override // com.google.android.material.chip.C4724a.AbstractC4725a
    /* renamed from: a */
    public void mo16698a() {
        mo16732k(this.f18371s);
        requestLayout();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    @Override // android.view.View
    protected boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return m20907m(motionEvent) || this.f18372t.mo6162v(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f18372t.mo6163w(keyEvent) || this.f18372t.mo6145A() == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C4724a c4724a = this.f18360h;
        if ((c4724a == null || !c4724a.mo16983v1()) ? false : this.f18360h.mo16973r2(m20905j())) {
            invalidate();
        }
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f18361i;
        return insetDrawable == null ? this.f18360h : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            return c4724a.mo16898L0();
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            return c4724a.mo16901M0();
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            return c4724a.mo16904N0();
        }
        return null;
    }

    public float getChipCornerRadius() {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            return Math.max(0.0f, c4724a.mo16907O0());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f18360h;
    }

    public float getChipEndPadding() {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            return c4724a.mo16910P0();
        }
        return 0.0f;
    }

    public Drawable getChipIcon() {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            return c4724a.mo16913Q0();
        }
        return null;
    }

    public float getChipIconSize() {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            return c4724a.mo16916R0();
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            return c4724a.mo16919S0();
        }
        return null;
    }

    public float getChipMinHeight() {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            return c4724a.mo16921T0();
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            return c4724a.mo16923U0();
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            return c4724a.mo16925V0();
        }
        return null;
    }

    public float getChipStrokeWidth() {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            return c4724a.mo16927W0();
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            return c4724a.mo16929X0();
        }
        return null;
    }

    public CharSequence getCloseIconContentDescription() {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            return c4724a.mo16931Y0();
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            return c4724a.mo16933Z0();
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            return c4724a.mo16935a1();
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            return c4724a.mo16937b1();
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            return c4724a.mo16941d1();
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            return c4724a.mo16951h1();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(Rect rect) {
        if (this.f18372t.mo6145A() == 1 || this.f18372t.mo6164x() == 1) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    public C2549h getHideMotionSpec() {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            return c4724a.mo16952i1();
        }
        return null;
    }

    public float getIconEndPadding() {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            return c4724a.mo16955j1();
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            return c4724a.mo16957k1();
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            return c4724a.mo16959l1();
        }
        return null;
    }

    public C2596m getShapeAppearanceModel() {
        return this.f18360h.mo9288D();
    }

    public C2549h getShowMotionSpec() {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            return c4724a.mo16961m1();
        }
        return null;
    }

    public float getTextEndPadding() {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            return c4724a.mo16969p1();
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            return c4724a.mo16971q1();
        }
        return 0.0f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x007d, code lost:
        if (getMinWidth() != r6) goto L42;
     */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo16732k(int i) {
        this.f18371s = i;
        int i2 = 0;
        if (!mo16838v()) {
            if (this.f18361i != null) {
                m20912u();
            } else {
                m20915y();
            }
            return false;
        }
        int max = Math.max(0, i - this.f18360h.getIntrinsicHeight());
        int max2 = Math.max(0, i - this.f18360h.getIntrinsicWidth());
        if (max2 <= 0 && max <= 0) {
            if (this.f18361i != null) {
                m20912u();
            } else {
                m20915y();
            }
            return false;
        }
        int i3 = max2 > 0 ? max2 / 2 : 0;
        if (max > 0) {
            i2 = max / 2;
        }
        if (this.f18361i != null) {
            Rect rect = new Rect();
            this.f18361i.getPadding(rect);
            if (rect.top == i2 && rect.bottom == i2 && rect.left == i3 && rect.right == i3) {
                m20915y();
                return true;
            }
        }
        if (Build.VERSION.SDK_INT < 16) {
            setMinHeight(i);
        } else if (getMinHeight() != i) {
            setMinHeight(i);
        }
        setMinWidth(i);
        m20911q(i3, i2, i3, i2);
        m20915y();
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2592i.m12899f(this, this.f18360h);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (isChecked()) {
            CheckBox.mergeDrawableStates(onCreateDrawableState, f18358f);
        }
        if (mo16741r()) {
            CheckBox.mergeDrawableStates(onCreateDrawableState, f18359g);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        this.f18372t.mo6151K(z, i, rect);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        boolean contains;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 7) {
            if (actionMasked == 10) {
                contains = false;
            }
            return super.onHoverEvent(motionEvent);
        }
        contains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        setCloseIconHovered(contains);
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName((mo16741r() || isClickable()) ? mo16741r() ? "android.widget.CompoundButton" : "android.widget.Button" : "android.view.View");
        accessibilityNodeInfo.setCheckable(mo16741r());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            C1098c.m6090H0(accessibilityNodeInfo).mo6024f0(C1098c.C1101c.m6181a(chipGroup.mo17434b(this), 1, chipGroup.mo16841c() ? chipGroup.mo16852o(this) : -1, 1, false, isChecked()));
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    @TargetApi(24)
    public PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        if (!getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) || !isEnabled()) {
            return null;
        }
        return PointerIcon.getSystemIcon(getContext(), 1002);
    }

    @Override // android.widget.TextView, android.view.View
    @TargetApi(17)
    public void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        if (this.f18370r != i) {
            this.f18370r = i;
            m20894A();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001e, code lost:
        if (r0 != 3) goto L16;
     */
    @Override // android.widget.TextView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        boolean contains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (this.f18366n) {
                        if (!contains) {
                            setCloseIconPressed(false);
                        }
                        z = true;
                    }
                }
                z = false;
            } else if (this.f18366n) {
                mo16837t();
                z = true;
                setCloseIconPressed(false);
            }
            z = false;
            setCloseIconPressed(false);
        } else {
            if (contains) {
                setCloseIconPressed(true);
                z = true;
            }
            z = false;
        }
        return z || super.onTouchEvent(motionEvent);
    }

    /* renamed from: r */
    public boolean mo16741r() {
        C4724a c4724a = this.f18360h;
        return c4724a != null && c4724a.mo16980u1();
    }

    /* renamed from: s */
    public boolean mo16742s() {
        C4724a c4724a = this.f18360h;
        return c4724a != null && c4724a.mo16986w1();
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f18362j) {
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
        if (drawable == getBackgroundDrawable() || drawable == this.f18362j) {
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
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16882D1(z);
        }
    }

    public void setCheckableResource(int i) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16884E1(i);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        C4724a c4724a = this.f18360h;
        if (c4724a == null) {
            this.f18365m = z;
        } else if (!c4724a.mo16980u1()) {
        } else {
            boolean isChecked = isChecked();
            super.setChecked(z);
            if (isChecked == z || (onCheckedChangeListener = this.f18364l) == null) {
                return;
            }
            onCheckedChangeListener.onCheckedChanged(this, z);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16886F1(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z) {
        setCheckedIconVisible(z);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i) {
        setCheckedIconVisible(i);
    }

    public void setCheckedIconResource(int i) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16888G1(i);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16890H1(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16892I1(i);
        }
    }

    public void setCheckedIconVisible(int i) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16894J1(i);
        }
    }

    public void setCheckedIconVisible(boolean z) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16896K1(z);
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16899L1(colorStateList);
        }
    }

    public void setChipBackgroundColorResource(int i) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16902M1(i);
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16905N1(f);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16908O1(i);
        }
    }

    public void setChipDrawable(C4724a c4724a) {
        C4724a c4724a2 = this.f18360h;
        if (c4724a2 != c4724a) {
            m20913w(c4724a2);
            this.f18360h = c4724a;
            c4724a.mo16889G2(false);
            m20904i(this.f18360h);
            mo16732k(this.f18371s);
        }
    }

    public void setChipEndPadding(float f) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16911P1(f);
        }
    }

    public void setChipEndPaddingResource(int i) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16914Q1(i);
        }
    }

    public void setChipIcon(Drawable drawable) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16917R1(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z) {
        setChipIconVisible(z);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i) {
        setChipIconVisible(i);
    }

    public void setChipIconResource(int i) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16920S1(i);
        }
    }

    public void setChipIconSize(float f) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16922T1(f);
        }
    }

    public void setChipIconSizeResource(int i) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16924U1(i);
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16926V1(colorStateList);
        }
    }

    public void setChipIconTintResource(int i) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16928W1(i);
        }
    }

    public void setChipIconVisible(int i) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16930X1(i);
        }
    }

    public void setChipIconVisible(boolean z) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16932Y1(z);
        }
    }

    public void setChipMinHeight(float f) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16934Z1(f);
        }
    }

    public void setChipMinHeightResource(int i) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16936a2(i);
        }
    }

    public void setChipStartPadding(float f) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16938b2(f);
        }
    }

    public void setChipStartPaddingResource(int i) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16940c2(i);
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16942d2(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16944e2(i);
        }
    }

    public void setChipStrokeWidth(float f) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16945f2(f);
        }
    }

    public void setChipStrokeWidthResource(int i) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16946g2(i);
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i) {
        setText(getResources().getString(i));
    }

    public void setCloseIcon(Drawable drawable) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16953i2(drawable);
        }
        m20914x();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16956j2(charSequence);
        }
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z) {
        setCloseIconVisible(z);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i) {
        setCloseIconVisible(i);
    }

    public void setCloseIconEndPadding(float f) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16958k2(f);
        }
    }

    public void setCloseIconEndPaddingResource(int i) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16960l2(i);
        }
    }

    public void setCloseIconResource(int i) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16962m2(i);
        }
        m20914x();
    }

    public void setCloseIconSize(float f) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16964n2(f);
        }
    }

    public void setCloseIconSizeResource(int i) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16966o2(i);
        }
    }

    public void setCloseIconStartPadding(float f) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16970p2(f);
        }
    }

    /* renamed from: setCloseIconStartPaddingResource */
    public void m32967xa34d216c(int i) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16972q2(i);
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16976s2(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16979t2(i);
        }
    }

    public void setCloseIconVisible(int i) {
        setCloseIconVisible(getResources().getBoolean(i));
    }

    public void setCloseIconVisible(boolean z) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16981u2(z);
        }
        m20914x();
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable == null) {
            if (drawable3 != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable == null) {
            if (drawable3 != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i == 0) {
            if (i3 != 0) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(i, i2, i3, i4);
            return;
        }
        throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable == null) {
            if (drawable3 != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i == 0) {
            if (i3 != 0) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            super.setCompoundDrawablesWithIntrinsicBounds(i, i2, i3, i4);
            return;
        }
        throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable == null) {
            if (drawable3 != null) {
                throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
            }
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo9302Z(f);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f18360h == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        C4724a c4724a = this.f18360h;
        if (c4724a == null) {
            return;
        }
        c4724a.mo16987w2(truncateAt);
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        this.f18369q = z;
        mo16732k(this.f18371s);
    }

    @Override // android.widget.TextView
    public void setGravity(int i) {
        if (i != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i);
        }
    }

    public void setHideMotionSpec(C2549h c2549h) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16988x2(c2549h);
        }
    }

    public void setHideMotionSpecResource(int i) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16989y2(i);
        }
    }

    public void setIconEndPadding(float f) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16991z2(f);
        }
    }

    public void setIconEndPaddingResource(int i) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16878A2(i);
        }
    }

    public void setIconStartPadding(float f) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16880B2(f);
        }
    }

    public void setIconStartPaddingResource(int i) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16881C2(i);
        }
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        if (this.f18360h != null && Build.VERSION.SDK_INT >= 17) {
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
    public void setMaxWidth(int i) {
        super.setMaxWidth(i);
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16883D2(i);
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

    /* renamed from: setOnCheckedChangeListenerInternal */
    public void m32966x7da65987(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f18364l = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f18363k = onClickListener;
        m20914x();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16885E2(colorStateList);
        }
        if (!this.f18360h.mo16975s1()) {
            m20916z();
        }
    }

    public void setRippleColorResource(int i) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16887F2(i);
            if (this.f18360h.mo16975s1()) {
                return;
            }
            m20916z();
        }
    }

    @Override // p063c.p118i.p119a.p166b.p180y.AbstractC2612p
    public void setShapeAppearanceModel(C2596m c2596m) {
        this.f18360h.setShapeAppearanceModel(c2596m);
    }

    public void setShowMotionSpec(C2549h c2549h) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16891H2(c2549h);
        }
    }

    public void setShowMotionSpecResource(int i) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16893I2(i);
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
        C4724a c4724a = this.f18360h;
        if (c4724a == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(c4724a.mo16918R2() ? null : charSequence, bufferType);
        C4724a c4724a2 = this.f18360h;
        if (c4724a2 == null) {
            return;
        }
        c4724a2.mo16895J2(charSequence);
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i) {
        super.setTextAppearance(i);
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16900L2(i);
        }
        m20895B();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16900L2(i);
        }
        m20895B();
    }

    public void setTextAppearance(C2570d c2570d) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16897K2(c2570d);
        }
        m20895B();
    }

    public void setTextAppearanceResource(int i) {
        setTextAppearance(getContext(), i);
    }

    public void setTextEndPadding(float f) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16903M2(f);
        }
    }

    public void setTextEndPaddingResource(int i) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16906N2(i);
        }
    }

    public void setTextStartPadding(float f) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16909O2(f);
        }
    }

    public void setTextStartPaddingResource(int i) {
        C4724a c4724a = this.f18360h;
        if (c4724a != null) {
            c4724a.mo16912P2(i);
        }
    }

    /* renamed from: t */
    public boolean mo16837t() {
        boolean z = false;
        playSoundEffect(0);
        View.OnClickListener onClickListener = this.f18363k;
        if (onClickListener != null) {
            onClickListener.onClick(this);
            z = true;
        }
        this.f18372t.mo6160W(1, 1);
        return z;
    }

    /* renamed from: v */
    public boolean mo16838v() {
        return this.f18369q;
    }
}
