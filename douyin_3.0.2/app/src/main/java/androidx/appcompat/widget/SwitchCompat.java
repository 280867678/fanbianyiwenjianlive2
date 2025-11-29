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
import androidx.annotation.Nullable;
import androidx.appcompat.C0060R;
import androidx.appcompat.p009a.p010a.AppCompatResources;
import androidx.appcompat.p011b.AllCapsTransformationMethod;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;

/* loaded from: classes.dex */
public class SwitchCompat extends CompoundButton {

    /* renamed from: c */
    private static final int f1332c = 250;

    /* renamed from: d */
    private static final int f1333d = 0;

    /* renamed from: e */
    private static final int f1334e = 1;

    /* renamed from: f */
    private static final int f1335f = 2;

    /* renamed from: g */
    private static final String f1336g = "android.widget.Switch";

    /* renamed from: h */
    private static final int f1337h = 1;

    /* renamed from: i */
    private static final int f1338i = 2;

    /* renamed from: j */
    private static final int f1339j = 3;

    /* renamed from: A */
    private CharSequence f1341A;

    /* renamed from: B */
    private boolean f1342B;

    /* renamed from: C */
    private int f1343C;

    /* renamed from: D */
    private int f1344D;

    /* renamed from: E */
    private float f1345E;

    /* renamed from: F */
    private float f1346F;

    /* renamed from: G */
    private VelocityTracker f1347G;

    /* renamed from: H */
    private int f1348H;

    /* renamed from: I */
    private int f1349I;

    /* renamed from: J */
    private int f1350J;

    /* renamed from: K */
    private int f1351K;

    /* renamed from: L */
    private int f1352L;

    /* renamed from: M */
    private int f1353M;

    /* renamed from: N */
    private int f1354N;

    /* renamed from: O */
    private int f1355O;

    /* renamed from: P */
    private final TextPaint f1356P;

    /* renamed from: Q */
    private ColorStateList f1357Q;

    /* renamed from: R */
    private Layout f1358R;

    /* renamed from: S */
    private Layout f1359S;

    /* renamed from: T */
    private TransformationMethod f1360T;

    /* renamed from: U */
    private final AppCompatTextHelper f1361U;

    /* renamed from: V */
    private final Rect f1362V;

    /* renamed from: a */
    float f1363a;

    /* renamed from: b */
    ObjectAnimator f1364b;

    /* renamed from: l */
    private Drawable f1365l;

    /* renamed from: m */
    private ColorStateList f1366m;

    /* renamed from: n */
    private PorterDuff.Mode f1367n;

    /* renamed from: o */
    private boolean f1368o;

    /* renamed from: p */
    private boolean f1369p;

    /* renamed from: q */
    private Drawable f1370q;

    /* renamed from: r */
    private ColorStateList f1371r;

    /* renamed from: s */
    private PorterDuff.Mode f1372s;

    /* renamed from: t */
    private boolean f1373t;

    /* renamed from: u */
    private boolean f1374u;

    /* renamed from: v */
    private int f1375v;

    /* renamed from: w */
    private int f1376w;

    /* renamed from: x */
    private int f1377x;

    /* renamed from: y */
    private boolean f1378y;

    /* renamed from: z */
    private CharSequence f1379z;

    /* renamed from: k */
    private static final Property<SwitchCompat, Float> f1340k = new Property<SwitchCompat, Float>(Float.class, "thumbPos") { // from class: androidx.appcompat.widget.SwitchCompat.1
        /* renamed from: a */
        public Float get(SwitchCompat switchCompat) {
            return Float.valueOf(switchCompat.f1363a);
        }

        /* renamed from: a */
        public void set(SwitchCompat switchCompat, Float f) {
            switchCompat.setThumbPosition(f.floatValue());
        }
    };

    /* renamed from: W */
    private static final int[] f1331W = {16842912};

    /* renamed from: a */
    private static float m37893a(float f, float f2, float f3) {
        return f < f2 ? f2 : f > f3 ? f3 : f;
    }

    public SwitchCompat(Context context) {
        this(context, null);
    }

    public SwitchCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0060R.attr.switchStyle);
    }

    public SwitchCompat(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1366m = null;
        this.f1367n = null;
        this.f1368o = false;
        this.f1369p = false;
        this.f1371r = null;
        this.f1372s = null;
        this.f1373t = false;
        this.f1374u = false;
        this.f1347G = VelocityTracker.obtain();
        this.f1362V = new Rect();
        this.f1356P = new TextPaint(1);
        Resources resources = getResources();
        this.f1356P.density = resources.getDisplayMetrics().density;
        TintTypedArray a = TintTypedArray.m37787a(context, attributeSet, C0060R.styleable.SwitchCompat, i, 0);
        this.f1365l = a.m37797a(C0060R.styleable.SwitchCompat_android_thumb);
        Drawable drawable = this.f1365l;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        this.f1370q = a.m37797a(C0060R.styleable.SwitchCompat_track);
        Drawable drawable2 = this.f1370q;
        if (drawable2 != null) {
            drawable2.setCallback(this);
        }
        this.f1379z = a.m37778d(C0060R.styleable.SwitchCompat_android_textOn);
        this.f1341A = a.m37778d(C0060R.styleable.SwitchCompat_android_textOff);
        this.f1342B = a.m37790a(C0060R.styleable.SwitchCompat_showText, true);
        this.f1375v = a.m37774e(C0060R.styleable.SwitchCompat_thumbTextPadding, 0);
        this.f1376w = a.m37774e(C0060R.styleable.SwitchCompat_switchMinWidth, 0);
        this.f1377x = a.m37774e(C0060R.styleable.SwitchCompat_switchPadding, 0);
        this.f1378y = a.m37790a(C0060R.styleable.SwitchCompat_splitTrack, false);
        ColorStateList g = a.m37770g(C0060R.styleable.SwitchCompat_thumbTint);
        if (g != null) {
            this.f1366m = g;
            this.f1368o = true;
        }
        PorterDuff.Mode a2 = DrawableUtils.m37514a(a.m37795a(C0060R.styleable.SwitchCompat_thumbTintMode, -1), null);
        if (this.f1367n != a2) {
            this.f1367n = a2;
            this.f1369p = true;
        }
        if (this.f1368o || this.f1369p) {
            m37886b();
        }
        ColorStateList g2 = a.m37770g(C0060R.styleable.SwitchCompat_trackTint);
        if (g2 != null) {
            this.f1371r = g2;
            this.f1373t = true;
        }
        PorterDuff.Mode a3 = DrawableUtils.m37514a(a.m37795a(C0060R.styleable.SwitchCompat_trackTintMode, -1), null);
        if (this.f1372s != a3) {
            this.f1372s = a3;
            this.f1374u = true;
        }
        if (this.f1373t || this.f1374u) {
            m37895a();
        }
        int g3 = a.m37769g(C0060R.styleable.SwitchCompat_switchTextAppearance, 0);
        if (g3 != 0) {
            m37891a(context, g3);
        }
        this.f1361U = new AppCompatTextHelper(this);
        this.f1361U.m37632a(attributeSet, i);
        a.m37776e();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f1344D = viewConfiguration.getScaledTouchSlop();
        this.f1348H = viewConfiguration.getScaledMinimumFlingVelocity();
        refreshDrawableState();
        setChecked(isChecked());
    }

    /* renamed from: a */
    public void m37891a(Context context, int i) {
        TintTypedArray a = TintTypedArray.m37789a(context, i, C0060R.styleable.TextAppearance);
        ColorStateList g = a.m37770g(C0060R.styleable.TextAppearance_android_textColor);
        if (g != null) {
            this.f1357Q = g;
        } else {
            this.f1357Q = getTextColors();
        }
        int e = a.m37774e(C0060R.styleable.TextAppearance_android_textSize, 0);
        if (e != 0) {
            float f = e;
            if (f != this.f1356P.getTextSize()) {
                this.f1356P.setTextSize(f);
                requestLayout();
            }
        }
        m37892a(a.m37795a(C0060R.styleable.TextAppearance_android_typeface, -1), a.m37795a(C0060R.styleable.TextAppearance_android_textStyle, -1));
        if (a.m37790a(C0060R.styleable.TextAppearance_textAllCaps, false)) {
            this.f1360T = new AllCapsTransformationMethod(getContext());
        } else {
            this.f1360T = null;
        }
        a.m37776e();
    }

    /* renamed from: a */
    private void m37892a(int i, int i2) {
        Typeface typeface;
        switch (i) {
            case 1:
                typeface = Typeface.SANS_SERIF;
                break;
            case 2:
                typeface = Typeface.SERIF;
                break;
            case 3:
                typeface = Typeface.MONOSPACE;
                break;
            default:
                typeface = null;
                break;
        }
        m37890a(typeface, i2);
    }

    /* renamed from: a */
    public void m37890a(Typeface typeface, int i) {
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
            TextPaint textPaint = this.f1356P;
            if ((i2 & 1) != 0) {
                z = true;
            }
            textPaint.setFakeBoldText(z);
            TextPaint textPaint2 = this.f1356P;
            if ((i2 & 2) != 0) {
                f = -0.25f;
            }
            textPaint2.setTextSkewX(f);
            return;
        }
        this.f1356P.setFakeBoldText(false);
        this.f1356P.setTextSkewX(0.0f);
        setSwitchTypeface(typeface);
    }

    public void setSwitchTypeface(Typeface typeface) {
        if ((this.f1356P.getTypeface() != null && !this.f1356P.getTypeface().equals(typeface)) || (this.f1356P.getTypeface() == null && typeface != null)) {
            this.f1356P.setTypeface(typeface);
            requestLayout();
            invalidate();
        }
    }

    public void setSwitchPadding(int i) {
        this.f1377x = i;
        requestLayout();
    }

    public int getSwitchPadding() {
        return this.f1377x;
    }

    public void setSwitchMinWidth(int i) {
        this.f1376w = i;
        requestLayout();
    }

    public int getSwitchMinWidth() {
        return this.f1376w;
    }

    public void setThumbTextPadding(int i) {
        this.f1375v = i;
        requestLayout();
    }

    public int getThumbTextPadding() {
        return this.f1375v;
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f1370q;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1370q = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i) {
        setTrackDrawable(AppCompatResources.m38901b(getContext(), i));
    }

    public Drawable getTrackDrawable() {
        return this.f1370q;
    }

    public void setTrackTintList(@Nullable ColorStateList colorStateList) {
        this.f1371r = colorStateList;
        this.f1373t = true;
        m37895a();
    }

    @Nullable
    public ColorStateList getTrackTintList() {
        return this.f1371r;
    }

    public void setTrackTintMode(@Nullable PorterDuff.Mode mode) {
        this.f1372s = mode;
        this.f1374u = true;
        m37895a();
    }

    @Nullable
    public PorterDuff.Mode getTrackTintMode() {
        return this.f1372s;
    }

    /* renamed from: a */
    private void m37895a() {
        if (this.f1370q == null) {
            return;
        }
        if (this.f1373t || this.f1374u) {
            this.f1370q = DrawableCompat.m35677g(this.f1370q).mutate();
            if (this.f1373t) {
                DrawableCompat.m35688a(this.f1370q, this.f1371r);
            }
            if (this.f1374u) {
                DrawableCompat.m35685a(this.f1370q, this.f1372s);
            }
            if (this.f1370q.isStateful()) {
                this.f1370q.setState(getDrawableState());
            }
        }
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f1365l;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1365l = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbResource(int i) {
        setThumbDrawable(AppCompatResources.m38901b(getContext(), i));
    }

    public Drawable getThumbDrawable() {
        return this.f1365l;
    }

    public void setThumbTintList(@Nullable ColorStateList colorStateList) {
        this.f1366m = colorStateList;
        this.f1368o = true;
        m37886b();
    }

    @Nullable
    public ColorStateList getThumbTintList() {
        return this.f1366m;
    }

    public void setThumbTintMode(@Nullable PorterDuff.Mode mode) {
        this.f1367n = mode;
        this.f1369p = true;
        m37886b();
    }

    @Nullable
    public PorterDuff.Mode getThumbTintMode() {
        return this.f1367n;
    }

    /* renamed from: b */
    private void m37886b() {
        if (this.f1365l == null) {
            return;
        }
        if (this.f1368o || this.f1369p) {
            this.f1365l = DrawableCompat.m35677g(this.f1365l).mutate();
            if (this.f1368o) {
                DrawableCompat.m35688a(this.f1365l, this.f1366m);
            }
            if (this.f1369p) {
                DrawableCompat.m35685a(this.f1365l, this.f1367n);
            }
            if (this.f1365l.isStateful()) {
                this.f1365l.setState(getDrawableState());
            }
        }
    }

    public void setSplitTrack(boolean z) {
        this.f1378y = z;
        invalidate();
    }

    public boolean getSplitTrack() {
        return this.f1378y;
    }

    public CharSequence getTextOn() {
        return this.f1379z;
    }

    public void setTextOn(CharSequence charSequence) {
        this.f1379z = charSequence;
        requestLayout();
    }

    public CharSequence getTextOff() {
        return this.f1341A;
    }

    public void setTextOff(CharSequence charSequence) {
        this.f1341A = charSequence;
        requestLayout();
    }

    public void setShowText(boolean z) {
        if (this.f1342B != z) {
            this.f1342B = z;
            requestLayout();
        }
    }

    public boolean getShowText() {
        return this.f1342B;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        if (this.f1342B) {
            if (this.f1358R == null) {
                this.f1358R = m37888a(this.f1379z);
            }
            if (this.f1359S == null) {
                this.f1359S = m37888a(this.f1341A);
            }
        }
        Rect rect = this.f1362V;
        Drawable drawable = this.f1365l;
        int i5 = 0;
        if (drawable != null) {
            drawable.getPadding(rect);
            i4 = (this.f1365l.getIntrinsicWidth() - rect.left) - rect.right;
            i3 = this.f1365l.getIntrinsicHeight();
        } else {
            i4 = 0;
            i3 = 0;
        }
        this.f1351K = Math.max(this.f1342B ? Math.max(this.f1358R.getWidth(), this.f1359S.getWidth()) + (this.f1375v * 2) : 0, i4);
        Drawable drawable2 = this.f1370q;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            i5 = this.f1370q.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int i6 = rect.left;
        int i7 = rect.right;
        Drawable drawable3 = this.f1365l;
        if (drawable3 != null) {
            Rect a = DrawableUtils.m37513a(drawable3);
            i6 = Math.max(i6, a.left);
            i7 = Math.max(i7, a.right);
        }
        int max = Math.max(this.f1376w, (this.f1351K * 2) + i6 + i7);
        int max2 = Math.max(i5, i3);
        this.f1349I = max;
        this.f1350J = max2;
        super.onMeasure(i, i2);
        if (getMeasuredHeight() < max2) {
            setMeasuredDimension(getMeasuredWidthAndState(), max2);
        }
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f1379z : this.f1341A;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* renamed from: a */
    private Layout m37888a(CharSequence charSequence) {
        TransformationMethod transformationMethod = this.f1360T;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, this);
        }
        TextPaint textPaint = this.f1356P;
        return new StaticLayout(charSequence, textPaint, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    /* renamed from: a */
    private boolean m37894a(float f, float f2) {
        if (this.f1365l == null) {
            return false;
        }
        int thumbOffset = getThumbOffset();
        this.f1365l.getPadding(this.f1362V);
        int i = this.f1353M;
        int i2 = this.f1344D;
        int i3 = i - i2;
        int i4 = (this.f1352L + thumbOffset) - i2;
        int i5 = this.f1351K + i4 + this.f1362V.left + this.f1362V.right;
        int i6 = this.f1344D;
        return f > ((float) i4) && f < ((float) (i5 + i6)) && f2 > ((float) i3) && f2 < ((float) (this.f1355O + i6));
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.f1347G.addMovement(motionEvent);
        switch (motionEvent.getActionMasked()) {
            case 0:
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (isEnabled() && m37894a(x, y)) {
                    this.f1343C = 1;
                    this.f1345E = x;
                    this.f1346F = y;
                    break;
                }
                break;
            case 1:
            case 3:
                if (this.f1343C != 2) {
                    this.f1343C = 0;
                    this.f1347G.clear();
                    break;
                } else {
                    m37885b(motionEvent);
                    super.onTouchEvent(motionEvent);
                    return true;
                }
            case 2:
                switch (this.f1343C) {
                    case 2:
                        float x2 = motionEvent.getX();
                        int thumbScrollRange = getThumbScrollRange();
                        float f = x2 - this.f1345E;
                        float f2 = thumbScrollRange != 0 ? f / thumbScrollRange : f > 0.0f ? 1.0f : -1.0f;
                        if (ViewUtils.m37740a(this)) {
                            f2 = -f2;
                        }
                        float a = m37893a(this.f1363a + f2, 0.0f, 1.0f);
                        if (a != this.f1363a) {
                            this.f1345E = x2;
                            setThumbPosition(a);
                        }
                        return true;
                    case 1:
                        float x3 = motionEvent.getX();
                        float y2 = motionEvent.getY();
                        if (Math.abs(x3 - this.f1345E) > this.f1344D || Math.abs(y2 - this.f1346F) > this.f1344D) {
                            this.f1343C = 2;
                            getParent().requestDisallowInterceptTouchEvent(true);
                            this.f1345E = x3;
                            this.f1346F = y2;
                            return true;
                        }
                        break;
                }
        }
        return super.onTouchEvent(motionEvent);
    }

    /* renamed from: a */
    private void m37889a(MotionEvent motionEvent) {
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setAction(3);
        super.onTouchEvent(obtain);
        obtain.recycle();
    }

    /* renamed from: b */
    private void m37885b(MotionEvent motionEvent) {
        this.f1343C = 0;
        boolean z = true;
        boolean z2 = motionEvent.getAction() == 1 && isEnabled();
        boolean isChecked = isChecked();
        if (z2) {
            this.f1347G.computeCurrentVelocity(1000);
            float xVelocity = this.f1347G.getXVelocity();
            if (Math.abs(xVelocity) <= this.f1348H) {
                z = getTargetCheckedState();
            } else if (!ViewUtils.m37740a(this) ? xVelocity <= 0.0f : xVelocity >= 0.0f) {
                z = false;
            }
        } else {
            z = isChecked;
        }
        if (z != isChecked) {
            playSoundEffect(0);
        }
        setChecked(z);
        m37889a(motionEvent);
    }

    /* renamed from: a */
    private void m37887a(boolean z) {
        this.f1364b = ObjectAnimator.ofFloat(this, f1340k, z ? 1.0f : 0.0f);
        this.f1364b.setDuration(250L);
        if (Build.VERSION.SDK_INT >= 18) {
            this.f1364b.setAutoCancel(true);
        }
        this.f1364b.start();
    }

    /* renamed from: c */
    private void m37884c() {
        ObjectAnimator objectAnimator = this.f1364b;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    private boolean getTargetCheckedState() {
        return this.f1363a > 0.5f;
    }

    void setThumbPosition(float f) {
        this.f1363a = f;
        invalidate();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        super.setChecked(z);
        boolean isChecked = isChecked();
        if (getWindowToken() == null || !ViewCompat.m35274ae(this)) {
            m37884c();
            setThumbPosition(isChecked ? 1.0f : 0.0f);
            return;
        }
        m37887a(isChecked);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        super.onLayout(z, i, i2, i3, i4);
        int i10 = 0;
        if (this.f1365l != null) {
            Rect rect = this.f1362V;
            Drawable drawable = this.f1370q;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect a = DrawableUtils.m37513a(this.f1365l);
            i5 = Math.max(0, a.left - rect.left);
            i10 = Math.max(0, a.right - rect.right);
        } else {
            i5 = 0;
        }
        if (ViewUtils.m37740a(this)) {
            i7 = getPaddingLeft() + i5;
            i6 = ((this.f1349I + i7) - i5) - i10;
        } else {
            i6 = (getWidth() - getPaddingRight()) - i10;
            i7 = (i6 - this.f1349I) + i5 + i10;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int i11 = this.f1350J;
            i9 = (((getPaddingTop() + getHeight()) - getPaddingBottom()) / 2) - (i11 / 2);
            i8 = i11 + i9;
        } else if (gravity != 80) {
            i9 = getPaddingTop();
            i8 = this.f1350J + i9;
        } else {
            i8 = getHeight() - getPaddingBottom();
            i9 = i8 - this.f1350J;
        }
        this.f1352L = i7;
        this.f1353M = i9;
        this.f1355O = i8;
        this.f1354N = i6;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Rect rect;
        int i;
        int i2;
        Rect rect2 = this.f1362V;
        int i3 = this.f1352L;
        int i4 = this.f1353M;
        int i5 = this.f1354N;
        int i6 = this.f1355O;
        int thumbOffset = getThumbOffset() + i3;
        Drawable drawable = this.f1365l;
        if (drawable != null) {
            rect = DrawableUtils.m37513a(drawable);
        } else {
            rect = DrawableUtils.f1650a;
        }
        Drawable drawable2 = this.f1370q;
        if (drawable2 != null) {
            drawable2.getPadding(rect2);
            thumbOffset += rect2.left;
            if (rect != null) {
                if (rect.left > rect2.left) {
                    i3 += rect.left - rect2.left;
                }
                i = rect.top > rect2.top ? (rect.top - rect2.top) + i4 : i4;
                if (rect.right > rect2.right) {
                    i5 -= rect.right - rect2.right;
                }
                i2 = rect.bottom > rect2.bottom ? i6 - (rect.bottom - rect2.bottom) : i6;
            } else {
                i = i4;
                i2 = i6;
            }
            this.f1370q.setBounds(i3, i, i5, i2);
        }
        Drawable drawable3 = this.f1365l;
        if (drawable3 != null) {
            drawable3.getPadding(rect2);
            int i7 = thumbOffset - rect2.left;
            int i8 = thumbOffset + this.f1351K + rect2.right;
            this.f1365l.setBounds(i7, i4, i8, i6);
            Drawable background = getBackground();
            if (background != null) {
                DrawableCompat.m35689a(background, i7, i4, i8, i6);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        int i;
        super.onDraw(canvas);
        Rect rect = this.f1362V;
        Drawable drawable = this.f1370q;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i2 = this.f1353M;
        int i3 = this.f1355O;
        int i4 = i2 + rect.top;
        int i5 = i3 - rect.bottom;
        Drawable drawable2 = this.f1365l;
        if (drawable != null) {
            if (!this.f1378y || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect a = DrawableUtils.m37513a(drawable2);
                drawable2.copyBounds(rect);
                rect.left += a.left;
                rect.right -= a.right;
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
        Layout layout = getTargetCheckedState() ? this.f1358R : this.f1359S;
        if (layout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.f1357Q;
            if (colorStateList != null) {
                this.f1356P.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            this.f1356P.drawableState = drawableState;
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

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!ViewUtils.m37740a(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f1349I;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f1377x : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (ViewUtils.m37740a(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f1349I;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f1377x : compoundPaddingRight;
    }

    private int getThumbOffset() {
        float f;
        if (ViewUtils.m37740a(this)) {
            f = 1.0f - this.f1363a;
        } else {
            f = this.f1363a;
        }
        return (int) ((f * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Rect rect;
        Drawable drawable = this.f1370q;
        if (drawable == null) {
            return 0;
        }
        Rect rect2 = this.f1362V;
        drawable.getPadding(rect2);
        Drawable drawable2 = this.f1365l;
        if (drawable2 != null) {
            rect = DrawableUtils.m37513a(drawable2);
        } else {
            rect = DrawableUtils.f1650a;
        }
        return ((((this.f1349I - this.f1351K) - rect2.left) - rect2.right) - rect.left) - rect.right;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (isChecked()) {
            mergeDrawableStates(onCreateDrawableState, f1331W);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f1365l;
        boolean z = false;
        if (drawable != null && drawable.isStateful()) {
            z = false | drawable.setState(drawableState);
        }
        Drawable drawable2 = this.f1370q;
        if (drawable2 != null && drawable2.isStateful()) {
            z |= drawable2.setState(drawableState);
        }
        if (z) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableHotspotChanged(float f, float f2) {
        if (Build.VERSION.SDK_INT >= 21) {
            super.drawableHotspotChanged(f, f2);
        }
        Drawable drawable = this.f1365l;
        if (drawable != null) {
            DrawableCompat.m35691a(drawable, f, f2);
        }
        Drawable drawable2 = this.f1370q;
        if (drawable2 != null) {
            DrawableCompat.m35691a(drawable2, f, f2);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f1365l || drawable == this.f1370q;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f1365l;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f1370q;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.f1364b;
        if (objectAnimator != null && objectAnimator.isStarted()) {
            this.f1364b.end();
            this.f1364b = null;
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(f1336g);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(f1336g);
        CharSequence charSequence = isChecked() ? this.f1379z : this.f1341A;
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

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(TextViewCompat.m34546b(this, callback));
    }
}
