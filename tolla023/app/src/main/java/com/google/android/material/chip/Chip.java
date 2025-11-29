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
import com.google.android.material.chip.C4819a;
import com.google.android.material.internal.C4956n;
import com.google.android.material.internal.C4962s;
import com.google.android.material.theme.p330a.C5108a;
import com.umeng.analytics.pro.C6817am;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import p006b.p028g.p038l.C1158w;
import p006b.p028g.p038l.p039f0.C1124c;
import p006b.p042i.p044b.AbstractC1182a;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2581j;
import p063c.p120j.p121a.p168b.C2582k;
import p063c.p120j.p121a.p168b.C2583l;
import p063c.p120j.p121a.p168b.p170m.C2591h;
import p063c.p120j.p121a.p168b.p179v.AbstractC2616f;
import p063c.p120j.p121a.p168b.p179v.C2611c;
import p063c.p120j.p121a.p168b.p179v.C2612d;
import p063c.p120j.p121a.p168b.p180w.C2620b;
import p063c.p120j.p121a.p168b.p182y.AbstractC2654p;
import p063c.p120j.p121a.p168b.p182y.C2634i;
import p063c.p120j.p121a.p168b.p182y.C2638m;

/* loaded from: classes.dex */
public class Chip extends AppCompatCheckBox implements C4819a.AbstractC4820a, AbstractC2654p {

    /* renamed from: d */
    private static final int f18542d = C2582k.f11203w;

    /* renamed from: e */
    private static final Rect f18543e = new Rect();

    /* renamed from: f */
    private static final int[] f18544f = {16842913};

    /* renamed from: g */
    private static final int[] f18545g = {16842911};

    /* renamed from: h */
    private C4819a f18546h;

    /* renamed from: i */
    private InsetDrawable f18547i;

    /* renamed from: j */
    private RippleDrawable f18548j;

    /* renamed from: k */
    private View.OnClickListener f18549k;

    /* renamed from: l */
    private CompoundButton.OnCheckedChangeListener f18550l;

    /* renamed from: m */
    private boolean f18551m;

    /* renamed from: n */
    private boolean f18552n;

    /* renamed from: o */
    private boolean f18553o;

    /* renamed from: p */
    private boolean f18554p;

    /* renamed from: q */
    private boolean f18555q;

    /* renamed from: r */
    private int f18556r;

    /* renamed from: s */
    private int f18557s;

    /* renamed from: t */
    private final C4813c f18558t;

    /* renamed from: u */
    private final Rect f18559u;

    /* renamed from: v */
    private final RectF f18560v;

    /* renamed from: w */
    private final AbstractC2616f f18561w;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.chip.Chip$a */
    /* loaded from: classes.dex */
    public class C4811a extends AbstractC2616f {
        C4811a() {
            Chip.this = r1;
        }

        @Override // p063c.p120j.p121a.p168b.p179v.AbstractC2616f
        /* renamed from: a */
        public void mo10228a(int i) {
        }

        @Override // p063c.p120j.p121a.p168b.p179v.AbstractC2616f
        /* renamed from: b */
        public void mo10227b(Typeface typeface, boolean z) {
            Chip chip = Chip.this;
            chip.setText(chip.f18546h.m10841R2() ? Chip.this.f18546h.m10792n1() : Chip.this.getText());
            Chip.this.requestLayout();
            Chip.this.invalidate();
        }
    }

    /* renamed from: com.google.android.material.chip.Chip$b */
    /* loaded from: classes.dex */
    public class C4812b extends ViewOutlineProvider {
        C4812b() {
            Chip.this = r1;
        }

        @Override // android.view.ViewOutlineProvider
        @TargetApi(21)
        public void getOutline(View view, Outline outline) {
            if (Chip.this.f18546h != null) {
                Chip.this.f18546h.getOutline(outline);
            } else {
                outline.setAlpha(0.0f);
            }
        }
    }

    /* renamed from: com.google.android.material.chip.Chip$c */
    /* loaded from: classes.dex */
    public class C4813c extends AbstractC1182a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4813c(Chip chip) {
            super(chip);
            Chip.this = r1;
        }

        @Override // p006b.p042i.p044b.AbstractC1182a
        /* renamed from: B */
        protected int mo9964B(float f, float f2) {
            return (!Chip.this.m10928n() || !Chip.this.getCloseIconTouchBounds().contains(f, f2)) ? 0 : 1;
        }

        @Override // p006b.p042i.p044b.AbstractC1182a
        /* renamed from: C */
        protected void mo9963C(List<Integer> list) {
            list.add(0);
            if (!Chip.this.m10928n() || !Chip.this.m10923s() || Chip.this.f18549k == null) {
                return;
            }
            list.add(1);
        }

        @Override // p006b.p042i.p044b.AbstractC1182a
        /* renamed from: L */
        protected boolean mo9962L(int i, int i2, Bundle bundle) {
            if (i2 == 16) {
                if (i == 0) {
                    return Chip.this.performClick();
                }
                if (i != 1) {
                    return false;
                }
                return Chip.this.m10920t();
            }
            return false;
        }

        @Override // p006b.p042i.p044b.AbstractC1182a
        /* renamed from: O */
        protected void mo10913O(C1124c c1124c) {
            c1124c.m22764a0(Chip.this.m10924r());
            c1124c.m22758d0(Chip.this.isClickable());
            c1124c.m22760c0((Chip.this.m10924r() || Chip.this.isClickable()) ? Chip.this.m10924r() ? "android.widget.CompoundButton" : "android.widget.Button" : "android.view.View");
            CharSequence text = Chip.this.getText();
            if (Build.VERSION.SDK_INT >= 23) {
                c1124c.m22792D0(text);
            } else {
                c1124c.m22752g0(text);
            }
        }

        @Override // p006b.p042i.p044b.AbstractC1182a
        /* renamed from: P */
        protected void mo9961P(int i, C1124c c1124c) {
            CharSequence charSequence = "";
            if (i != 1) {
                c1124c.m22752g0(charSequence);
                c1124c.m22768X(Chip.f18543e);
                return;
            }
            CharSequence closeIconContentDescription = Chip.this.getCloseIconContentDescription();
            if (closeIconContentDescription == null) {
                CharSequence text = Chip.this.getText();
                Context context = Chip.this.getContext();
                int i2 = C2581j.f11162t;
                Object[] objArr = new Object[1];
                if (!TextUtils.isEmpty(text)) {
                    charSequence = text;
                }
                objArr[0] = charSequence;
                closeIconContentDescription = context.getString(i2, objArr).trim();
            }
            c1124c.m22752g0(closeIconContentDescription);
            c1124c.m22768X(Chip.this.getCloseIconTouchBoundsInt());
            c1124c.m22763b(C1124c.C1125a.f5722e);
            c1124c.m22748i0(Chip.this.isEnabled());
        }

        @Override // p006b.p042i.p044b.AbstractC1182a
        /* renamed from: Q */
        protected void mo10912Q(int i, boolean z) {
            if (i == 1) {
                Chip.this.f18554p = z;
                Chip.this.refreshDrawableState();
            }
        }
    }

    public Chip(Context context) {
        this(context, null);
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2573b.f10932j);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Chip(Context context, AttributeSet attributeSet, int i) {
        super(C5108a.m9536c(context, attributeSet, i, r4), attributeSet, i);
        int i2 = f18542d;
        this.f18559u = new Rect();
        this.f18560v = new RectF();
        this.f18561w = new C4811a();
        Context context2 = getContext();
        m10941C(attributeSet);
        C4819a m10891B0 = C4819a.m10891B0(context2, attributeSet, i, i2);
        m10927o(context2, attributeSet, i);
        setChipDrawable(m10891B0);
        m10891B0.m17593Z(C1158w.m22557w(this));
        TypedArray m10214h = C4956n.m10214h(context2, attributeSet, C2583l.f11293I0, i, i2, new int[0]);
        if (Build.VERSION.SDK_INT < 23) {
            setTextColor(C2611c.m17653a(context2, m10214h, C2583l.f11323L0));
        }
        boolean hasValue = m10214h.hasValue(C2583l.f11694u1);
        m10214h.recycle();
        this.f18558t = new C4813c(this);
        m10916x();
        if (!hasValue) {
            m10926p();
        }
        setChecked(this.f18551m);
        setText(m10891B0.m10792n1());
        setEllipsize(m10891B0.m10804h1());
        m10942B();
        if (!this.f18546h.m10841R2()) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        m10943A();
        if (m10918v()) {
            setMinHeight(this.f18557s);
        }
        this.f18556r = C1158w.m22644B(this);
    }

    /* renamed from: A */
    private void m10943A() {
        C4819a c4819a;
        if (TextUtils.isEmpty(getText()) || (c4819a = this.f18546h) == null) {
            return;
        }
        int m10849P0 = (int) (c4819a.m10849P0() + this.f18546h.m10788p1() + this.f18546h.m10768w0());
        int m10834U0 = (int) (this.f18546h.m10834U0() + this.f18546h.m10785q1() + this.f18546h.m10780s0());
        if (this.f18547i != null) {
            Rect rect = new Rect();
            this.f18547i.getPadding(rect);
            m10834U0 += rect.left;
            m10849P0 += rect.right;
        }
        C1158w.m22641C0(this, m10834U0, getPaddingTop(), m10849P0, getPaddingBottom());
    }

    /* renamed from: B */
    private void m10942B() {
        TextPaint paint = getPaint();
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            paint.drawableState = c4819a.getState();
        }
        C2612d textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.m17636j(getContext(), paint, this.f18561w);
        }
    }

    /* renamed from: C */
    private void m10941C(AttributeSet attributeSet) {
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
        this.f18560v.setEmpty();
        if (m10928n() && this.f18549k != null) {
            this.f18546h.m10810e1(this.f18560v);
        }
        return this.f18560v;
    }

    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.f18559u.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.f18559u;
    }

    private C2612d getTextAppearance() {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            return c4819a.m10790o1();
        }
        return null;
    }

    /* renamed from: i */
    private void m10933i(C4819a c4819a) {
        c4819a.m10769v2(this);
    }

    /* renamed from: j */
    private int[] m10932j() {
        int i = 0;
        int i2 = isEnabled() ? 1 : 0;
        if (this.f18554p) {
            i2++;
        }
        if (this.f18553o) {
            i2++;
        }
        if (this.f18552n) {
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
        if (this.f18554p) {
            iArr[i] = 16842908;
            i++;
        }
        if (this.f18553o) {
            iArr[i] = 16843623;
            i++;
        }
        if (this.f18552n) {
            iArr[i] = 16842919;
            i++;
        }
        if (isChecked()) {
            iArr[i] = 16842913;
        }
        return iArr;
    }

    /* renamed from: l */
    private void m10930l() {
        if (getBackgroundDrawable() == this.f18547i && this.f18546h.getCallback() == null) {
            this.f18546h.setCallback(this.f18547i);
        }
    }

    @SuppressLint({"PrivateApi"})
    /* renamed from: m */
    private boolean m10929m(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 10) {
            try {
                Field declaredField = AbstractC1182a.class.getDeclaredField(C6817am.f26940ax);
                declaredField.setAccessible(true);
                if (((Integer) declaredField.get(this.f18558t)).intValue() != Integer.MIN_VALUE) {
                    Method declaredMethod = AbstractC1182a.class.getDeclaredMethod("X", Integer.TYPE);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(this.f18558t, Integer.MIN_VALUE);
                    return true;
                }
            } catch (IllegalAccessException | NoSuchFieldException | NoSuchMethodException | InvocationTargetException e) {
                Log.e("Chip", "Unable to send Accessibility Exit event", e);
            }
        }
        return false;
    }

    /* renamed from: n */
    public boolean m10928n() {
        C4819a c4819a = this.f18546h;
        return (c4819a == null || c4819a.m10825X0() == null) ? false : true;
    }

    /* renamed from: o */
    private void m10927o(Context context, AttributeSet attributeSet, int i) {
        TypedArray m10214h = C4956n.m10214h(context, attributeSet, C2583l.f11293I0, i, f18542d, new int[0]);
        this.f18555q = m10214h.getBoolean(C2583l.f11639p1, false);
        this.f18557s = (int) Math.ceil(m10214h.getDimension(C2583l.f11507d1, (float) Math.ceil(C4962s.m10202c(getContext(), 48))));
        m10214h.recycle();
    }

    /* renamed from: p */
    private void m10926p() {
        if (Build.VERSION.SDK_INT >= 21) {
            setOutlineProvider(new C4812b());
        }
    }

    /* renamed from: q */
    private void m10925q(int i, int i2, int i3, int i4) {
        this.f18547i = new InsetDrawable((Drawable) this.f18546h, i, i2, i3, i4);
    }

    private void setCloseIconHovered(boolean z) {
        if (this.f18553o != z) {
            this.f18553o = z;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z) {
        if (this.f18552n != z) {
            this.f18552n = z;
            refreshDrawableState();
        }
    }

    /* renamed from: u */
    private void m10919u() {
        if (this.f18547i != null) {
            this.f18547i = null;
            setMinWidth(0);
            setMinHeight((int) getChipMinHeight());
            m10915y();
        }
    }

    /* renamed from: w */
    private void m10917w(C4819a c4819a) {
        if (c4819a != null) {
            c4819a.m10769v2(null);
        }
    }

    /* renamed from: x */
    private void m10916x() {
        C1158w.m22574n0(this, (!m10928n() || !m10923s() || this.f18549k == null) ? null : this.f18558t);
    }

    /* renamed from: y */
    private void m10915y() {
        if (C2620b.f11855a) {
            m10914z();
            return;
        }
        this.f18546h.m10844Q2(true);
        C1158w.m22566r0(this, getBackgroundDrawable());
        m10943A();
        m10930l();
    }

    /* renamed from: z */
    private void m10914z() {
        this.f18548j = new RippleDrawable(C2620b.m17625d(this.f18546h.m10796l1()), getBackgroundDrawable(), null);
        this.f18546h.m10844Q2(false);
        C1158w.m22566r0(this, this.f18548j);
        m10943A();
    }

    @Override // com.google.android.material.chip.C4819a.AbstractC4820a
    /* renamed from: a */
    public void mo10756a() {
        m10931k(this.f18557s);
        requestLayout();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    @Override // android.view.View
    protected boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return m10929m(motionEvent) || this.f18558t.m22464v(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f18558t.m22463w(keyEvent) || this.f18558t.m22491A() == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C4819a c4819a = this.f18546h;
        if ((c4819a == null || !c4819a.m10770v1()) ? false : this.f18546h.m10781r2(m10932j())) {
            invalidate();
        }
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f18547i;
        return insetDrawable == null ? this.f18546h : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            return c4819a.m10861L0();
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            return c4819a.m10858M0();
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            return c4819a.m10855N0();
        }
        return null;
    }

    public float getChipCornerRadius() {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            return Math.max(0.0f, c4819a.m10852O0());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f18546h;
    }

    public float getChipEndPadding() {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            return c4819a.m10849P0();
        }
        return 0.0f;
    }

    public Drawable getChipIcon() {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            return c4819a.m10846Q0();
        }
        return null;
    }

    public float getChipIconSize() {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            return c4819a.m10843R0();
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            return c4819a.m10840S0();
        }
        return null;
    }

    public float getChipMinHeight() {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            return c4819a.m10837T0();
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            return c4819a.m10834U0();
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            return c4819a.m10831V0();
        }
        return null;
    }

    public float getChipStrokeWidth() {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            return c4819a.m10828W0();
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            return c4819a.m10825X0();
        }
        return null;
    }

    public CharSequence getCloseIconContentDescription() {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            return c4819a.m10822Y0();
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            return c4819a.m10820Z0();
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            return c4819a.m10818a1();
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            return c4819a.m10816b1();
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            return c4819a.m10812d1();
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            return c4819a.m10804h1();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(Rect rect) {
        if (this.f18558t.m22491A() == 1 || this.f18558t.m22462x() == 1) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    public C2591h getHideMotionSpec() {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            return c4819a.m10802i1();
        }
        return null;
    }

    public float getIconEndPadding() {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            return c4819a.m10800j1();
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            return c4819a.m10798k1();
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            return c4819a.m10796l1();
        }
        return null;
    }

    public C2638m getShapeAppearanceModel() {
        return this.f18546h.m17615D();
    }

    public C2591h getShowMotionSpec() {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            return c4819a.m10794m1();
        }
        return null;
    }

    public float getTextEndPadding() {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            return c4819a.m10788p1();
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            return c4819a.m10785q1();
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
    public boolean m10931k(int i) {
        this.f18557s = i;
        int i2 = 0;
        if (!m10918v()) {
            if (this.f18547i != null) {
                m10919u();
            } else {
                m10915y();
            }
            return false;
        }
        int max = Math.max(0, i - this.f18546h.getIntrinsicHeight());
        int max2 = Math.max(0, i - this.f18546h.getIntrinsicWidth());
        if (max2 <= 0 && max <= 0) {
            if (this.f18547i != null) {
                m10919u();
            } else {
                m10915y();
            }
            return false;
        }
        int i3 = max2 > 0 ? max2 / 2 : 0;
        if (max > 0) {
            i2 = max / 2;
        }
        if (this.f18547i != null) {
            Rect rect = new Rect();
            this.f18547i.getPadding(rect);
            if (rect.top == i2 && rect.bottom == i2 && rect.left == i3 && rect.right == i3) {
                m10915y();
                return true;
            }
        }
        if (Build.VERSION.SDK_INT < 16) {
            setMinHeight(i);
        } else if (getMinHeight() != i) {
            setMinHeight(i);
        }
        setMinWidth(i);
        m10925q(i3, i2, i3, i2);
        m10915y();
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2634i.m17546f(this, this.f18546h);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (isChecked()) {
            CheckBox.mergeDrawableStates(onCreateDrawableState, f18544f);
        }
        if (m10924r()) {
            CheckBox.mergeDrawableStates(onCreateDrawableState, f18545g);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        this.f18558t.m22483K(z, i, rect);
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
        accessibilityNodeInfo.setClassName((m10924r() || isClickable()) ? m10924r() ? "android.widget.CompoundButton" : "android.widget.Button" : "android.view.View");
        accessibilityNodeInfo.setCheckable(m10924r());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            C1124c.m22784H0(accessibilityNodeInfo).m22754f0(C1124c.C1127c.m22707a(chipGroup.m10388b(this), 1, chipGroup.mo10387c() ? chipGroup.m10901o(this) : -1, 1, false, isChecked()));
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
        if (this.f18556r != i) {
            this.f18556r = i;
            m10943A();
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
                    if (this.f18552n) {
                        if (!contains) {
                            setCloseIconPressed(false);
                        }
                        z = true;
                    }
                }
                z = false;
            } else if (this.f18552n) {
                m10920t();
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
    public boolean m10924r() {
        C4819a c4819a = this.f18546h;
        return c4819a != null && c4819a.m10773u1();
    }

    /* renamed from: s */
    public boolean m10923s() {
        C4819a c4819a = this.f18546h;
        return c4819a != null && c4819a.m10767w1();
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f18548j) {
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
        if (drawable == getBackgroundDrawable() || drawable == this.f18548j) {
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
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10884D1(z);
        }
    }

    public void setCheckableResource(int i) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10881E1(i);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        C4819a c4819a = this.f18546h;
        if (c4819a == null) {
            this.f18551m = z;
        } else if (!c4819a.m10773u1()) {
        } else {
            boolean isChecked = isChecked();
            super.setChecked(z);
            if (isChecked == z || (onCheckedChangeListener = this.f18550l) == null) {
                return;
            }
            onCheckedChangeListener.onCheckedChanged(this, z);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10878F1(drawable);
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
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10875G1(i);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10872H1(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10869I1(i);
        }
    }

    public void setCheckedIconVisible(int i) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10866J1(i);
        }
    }

    public void setCheckedIconVisible(boolean z) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10863K1(z);
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10860L1(colorStateList);
        }
    }

    public void setChipBackgroundColorResource(int i) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10857M1(i);
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10854N1(f);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10851O1(i);
        }
    }

    public void setChipDrawable(C4819a c4819a) {
        C4819a c4819a2 = this.f18546h;
        if (c4819a2 != c4819a) {
            m10917w(c4819a2);
            this.f18546h = c4819a;
            c4819a.m10874G2(false);
            m10933i(this.f18546h);
            m10931k(this.f18557s);
        }
    }

    public void setChipEndPadding(float f) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10848P1(f);
        }
    }

    public void setChipEndPaddingResource(int i) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10845Q1(i);
        }
    }

    public void setChipIcon(Drawable drawable) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10842R1(drawable);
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
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10839S1(i);
        }
    }

    public void setChipIconSize(float f) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10836T1(f);
        }
    }

    public void setChipIconSizeResource(int i) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10833U1(i);
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10830V1(colorStateList);
        }
    }

    public void setChipIconTintResource(int i) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10827W1(i);
        }
    }

    public void setChipIconVisible(int i) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10824X1(i);
        }
    }

    public void setChipIconVisible(boolean z) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10821Y1(z);
        }
    }

    public void setChipMinHeight(float f) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10819Z1(f);
        }
    }

    public void setChipMinHeightResource(int i) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10817a2(i);
        }
    }

    public void setChipStartPadding(float f) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10815b2(f);
        }
    }

    public void setChipStartPaddingResource(int i) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10813c2(i);
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10811d2(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10809e2(i);
        }
    }

    public void setChipStrokeWidth(float f) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10807f2(f);
        }
    }

    public void setChipStrokeWidthResource(int i) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10805g2(i);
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
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10801i2(drawable);
        }
        m10916x();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10799j2(charSequence);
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
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10797k2(f);
        }
    }

    public void setCloseIconEndPaddingResource(int i) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10795l2(i);
        }
    }

    public void setCloseIconResource(int i) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10793m2(i);
        }
        m10916x();
    }

    public void setCloseIconSize(float f) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10791n2(f);
        }
    }

    public void setCloseIconSizeResource(int i) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10789o2(i);
        }
    }

    public void setCloseIconStartPadding(float f) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10787p2(f);
        }
    }

    /* renamed from: setCloseIconStartPaddingResource */
    public void m10922xa34d216c(int i) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10784q2(i);
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10778s2(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10775t2(i);
        }
    }

    public void setCloseIconVisible(int i) {
        setCloseIconVisible(getResources().getBoolean(i));
    }

    public void setCloseIconVisible(boolean z) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10772u2(z);
        }
        m10916x();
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
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m17593Z(f);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f18546h == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        C4819a c4819a = this.f18546h;
        if (c4819a == null) {
            return;
        }
        c4819a.m10766w2(truncateAt);
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        this.f18555q = z;
        m10931k(this.f18557s);
    }

    @Override // android.widget.TextView
    public void setGravity(int i) {
        if (i != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i);
        }
    }

    public void setHideMotionSpec(C2591h c2591h) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10763x2(c2591h);
        }
    }

    public void setHideMotionSpecResource(int i) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10760y2(i);
        }
    }

    public void setIconEndPadding(float f) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10757z2(f);
        }
    }

    public void setIconEndPaddingResource(int i) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10892A2(i);
        }
    }

    public void setIconStartPadding(float f) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10889B2(f);
        }
    }

    public void setIconStartPaddingResource(int i) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10886C2(i);
        }
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        if (this.f18546h != null && Build.VERSION.SDK_INT >= 17) {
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
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10883D2(i);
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
    public void m10921x7da65987(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f18550l = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f18549k = onClickListener;
        m10916x();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10880E2(colorStateList);
        }
        if (!this.f18546h.m10779s1()) {
            m10914z();
        }
    }

    public void setRippleColorResource(int i) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10877F2(i);
            if (this.f18546h.m10779s1()) {
                return;
            }
            m10914z();
        }
    }

    @Override // p063c.p120j.p121a.p168b.p182y.AbstractC2654p
    public void setShapeAppearanceModel(C2638m c2638m) {
        this.f18546h.setShapeAppearanceModel(c2638m);
    }

    public void setShowMotionSpec(C2591h c2591h) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10871H2(c2591h);
        }
    }

    public void setShowMotionSpecResource(int i) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10868I2(i);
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
        C4819a c4819a = this.f18546h;
        if (c4819a == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(c4819a.m10841R2() ? null : charSequence, bufferType);
        C4819a c4819a2 = this.f18546h;
        if (c4819a2 == null) {
            return;
        }
        c4819a2.m10865J2(charSequence);
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i) {
        super.setTextAppearance(i);
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10859L2(i);
        }
        m10942B();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10859L2(i);
        }
        m10942B();
    }

    public void setTextAppearance(C2612d c2612d) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10862K2(c2612d);
        }
        m10942B();
    }

    public void setTextAppearanceResource(int i) {
        setTextAppearance(getContext(), i);
    }

    public void setTextEndPadding(float f) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10856M2(f);
        }
    }

    public void setTextEndPaddingResource(int i) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10853N2(i);
        }
    }

    public void setTextStartPadding(float f) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10850O2(f);
        }
    }

    public void setTextStartPaddingResource(int i) {
        C4819a c4819a = this.f18546h;
        if (c4819a != null) {
            c4819a.m10847P2(i);
        }
    }

    /* renamed from: t */
    public boolean m10920t() {
        boolean z = false;
        playSoundEffect(0);
        View.OnClickListener onClickListener = this.f18549k;
        if (onClickListener != null) {
            onClickListener.onClick(this);
            z = true;
        }
        this.f18558t.m22475W(1, 1);
        return z;
    }

    /* renamed from: v */
    public boolean m10918v() {
        return this.f18555q;
    }
}
