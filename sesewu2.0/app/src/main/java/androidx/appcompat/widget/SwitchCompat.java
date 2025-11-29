package androidx.appcompat.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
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
import android.view.VelocityTracker;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import com.qq.ssw6.R;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p147e0.AppOpsManagerCompat;
import tencent.p333k.AppCompatResources;
import tencent.p458o0.C3606u;
import tencent.p458o0.ViewCompat;
import tencent.p488p.AppCompatTextHelper;
import tencent.p488p.C4242o0;
import tencent.p488p.DrawableUtils;

/* loaded from: classes.dex */
public class SwitchCompat extends CompoundButton {

    /* renamed from: a0 */
    public static final Property<SwitchCompat, Float> f410a0 = new C0077a(Float.class, "thumbPos");

    /* renamed from: b0 */
    public static final int[] f411b0 = {16842912};

    /* renamed from: A */
    public int f412A;

    /* renamed from: B */
    public int f413B;

    /* renamed from: C */
    public int f414C;

    /* renamed from: D */
    public int f415D;

    /* renamed from: O */
    public int f416O;

    /* renamed from: P */
    public final TextPaint f417P;

    /* renamed from: Q */
    public ColorStateList f418Q;

    /* renamed from: R */
    public Layout f419R;

    /* renamed from: S */
    public Layout f420S;

    /* renamed from: T */
    public TransformationMethod f421T;

    /* renamed from: U */
    public ObjectAnimator f422U;

    /* renamed from: V */
    public final AppCompatTextHelper f423V;

    /* renamed from: W */
    public final Rect f424W;

    /* renamed from: a */
    public Drawable f425a;

    /* renamed from: b */
    public ColorStateList f426b;

    /* renamed from: c */
    public PorterDuff.Mode f427c;

    /* renamed from: d */
    public boolean f428d;

    /* renamed from: e */
    public boolean f429e;

    /* renamed from: f */
    public Drawable f430f;

    /* renamed from: g */
    public ColorStateList f431g;

    /* renamed from: h */
    public PorterDuff.Mode f432h;

    /* renamed from: i */
    public boolean f433i;

    /* renamed from: j */
    public boolean f434j;

    /* renamed from: k */
    public int f435k;

    /* renamed from: l */
    public int f436l;

    /* renamed from: m */
    public int f437m;

    /* renamed from: n */
    public boolean f438n;

    /* renamed from: o */
    public CharSequence f439o;

    /* renamed from: p */
    public CharSequence f440p;

    /* renamed from: q */
    public boolean f441q;

    /* renamed from: r */
    public int f442r;

    /* renamed from: s */
    public int f443s;

    /* renamed from: t */
    public float f444t;

    /* renamed from: u */
    public float f445u;

    /* renamed from: v */
    public VelocityTracker f446v;

    /* renamed from: w */
    public int f447w;

    /* renamed from: x */
    public float f448x;

    /* renamed from: y */
    public int f449y;

    /* renamed from: z */
    public int f450z;

    /* renamed from: androidx.appcompat.widget.SwitchCompat$a */
    /* loaded from: classes.dex */
    public class C0077a extends Property<SwitchCompat, Float> {
        public C0077a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Float get(SwitchCompat switchCompat) {
            return Float.valueOf(switchCompat.f448x);
        }

        @Override // android.util.Property
        public void set(SwitchCompat switchCompat, Float f) {
            switchCompat.setThumbPosition(f.floatValue());
        }
    }

    public SwitchCompat(Context context) {
        this(context, null);
    }

    private boolean getTargetCheckedState() {
        return this.f448x > 0.5f;
    }

    private int getThumbOffset() {
        float f;
        if (C4242o0.m5130b(this)) {
            f = 1.0f - this.f448x;
        } else {
            f = this.f448x;
        }
        return (int) ((f * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Rect rect;
        Drawable drawable = this.f430f;
        if (drawable == null) {
            return 0;
        }
        Rect rect2 = this.f424W;
        drawable.getPadding(rect2);
        Drawable drawable2 = this.f425a;
        if (drawable2 != null) {
            rect = DrawableUtils.m5082b(drawable2);
        } else {
            rect = DrawableUtils.f16798c;
        }
        return ((((this.f449y - this.f412A) - rect2.left) - rect2.right) - rect.left) - rect.right;
    }

    /* renamed from: a */
    public final void m12463a() {
        Drawable drawable = this.f425a;
        if (drawable == null) {
            return;
        }
        if (this.f428d || this.f429e) {
            Drawable mutate = drawable.mutate();
            this.f425a = mutate;
            if (this.f428d) {
                mutate.setTintList(this.f426b);
            }
            if (this.f429e) {
                this.f425a.setTintMode(this.f427c);
            }
            if (this.f425a.isStateful()) {
                this.f425a.setState(getDrawableState());
            }
        }
    }

    /* renamed from: b */
    public final void m12462b() {
        Drawable drawable = this.f430f;
        if (drawable == null) {
            return;
        }
        if (this.f433i || this.f434j) {
            Drawable mutate = drawable.mutate();
            this.f430f = mutate;
            if (this.f433i) {
                mutate.setTintList(this.f431g);
            }
            if (this.f434j) {
                this.f430f.setTintMode(this.f432h);
            }
            if (this.f430f.isStateful()) {
                this.f430f.setState(getDrawableState());
            }
        }
    }

    /* renamed from: c */
    public final Layout m12461c(CharSequence charSequence) {
        TransformationMethod transformationMethod = this.f421T;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, this);
        }
        CharSequence charSequence2 = charSequence;
        TextPaint textPaint = this.f417P;
        return new StaticLayout(charSequence2, textPaint, charSequence2 != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence2, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    /* renamed from: d */
    public final void m12460d() {
        if (Build.VERSION.SDK_INT >= 30) {
            Object obj = this.f440p;
            if (obj == null) {
                obj = getResources().getString(R.string.abc_capital_off);
            }
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            new C3606u(R.id.tag_state_description, CharSequence.class, 64, 30).m6516e(this, obj);
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Rect rect;
        int i;
        int i2;
        Rect rect2 = this.f424W;
        int i3 = this.f413B;
        int i4 = this.f414C;
        int i5 = this.f415D;
        int i6 = this.f416O;
        int thumbOffset = getThumbOffset() + i3;
        Drawable drawable = this.f425a;
        if (drawable != null) {
            rect = DrawableUtils.m5082b(drawable);
        } else {
            rect = DrawableUtils.f16798c;
        }
        Drawable drawable2 = this.f430f;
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
                    this.f430f.setBounds(i3, i, i5, i2);
                }
            } else {
                i = i4;
            }
            i2 = i6;
            this.f430f.setBounds(i3, i, i5, i2);
        }
        Drawable drawable3 = this.f425a;
        if (drawable3 != null) {
            drawable3.getPadding(rect2);
            int i15 = thumbOffset - rect2.left;
            int i16 = thumbOffset + this.f412A + rect2.right;
            this.f425a.setBounds(i15, i4, i16, i6);
            Drawable background = getBackground();
            if (background != null) {
                background.setHotspotBounds(i15, i4, i16, i6);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableHotspotChanged(float f, float f2) {
        super.drawableHotspotChanged(f, f2);
        Drawable drawable = this.f425a;
        if (drawable != null) {
            drawable.setHotspot(f, f2);
        }
        Drawable drawable2 = this.f430f;
        if (drawable2 != null) {
            drawable2.setHotspot(f, f2);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f425a;
        boolean z = false;
        if (drawable != null && drawable.isStateful()) {
            z = false | drawable.setState(drawableState);
        }
        Drawable drawable2 = this.f430f;
        if (drawable2 != null && drawable2.isStateful()) {
            z |= drawable2.setState(drawableState);
        }
        if (z) {
            invalidate();
        }
    }

    /* renamed from: e */
    public final void m12459e() {
        if (Build.VERSION.SDK_INT >= 30) {
            Object obj = this.f439o;
            if (obj == null) {
                obj = getResources().getString(R.string.abc_capital_on);
            }
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            new C3606u(R.id.tag_state_description, CharSequence.class, 64, 30).m6516e(this, obj);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!C4242o0.m5130b(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f449y;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f437m : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (C4242o0.m5130b(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f449y;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f437m : compoundPaddingRight;
    }

    public boolean getShowText() {
        return this.f441q;
    }

    public boolean getSplitTrack() {
        return this.f438n;
    }

    public int getSwitchMinWidth() {
        return this.f436l;
    }

    public int getSwitchPadding() {
        return this.f437m;
    }

    public CharSequence getTextOff() {
        return this.f440p;
    }

    public CharSequence getTextOn() {
        return this.f439o;
    }

    public Drawable getThumbDrawable() {
        return this.f425a;
    }

    public int getThumbTextPadding() {
        return this.f435k;
    }

    public ColorStateList getThumbTintList() {
        return this.f426b;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f427c;
    }

    public Drawable getTrackDrawable() {
        return this.f430f;
    }

    public ColorStateList getTrackTintList() {
        return this.f431g;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f432h;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f425a;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f430f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.f422U;
        if (objectAnimator != null && objectAnimator.isStarted()) {
            this.f422U.end();
            this.f422U = null;
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (isChecked()) {
            CompoundButton.mergeDrawableStates(onCreateDrawableState, f411b0);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        super.onDraw(canvas);
        Rect rect = this.f424W;
        Drawable drawable = this.f430f;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i2 = this.f414C;
        int i3 = this.f416O;
        int i4 = i2 + rect.top;
        int i5 = i3 - rect.bottom;
        Drawable drawable2 = this.f425a;
        if (drawable != null) {
            if (!this.f438n || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect b = DrawableUtils.m5082b(drawable2);
                drawable2.copyBounds(rect);
                rect.left += b.left;
                rect.right -= b.right;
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
        Layout layout = getTargetCheckedState() ? this.f419R : this.f420S;
        if (layout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.f418Q;
            if (colorStateList != null) {
                this.f417P.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            this.f417P.drawableState = drawableState;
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
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence = isChecked() ? this.f439o : this.f440p;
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
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        super.onLayout(z, i, i2, i3, i4);
        int i10 = 0;
        if (this.f425a != null) {
            Rect rect = this.f424W;
            Drawable drawable = this.f430f;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect b = DrawableUtils.m5082b(this.f425a);
            i5 = Math.max(0, b.left - rect.left);
            i10 = Math.max(0, b.right - rect.right);
        } else {
            i5 = 0;
        }
        if (C4242o0.m5130b(this)) {
            i7 = getPaddingLeft() + i5;
            i6 = ((this.f449y + i7) - i5) - i10;
        } else {
            i6 = (getWidth() - getPaddingRight()) - i10;
            i7 = (i6 - this.f449y) + i5 + i10;
        }
        int gravity = getGravity() & UMErrorCode.E_UM_BE_DEFLATE_FAILED;
        if (gravity == 16) {
            int paddingTop = getPaddingTop();
            int i11 = this.f450z;
            int height = (((getHeight() + paddingTop) - getPaddingBottom()) / 2) - (i11 / 2);
            i8 = i11 + height;
            i9 = height;
        } else if (gravity != 80) {
            i9 = getPaddingTop();
            i8 = this.f450z + i9;
        } else {
            i8 = getHeight() - getPaddingBottom();
            i9 = i8 - this.f450z;
        }
        this.f413B = i7;
        this.f414C = i9;
        this.f416O = i8;
        this.f415D = i6;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        if (this.f441q) {
            if (this.f419R == null) {
                this.f419R = m12461c(this.f439o);
            }
            if (this.f420S == null) {
                this.f420S = m12461c(this.f440p);
            }
        }
        Rect rect = this.f424W;
        Drawable drawable = this.f425a;
        int i6 = 0;
        if (drawable != null) {
            drawable.getPadding(rect);
            i4 = (this.f425a.getIntrinsicWidth() - rect.left) - rect.right;
            i3 = this.f425a.getIntrinsicHeight();
        } else {
            i4 = 0;
            i3 = 0;
        }
        if (this.f441q) {
            i5 = (this.f435k * 2) + Math.max(this.f419R.getWidth(), this.f420S.getWidth());
        } else {
            i5 = 0;
        }
        this.f412A = Math.max(i5, i4);
        Drawable drawable2 = this.f430f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            i6 = this.f430f.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int i7 = rect.left;
        int i8 = rect.right;
        Drawable drawable3 = this.f425a;
        if (drawable3 != null) {
            Rect b = DrawableUtils.m5082b(drawable3);
            i7 = Math.max(i7, b.left);
            i8 = Math.max(i8, b.right);
        }
        int max = Math.max(this.f436l, (this.f412A * 2) + i7 + i8);
        int max2 = Math.max(i6, i3);
        this.f449y = max;
        this.f450z = max2;
        super.onMeasure(i, i2);
        if (getMeasuredHeight() < max2) {
            setMeasuredDimension(getMeasuredWidthAndState(), max2);
        }
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f439o : this.f440p;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0014, code lost:
        if (r0 != 3) goto L79;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SwitchCompat.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        super.setChecked(z);
        boolean isChecked = isChecked();
        if (isChecked) {
            m12459e();
        } else {
            m12460d();
        }
        float f = 1.0f;
        if (getWindowToken() != null) {
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            if (isLaidOut()) {
                if (!isChecked) {
                    f = 0.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f410a0, f);
                this.f422U = ofFloat;
                ofFloat.setDuration(250L);
                this.f422U.setAutoCancel(true);
                this.f422U.start();
                return;
            }
        }
        ObjectAnimator objectAnimator = this.f422U;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        if (!isChecked) {
            f = 0.0f;
        }
        setThumbPosition(f);
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AppOpsManagerCompat.m9008J(this, callback));
    }

    public void setShowText(boolean z) {
        if (this.f441q != z) {
            this.f441q = z;
            requestLayout();
        }
    }

    public void setSplitTrack(boolean z) {
        this.f438n = z;
        invalidate();
    }

    public void setSwitchMinWidth(int i) {
        this.f436l = i;
        requestLayout();
    }

    public void setSwitchPadding(int i) {
        this.f437m = i;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        if ((this.f417P.getTypeface() != null && !this.f417P.getTypeface().equals(typeface)) || (this.f417P.getTypeface() == null && typeface != null)) {
            this.f417P.setTypeface(typeface);
            requestLayout();
            invalidate();
        }
    }

    public void setTextOff(CharSequence charSequence) {
        this.f440p = charSequence;
        requestLayout();
        if (!isChecked()) {
            m12460d();
        }
    }

    public void setTextOn(CharSequence charSequence) {
        this.f439o = charSequence;
        requestLayout();
        if (isChecked()) {
            m12459e();
        }
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f425a;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f425a = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f) {
        this.f448x = f;
        invalidate();
    }

    public void setThumbResource(int i) {
        setThumbDrawable(AppCompatResources.m7561a(getContext(), i));
    }

    public void setThumbTextPadding(int i) {
        this.f435k = i;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f426b = colorStateList;
        this.f428d = true;
        m12463a();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f427c = mode;
        this.f429e = true;
        m12463a();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f430f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f430f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i) {
        setTrackDrawable(AppCompatResources.m7561a(getContext(), i));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f431g = colorStateList;
        this.f433i = true;
        m12462b();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f432h = mode;
        this.f434j = true;
        m12462b();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f425a || drawable == this.f430f;
    }

    public SwitchCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.switchStyle);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x010b, code lost:
        if (r9 != null) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public SwitchCompat(android.content.Context r13, android.util.AttributeSet r14, int r15) {
        /*
            Method dump skipped, instructions count: 452
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SwitchCompat.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }
}
