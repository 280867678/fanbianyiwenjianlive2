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
import androidx.appcompat.C0060R;
import androidx.appcompat.p009a.p010a.AppCompatResources;
import androidx.appcompat.p011b.AllCapsTransformationMethod;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;

/* loaded from: classes.dex */
public class SwitchCompat extends CompoundButton {

    /* renamed from: c */
    private static final int f1325c = 250;

    /* renamed from: d */
    private static final int f1326d = 0;

    /* renamed from: e */
    private static final int f1327e = 1;

    /* renamed from: f */
    private static final int f1328f = 2;

    /* renamed from: g */
    private static final String f1329g = "android.widget.Switch";

    /* renamed from: h */
    private static final int f1330h = 1;

    /* renamed from: i */
    private static final int f1331i = 2;

    /* renamed from: j */
    private static final int f1332j = 3;

    /* renamed from: A */
    private CharSequence f1334A;

    /* renamed from: B */
    private boolean f1335B;

    /* renamed from: C */
    private int f1336C;

    /* renamed from: D */
    private int f1337D;

    /* renamed from: E */
    private float f1338E;

    /* renamed from: F */
    private float f1339F;

    /* renamed from: G */
    private VelocityTracker f1340G;

    /* renamed from: H */
    private int f1341H;

    /* renamed from: I */
    private int f1342I;

    /* renamed from: J */
    private int f1343J;

    /* renamed from: K */
    private int f1344K;

    /* renamed from: L */
    private int f1345L;

    /* renamed from: M */
    private int f1346M;

    /* renamed from: N */
    private int f1347N;

    /* renamed from: O */
    private int f1348O;

    /* renamed from: P */
    private final TextPaint f1349P;

    /* renamed from: Q */
    private ColorStateList f1350Q;

    /* renamed from: R */
    private Layout f1351R;

    /* renamed from: S */
    private Layout f1352S;

    /* renamed from: T */
    private TransformationMethod f1353T;

    /* renamed from: U */
    private final AppCompatTextHelper f1354U;

    /* renamed from: V */
    private final Rect f1355V;

    /* renamed from: a */
    float f1356a;

    /* renamed from: b */
    ObjectAnimator f1357b;

    /* renamed from: l */
    private Drawable f1358l;

    /* renamed from: m */
    private ColorStateList f1359m;

    /* renamed from: n */
    private PorterDuff.Mode f1360n;

    /* renamed from: o */
    private boolean f1361o;

    /* renamed from: p */
    private boolean f1362p;

    /* renamed from: q */
    private Drawable f1363q;

    /* renamed from: r */
    private ColorStateList f1364r;

    /* renamed from: s */
    private PorterDuff.Mode f1365s;

    /* renamed from: t */
    private boolean f1366t;

    /* renamed from: u */
    private boolean f1367u;

    /* renamed from: v */
    private int f1368v;

    /* renamed from: w */
    private int f1369w;

    /* renamed from: x */
    private int f1370x;

    /* renamed from: y */
    private boolean f1371y;

    /* renamed from: z */
    private CharSequence f1372z;

    /* renamed from: k */
    private static final Property<SwitchCompat, Float> f1333k = new Property<SwitchCompat, Float>(Float.class, "thumbPos") { // from class: androidx.appcompat.widget.SwitchCompat.1
        /* renamed from: a */
        public Float get(SwitchCompat switchCompat) {
            return Float.valueOf(switchCompat.f1356a);
        }

        /* renamed from: a */
        public void set(SwitchCompat switchCompat, Float f) {
            switchCompat.setThumbPosition(f.floatValue());
        }
    };

    /* renamed from: W */
    private static final int[] f1324W = {16842912};

    /* renamed from: a */
    private static float m42814a(float f, float f2, float f3) {
        return f < f2 ? f2 : f > f3 ? f3 : f;
    }

    public SwitchCompat(@NonNull Context context) {
        this(context, null);
    }

    public SwitchCompat(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C0060R.attr.switchStyle);
    }

    public SwitchCompat(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1359m = null;
        this.f1360n = null;
        this.f1361o = false;
        this.f1362p = false;
        this.f1364r = null;
        this.f1365s = null;
        this.f1366t = false;
        this.f1367u = false;
        this.f1340G = VelocityTracker.obtain();
        this.f1355V = new Rect();
        ThemeUtils.m42730a(this, getContext());
        this.f1349P = new TextPaint(1);
        Resources resources = getResources();
        this.f1349P.density = resources.getDisplayMetrics().density;
        TintTypedArray a = TintTypedArray.m42708a(context, attributeSet, C0060R.styleable.SwitchCompat, i, 0);
        ViewCompat.m39072a(this, context, C0060R.styleable.SwitchCompat, attributeSet, a.m42719a(), i, 0);
        this.f1358l = a.m42718a(C0060R.styleable.SwitchCompat_android_thumb);
        Drawable drawable = this.f1358l;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        this.f1363q = a.m42718a(C0060R.styleable.SwitchCompat_track);
        Drawable drawable2 = this.f1363q;
        if (drawable2 != null) {
            drawable2.setCallback(this);
        }
        this.f1372z = a.m42699d(C0060R.styleable.SwitchCompat_android_textOn);
        this.f1334A = a.m42699d(C0060R.styleable.SwitchCompat_android_textOff);
        this.f1335B = a.m42711a(C0060R.styleable.SwitchCompat_showText, true);
        this.f1368v = a.m42695e(C0060R.styleable.SwitchCompat_thumbTextPadding, 0);
        this.f1369w = a.m42695e(C0060R.styleable.SwitchCompat_switchMinWidth, 0);
        this.f1370x = a.m42695e(C0060R.styleable.SwitchCompat_switchPadding, 0);
        this.f1371y = a.m42711a(C0060R.styleable.SwitchCompat_splitTrack, false);
        ColorStateList g = a.m42690g(C0060R.styleable.SwitchCompat_thumbTint);
        if (g != null) {
            this.f1359m = g;
            this.f1361o = true;
        }
        PorterDuff.Mode a2 = DrawableUtils.m42434a(a.m42716a(C0060R.styleable.SwitchCompat_thumbTintMode, -1), null);
        if (this.f1360n != a2) {
            this.f1360n = a2;
            this.f1362p = true;
        }
        if (this.f1361o || this.f1362p) {
            m42807b();
        }
        ColorStateList g2 = a.m42690g(C0060R.styleable.SwitchCompat_trackTint);
        if (g2 != null) {
            this.f1364r = g2;
            this.f1366t = true;
        }
        PorterDuff.Mode a3 = DrawableUtils.m42434a(a.m42716a(C0060R.styleable.SwitchCompat_trackTintMode, -1), null);
        if (this.f1365s != a3) {
            this.f1365s = a3;
            this.f1367u = true;
        }
        if (this.f1366t || this.f1367u) {
            m42816a();
        }
        int g3 = a.m42689g(C0060R.styleable.SwitchCompat_switchTextAppearance, 0);
        if (g3 != 0) {
            m42812a(context, g3);
        }
        this.f1354U = new AppCompatTextHelper(this);
        this.f1354U.m42554a(attributeSet, i);
        a.m42694f();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f1337D = viewConfiguration.getScaledTouchSlop();
        this.f1341H = viewConfiguration.getScaledMinimumFlingVelocity();
        refreshDrawableState();
        setChecked(isChecked());
    }

    /* renamed from: a */
    public void m42812a(Context context, int i) {
        TintTypedArray a = TintTypedArray.m42710a(context, i, C0060R.styleable.TextAppearance);
        ColorStateList g = a.m42690g(C0060R.styleable.TextAppearance_android_textColor);
        if (g != null) {
            this.f1350Q = g;
        } else {
            this.f1350Q = getTextColors();
        }
        int e = a.m42695e(C0060R.styleable.TextAppearance_android_textSize, 0);
        if (e != 0) {
            float f = e;
            if (f != this.f1349P.getTextSize()) {
                this.f1349P.setTextSize(f);
                requestLayout();
            }
        }
        m42813a(a.m42716a(C0060R.styleable.TextAppearance_android_typeface, -1), a.m42716a(C0060R.styleable.TextAppearance_android_textStyle, -1));
        if (a.m42711a(C0060R.styleable.TextAppearance_textAllCaps, false)) {
            this.f1353T = new AllCapsTransformationMethod(getContext());
        } else {
            this.f1353T = null;
        }
        a.m42694f();
    }

    /* renamed from: a */
    private void m42813a(int i, int i2) {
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
        m42811a(typeface, i2);
    }

    /* renamed from: a */
    public void m42811a(Typeface typeface, int i) {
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
            TextPaint textPaint = this.f1349P;
            if ((i2 & 1) != 0) {
                z = true;
            }
            textPaint.setFakeBoldText(z);
            TextPaint textPaint2 = this.f1349P;
            if ((i2 & 2) != 0) {
                f = -0.25f;
            }
            textPaint2.setTextSkewX(f);
            return;
        }
        this.f1349P.setFakeBoldText(false);
        this.f1349P.setTextSkewX(0.0f);
        setSwitchTypeface(typeface);
    }

    public void setSwitchTypeface(Typeface typeface) {
        if ((this.f1349P.getTypeface() != null && !this.f1349P.getTypeface().equals(typeface)) || (this.f1349P.getTypeface() == null && typeface != null)) {
            this.f1349P.setTypeface(typeface);
            requestLayout();
            invalidate();
        }
    }

    public void setSwitchPadding(int i) {
        this.f1370x = i;
        requestLayout();
    }

    public int getSwitchPadding() {
        return this.f1370x;
    }

    public void setSwitchMinWidth(int i) {
        this.f1369w = i;
        requestLayout();
    }

    public int getSwitchMinWidth() {
        return this.f1369w;
    }

    public void setThumbTextPadding(int i) {
        this.f1368v = i;
        requestLayout();
    }

    public int getThumbTextPadding() {
        return this.f1368v;
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f1363q;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1363q = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i) {
        setTrackDrawable(AppCompatResources.m43834b(getContext(), i));
    }

    public Drawable getTrackDrawable() {
        return this.f1363q;
    }

    public void setTrackTintList(@Nullable ColorStateList colorStateList) {
        this.f1364r = colorStateList;
        this.f1366t = true;
        m42816a();
    }

    @Nullable
    public ColorStateList getTrackTintList() {
        return this.f1364r;
    }

    public void setTrackTintMode(@Nullable PorterDuff.Mode mode) {
        this.f1365s = mode;
        this.f1367u = true;
        m42816a();
    }

    @Nullable
    public PorterDuff.Mode getTrackTintMode() {
        return this.f1365s;
    }

    /* renamed from: a */
    private void m42816a() {
        if (this.f1363q == null) {
            return;
        }
        if (this.f1366t || this.f1367u) {
            this.f1363q = DrawableCompat.m39476g(this.f1363q).mutate();
            if (this.f1366t) {
                DrawableCompat.m39487a(this.f1363q, this.f1364r);
            }
            if (this.f1367u) {
                DrawableCompat.m39484a(this.f1363q, this.f1365s);
            }
            if (this.f1363q.isStateful()) {
                this.f1363q.setState(getDrawableState());
            }
        }
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f1358l;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1358l = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbResource(int i) {
        setThumbDrawable(AppCompatResources.m43834b(getContext(), i));
    }

    public Drawable getThumbDrawable() {
        return this.f1358l;
    }

    public void setThumbTintList(@Nullable ColorStateList colorStateList) {
        this.f1359m = colorStateList;
        this.f1361o = true;
        m42807b();
    }

    @Nullable
    public ColorStateList getThumbTintList() {
        return this.f1359m;
    }

    public void setThumbTintMode(@Nullable PorterDuff.Mode mode) {
        this.f1360n = mode;
        this.f1362p = true;
        m42807b();
    }

    @Nullable
    public PorterDuff.Mode getThumbTintMode() {
        return this.f1360n;
    }

    /* renamed from: b */
    private void m42807b() {
        if (this.f1358l == null) {
            return;
        }
        if (this.f1361o || this.f1362p) {
            this.f1358l = DrawableCompat.m39476g(this.f1358l).mutate();
            if (this.f1361o) {
                DrawableCompat.m39487a(this.f1358l, this.f1359m);
            }
            if (this.f1362p) {
                DrawableCompat.m39484a(this.f1358l, this.f1360n);
            }
            if (this.f1358l.isStateful()) {
                this.f1358l.setState(getDrawableState());
            }
        }
    }

    public void setSplitTrack(boolean z) {
        this.f1371y = z;
        invalidate();
    }

    public boolean getSplitTrack() {
        return this.f1371y;
    }

    public CharSequence getTextOn() {
        return this.f1372z;
    }

    public void setTextOn(CharSequence charSequence) {
        this.f1372z = charSequence;
        requestLayout();
    }

    public CharSequence getTextOff() {
        return this.f1334A;
    }

    public void setTextOff(CharSequence charSequence) {
        this.f1334A = charSequence;
        requestLayout();
    }

    public void setShowText(boolean z) {
        if (this.f1335B != z) {
            this.f1335B = z;
            requestLayout();
        }
    }

    public boolean getShowText() {
        return this.f1335B;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        if (this.f1335B) {
            if (this.f1351R == null) {
                this.f1351R = m42809a(this.f1372z);
            }
            if (this.f1352S == null) {
                this.f1352S = m42809a(this.f1334A);
            }
        }
        Rect rect = this.f1355V;
        Drawable drawable = this.f1358l;
        int i5 = 0;
        if (drawable != null) {
            drawable.getPadding(rect);
            i4 = (this.f1358l.getIntrinsicWidth() - rect.left) - rect.right;
            i3 = this.f1358l.getIntrinsicHeight();
        } else {
            i4 = 0;
            i3 = 0;
        }
        this.f1344K = Math.max(this.f1335B ? Math.max(this.f1351R.getWidth(), this.f1352S.getWidth()) + (this.f1368v * 2) : 0, i4);
        Drawable drawable2 = this.f1363q;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            i5 = this.f1363q.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int i6 = rect.left;
        int i7 = rect.right;
        Drawable drawable3 = this.f1358l;
        if (drawable3 != null) {
            Rect a = DrawableUtils.m42433a(drawable3);
            i6 = Math.max(i6, a.left);
            i7 = Math.max(i7, a.right);
        }
        int max = Math.max(this.f1369w, (this.f1344K * 2) + i6 + i7);
        int max2 = Math.max(i5, i3);
        this.f1342I = max;
        this.f1343J = max2;
        super.onMeasure(i, i2);
        if (getMeasuredHeight() < max2) {
            setMeasuredDimension(getMeasuredWidthAndState(), max2);
        }
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f1372z : this.f1334A;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* renamed from: a */
    private Layout m42809a(CharSequence charSequence) {
        TransformationMethod transformationMethod = this.f1353T;
        CharSequence transformation = transformationMethod != null ? transformationMethod.getTransformation(charSequence, this) : charSequence;
        TextPaint textPaint = this.f1349P;
        return new StaticLayout(transformation, textPaint, transformation != null ? (int) Math.ceil(Layout.getDesiredWidth(transformation, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    /* renamed from: a */
    private boolean m42815a(float f, float f2) {
        if (this.f1358l == null) {
            return false;
        }
        int thumbOffset = getThumbOffset();
        this.f1358l.getPadding(this.f1355V);
        int i = this.f1346M;
        int i2 = this.f1337D;
        int i3 = i - i2;
        int i4 = (this.f1345L + thumbOffset) - i2;
        int i5 = this.f1344K + i4 + this.f1355V.left + this.f1355V.right;
        int i6 = this.f1337D;
        return f > ((float) i4) && f < ((float) (i5 + i6)) && f2 > ((float) i3) && f2 < ((float) (this.f1348O + i6));
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.f1340G.addMovement(motionEvent);
        switch (motionEvent.getActionMasked()) {
            case 0:
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (isEnabled() && m42815a(x, y)) {
                    this.f1336C = 1;
                    this.f1338E = x;
                    this.f1339F = y;
                    break;
                }
                break;
            case 1:
            case 3:
                if (this.f1336C != 2) {
                    this.f1336C = 0;
                    this.f1340G.clear();
                    break;
                } else {
                    m42806b(motionEvent);
                    super.onTouchEvent(motionEvent);
                    return true;
                }
            case 2:
                switch (this.f1336C) {
                    case 2:
                        float x2 = motionEvent.getX();
                        int thumbScrollRange = getThumbScrollRange();
                        float f = x2 - this.f1338E;
                        float f2 = thumbScrollRange != 0 ? f / thumbScrollRange : f > 0.0f ? 1.0f : -1.0f;
                        if (ViewUtils.m42660a(this)) {
                            f2 = -f2;
                        }
                        float a = m42814a(this.f1356a + f2, 0.0f, 1.0f);
                        if (a != this.f1356a) {
                            this.f1338E = x2;
                            setThumbPosition(a);
                        }
                        return true;
                    case 1:
                        float x3 = motionEvent.getX();
                        float y2 = motionEvent.getY();
                        if (Math.abs(x3 - this.f1338E) > this.f1337D || Math.abs(y2 - this.f1339F) > this.f1337D) {
                            this.f1336C = 2;
                            getParent().requestDisallowInterceptTouchEvent(true);
                            this.f1338E = x3;
                            this.f1339F = y2;
                            return true;
                        }
                        break;
                }
        }
        return super.onTouchEvent(motionEvent);
    }

    /* renamed from: a */
    private void m42810a(MotionEvent motionEvent) {
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setAction(3);
        super.onTouchEvent(obtain);
        obtain.recycle();
    }

    /* renamed from: b */
    private void m42806b(MotionEvent motionEvent) {
        this.f1336C = 0;
        boolean z = true;
        boolean z2 = motionEvent.getAction() == 1 && isEnabled();
        boolean isChecked = isChecked();
        if (z2) {
            this.f1340G.computeCurrentVelocity(1000);
            float xVelocity = this.f1340G.getXVelocity();
            if (Math.abs(xVelocity) <= this.f1341H) {
                z = getTargetCheckedState();
            } else if (!ViewUtils.m42660a(this) ? xVelocity <= 0.0f : xVelocity >= 0.0f) {
                z = false;
            }
        } else {
            z = isChecked;
        }
        if (z != isChecked) {
            playSoundEffect(0);
        }
        setChecked(z);
        m42810a(motionEvent);
    }

    /* renamed from: a */
    private void m42808a(boolean z) {
        this.f1357b = ObjectAnimator.ofFloat(this, f1333k, z ? 1.0f : 0.0f);
        this.f1357b.setDuration(250L);
        if (Build.VERSION.SDK_INT >= 18) {
            this.f1357b.setAutoCancel(true);
        }
        this.f1357b.start();
    }

    /* renamed from: c */
    private void m42805c() {
        ObjectAnimator objectAnimator = this.f1357b;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    private boolean getTargetCheckedState() {
        return this.f1356a > 0.5f;
    }

    void setThumbPosition(float f) {
        this.f1356a = f;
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
        if (getWindowToken() == null || !ViewCompat.m39035ag(this)) {
            m42805c();
            setThumbPosition(isChecked ? 1.0f : 0.0f);
            return;
        }
        m42808a(isChecked);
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
        if (this.f1358l != null) {
            Rect rect = this.f1355V;
            Drawable drawable = this.f1363q;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect a = DrawableUtils.m42433a(this.f1358l);
            i5 = Math.max(0, a.left - rect.left);
            i10 = Math.max(0, a.right - rect.right);
        } else {
            i5 = 0;
        }
        if (ViewUtils.m42660a(this)) {
            i7 = getPaddingLeft() + i5;
            i6 = ((this.f1342I + i7) - i5) - i10;
        } else {
            i6 = (getWidth() - getPaddingRight()) - i10;
            i7 = (i6 - this.f1342I) + i5 + i10;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int i11 = this.f1343J;
            i9 = (((getPaddingTop() + getHeight()) - getPaddingBottom()) / 2) - (i11 / 2);
            i8 = i11 + i9;
        } else if (gravity != 80) {
            i9 = getPaddingTop();
            i8 = this.f1343J + i9;
        } else {
            i8 = getHeight() - getPaddingBottom();
            i9 = i8 - this.f1343J;
        }
        this.f1345L = i7;
        this.f1346M = i9;
        this.f1348O = i8;
        this.f1347N = i6;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Rect rect;
        int i;
        int i2;
        Rect rect2 = this.f1355V;
        int i3 = this.f1345L;
        int i4 = this.f1346M;
        int i5 = this.f1347N;
        int i6 = this.f1348O;
        int thumbOffset = getThumbOffset() + i3;
        Drawable drawable = this.f1358l;
        if (drawable != null) {
            rect = DrawableUtils.m42433a(drawable);
        } else {
            rect = DrawableUtils.f1643a;
        }
        Drawable drawable2 = this.f1363q;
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
            this.f1363q.setBounds(i3, i, i5, i2);
        }
        Drawable drawable3 = this.f1358l;
        if (drawable3 != null) {
            drawable3.getPadding(rect2);
            int i7 = thumbOffset - rect2.left;
            int i8 = thumbOffset + this.f1344K + rect2.right;
            this.f1358l.setBounds(i7, i4, i8, i6);
            Drawable background = getBackground();
            if (background != null) {
                DrawableCompat.m39488a(background, i7, i4, i8, i6);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        int i;
        super.onDraw(canvas);
        Rect rect = this.f1355V;
        Drawable drawable = this.f1363q;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i2 = this.f1346M;
        int i3 = this.f1348O;
        int i4 = i2 + rect.top;
        int i5 = i3 - rect.bottom;
        Drawable drawable2 = this.f1358l;
        if (drawable != null) {
            if (!this.f1371y || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect a = DrawableUtils.m42433a(drawable2);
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
        Layout layout = getTargetCheckedState() ? this.f1351R : this.f1352S;
        if (layout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.f1350Q;
            if (colorStateList != null) {
                this.f1349P.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            this.f1349P.drawableState = drawableState;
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
        if (!ViewUtils.m42660a(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f1342I;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f1370x : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (ViewUtils.m42660a(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f1342I;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f1370x : compoundPaddingRight;
    }

    private int getThumbOffset() {
        float f;
        if (ViewUtils.m42660a(this)) {
            f = 1.0f - this.f1356a;
        } else {
            f = this.f1356a;
        }
        return (int) ((f * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Rect rect;
        Drawable drawable = this.f1363q;
        if (drawable == null) {
            return 0;
        }
        Rect rect2 = this.f1355V;
        drawable.getPadding(rect2);
        Drawable drawable2 = this.f1358l;
        if (drawable2 != null) {
            rect = DrawableUtils.m42433a(drawable2);
        } else {
            rect = DrawableUtils.f1643a;
        }
        return ((((this.f1342I - this.f1344K) - rect2.left) - rect2.right) - rect.left) - rect.right;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (isChecked()) {
            mergeDrawableStates(onCreateDrawableState, f1324W);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f1358l;
        boolean z = false;
        if (drawable != null && drawable.isStateful()) {
            z = false | drawable.setState(drawableState);
        }
        Drawable drawable2 = this.f1363q;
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
        Drawable drawable = this.f1358l;
        if (drawable != null) {
            DrawableCompat.m39490a(drawable, f, f2);
        }
        Drawable drawable2 = this.f1363q;
        if (drawable2 != null) {
            DrawableCompat.m39490a(drawable2, f, f2);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f1358l || drawable == this.f1363q;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f1358l;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f1363q;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.f1357b;
        if (objectAnimator != null && objectAnimator.isStarted()) {
            this.f1357b.end();
            this.f1357b = null;
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(f1329g);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(f1329g);
        CharSequence charSequence = isChecked() ? this.f1372z : this.f1334A;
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
        super.setCustomSelectionActionModeCallback(TextViewCompat.m38250b(this, callback));
    }
}
