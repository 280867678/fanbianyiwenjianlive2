package androidx.appcompat.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.Property;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.R;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;

/* loaded from: classes.dex */
public class SwitchCompat extends CompoundButton {
    private static final int b1 = 250;
    private static final int c1 = 0;
    private static final int d1 = 1;
    private static final int e1 = 2;
    private static final String f1 = "android.widget.Switch";
    private static final int g1 = 1;
    private static final int h1 = 2;
    private static final int i1 = 3;
    private static final Property<SwitchCompat, Float> j1 = new a(Float.class, "thumbPos");
    private static final int[] k1 = {16842912};
    private int A0;
    private boolean B0;
    private CharSequence C0;
    private CharSequence D0;
    private boolean E0;
    private int F0;
    private int G0;
    private float H0;
    private float I0;
    private VelocityTracker J0;
    private int K0;
    float L0;
    private int M0;
    private int N0;
    private int O0;
    private int P0;
    private int Q0;
    private int R0;
    private int S0;
    private final TextPaint T0;
    private ColorStateList U0;
    private Layout V0;
    private Layout W0;
    private TransformationMethod X0;
    ObjectAnimator Y0;
    private final l Z0;
    private final Rect a1;
    private Drawable o0;
    private ColorStateList p0;
    private PorterDuff.Mode q0;
    private boolean r0;
    private boolean s0;
    private Drawable t0;
    private ColorStateList u0;
    private PorterDuff.Mode v0;
    private boolean w0;
    private boolean x0;
    private int y0;
    private int z0;

    /* loaded from: classes.dex */
    class a extends Property<SwitchCompat, Float> {
        a(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public Float get(SwitchCompat switchCompat) {
            return Float.valueOf(switchCompat.L0);
        }

        /* renamed from: a */
        public void set(SwitchCompat switchCompat, Float f) {
            switchCompat.setThumbPosition(f.floatValue());
        }
    }

    public SwitchCompat(@NonNull Context context) {
        this(context, null);
    }

    private static float a(float f, float f2, float f3) {
        return f < f2 ? f2 : f > f3 ? f3 : f;
    }

    private void b() {
        if (this.t0 == null) {
            return;
        }
        if (this.w0 || this.x0) {
            this.t0 = androidx.core.graphics.drawable.a.i(this.t0).mutate();
            if (this.w0) {
                androidx.core.graphics.drawable.a.a(this.t0, this.u0);
            }
            if (this.x0) {
                androidx.core.graphics.drawable.a.a(this.t0, this.v0);
            }
            if (this.t0.isStateful()) {
                this.t0.setState(getDrawableState());
            }
        }
    }

    private void c() {
        ObjectAnimator objectAnimator = this.Y0;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    private boolean getTargetCheckedState() {
        return this.L0 > 0.5f;
    }

    private int getThumbOffset() {
        float f;
        if (l0.a(this)) {
            f = 1.0f - this.L0;
        } else {
            f = this.L0;
        }
        return (int) ((f * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Rect rect;
        Drawable drawable = this.t0;
        if (drawable == null) {
            return 0;
        }
        Rect rect2 = this.a1;
        drawable.getPadding(rect2);
        Drawable drawable2 = this.o0;
        if (drawable2 != null) {
            rect = p.d(drawable2);
        } else {
            rect = p.f290d;
        }
        return ((((this.M0 - this.O0) - rect2.left) - rect2.right) - rect.left) - rect.right;
    }

    public void a(Context context, int i) {
        f0 a2 = f0.a(context, i, R.styleable.TextAppearance);
        ColorStateList a3 = a2.a(R.styleable.TextAppearance_android_textColor);
        if (a3 != null) {
            this.U0 = a3;
        } else {
            this.U0 = getTextColors();
        }
        int c2 = a2.c(R.styleable.TextAppearance_android_textSize, 0);
        if (c2 != 0) {
            float f = c2;
            if (f != this.T0.getTextSize()) {
                this.T0.setTextSize(f);
                requestLayout();
            }
        }
        a(a2.d(R.styleable.TextAppearance_android_typeface, -1), a2.d(R.styleable.TextAppearance_android_textStyle, -1));
        if (a2.a(R.styleable.TextAppearance_textAllCaps, false)) {
            this.X0 = new androidx.appcompat.b.a(getContext());
        } else {
            this.X0 = null;
        }
        a2.g();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Rect rect;
        int i;
        int i2;
        Rect rect2 = this.a1;
        int i3 = this.P0;
        int i4 = this.Q0;
        int i5 = this.R0;
        int i6 = this.S0;
        int thumbOffset = getThumbOffset() + i3;
        Drawable drawable = this.o0;
        if (drawable != null) {
            rect = p.d(drawable);
        } else {
            rect = p.f290d;
        }
        Drawable drawable2 = this.t0;
        if (drawable2 != null) {
            drawable2.getPadding(rect2);
            int i7 = rect2.left;
            thumbOffset += i7;
            if (rect != null) {
                int i8 = rect.left;
                if (i8 > i7) {
                    i3 += i8 - i7;
                }
                int i9 = rect.top;
                int i10 = rect2.top;
                i = i9 > i10 ? (i9 - i10) + i4 : i4;
                int i11 = rect.right;
                int i12 = rect2.right;
                if (i11 > i12) {
                    i5 -= i11 - i12;
                }
                int i13 = rect.bottom;
                int i14 = rect2.bottom;
                if (i13 > i14) {
                    i2 = i6 - (i13 - i14);
                    this.t0.setBounds(i3, i, i5, i2);
                }
            } else {
                i = i4;
            }
            i2 = i6;
            this.t0.setBounds(i3, i, i5, i2);
        }
        Drawable drawable3 = this.o0;
        if (drawable3 != null) {
            drawable3.getPadding(rect2);
            int i15 = thumbOffset - rect2.left;
            int i16 = thumbOffset + this.O0 + rect2.right;
            this.o0.setBounds(i15, i4, i16, i6);
            Drawable background = getBackground();
            if (background != null) {
                androidx.core.graphics.drawable.a.a(background, i15, i4, i16, i6);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableHotspotChanged(float f, float f2) {
        if (Build.VERSION.SDK_INT >= 21) {
            super.drawableHotspotChanged(f, f2);
        }
        Drawable drawable = this.o0;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.a(drawable, f, f2);
        }
        Drawable drawable2 = this.t0;
        if (drawable2 != null) {
            androidx.core.graphics.drawable.a.a(drawable2, f, f2);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.o0;
        boolean z = false;
        if (drawable != null && drawable.isStateful()) {
            z = false | drawable.setState(drawableState);
        }
        Drawable drawable2 = this.t0;
        if (drawable2 != null && drawable2.isStateful()) {
            z |= drawable2.setState(drawableState);
        }
        if (z) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!l0.a(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.M0;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.A0 : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (l0.a(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.M0;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.A0 : compoundPaddingRight;
    }

    public boolean getShowText() {
        return this.E0;
    }

    public boolean getSplitTrack() {
        return this.B0;
    }

    public int getSwitchMinWidth() {
        return this.z0;
    }

    public int getSwitchPadding() {
        return this.A0;
    }

    public CharSequence getTextOff() {
        return this.D0;
    }

    public CharSequence getTextOn() {
        return this.C0;
    }

    public Drawable getThumbDrawable() {
        return this.o0;
    }

    public int getThumbTextPadding() {
        return this.y0;
    }

    @Nullable
    public ColorStateList getThumbTintList() {
        return this.p0;
    }

    @Nullable
    public PorterDuff.Mode getThumbTintMode() {
        return this.q0;
    }

    public Drawable getTrackDrawable() {
        return this.t0;
    }

    @Nullable
    public ColorStateList getTrackTintList() {
        return this.u0;
    }

    @Nullable
    public PorterDuff.Mode getTrackTintMode() {
        return this.v0;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.o0;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.t0;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.Y0;
        if (objectAnimator != null && objectAnimator.isStarted()) {
            this.Y0.end();
            this.Y0 = null;
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (isChecked()) {
            CompoundButton.mergeDrawableStates(onCreateDrawableState, k1);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        int i;
        super.onDraw(canvas);
        Rect rect = this.a1;
        Drawable drawable = this.t0;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i2 = this.Q0;
        int i3 = this.S0;
        int i4 = i2 + rect.top;
        int i5 = i3 - rect.bottom;
        Drawable drawable2 = this.o0;
        if (drawable != null) {
            if (!this.B0 || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect d2 = p.d(drawable2);
                drawable2.copyBounds(rect);
                rect.left += d2.left;
                rect.right -= d2.right;
                int save = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(save);
            }
        }
        int save2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Layout layout = getTargetCheckedState() ? this.V0 : this.W0;
        if (layout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.U0;
            if (colorStateList != null) {
                this.T0.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            this.T0.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                i = bounds.left + bounds.right;
            } else {
                i = getWidth();
            }
            canvas.translate((i / 2) - (layout.getWidth() / 2), ((i4 + i5) / 2) - (layout.getHeight() / 2));
            layout.draw(canvas);
        }
        canvas.restoreToCount(save2);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(f1);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(f1);
        CharSequence charSequence = isChecked() ? this.C0 : this.D0;
        if (!TextUtils.isEmpty(charSequence)) {
            CharSequence text = accessibilityNodeInfo.getText();
            if (TextUtils.isEmpty(text)) {
                accessibilityNodeInfo.setText(charSequence);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(text);
            sb.append(' ');
            sb.append(charSequence);
            accessibilityNodeInfo.setText(sb);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        super.onLayout(z, i, i2, i3, i4);
        int i11 = 0;
        if (this.o0 != null) {
            Rect rect = this.a1;
            Drawable drawable = this.t0;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect d2 = p.d(this.o0);
            i5 = Math.max(0, d2.left - rect.left);
            i11 = Math.max(0, d2.right - rect.right);
        } else {
            i5 = 0;
        }
        if (l0.a(this)) {
            i7 = getPaddingLeft() + i5;
            i6 = ((this.M0 + i7) - i5) - i11;
        } else {
            i6 = (getWidth() - getPaddingRight()) - i11;
            i7 = (i6 - this.M0) + i5 + i11;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            i10 = this.N0;
            i9 = (((getPaddingTop() + getHeight()) - getPaddingBottom()) / 2) - (i10 / 2);
        } else if (gravity != 80) {
            i9 = getPaddingTop();
            i10 = this.N0;
        } else {
            i8 = getHeight() - getPaddingBottom();
            i9 = i8 - this.N0;
            this.P0 = i7;
            this.Q0 = i9;
            this.S0 = i8;
            this.R0 = i6;
        }
        i8 = i10 + i9;
        this.P0 = i7;
        this.Q0 = i9;
        this.S0 = i8;
        this.R0 = i6;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        if (this.E0) {
            if (this.V0 == null) {
                this.V0 = a(this.C0);
            }
            if (this.W0 == null) {
                this.W0 = a(this.D0);
            }
        }
        Rect rect = this.a1;
        Drawable drawable = this.o0;
        int i5 = 0;
        if (drawable != null) {
            drawable.getPadding(rect);
            i4 = (this.o0.getIntrinsicWidth() - rect.left) - rect.right;
            i3 = this.o0.getIntrinsicHeight();
        } else {
            i4 = 0;
            i3 = 0;
        }
        this.O0 = Math.max(this.E0 ? Math.max(this.V0.getWidth(), this.W0.getWidth()) + (this.y0 * 2) : 0, i4);
        Drawable drawable2 = this.t0;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            i5 = this.t0.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int i6 = rect.left;
        int i7 = rect.right;
        Drawable drawable3 = this.o0;
        if (drawable3 != null) {
            Rect d2 = p.d(drawable3);
            i6 = Math.max(i6, d2.left);
            i7 = Math.max(i7, d2.right);
        }
        int max = Math.max(this.z0, (this.O0 * 2) + i6 + i7);
        int max2 = Math.max(i5, i3);
        this.M0 = max;
        this.N0 = max2;
        super.onMeasure(i, i2);
        if (getMeasuredHeight() < max2) {
            setMeasuredDimension(getMeasuredWidthAndState(), max2);
        }
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.C0 : this.D0;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0012, code lost:
        if (r0 != 3) goto L_0x00bb;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            android.view.VelocityTracker r0 = r6.J0
            r0.addMovement(r7)
            int r0 = r7.getActionMasked()
            r1 = 1
            if (r0 == 0) goto L_0x00a1
            r2 = 2
            if (r0 == r1) goto L_0x008d
            if (r0 == r2) goto L_0x0016
            r3 = 3
            if (r0 == r3) goto L_0x008d
            goto L_0x00bb
        L_0x0016:
            int r0 = r6.F0
            if (r0 == 0) goto L_0x00bb
            if (r0 == r1) goto L_0x0059
            if (r0 == r2) goto L_0x0020
            goto L_0x00bb
        L_0x0020:
            float r7 = r7.getX()
            int r0 = r6.getThumbScrollRange()
            float r2 = r6.H0
            float r2 = r7 - r2
            r3 = 1065353216(0x3f800000, float:1.0)
            r4 = 0
            if (r0 == 0) goto L_0x0034
            float r0 = (float) r0
            float r2 = r2 / r0
            goto L_0x003f
        L_0x0034:
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L_0x003b
            r2 = 1065353216(0x3f800000, float:1.0)
            goto L_0x003f
        L_0x003b:
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
        L_0x003f:
            boolean r0 = androidx.appcompat.widget.l0.a(r6)
            if (r0 == 0) goto L_0x0046
            float r2 = -r2
        L_0x0046:
            float r0 = r6.L0
            float r0 = r0 + r2
            float r0 = a(r0, r4, r3)
            float r2 = r6.L0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L_0x0058
            r6.H0 = r7
            r6.setThumbPosition(r0)
        L_0x0058:
            return r1
        L_0x0059:
            float r0 = r7.getX()
            float r3 = r7.getY()
            float r4 = r6.H0
            float r4 = r0 - r4
            float r4 = java.lang.Math.abs(r4)
            int r5 = r6.G0
            float r5 = (float) r5
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 > 0) goto L_0x007f
            float r4 = r6.I0
            float r4 = r3 - r4
            float r4 = java.lang.Math.abs(r4)
            int r5 = r6.G0
            float r5 = (float) r5
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L_0x00bb
        L_0x007f:
            r6.F0 = r2
            android.view.ViewParent r7 = r6.getParent()
            r7.requestDisallowInterceptTouchEvent(r1)
            r6.H0 = r0
            r6.I0 = r3
            return r1
        L_0x008d:
            int r0 = r6.F0
            if (r0 != r2) goto L_0x0098
            r6.b(r7)
            super.onTouchEvent(r7)
            return r1
        L_0x0098:
            r0 = 0
            r6.F0 = r0
            android.view.VelocityTracker r0 = r6.J0
            r0.clear()
            goto L_0x00bb
        L_0x00a1:
            float r0 = r7.getX()
            float r2 = r7.getY()
            boolean r3 = r6.isEnabled()
            if (r3 == 0) goto L_0x00bb
            boolean r3 = r6.a(r0, r2)
            if (r3 == 0) goto L_0x00bb
            r6.F0 = r1
            r6.H0 = r0
            r6.I0 = r2
        L_0x00bb:
            boolean r7 = super.onTouchEvent(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SwitchCompat.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        super.setChecked(z);
        boolean isChecked = isChecked();
        if (getWindowToken() == null || !ViewCompat.q0(this)) {
            c();
            setThumbPosition(isChecked ? 1.0f : 0.0f);
            return;
        }
        a(isChecked);
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(TextViewCompat.b(this, callback));
    }

    public void setShowText(boolean z) {
        if (this.E0 != z) {
            this.E0 = z;
            requestLayout();
        }
    }

    public void setSplitTrack(boolean z) {
        this.B0 = z;
        invalidate();
    }

    public void setSwitchMinWidth(int i) {
        this.z0 = i;
        requestLayout();
    }

    public void setSwitchPadding(int i) {
        this.A0 = i;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        if ((this.T0.getTypeface() != null && !this.T0.getTypeface().equals(typeface)) || (this.T0.getTypeface() == null && typeface != null)) {
            this.T0.setTypeface(typeface);
            requestLayout();
            invalidate();
        }
    }

    public void setTextOff(CharSequence charSequence) {
        this.D0 = charSequence;
        requestLayout();
    }

    public void setTextOn(CharSequence charSequence) {
        this.C0 = charSequence;
        requestLayout();
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.o0;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.o0 = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    void setThumbPosition(float f) {
        this.L0 = f;
        invalidate();
    }

    public void setThumbResource(int i) {
        setThumbDrawable(androidx.appcompat.a.a.a.c(getContext(), i));
    }

    public void setThumbTextPadding(int i) {
        this.y0 = i;
        requestLayout();
    }

    public void setThumbTintList(@Nullable ColorStateList colorStateList) {
        this.p0 = colorStateList;
        this.r0 = true;
        a();
    }

    public void setThumbTintMode(@Nullable PorterDuff.Mode mode) {
        this.q0 = mode;
        this.s0 = true;
        a();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.t0;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.t0 = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i) {
        setTrackDrawable(androidx.appcompat.a.a.a.c(getContext(), i));
    }

    public void setTrackTintList(@Nullable ColorStateList colorStateList) {
        this.u0 = colorStateList;
        this.w0 = true;
        b();
    }

    public void setTrackTintMode(@Nullable PorterDuff.Mode mode) {
        this.v0 = mode;
        this.x0 = true;
        b();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.o0 || drawable == this.t0;
    }

    public SwitchCompat(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.switchStyle);
    }

    public SwitchCompat(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.p0 = null;
        this.q0 = null;
        this.r0 = false;
        this.s0 = false;
        this.u0 = null;
        this.v0 = null;
        this.w0 = false;
        this.x0 = false;
        this.J0 = VelocityTracker.obtain();
        this.a1 = new Rect();
        a0.a(this, getContext());
        this.T0 = new TextPaint(1);
        Resources resources = getResources();
        this.T0.density = resources.getDisplayMetrics().density;
        f0 a2 = f0.a(context, attributeSet, R.styleable.SwitchCompat, i, 0);
        ViewCompat.a(this, context, R.styleable.SwitchCompat, attributeSet, a2.e(), i, 0);
        this.o0 = a2.b(R.styleable.SwitchCompat_android_thumb);
        Drawable drawable = this.o0;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        this.t0 = a2.b(R.styleable.SwitchCompat_track);
        Drawable drawable2 = this.t0;
        if (drawable2 != null) {
            drawable2.setCallback(this);
        }
        this.C0 = a2.g(R.styleable.SwitchCompat_android_textOn);
        this.D0 = a2.g(R.styleable.SwitchCompat_android_textOff);
        this.E0 = a2.a(R.styleable.SwitchCompat_showText, true);
        this.y0 = a2.c(R.styleable.SwitchCompat_thumbTextPadding, 0);
        this.z0 = a2.c(R.styleable.SwitchCompat_switchMinWidth, 0);
        this.A0 = a2.c(R.styleable.SwitchCompat_switchPadding, 0);
        this.B0 = a2.a(R.styleable.SwitchCompat_splitTrack, false);
        ColorStateList a3 = a2.a(R.styleable.SwitchCompat_thumbTint);
        if (a3 != null) {
            this.p0 = a3;
            this.r0 = true;
        }
        PorterDuff.Mode a4 = p.a(a2.d(R.styleable.SwitchCompat_thumbTintMode, -1), null);
        if (this.q0 != a4) {
            this.q0 = a4;
            this.s0 = true;
        }
        if (this.r0 || this.s0) {
            a();
        }
        ColorStateList a5 = a2.a(R.styleable.SwitchCompat_trackTint);
        if (a5 != null) {
            this.u0 = a5;
            this.w0 = true;
        }
        PorterDuff.Mode a6 = p.a(a2.d(R.styleable.SwitchCompat_trackTintMode, -1), null);
        if (this.v0 != a6) {
            this.v0 = a6;
            this.x0 = true;
        }
        if (this.w0 || this.x0) {
            b();
        }
        int g = a2.g(R.styleable.SwitchCompat_switchTextAppearance, 0);
        if (g != 0) {
            a(context, g);
        }
        this.Z0 = new l(this);
        this.Z0.a(attributeSet, i);
        a2.g();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.G0 = viewConfiguration.getScaledTouchSlop();
        this.K0 = viewConfiguration.getScaledMinimumFlingVelocity();
        refreshDrawableState();
        setChecked(isChecked());
    }

    private void b(MotionEvent motionEvent) {
        this.F0 = 0;
        boolean z = true;
        boolean z2 = motionEvent.getAction() == 1 && isEnabled();
        boolean isChecked = isChecked();
        if (z2) {
            this.J0.computeCurrentVelocity(1000);
            float xVelocity = this.J0.getXVelocity();
            if (Math.abs(xVelocity) <= this.K0) {
                z = getTargetCheckedState();
            } else if (!l0.a(this) ? xVelocity <= 0.0f : xVelocity >= 0.0f) {
                z = false;
            }
        } else {
            z = isChecked;
        }
        if (z != isChecked) {
            playSoundEffect(0);
        }
        setChecked(z);
        a(motionEvent);
    }

    private void a(int i, int i2) {
        Typeface typeface;
        if (i == 1) {
            typeface = Typeface.SANS_SERIF;
        } else if (i != 2) {
            typeface = i != 3 ? null : Typeface.MONOSPACE;
        } else {
            typeface = Typeface.SERIF;
        }
        a(typeface, i2);
    }

    public void a(Typeface typeface, int i) {
        Typeface typeface2;
        float f = 0.0f;
        boolean z = false;
        if (i > 0) {
            if (typeface == null) {
                typeface2 = Typeface.defaultFromStyle(i);
            } else {
                typeface2 = Typeface.create(typeface, i);
            }
            setSwitchTypeface(typeface2);
            int i2 = (~(typeface2 != null ? typeface2.getStyle() : 0)) & i;
            TextPaint textPaint = this.T0;
            if ((i2 & 1) != 0) {
                z = true;
            }
            textPaint.setFakeBoldText(z);
            TextPaint textPaint2 = this.T0;
            if ((i2 & 2) != 0) {
                f = -0.25f;
            }
            textPaint2.setTextSkewX(f);
            return;
        }
        this.T0.setFakeBoldText(false);
        this.T0.setTextSkewX(0.0f);
        setSwitchTypeface(typeface);
    }

    private void a() {
        if (this.o0 == null) {
            return;
        }
        if (this.r0 || this.s0) {
            this.o0 = androidx.core.graphics.drawable.a.i(this.o0).mutate();
            if (this.r0) {
                androidx.core.graphics.drawable.a.a(this.o0, this.p0);
            }
            if (this.s0) {
                androidx.core.graphics.drawable.a.a(this.o0, this.q0);
            }
            if (this.o0.isStateful()) {
                this.o0.setState(getDrawableState());
            }
        }
    }

    private Layout a(CharSequence charSequence) {
        TransformationMethod transformationMethod = this.X0;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, this);
        }
        TextPaint textPaint = this.T0;
        return new StaticLayout(charSequence, textPaint, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    private boolean a(float f, float f2) {
        if (this.o0 == null) {
            return false;
        }
        int thumbOffset = getThumbOffset();
        this.o0.getPadding(this.a1);
        int i = this.Q0;
        int i2 = this.G0;
        int i3 = i - i2;
        int i4 = (this.P0 + thumbOffset) - i2;
        Rect rect = this.a1;
        return f > ((float) i4) && f < ((float) ((((this.O0 + i4) + rect.left) + rect.right) + i2)) && f2 > ((float) i3) && f2 < ((float) (this.S0 + i2));
    }

    private void a(MotionEvent motionEvent) {
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setAction(3);
        super.onTouchEvent(obtain);
        obtain.recycle();
    }

    private void a(boolean z) {
        this.Y0 = ObjectAnimator.ofFloat(this, j1, z ? 1.0f : 0.0f);
        this.Y0.setDuration(250L);
        if (Build.VERSION.SDK_INT >= 18) {
            this.Y0.setAutoCancel(true);
        }
        this.Y0.start();
    }
}
