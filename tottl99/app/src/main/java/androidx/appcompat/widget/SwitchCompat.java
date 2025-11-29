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
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import androidx.core.graphics.drawable.C0474a;
import androidx.core.widget.C0496i;
import p006b.p007a.C0845a;
import p006b.p007a.C0854j;
import p006b.p007a.p008k.p009a.C0855a;
import p006b.p007a.p013n.C0874a;
import p006b.p028g.p038l.C1132w;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class SwitchCompat extends CompoundButton {

    /* renamed from: a */
    private static final Property<SwitchCompat, Float> f956a = new C0196a(Float.class, "thumbPos");

    /* renamed from: b */
    private static final int[] f957b = {16842912};

    /* renamed from: A */
    private int f958A;

    /* renamed from: B */
    private int f959B;

    /* renamed from: C */
    private int f960C;

    /* renamed from: D */
    private int f961D;

    /* renamed from: G */
    private int f962G;

    /* renamed from: H */
    private int f963H;

    /* renamed from: I */
    private int f964I;

    /* renamed from: J */
    private final TextPaint f965J;

    /* renamed from: K */
    private ColorStateList f966K;

    /* renamed from: L */
    private Layout f967L;

    /* renamed from: M */
    private Layout f968M;

    /* renamed from: N */
    private TransformationMethod f969N;

    /* renamed from: O */
    ObjectAnimator f970O;

    /* renamed from: P */
    private final C0248n f971P;

    /* renamed from: Q */
    private final Rect f972Q;

    /* renamed from: c */
    private Drawable f973c;

    /* renamed from: d */
    private ColorStateList f974d;

    /* renamed from: e */
    private PorterDuff.Mode f975e;

    /* renamed from: f */
    private boolean f976f;

    /* renamed from: g */
    private boolean f977g;

    /* renamed from: h */
    private Drawable f978h;

    /* renamed from: i */
    private ColorStateList f979i;

    /* renamed from: j */
    private PorterDuff.Mode f980j;

    /* renamed from: k */
    private boolean f981k;

    /* renamed from: l */
    private boolean f982l;

    /* renamed from: m */
    private int f983m;

    /* renamed from: n */
    private int f984n;

    /* renamed from: o */
    private int f985o;

    /* renamed from: p */
    private boolean f986p;

    /* renamed from: q */
    private CharSequence f987q;

    /* renamed from: r */
    private CharSequence f988r;

    /* renamed from: s */
    private boolean f989s;

    /* renamed from: t */
    private int f990t;

    /* renamed from: u */
    private int f991u;

    /* renamed from: v */
    private float f992v;

    /* renamed from: w */
    private float f993w;

    /* renamed from: x */
    private VelocityTracker f994x;

    /* renamed from: y */
    private int f995y;

    /* renamed from: z */
    float f996z;

    /* renamed from: androidx.appcompat.widget.SwitchCompat$a */
    /* loaded from: classes.dex */
    class C0196a extends Property<SwitchCompat, Float> {
        C0196a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(SwitchCompat switchCompat) {
            return Float.valueOf(switchCompat.f996z);
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(SwitchCompat switchCompat, Float f) {
            switchCompat.setThumbPosition(f.floatValue());
        }
    }

    public SwitchCompat(Context context) {
        this(context, null);
    }

    public SwitchCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0845a.f4221M);
    }

    public SwitchCompat(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f974d = null;
        this.f975e = null;
        this.f976f = false;
        this.f977g = false;
        this.f979i = null;
        this.f980j = null;
        this.f981k = false;
        this.f982l = false;
        this.f994x = VelocityTracker.obtain();
        this.f972Q = new Rect();
        C0211b0.m1097a(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.f965J = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        int[] iArr = C0854j.f4460K2;
        C0231g0 m1193v = C0231g0.m1193v(context, attributeSet, iArr, i, 0);
        C1132w.m6315l0(this, context, iArr, attributeSet, m1193v.mo1717r(), i, 0);
        Drawable mo1706g = m1193v.mo1706g(C0854j.f4475N2);
        this.f973c = mo1706g;
        if (mo1706g != null) {
            mo1706g.setCallback(this);
        }
        Drawable mo1706g2 = m1193v.mo1706g(C0854j.f4520W2);
        this.f978h = mo1706g2;
        if (mo1706g2 != null) {
            mo1706g2.setCallback(this);
        }
        this.f987q = m1193v.mo1715p(C0854j.f4465L2);
        this.f988r = m1193v.mo1715p(C0854j.f4470M2);
        this.f989s = m1193v.mo1700a(C0854j.f4480O2, true);
        this.f983m = m1193v.mo1705f(C0854j.f4505T2, 0);
        this.f984n = m1193v.mo1705f(C0854j.f4490Q2, 0);
        this.f985o = m1193v.mo1705f(C0854j.f4495R2, 0);
        this.f986p = m1193v.mo1700a(C0854j.f4485P2, false);
        ColorStateList mo1702c = m1193v.mo1702c(C0854j.f4510U2);
        if (mo1702c != null) {
            this.f974d = mo1702c;
            this.f976f = true;
        }
        PorterDuff.Mode m1404e = C0257r.m1404e(m1193v.mo1710k(C0854j.f4515V2, -1), null);
        if (this.f975e != m1404e) {
            this.f975e = m1404e;
            this.f977g = true;
        }
        if (this.f976f || this.f977g) {
            m994b();
        }
        ColorStateList mo1702c2 = m1193v.mo1702c(C0854j.f4525X2);
        if (mo1702c2 != null) {
            this.f979i = mo1702c2;
            this.f981k = true;
        }
        PorterDuff.Mode m1404e2 = C0257r.m1404e(m1193v.mo1710k(C0854j.f4530Y2, -1), null);
        if (this.f980j != m1404e2) {
            this.f980j = m1404e2;
            this.f982l = true;
        }
        if (this.f981k || this.f982l) {
            m995c();
        }
        int mo1713n = m1193v.mo1713n(C0854j.f4500S2, 0);
        if (mo1713n != 0) {
            mo1469i(context, mo1713n);
        }
        C0248n c0248n = new C0248n(this);
        this.f971P = c0248n;
        c0248n.mo1801m(attributeSet, i);
        m1193v.mo1719w();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f991u = viewConfiguration.getScaledTouchSlop();
        this.f995y = viewConfiguration.getScaledMinimumFlingVelocity();
        refreshDrawableState();
        setChecked(isChecked());
    }

    /* renamed from: a */
    private void m993a(boolean z) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f956a, z ? 1.0f : 0.0f);
        this.f970O = ofFloat;
        ofFloat.setDuration(250L);
        if (Build.VERSION.SDK_INT >= 18) {
            this.f970O.setAutoCancel(true);
        }
        this.f970O.start();
    }

    /* renamed from: b */
    private void m994b() {
        Drawable drawable = this.f973c;
        if (drawable != null) {
            if (!this.f976f && !this.f977g) {
                return;
            }
            Drawable mutate = C0474a.m2578r(drawable).mutate();
            this.f973c = mutate;
            if (this.f976f) {
                C0474a.m2575o(mutate, this.f974d);
            }
            if (this.f977g) {
                C0474a.m2576p(this.f973c, this.f975e);
            }
            if (!this.f973c.isStateful()) {
                return;
            }
            this.f973c.setState(getDrawableState());
        }
    }

    /* renamed from: c */
    private void m995c() {
        Drawable drawable = this.f978h;
        if (drawable != null) {
            if (!this.f981k && !this.f982l) {
                return;
            }
            Drawable mutate = C0474a.m2578r(drawable).mutate();
            this.f978h = mutate;
            if (this.f981k) {
                C0474a.m2575o(mutate, this.f979i);
            }
            if (this.f982l) {
                C0474a.m2576p(this.f978h, this.f980j);
            }
            if (!this.f978h.isStateful()) {
                return;
            }
            this.f978h.setState(getDrawableState());
        }
    }

    /* renamed from: d */
    private void m996d() {
        ObjectAnimator objectAnimator = this.f970O;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    /* renamed from: e */
    private void m997e(MotionEvent motionEvent) {
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setAction(3);
        super.onTouchEvent(obtain);
        obtain.recycle();
    }

    /* renamed from: f */
    private static float m998f(float f, float f2, float f3) {
        return f < f2 ? f2 : f > f3 ? f3 : f;
    }

    /* renamed from: g */
    private boolean m999g(float f, float f2) {
        if (this.f973c == null) {
            return false;
        }
        int thumbOffset = getThumbOffset();
        this.f973c.getPadding(this.f972Q);
        int i = this.f962G;
        int i2 = this.f991u;
        int i3 = i - i2;
        int i4 = (this.f961D + thumbOffset) - i2;
        Rect rect = this.f972Q;
        return f > ((float) i4) && f < ((float) ((((this.f960C + i4) + rect.left) + rect.right) + i2)) && f2 > ((float) i3) && f2 < ((float) (this.f964I + i2));
    }

    private boolean getTargetCheckedState() {
        return this.f996z > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((C0247m0.m1298b(this) ? 1.0f - this.f996z : this.f996z) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f978h;
        if (drawable != null) {
            Rect rect = this.f972Q;
            drawable.getPadding(rect);
            Drawable drawable2 = this.f973c;
            Rect m1403d = drawable2 != null ? C0257r.m1403d(drawable2) : C0257r.f1251c;
            return ((((this.f958A - this.f960C) - rect.left) - rect.right) - m1403d.left) - m1403d.right;
        }
        return 0;
    }

    /* renamed from: h */
    private Layout m1000h(CharSequence charSequence) {
        TransformationMethod transformationMethod = this.f969N;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, this);
        }
        CharSequence charSequence2 = charSequence;
        TextPaint textPaint = this.f965J;
        return new StaticLayout(charSequence2, textPaint, charSequence2 != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence2, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    /* renamed from: k */
    private void m1001k(int i, int i2) {
        mo1470j(i != 1 ? i != 2 ? i != 3 ? null : Typeface.MONOSPACE : Typeface.SERIF : Typeface.SANS_SERIF, i2);
    }

    /* renamed from: l */
    private void m1002l(MotionEvent motionEvent) {
        this.f990t = 0;
        boolean z = true;
        boolean z2 = motionEvent.getAction() == 1 && isEnabled();
        boolean isChecked = isChecked();
        if (z2) {
            this.f994x.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX);
            float xVelocity = this.f994x.getXVelocity();
            if (Math.abs(xVelocity) <= this.f995y) {
                z = getTargetCheckedState();
            } else if (!C0247m0.m1298b(this) ? xVelocity <= 0.0f : xVelocity >= 0.0f) {
                z = false;
            }
        } else {
            z = isChecked;
        }
        if (z != isChecked) {
            playSoundEffect(0);
        }
        setChecked(z);
        m997e(motionEvent);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i;
        int i2;
        Rect rect = this.f972Q;
        int i3 = this.f961D;
        int i4 = this.f962G;
        int i5 = this.f963H;
        int i6 = this.f964I;
        int thumbOffset = getThumbOffset() + i3;
        Drawable drawable = this.f973c;
        Rect m1403d = drawable != null ? C0257r.m1403d(drawable) : C0257r.f1251c;
        Drawable drawable2 = this.f978h;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i7 = rect.left;
            thumbOffset += i7;
            if (m1403d != null) {
                int i8 = m1403d.left;
                if (i8 > i7) {
                    i3 += i8 - i7;
                }
                int i9 = m1403d.top;
                int i10 = rect.top;
                i = i9 > i10 ? (i9 - i10) + i4 : i4;
                int i11 = m1403d.right;
                int i12 = rect.right;
                if (i11 > i12) {
                    i5 -= i11 - i12;
                }
                int i13 = m1403d.bottom;
                int i14 = rect.bottom;
                if (i13 > i14) {
                    i2 = i6 - (i13 - i14);
                    this.f978h.setBounds(i3, i, i5, i2);
                }
            } else {
                i = i4;
            }
            i2 = i6;
            this.f978h.setBounds(i3, i, i5, i2);
        }
        Drawable drawable3 = this.f973c;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i15 = thumbOffset - rect.left;
            int i16 = thumbOffset + this.f960C + rect.right;
            this.f973c.setBounds(i15, i4, i16, i6);
            Drawable background = getBackground();
            if (background != null) {
                C0474a.m2572l(background, i15, i4, i16, i6);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableHotspotChanged(float f, float f2) {
        if (Build.VERSION.SDK_INT >= 21) {
            super.drawableHotspotChanged(f, f2);
        }
        Drawable drawable = this.f973c;
        if (drawable != null) {
            C0474a.m2571k(drawable, f, f2);
        }
        Drawable drawable2 = this.f978h;
        if (drawable2 != null) {
            C0474a.m2571k(drawable2, f, f2);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f973c;
        boolean z = false;
        if (drawable != null && drawable.isStateful()) {
            z = false | drawable.setState(drawableState);
        }
        Drawable drawable2 = this.f978h;
        if (drawable2 != null && drawable2.isStateful()) {
            z |= drawable2.setState(drawableState);
        }
        if (z) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!C0247m0.m1298b(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f958A;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f985o : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (C0247m0.m1298b(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f958A;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f985o : compoundPaddingRight;
    }

    public boolean getShowText() {
        return this.f989s;
    }

    public boolean getSplitTrack() {
        return this.f986p;
    }

    public int getSwitchMinWidth() {
        return this.f984n;
    }

    public int getSwitchPadding() {
        return this.f985o;
    }

    public CharSequence getTextOff() {
        return this.f988r;
    }

    public CharSequence getTextOn() {
        return this.f987q;
    }

    public Drawable getThumbDrawable() {
        return this.f973c;
    }

    public int getThumbTextPadding() {
        return this.f983m;
    }

    public ColorStateList getThumbTintList() {
        return this.f974d;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f975e;
    }

    public Drawable getTrackDrawable() {
        return this.f978h;
    }

    public ColorStateList getTrackTintList() {
        return this.f979i;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f980j;
    }

    /* renamed from: i */
    public void mo1469i(Context context, int i) {
        C0231g0 m1191t = C0231g0.m1191t(context, i, C0854j.f4535Z2);
        ColorStateList mo1702c = m1191t.mo1702c(C0854j.f4557d3);
        if (mo1702c == null) {
            mo1702c = getTextColors();
        }
        this.f966K = mo1702c;
        int mo1705f = m1191t.mo1705f(C0854j.f4541a3, 0);
        if (mo1705f != 0) {
            float f = mo1705f;
            if (f != this.f965J.getTextSize()) {
                this.f965J.setTextSize(f);
                requestLayout();
            }
        }
        m1001k(m1191t.mo1710k(C0854j.f4547b3, -1), m1191t.mo1710k(C0854j.f4552c3, -1));
        this.f969N = m1191t.mo1700a(C0854j.f4592k3, false) ? new C0874a(getContext()) : null;
        m1191t.mo1719w();
    }

    /* renamed from: j */
    public void mo1470j(Typeface typeface, int i) {
        float f = 0.0f;
        boolean z = false;
        if (i <= 0) {
            this.f965J.setFakeBoldText(false);
            this.f965J.setTextSkewX(0.0f);
            setSwitchTypeface(typeface);
            return;
        }
        Typeface defaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i) : Typeface.create(typeface, i);
        setSwitchTypeface(defaultFromStyle);
        int i2 = (~(defaultFromStyle != null ? defaultFromStyle.getStyle() : 0)) & i;
        TextPaint textPaint = this.f965J;
        if ((i2 & 1) != 0) {
            z = true;
        }
        textPaint.setFakeBoldText(z);
        TextPaint textPaint2 = this.f965J;
        if ((i2 & 2) != 0) {
            f = -0.25f;
        }
        textPaint2.setTextSkewX(f);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f973c;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f978h;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.f970O;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.f970O.end();
        this.f970O = null;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (isChecked()) {
            CompoundButton.mergeDrawableStates(onCreateDrawableState, f957b);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Rect rect = this.f972Q;
        Drawable drawable = this.f978h;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i = this.f962G;
        int i2 = this.f964I;
        int i3 = i + rect.top;
        int i4 = i2 - rect.bottom;
        Drawable drawable2 = this.f973c;
        if (drawable != null) {
            if (!this.f986p || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect m1403d = C0257r.m1403d(drawable2);
                drawable2.copyBounds(rect);
                rect.left += m1403d.left;
                rect.right -= m1403d.right;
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
        Layout layout = getTargetCheckedState() ? this.f967L : this.f968M;
        if (layout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.f966K;
            if (colorStateList != null) {
                this.f965J.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            this.f965J.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (layout.getWidth() / 2), ((i3 + i4) / 2) - (layout.getHeight() / 2));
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
        CharSequence charSequence = isChecked() ? this.f987q : this.f988r;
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
        int width;
        int i6;
        int i7;
        int paddingTop;
        int i8;
        super.onLayout(z, i, i2, i3, i4);
        int i9 = 0;
        if (this.f973c != null) {
            Rect rect = this.f972Q;
            Drawable drawable = this.f978h;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect m1403d = C0257r.m1403d(this.f973c);
            i5 = Math.max(0, m1403d.left - rect.left);
            i9 = Math.max(0, m1403d.right - rect.right);
        } else {
            i5 = 0;
        }
        if (C0247m0.m1298b(this)) {
            i6 = getPaddingLeft() + i5;
            width = ((this.f958A + i6) - i5) - i9;
        } else {
            width = (getWidth() - getPaddingRight()) - i9;
            i6 = (width - this.f958A) + i5 + i9;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            i7 = this.f959B;
            paddingTop = (((getPaddingTop() + getHeight()) - getPaddingBottom()) / 2) - (i7 / 2);
        } else if (gravity == 80) {
            i8 = getHeight() - getPaddingBottom();
            paddingTop = i8 - this.f959B;
            this.f961D = i6;
            this.f962G = paddingTop;
            this.f964I = i8;
            this.f963H = width;
        } else {
            paddingTop = getPaddingTop();
            i7 = this.f959B;
        }
        i8 = i7 + paddingTop;
        this.f961D = i6;
        this.f962G = paddingTop;
        this.f964I = i8;
        this.f963H = width;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        if (this.f989s) {
            if (this.f967L == null) {
                this.f967L = m1000h(this.f987q);
            }
            if (this.f968M == null) {
                this.f968M = m1000h(this.f988r);
            }
        }
        Rect rect = this.f972Q;
        Drawable drawable = this.f973c;
        int i5 = 0;
        if (drawable != null) {
            drawable.getPadding(rect);
            i3 = (this.f973c.getIntrinsicWidth() - rect.left) - rect.right;
            i4 = this.f973c.getIntrinsicHeight();
        } else {
            i3 = 0;
            i4 = 0;
        }
        this.f960C = Math.max(this.f989s ? Math.max(this.f967L.getWidth(), this.f968M.getWidth()) + (this.f983m * 2) : 0, i3);
        Drawable drawable2 = this.f978h;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            i5 = this.f978h.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int i6 = rect.left;
        int i7 = rect.right;
        Drawable drawable3 = this.f973c;
        if (drawable3 != null) {
            Rect m1403d = C0257r.m1403d(drawable3);
            i6 = Math.max(i6, m1403d.left);
            i7 = Math.max(i7, m1403d.right);
        }
        int max = Math.max(this.f984n, (this.f960C * 2) + i6 + i7);
        int max2 = Math.max(i5, i4);
        this.f958A = max;
        this.f959B = max2;
        super.onMeasure(i, i2);
        if (getMeasuredHeight() < max2) {
            setMeasuredDimension(getMeasuredWidthAndState(), max2);
        }
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f987q : this.f988r;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0012, code lost:
        if (r0 != 3) goto L8;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.f994x.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int i = this.f990t;
                    if (i == 1) {
                        float x = motionEvent.getX();
                        float y = motionEvent.getY();
                        if (Math.abs(x - this.f992v) > this.f991u || Math.abs(y - this.f993w) > this.f991u) {
                            this.f990t = 2;
                            getParent().requestDisallowInterceptTouchEvent(true);
                            this.f992v = x;
                            this.f993w = y;
                            return true;
                        }
                    } else if (i == 2) {
                        float x2 = motionEvent.getX();
                        int thumbScrollRange = getThumbScrollRange();
                        float f = x2 - this.f992v;
                        float f2 = thumbScrollRange != 0 ? f / thumbScrollRange : f > 0.0f ? 1.0f : -1.0f;
                        if (C0247m0.m1298b(this)) {
                            f2 = -f2;
                        }
                        float m998f = m998f(this.f996z + f2, 0.0f, 1.0f);
                        if (m998f != this.f996z) {
                            this.f992v = x2;
                            setThumbPosition(m998f);
                        }
                        return true;
                    }
                }
            }
            if (this.f990t == 2) {
                m1002l(motionEvent);
                super.onTouchEvent(motionEvent);
                return true;
            }
            this.f990t = 0;
            this.f994x.clear();
        } else {
            float x3 = motionEvent.getX();
            float y2 = motionEvent.getY();
            if (isEnabled() && m999g(x3, y2)) {
                this.f990t = 1;
                this.f992v = x3;
                this.f993w = y2;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        super.setChecked(z);
        boolean isChecked = isChecked();
        if (getWindowToken() != null && C1132w.m6283S(this)) {
            m993a(isChecked);
            return;
        }
        m996d();
        setThumbPosition(isChecked ? 1.0f : 0.0f);
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C0496i.m2710s(this, callback));
    }

    public void setShowText(boolean z) {
        if (this.f989s != z) {
            this.f989s = z;
            requestLayout();
        }
    }

    public void setSplitTrack(boolean z) {
        this.f986p = z;
        invalidate();
    }

    public void setSwitchMinWidth(int i) {
        this.f984n = i;
        requestLayout();
    }

    public void setSwitchPadding(int i) {
        this.f985o = i;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        if ((this.f965J.getTypeface() == null || this.f965J.getTypeface().equals(typeface)) && (this.f965J.getTypeface() != null || typeface == null)) {
            return;
        }
        this.f965J.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setTextOff(CharSequence charSequence) {
        this.f988r = charSequence;
        requestLayout();
    }

    public void setTextOn(CharSequence charSequence) {
        this.f987q = charSequence;
        requestLayout();
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f973c;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f973c = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    void setThumbPosition(float f) {
        this.f996z = f;
        invalidate();
    }

    public void setThumbResource(int i) {
        setThumbDrawable(C0855a.m4860d(getContext(), i));
    }

    public void setThumbTextPadding(int i) {
        this.f983m = i;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f974d = colorStateList;
        this.f976f = true;
        m994b();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f975e = mode;
        this.f977g = true;
        m994b();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f978h;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f978h = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i) {
        setTrackDrawable(C0855a.m4860d(getContext(), i));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f979i = colorStateList;
        this.f981k = true;
        m995c();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f980j = mode;
        this.f982l = true;
        m995c();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f973c || drawable == this.f978h;
    }
}
