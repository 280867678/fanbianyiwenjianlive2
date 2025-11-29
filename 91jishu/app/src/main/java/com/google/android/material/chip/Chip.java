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
import com.google.android.material.chip.C4746a;
import com.google.android.material.internal.C4883n;
import com.google.android.material.internal.C4889s;
import com.google.android.material.theme.p325a.C5035a;
import com.umeng.analytics.pro.C6475am;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import p006b.p028g.p038l.C1150w;
import p006b.p028g.p038l.p039f0.C1116c;
import p006b.p042i.p044b.AbstractC1174a;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2557j;
import p063c.p118i.p119a.p166b.C2558k;
import p063c.p118i.p119a.p166b.C2559l;
import p063c.p118i.p119a.p166b.p168m.C2567h;
import p063c.p118i.p119a.p166b.p177v.AbstractC2592f;
import p063c.p118i.p119a.p166b.p177v.C2587c;
import p063c.p118i.p119a.p166b.p177v.C2588d;
import p063c.p118i.p119a.p166b.p178w.C2596b;
import p063c.p118i.p119a.p166b.p180y.AbstractC2630p;
import p063c.p118i.p119a.p166b.p180y.C2610i;
import p063c.p118i.p119a.p166b.p180y.C2614m;

/* loaded from: classes.dex */
public class Chip extends AppCompatCheckBox implements C4746a.AbstractC4747a, AbstractC2630p {

    /* renamed from: d */
    private static final int f18369d = C2558k.f11175w;

    /* renamed from: e */
    private static final Rect f18370e = new Rect();

    /* renamed from: f */
    private static final int[] f18371f = {16842913};

    /* renamed from: g */
    private static final int[] f18372g = {16842911};

    /* renamed from: h */
    private C4746a f18373h;

    /* renamed from: i */
    private InsetDrawable f18374i;

    /* renamed from: j */
    private RippleDrawable f18375j;

    /* renamed from: k */
    private View.OnClickListener f18376k;

    /* renamed from: l */
    private CompoundButton.OnCheckedChangeListener f18377l;

    /* renamed from: m */
    private boolean f18378m;

    /* renamed from: n */
    private boolean f18379n;

    /* renamed from: o */
    private boolean f18380o;

    /* renamed from: p */
    private boolean f18381p;

    /* renamed from: q */
    private boolean f18382q;

    /* renamed from: r */
    private int f18383r;

    /* renamed from: s */
    private int f18384s;

    /* renamed from: t */
    private final C4740c f18385t;

    /* renamed from: u */
    private final Rect f18386u;

    /* renamed from: v */
    private final RectF f18387v;

    /* renamed from: w */
    private final AbstractC2592f f18388w;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.chip.Chip$a */
    /* loaded from: classes.dex */
    public class C4738a extends AbstractC2592f {
        C4738a() {
            Chip.this = r1;
        }

        @Override // p063c.p118i.p119a.p166b.p177v.AbstractC2592f
        /* renamed from: a */
        public void mo9318a(int i) {
        }

        @Override // p063c.p118i.p119a.p166b.p177v.AbstractC2592f
        /* renamed from: b */
        public void mo9317b(Typeface typeface, boolean z) {
            Chip chip = Chip.this;
            chip.setText(chip.f18373h.m9931R2() ? Chip.this.f18373h.m9882n1() : Chip.this.getText());
            Chip.this.requestLayout();
            Chip.this.invalidate();
        }
    }

    /* renamed from: com.google.android.material.chip.Chip$b */
    /* loaded from: classes.dex */
    public class C4739b extends ViewOutlineProvider {
        C4739b() {
            Chip.this = r1;
        }

        @Override // android.view.ViewOutlineProvider
        @TargetApi(21)
        public void getOutline(View view, Outline outline) {
            if (Chip.this.f18373h != null) {
                Chip.this.f18373h.getOutline(outline);
            } else {
                outline.setAlpha(0.0f);
            }
        }
    }

    /* renamed from: com.google.android.material.chip.Chip$c */
    /* loaded from: classes.dex */
    public class C4740c extends AbstractC1174a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4740c(Chip chip) {
            super(chip);
            Chip.this = r1;
        }

        @Override // p006b.p042i.p044b.AbstractC1174a
        /* renamed from: B */
        protected int mo9054B(float f, float f2) {
            return (!Chip.this.m10018n() || !Chip.this.getCloseIconTouchBounds().contains(f, f2)) ? 0 : 1;
        }

        @Override // p006b.p042i.p044b.AbstractC1174a
        /* renamed from: C */
        protected void mo9053C(List<Integer> list) {
            list.add(0);
            if (!Chip.this.m10018n() || !Chip.this.m10013s() || Chip.this.f18376k == null) {
                return;
            }
            list.add(1);
        }

        @Override // p006b.p042i.p044b.AbstractC1174a
        /* renamed from: L */
        protected boolean mo9052L(int i, int i2, Bundle bundle) {
            if (i2 == 16) {
                if (i == 0) {
                    return Chip.this.performClick();
                }
                if (i != 1) {
                    return false;
                }
                return Chip.this.m10010t();
            }
            return false;
        }

        @Override // p006b.p042i.p044b.AbstractC1174a
        /* renamed from: O */
        protected void mo10003O(C1116c c1116c) {
            c1116c.m21719a0(Chip.this.m10014r());
            c1116c.m21713d0(Chip.this.isClickable());
            c1116c.m21715c0((Chip.this.m10014r() || Chip.this.isClickable()) ? Chip.this.m10014r() ? "android.widget.CompoundButton" : "android.widget.Button" : "android.view.View");
            CharSequence text = Chip.this.getText();
            if (Build.VERSION.SDK_INT >= 23) {
                c1116c.m21747D0(text);
            } else {
                c1116c.m21707g0(text);
            }
        }

        @Override // p006b.p042i.p044b.AbstractC1174a
        /* renamed from: P */
        protected void mo9051P(int i, C1116c c1116c) {
            CharSequence charSequence = "";
            if (i != 1) {
                c1116c.m21707g0(charSequence);
                c1116c.m21723X(Chip.f18370e);
                return;
            }
            CharSequence closeIconContentDescription = Chip.this.getCloseIconContentDescription();
            if (closeIconContentDescription == null) {
                CharSequence text = Chip.this.getText();
                Context context = Chip.this.getContext();
                int i2 = C2557j.f11134t;
                Object[] objArr = new Object[1];
                if (!TextUtils.isEmpty(text)) {
                    charSequence = text;
                }
                objArr[0] = charSequence;
                closeIconContentDescription = context.getString(i2, objArr).trim();
            }
            c1116c.m21707g0(closeIconContentDescription);
            c1116c.m21723X(Chip.this.getCloseIconTouchBoundsInt());
            c1116c.m21718b(C1116c.C1117a.f5737e);
            c1116c.m21703i0(Chip.this.isEnabled());
        }

        @Override // p006b.p042i.p044b.AbstractC1174a
        /* renamed from: Q */
        protected void mo10002Q(int i, boolean z) {
            if (i == 1) {
                Chip.this.f18381p = z;
                Chip.this.refreshDrawableState();
            }
        }
    }

    public Chip(Context context) {
        this(context, null);
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2549b.f10904j);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Chip(Context context, AttributeSet attributeSet, int i) {
        super(C5035a.m8626c(context, attributeSet, i, r4), attributeSet, i);
        int i2 = f18369d;
        this.f18386u = new Rect();
        this.f18387v = new RectF();
        this.f18388w = new C4738a();
        Context context2 = getContext();
        m10031C(attributeSet);
        C4746a m9981B0 = C4746a.m9981B0(context2, attributeSet, i, i2);
        m10017o(context2, attributeSet, i);
        setChipDrawable(m9981B0);
        m9981B0.m16586Z(C1150w.m21512w(this));
        TypedArray m9304h = C4883n.m9304h(context2, attributeSet, C2559l.f11265I0, i, i2, new int[0]);
        if (Build.VERSION.SDK_INT < 23) {
            setTextColor(C2587c.m16646a(context2, m9304h, C2559l.f11295L0));
        }
        boolean hasValue = m9304h.hasValue(C2559l.f11666u1);
        m9304h.recycle();
        this.f18385t = new C4740c(this);
        m10006x();
        if (!hasValue) {
            m10016p();
        }
        setChecked(this.f18378m);
        setText(m9981B0.m9882n1());
        setEllipsize(m9981B0.m9894h1());
        m10032B();
        if (!this.f18373h.m9931R2()) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        m10033A();
        if (m10008v()) {
            setMinHeight(this.f18384s);
        }
        this.f18383r = C1150w.m21599B(this);
    }

    /* renamed from: A */
    private void m10033A() {
        C4746a c4746a;
        if (TextUtils.isEmpty(getText()) || (c4746a = this.f18373h) == null) {
            return;
        }
        int m9939P0 = (int) (c4746a.m9939P0() + this.f18373h.m9878p1() + this.f18373h.m9858w0());
        int m9924U0 = (int) (this.f18373h.m9924U0() + this.f18373h.m9875q1() + this.f18373h.m9870s0());
        if (this.f18374i != null) {
            Rect rect = new Rect();
            this.f18374i.getPadding(rect);
            m9924U0 += rect.left;
            m9939P0 += rect.right;
        }
        C1150w.m21596C0(this, m9924U0, getPaddingTop(), m9939P0, getPaddingBottom());
    }

    /* renamed from: B */
    private void m10032B() {
        TextPaint paint = getPaint();
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            paint.drawableState = c4746a.getState();
        }
        C2588d textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.m16629j(getContext(), paint, this.f18388w);
        }
    }

    /* renamed from: C */
    private void m10031C(AttributeSet attributeSet) {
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
        this.f18387v.setEmpty();
        if (m10018n() && this.f18376k != null) {
            this.f18373h.m9900e1(this.f18387v);
        }
        return this.f18387v;
    }

    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.f18386u.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.f18386u;
    }

    private C2588d getTextAppearance() {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            return c4746a.m9880o1();
        }
        return null;
    }

    /* renamed from: i */
    private void m10023i(C4746a c4746a) {
        c4746a.m9859v2(this);
    }

    /* renamed from: j */
    private int[] m10022j() {
        int i = 0;
        int i2 = isEnabled() ? 1 : 0;
        if (this.f18381p) {
            i2++;
        }
        if (this.f18380o) {
            i2++;
        }
        if (this.f18379n) {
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
        if (this.f18381p) {
            iArr[i] = 16842908;
            i++;
        }
        if (this.f18380o) {
            iArr[i] = 16843623;
            i++;
        }
        if (this.f18379n) {
            iArr[i] = 16842919;
            i++;
        }
        if (isChecked()) {
            iArr[i] = 16842913;
        }
        return iArr;
    }

    /* renamed from: l */
    private void m10020l() {
        if (getBackgroundDrawable() == this.f18374i && this.f18373h.getCallback() == null) {
            this.f18373h.setCallback(this.f18374i);
        }
    }

    @SuppressLint({"PrivateApi"})
    /* renamed from: m */
    private boolean m10019m(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 10) {
            try {
                Field declaredField = AbstractC1174a.class.getDeclaredField(C6475am.f26182ax);
                declaredField.setAccessible(true);
                if (((Integer) declaredField.get(this.f18385t)).intValue() != Integer.MIN_VALUE) {
                    Method declaredMethod = AbstractC1174a.class.getDeclaredMethod("X", Integer.TYPE);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(this.f18385t, Integer.MIN_VALUE);
                    return true;
                }
            } catch (IllegalAccessException | NoSuchFieldException | NoSuchMethodException | InvocationTargetException e) {
                Log.e("Chip", "Unable to send Accessibility Exit event", e);
            }
        }
        return false;
    }

    /* renamed from: n */
    public boolean m10018n() {
        C4746a c4746a = this.f18373h;
        return (c4746a == null || c4746a.m9915X0() == null) ? false : true;
    }

    /* renamed from: o */
    private void m10017o(Context context, AttributeSet attributeSet, int i) {
        TypedArray m9304h = C4883n.m9304h(context, attributeSet, C2559l.f11265I0, i, f18369d, new int[0]);
        this.f18382q = m9304h.getBoolean(C2559l.f11611p1, false);
        this.f18384s = (int) Math.ceil(m9304h.getDimension(C2559l.f11479d1, (float) Math.ceil(C4889s.m9292c(getContext(), 48))));
        m9304h.recycle();
    }

    /* renamed from: p */
    private void m10016p() {
        if (Build.VERSION.SDK_INT >= 21) {
            setOutlineProvider(new C4739b());
        }
    }

    /* renamed from: q */
    private void m10015q(int i, int i2, int i3, int i4) {
        this.f18374i = new InsetDrawable((Drawable) this.f18373h, i, i2, i3, i4);
    }

    private void setCloseIconHovered(boolean z) {
        if (this.f18380o != z) {
            this.f18380o = z;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z) {
        if (this.f18379n != z) {
            this.f18379n = z;
            refreshDrawableState();
        }
    }

    /* renamed from: u */
    private void m10009u() {
        if (this.f18374i != null) {
            this.f18374i = null;
            setMinWidth(0);
            setMinHeight((int) getChipMinHeight());
            m10005y();
        }
    }

    /* renamed from: w */
    private void m10007w(C4746a c4746a) {
        if (c4746a != null) {
            c4746a.m9859v2(null);
        }
    }

    /* renamed from: x */
    private void m10006x() {
        C1150w.m21529n0(this, (!m10018n() || !m10013s() || this.f18376k == null) ? null : this.f18385t);
    }

    /* renamed from: y */
    private void m10005y() {
        if (C2596b.f11827a) {
            m10004z();
            return;
        }
        this.f18373h.m9934Q2(true);
        C1150w.m21521r0(this, getBackgroundDrawable());
        m10033A();
        m10020l();
    }

    /* renamed from: z */
    private void m10004z() {
        this.f18375j = new RippleDrawable(C2596b.m16618d(this.f18373h.m9886l1()), getBackgroundDrawable(), null);
        this.f18373h.m9934Q2(false);
        C1150w.m21521r0(this, this.f18375j);
        m10033A();
    }

    @Override // com.google.android.material.chip.C4746a.AbstractC4747a
    /* renamed from: a */
    public void mo9846a() {
        m10021k(this.f18384s);
        requestLayout();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    @Override // android.view.View
    protected boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return m10019m(motionEvent) || this.f18385t.m21419v(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f18385t.m21418w(keyEvent) || this.f18385t.m21446A() == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C4746a c4746a = this.f18373h;
        if ((c4746a == null || !c4746a.m9860v1()) ? false : this.f18373h.m9871r2(m10022j())) {
            invalidate();
        }
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f18374i;
        return insetDrawable == null ? this.f18373h : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            return c4746a.m9951L0();
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            return c4746a.m9948M0();
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            return c4746a.m9945N0();
        }
        return null;
    }

    public float getChipCornerRadius() {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            return Math.max(0.0f, c4746a.m9942O0());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f18373h;
    }

    public float getChipEndPadding() {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            return c4746a.m9939P0();
        }
        return 0.0f;
    }

    public Drawable getChipIcon() {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            return c4746a.m9936Q0();
        }
        return null;
    }

    public float getChipIconSize() {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            return c4746a.m9933R0();
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            return c4746a.m9930S0();
        }
        return null;
    }

    public float getChipMinHeight() {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            return c4746a.m9927T0();
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            return c4746a.m9924U0();
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            return c4746a.m9921V0();
        }
        return null;
    }

    public float getChipStrokeWidth() {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            return c4746a.m9918W0();
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            return c4746a.m9915X0();
        }
        return null;
    }

    public CharSequence getCloseIconContentDescription() {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            return c4746a.m9912Y0();
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            return c4746a.m9910Z0();
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            return c4746a.m9908a1();
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            return c4746a.m9906b1();
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            return c4746a.m9902d1();
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            return c4746a.m9894h1();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(Rect rect) {
        if (this.f18385t.m21446A() == 1 || this.f18385t.m21417x() == 1) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    public C2567h getHideMotionSpec() {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            return c4746a.m9892i1();
        }
        return null;
    }

    public float getIconEndPadding() {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            return c4746a.m9890j1();
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            return c4746a.m9888k1();
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            return c4746a.m9886l1();
        }
        return null;
    }

    public C2614m getShapeAppearanceModel() {
        return this.f18373h.m16608D();
    }

    public C2567h getShowMotionSpec() {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            return c4746a.m9884m1();
        }
        return null;
    }

    public float getTextEndPadding() {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            return c4746a.m9878p1();
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            return c4746a.m9875q1();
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
    public boolean m10021k(int i) {
        this.f18384s = i;
        int i2 = 0;
        if (!m10008v()) {
            if (this.f18374i != null) {
                m10009u();
            } else {
                m10005y();
            }
            return false;
        }
        int max = Math.max(0, i - this.f18373h.getIntrinsicHeight());
        int max2 = Math.max(0, i - this.f18373h.getIntrinsicWidth());
        if (max2 <= 0 && max <= 0) {
            if (this.f18374i != null) {
                m10009u();
            } else {
                m10005y();
            }
            return false;
        }
        int i3 = max2 > 0 ? max2 / 2 : 0;
        if (max > 0) {
            i2 = max / 2;
        }
        if (this.f18374i != null) {
            Rect rect = new Rect();
            this.f18374i.getPadding(rect);
            if (rect.top == i2 && rect.bottom == i2 && rect.left == i3 && rect.right == i3) {
                m10005y();
                return true;
            }
        }
        if (Build.VERSION.SDK_INT < 16) {
            setMinHeight(i);
        } else if (getMinHeight() != i) {
            setMinHeight(i);
        }
        setMinWidth(i);
        m10015q(i3, i2, i3, i2);
        m10005y();
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2610i.m16539f(this, this.f18373h);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (isChecked()) {
            CheckBox.mergeDrawableStates(onCreateDrawableState, f18371f);
        }
        if (m10014r()) {
            CheckBox.mergeDrawableStates(onCreateDrawableState, f18372g);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        this.f18385t.m21438K(z, i, rect);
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
        accessibilityNodeInfo.setClassName((m10014r() || isClickable()) ? m10014r() ? "android.widget.CompoundButton" : "android.widget.Button" : "android.view.View");
        accessibilityNodeInfo.setCheckable(m10014r());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            C1116c.m21739H0(accessibilityNodeInfo).m21709f0(C1116c.C1119c.m21662a(chipGroup.m9478b(this), 1, chipGroup.mo9477c() ? chipGroup.m9991o(this) : -1, 1, false, isChecked()));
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
        if (this.f18383r != i) {
            this.f18383r = i;
            m10033A();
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
                    if (this.f18379n) {
                        if (!contains) {
                            setCloseIconPressed(false);
                        }
                        z = true;
                    }
                }
                z = false;
            } else if (this.f18379n) {
                m10010t();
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
    public boolean m10014r() {
        C4746a c4746a = this.f18373h;
        return c4746a != null && c4746a.m9863u1();
    }

    /* renamed from: s */
    public boolean m10013s() {
        C4746a c4746a = this.f18373h;
        return c4746a != null && c4746a.m9857w1();
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f18375j) {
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
        if (drawable == getBackgroundDrawable() || drawable == this.f18375j) {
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
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9974D1(z);
        }
    }

    public void setCheckableResource(int i) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9971E1(i);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        C4746a c4746a = this.f18373h;
        if (c4746a == null) {
            this.f18378m = z;
        } else if (!c4746a.m9863u1()) {
        } else {
            boolean isChecked = isChecked();
            super.setChecked(z);
            if (isChecked == z || (onCheckedChangeListener = this.f18377l) == null) {
                return;
            }
            onCheckedChangeListener.onCheckedChanged(this, z);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9968F1(drawable);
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
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9965G1(i);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9962H1(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9959I1(i);
        }
    }

    public void setCheckedIconVisible(int i) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9956J1(i);
        }
    }

    public void setCheckedIconVisible(boolean z) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9953K1(z);
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9950L1(colorStateList);
        }
    }

    public void setChipBackgroundColorResource(int i) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9947M1(i);
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9944N1(f);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9941O1(i);
        }
    }

    public void setChipDrawable(C4746a c4746a) {
        C4746a c4746a2 = this.f18373h;
        if (c4746a2 != c4746a) {
            m10007w(c4746a2);
            this.f18373h = c4746a;
            c4746a.m9964G2(false);
            m10023i(this.f18373h);
            m10021k(this.f18384s);
        }
    }

    public void setChipEndPadding(float f) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9938P1(f);
        }
    }

    public void setChipEndPaddingResource(int i) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9935Q1(i);
        }
    }

    public void setChipIcon(Drawable drawable) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9932R1(drawable);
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
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9929S1(i);
        }
    }

    public void setChipIconSize(float f) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9926T1(f);
        }
    }

    public void setChipIconSizeResource(int i) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9923U1(i);
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9920V1(colorStateList);
        }
    }

    public void setChipIconTintResource(int i) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9917W1(i);
        }
    }

    public void setChipIconVisible(int i) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9914X1(i);
        }
    }

    public void setChipIconVisible(boolean z) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9911Y1(z);
        }
    }

    public void setChipMinHeight(float f) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9909Z1(f);
        }
    }

    public void setChipMinHeightResource(int i) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9907a2(i);
        }
    }

    public void setChipStartPadding(float f) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9905b2(f);
        }
    }

    public void setChipStartPaddingResource(int i) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9903c2(i);
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9901d2(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9899e2(i);
        }
    }

    public void setChipStrokeWidth(float f) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9897f2(f);
        }
    }

    public void setChipStrokeWidthResource(int i) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9895g2(i);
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
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9891i2(drawable);
        }
        m10006x();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9889j2(charSequence);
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
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9887k2(f);
        }
    }

    public void setCloseIconEndPaddingResource(int i) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9885l2(i);
        }
    }

    public void setCloseIconResource(int i) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9883m2(i);
        }
        m10006x();
    }

    public void setCloseIconSize(float f) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9881n2(f);
        }
    }

    public void setCloseIconSizeResource(int i) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9879o2(i);
        }
    }

    public void setCloseIconStartPadding(float f) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9877p2(f);
        }
    }

    /* renamed from: setCloseIconStartPaddingResource */
    public void m10012xa34d216c(int i) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9874q2(i);
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9868s2(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9865t2(i);
        }
    }

    public void setCloseIconVisible(int i) {
        setCloseIconVisible(getResources().getBoolean(i));
    }

    public void setCloseIconVisible(boolean z) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9862u2(z);
        }
        m10006x();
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
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m16586Z(f);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f18373h == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        C4746a c4746a = this.f18373h;
        if (c4746a == null) {
            return;
        }
        c4746a.m9856w2(truncateAt);
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        this.f18382q = z;
        m10021k(this.f18384s);
    }

    @Override // android.widget.TextView
    public void setGravity(int i) {
        if (i != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i);
        }
    }

    public void setHideMotionSpec(C2567h c2567h) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9853x2(c2567h);
        }
    }

    public void setHideMotionSpecResource(int i) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9850y2(i);
        }
    }

    public void setIconEndPadding(float f) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9847z2(f);
        }
    }

    public void setIconEndPaddingResource(int i) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9982A2(i);
        }
    }

    public void setIconStartPadding(float f) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9979B2(f);
        }
    }

    public void setIconStartPaddingResource(int i) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9976C2(i);
        }
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        if (this.f18373h != null && Build.VERSION.SDK_INT >= 17) {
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
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9973D2(i);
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
    public void m10011x7da65987(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f18377l = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f18376k = onClickListener;
        m10006x();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9970E2(colorStateList);
        }
        if (!this.f18373h.m9869s1()) {
            m10004z();
        }
    }

    public void setRippleColorResource(int i) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9967F2(i);
            if (this.f18373h.m9869s1()) {
                return;
            }
            m10004z();
        }
    }

    @Override // p063c.p118i.p119a.p166b.p180y.AbstractC2630p
    public void setShapeAppearanceModel(C2614m c2614m) {
        this.f18373h.setShapeAppearanceModel(c2614m);
    }

    public void setShowMotionSpec(C2567h c2567h) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9961H2(c2567h);
        }
    }

    public void setShowMotionSpecResource(int i) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9958I2(i);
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
        C4746a c4746a = this.f18373h;
        if (c4746a == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(c4746a.m9931R2() ? null : charSequence, bufferType);
        C4746a c4746a2 = this.f18373h;
        if (c4746a2 == null) {
            return;
        }
        c4746a2.m9955J2(charSequence);
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i) {
        super.setTextAppearance(i);
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9949L2(i);
        }
        m10032B();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9949L2(i);
        }
        m10032B();
    }

    public void setTextAppearance(C2588d c2588d) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9952K2(c2588d);
        }
        m10032B();
    }

    public void setTextAppearanceResource(int i) {
        setTextAppearance(getContext(), i);
    }

    public void setTextEndPadding(float f) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9946M2(f);
        }
    }

    public void setTextEndPaddingResource(int i) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9943N2(i);
        }
    }

    public void setTextStartPadding(float f) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9940O2(f);
        }
    }

    public void setTextStartPaddingResource(int i) {
        C4746a c4746a = this.f18373h;
        if (c4746a != null) {
            c4746a.m9937P2(i);
        }
    }

    /* renamed from: t */
    public boolean m10010t() {
        boolean z = false;
        playSoundEffect(0);
        View.OnClickListener onClickListener = this.f18376k;
        if (onClickListener != null) {
            onClickListener.onClick(this);
            z = true;
        }
        this.f18385t.m21430W(1, 1);
        return z;
    }

    /* renamed from: v */
    public boolean m10008v() {
        return this.f18382q;
    }
}
