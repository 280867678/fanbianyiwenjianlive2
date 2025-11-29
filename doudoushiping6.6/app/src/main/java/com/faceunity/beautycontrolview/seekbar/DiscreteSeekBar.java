package com.faceunity.beautycontrolview.seekbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.graphics.drawable.DrawableCompat;
import android.support.p019v4.view.ViewCompat;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import com.faceunity.beautycontrolview.C4696R;
import com.faceunity.beautycontrolview.seekbar.internal.PopupIndicator;
import com.faceunity.beautycontrolview.seekbar.internal.p160a.AbstractC4713a;
import com.faceunity.beautycontrolview.seekbar.internal.p160a.C4716b;
import com.faceunity.beautycontrolview.seekbar.internal.p161b.C4721b;
import com.faceunity.beautycontrolview.seekbar.internal.p161b.C4725d;
import com.faceunity.beautycontrolview.seekbar.internal.p161b.C4728f;
import java.util.Formatter;
import java.util.Locale;

/* loaded from: classes4.dex */
public class DiscreteSeekBar extends View {

    /* renamed from: b */
    private static final String f13741b = "DiscreteSeekBar";

    /* renamed from: c */
    private static final boolean f13742c;

    /* renamed from: d */
    private static final String f13743d = "%d";

    /* renamed from: e */
    private static final int f13744e = 16842919;

    /* renamed from: f */
    private static final int f13745f = 16842908;

    /* renamed from: g */
    private static final int f13746g = 250;

    /* renamed from: h */
    private static final int f13747h = 150;

    /* renamed from: i */
    private static final int f13748i = -16738680;

    /* renamed from: j */
    private static final int f13749j = 5;

    /* renamed from: A */
    private StringBuilder f13750A;

    /* renamed from: B */
    private AbstractC4712c f13751B;

    /* renamed from: C */
    private boolean f13752C;

    /* renamed from: D */
    private int f13753D;

    /* renamed from: E */
    private Rect f13754E;

    /* renamed from: F */
    private Rect f13755F;

    /* renamed from: G */
    private PopupIndicator f13756G;

    /* renamed from: H */
    private AbstractC4713a f13757H;

    /* renamed from: I */
    private float f13758I;

    /* renamed from: J */
    private int f13759J;

    /* renamed from: K */
    private float f13760K;

    /* renamed from: L */
    private float f13761L;

    /* renamed from: M */
    private int f13762M;

    /* renamed from: N */
    private Runnable f13763N;

    /* renamed from: O */
    private C4721b.AbstractC4723a f13764O;

    /* renamed from: a */
    Formatter f13765a;

    /* renamed from: k */
    private C4725d f13766k;

    /* renamed from: l */
    private C4728f f13767l;

    /* renamed from: m */
    private C4728f f13768m;

    /* renamed from: n */
    private Drawable f13769n;

    /* renamed from: o */
    private int f13770o;

    /* renamed from: p */
    private int f13771p;

    /* renamed from: q */
    private final int f13772q;

    /* renamed from: r */
    private int f13773r;

    /* renamed from: s */
    private int f13774s;

    /* renamed from: t */
    private int f13775t;

    /* renamed from: u */
    private int f13776u;

    /* renamed from: v */
    private boolean f13777v;

    /* renamed from: w */
    private boolean f13778w;

    /* renamed from: x */
    private boolean f13779x;

    /* renamed from: y */
    private String f13780y;

    /* renamed from: z */
    private AbstractC4711b f13781z;

    /* renamed from: com.faceunity.beautycontrolview.seekbar.DiscreteSeekBar$c */
    /* loaded from: classes4.dex */
    public interface AbstractC4712c {
        void onProgressChanged(DiscreteSeekBar discreteSeekBar, int i, boolean z);

        void onStartTrackingTouch(DiscreteSeekBar discreteSeekBar);

        void onStopTrackingTouch(DiscreteSeekBar discreteSeekBar);
    }

    /* renamed from: a */
    protected void m55041a() {
    }

    /* renamed from: a */
    protected void m55038a(int i) {
    }

    /* renamed from: b */
    protected void m55031b() {
    }

    /* renamed from: com.faceunity.beautycontrolview.seekbar.DiscreteSeekBar$b */
    /* loaded from: classes4.dex */
    public static abstract class AbstractC4711b {
        /* renamed from: a */
        public abstract int mo55004a(int i);

        /* renamed from: a */
        public boolean m55005a() {
            return false;
        }

        /* renamed from: b */
        public String m55003b(int i) {
            return String.valueOf(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.faceunity.beautycontrolview.seekbar.DiscreteSeekBar$a */
    /* loaded from: classes4.dex */
    public static class C4710a extends AbstractC4711b {
        @Override // com.faceunity.beautycontrolview.seekbar.DiscreteSeekBar.AbstractC4711b
        /* renamed from: a */
        public int mo55004a(int i) {
            return i;
        }

        private C4710a() {
        }
    }

    static {
        f13742c = Build.VERSION.SDK_INT >= 21;
    }

    public DiscreteSeekBar(Context context) {
        this(context, null);
    }

    public DiscreteSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C4696R.attr.discreteSeekBarStyle);
    }

    public DiscreteSeekBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        int i2;
        this.f13776u = 1;
        this.f13777v = false;
        this.f13778w = true;
        this.f13779x = true;
        this.f13754E = new Rect();
        this.f13755F = new Rect();
        this.f13763N = new Runnable() { // from class: com.faceunity.beautycontrolview.seekbar.DiscreteSeekBar.2
            @Override // java.lang.Runnable
            public void run() {
                DiscreteSeekBar.this.m55015m();
            }
        };
        this.f13764O = new C4721b.AbstractC4723a() { // from class: com.faceunity.beautycontrolview.seekbar.DiscreteSeekBar.3
            @Override // com.faceunity.beautycontrolview.seekbar.internal.p161b.C4721b.AbstractC4723a
            /* renamed from: b */
            public void mo54930b() {
            }

            @Override // com.faceunity.beautycontrolview.seekbar.internal.p161b.C4721b.AbstractC4723a
            /* renamed from: a */
            public void mo54931a() {
                DiscreteSeekBar.this.f13766k.m54924b();
            }
        };
        setFocusable(true);
        setWillNotDraw(false);
        this.f13761L = ViewConfiguration.get(context).getScaledTouchSlop();
        float f = context.getResources().getDisplayMetrics().density;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4696R.styleable.DiscreteSeekBar, i, C4696R.style.Widget_DiscreteSeekBar);
        this.f13777v = obtainStyledAttributes.getBoolean(C4696R.styleable.DiscreteSeekBar_dsb_mirrorForRtl, this.f13777v);
        this.f13778w = obtainStyledAttributes.getBoolean(C4696R.styleable.DiscreteSeekBar_dsb_allowTrackClickToDrag, this.f13778w);
        this.f13779x = obtainStyledAttributes.getBoolean(C4696R.styleable.DiscreteSeekBar_dsb_indicatorPopupEnabled, this.f13779x);
        this.f13770o = obtainStyledAttributes.getDimensionPixelSize(C4696R.styleable.DiscreteSeekBar_dsb_trackHeight, (int) (1.0f * f));
        this.f13771p = obtainStyledAttributes.getDimensionPixelSize(C4696R.styleable.DiscreteSeekBar_dsb_scrubberHeight, (int) (4.0f * f));
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C4696R.styleable.DiscreteSeekBar_dsb_thumbSize, (int) (12.0f * f));
        int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(C4696R.styleable.DiscreteSeekBar_dsb_indicatorSeparation, (int) (5.0f * f));
        this.f13772q = Math.max(0, (((int) (f * 32.0f)) - dimensionPixelSize) / 2);
        int i3 = C4696R.styleable.DiscreteSeekBar_dsb_max;
        int i4 = C4696R.styleable.DiscreteSeekBar_dsb_min;
        int i5 = C4696R.styleable.DiscreteSeekBar_dsb_value;
        TypedValue typedValue = new TypedValue();
        int i6 = 100;
        if (obtainStyledAttributes.getValue(i3, typedValue)) {
            if (typedValue.type == 5) {
                i6 = obtainStyledAttributes.getDimensionPixelSize(i3, 100);
            } else {
                i6 = obtainStyledAttributes.getInteger(i3, 100);
            }
        }
        if (!obtainStyledAttributes.getValue(i4, typedValue)) {
            i2 = 0;
        } else if (typedValue.type == 5) {
            i2 = obtainStyledAttributes.getDimensionPixelSize(i4, 0);
        } else {
            i2 = obtainStyledAttributes.getInteger(i4, 0);
        }
        if (obtainStyledAttributes.getValue(i5, typedValue)) {
            if (typedValue.type == 5) {
                this.f13762M = obtainStyledAttributes.getDimensionPixelSize(i5, this.f13762M);
            } else {
                this.f13762M = obtainStyledAttributes.getInteger(i5, this.f13762M);
            }
        }
        this.f13774s = i2;
        this.f13773r = Math.max(i2 + 1, i6);
        this.f13775t = Math.max(i2, Math.min(i6, this.f13762M));
        m55022f();
        this.f13780y = obtainStyledAttributes.getString(C4696R.styleable.DiscreteSeekBar_dsb_indicatorFormatter);
        ColorStateList colorStateList = obtainStyledAttributes.getColorStateList(C4696R.styleable.DiscreteSeekBar_dsb_trackColor);
        ColorStateList colorStateList2 = obtainStyledAttributes.getColorStateList(C4696R.styleable.DiscreteSeekBar_dsb_progressColor);
        ColorStateList colorStateList3 = obtainStyledAttributes.getColorStateList(C4696R.styleable.DiscreteSeekBar_dsb_rippleColor);
        boolean isInEditMode = isInEditMode();
        colorStateList3 = (isInEditMode || colorStateList3 == null) ? new ColorStateList(new int[][]{new int[0]}, new int[]{-12303292}) : colorStateList3;
        colorStateList = (isInEditMode || colorStateList == null) ? new ColorStateList(new int[][]{new int[0]}, new int[]{-7829368}) : colorStateList;
        colorStateList2 = (isInEditMode || colorStateList2 == null) ? new ColorStateList(new int[][]{new int[0]}, new int[]{f13748i}) : colorStateList2;
        this.f13769n = C4716b.m54974a(colorStateList3);
        if (f13742c) {
            C4716b.m54970a(this, this.f13769n);
        } else {
            this.f13769n.setCallback(this);
        }
        this.f13767l = new C4728f(colorStateList);
        this.f13767l.setCallback(this);
        this.f13768m = new C4728f(colorStateList2);
        this.f13768m.setCallback(this);
        this.f13766k = new C4725d(colorStateList2, dimensionPixelSize);
        this.f13766k.setCallback(this);
        C4725d dVar = this.f13766k;
        dVar.setBounds(0, 0, dVar.getIntrinsicWidth(), this.f13766k.getIntrinsicHeight());
        if (!isInEditMode) {
            this.f13756G = new PopupIndicator(context, attributeSet, i, m55024d(this.f13773r), dimensionPixelSize, this.f13772q + dimensionPixelSize + dimensionPixelSize2);
            this.f13756G.m54991a(this.f13764O);
        }
        obtainStyledAttributes.recycle();
        setNumericTransformer(new C4710a());
    }

    public void setIndicatorFormatter(@AbstractC0209ag String str) {
        this.f13780y = str;
        m55026c(this.f13775t);
    }

    public void setNumericTransformer(@AbstractC0209ag AbstractC4711b bVar) {
        if (bVar == null) {
            bVar = new C4710a();
        }
        this.f13781z = bVar;
        m55023e();
        m55026c(this.f13775t);
    }

    public AbstractC4711b getNumericTransformer() {
        return this.f13781z;
    }

    public void setMax(int i) {
        if (this.f13773r != i) {
            this.f13773r = i;
            int i2 = this.f13773r;
            if (i2 < this.f13774s) {
                setMin(i2 - 1);
            }
            m55022f();
            m55023e();
        }
    }

    public int getMax() {
        return this.f13773r;
    }

    public void setMin(int i) {
        if (this.f13774s != i) {
            this.f13774s = i;
            int i2 = this.f13774s;
            if (i2 > this.f13773r) {
                setMax(i2 + 1);
            }
            m55022f();
        }
    }

    public int getMin() {
        return this.f13774s;
    }

    public void setProgress(int i) {
        m55036a(i, false);
    }

    /* renamed from: a */
    private void m55036a(int i, boolean z) {
        int max = Math.max(this.f13774s, Math.min(this.f13773r, i));
        if (m55027c()) {
            this.f13757H.mo54978a();
        }
        this.f13775t = max;
        m55029b(max, z);
        m55026c(max);
        m55017k();
    }

    public int getProgress() {
        return this.f13775t;
    }

    public void setOnProgressChangeListener(@AbstractC0209ag AbstractC4712c cVar) {
        this.f13751B = cVar;
    }

    public void setThumbColor(int i, int i2) {
        this.f13766k.m54927b(ColorStateList.valueOf(i));
        this.f13756G.m54997a(i2, i);
    }

    public void setThumbColor(@AbstractC0208af ColorStateList colorStateList, int i) {
        this.f13766k.m54927b(colorStateList);
        this.f13756G.m54997a(i, colorStateList.getColorForState(new int[]{f13744e}, colorStateList.getDefaultColor()));
    }

    public void setScrubberColor(int i) {
        this.f13768m.m54927b(ColorStateList.valueOf(i));
    }

    public void setScrubberColor(@AbstractC0208af ColorStateList colorStateList) {
        this.f13768m.m54927b(colorStateList);
    }

    public void setRippleColor(int i) {
        setRippleColor(new ColorStateList(new int[][]{new int[0]}, new int[]{i}));
    }

    public void setRippleColor(@AbstractC0208af ColorStateList colorStateList) {
        C4716b.m54972a(this.f13769n, colorStateList);
    }

    public void setTrackColor(int i) {
        this.f13767l.m54927b(ColorStateList.valueOf(i));
    }

    public void setTrackColor(@AbstractC0208af ColorStateList colorStateList) {
        this.f13767l.m54927b(colorStateList);
    }

    public void setIndicatorPopupEnabled(boolean z) {
        this.f13779x = z;
    }

    /* renamed from: e */
    private void m55023e() {
        if (isInEditMode()) {
            return;
        }
        if (this.f13781z.m55005a()) {
            this.f13756G.m54989a(this.f13781z.m55003b(this.f13773r));
        } else {
            this.f13756G.m54989a(m55024d(this.f13781z.mo55004a(this.f13773r)));
        }
    }

    /* renamed from: b */
    private void m55029b(int i, boolean z) {
        AbstractC4712c cVar = this.f13751B;
        if (cVar != null) {
            cVar.onProgressChanged(this, i, z);
        }
        m55038a(i);
    }

    /* renamed from: a */
    private void m55032a(boolean z) {
        if (z) {
            m55041a();
        } else {
            m55031b();
        }
    }

    /* renamed from: f */
    private void m55022f() {
        int i = this.f13773r - this.f13774s;
        int i2 = this.f13776u;
        if (i2 == 0 || i / i2 > 20) {
            this.f13776u = Math.max(1, Math.round(i / 20.0f));
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), this.f13766k.getIntrinsicHeight() + getPaddingTop() + getPaddingBottom() + (this.f13772q * 2));
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            removeCallbacks(this.f13763N);
            if (!isInEditMode()) {
                this.f13756G.m54986c();
            }
            m55021g();
        }
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        super.scheduleDrawable(drawable, runnable, j);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int intrinsicWidth = this.f13766k.getIntrinsicWidth();
        int intrinsicHeight = this.f13766k.getIntrinsicHeight();
        int i5 = this.f13772q;
        int i6 = intrinsicWidth / 2;
        int paddingLeft = getPaddingLeft() + i5;
        int paddingRight = getPaddingRight();
        int height = (getHeight() - getPaddingBottom()) - i5;
        this.f13766k.setBounds(paddingLeft, height - intrinsicHeight, intrinsicWidth + paddingLeft, height);
        int max = Math.max(this.f13770o / 2, 1);
        int i7 = paddingLeft + i6;
        int i8 = height - i6;
        this.f13767l.setBounds(i7, i8 - max, ((getWidth() - i6) - paddingRight) - i5, max + i8);
        int max2 = Math.max(this.f13771p / 2, 2);
        this.f13768m.setBounds(i7, i8 - max2, i7, i8 + max2);
        m55017k();
    }

    @Override // android.view.View
    protected synchronized void onDraw(Canvas canvas) {
        if (!f13742c) {
            this.f13769n.draw(canvas);
        }
        super.onDraw(canvas);
        this.f13767l.draw(canvas);
        this.f13768m.draw(canvas);
        this.f13766k.draw(canvas);
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        m55021g();
    }

    /* renamed from: g */
    private void m55021g() {
        int[] drawableState = getDrawableState();
        boolean z = false;
        boolean z2 = false;
        for (int i : drawableState) {
            if (i == f13745f) {
                z = true;
            } else if (i == f13744e) {
                z2 = true;
            }
        }
        if (!isEnabled() || ((!z && !z2) || !this.f13779x)) {
            m55014n();
        } else {
            removeCallbacks(this.f13763N);
            postDelayed(this.f13763N, 150L);
        }
        this.f13766k.setState(drawableState);
        this.f13767l.setState(drawableState);
        this.f13768m.setState(drawableState);
        this.f13769n.setState(drawableState);
    }

    /* renamed from: c */
    private void m55026c(int i) {
        if (isInEditMode()) {
            return;
        }
        if (this.f13781z.m55005a()) {
            this.f13756G.m54990a((CharSequence) this.f13781z.m55003b(i));
        } else {
            this.f13756G.m54990a((CharSequence) m55024d(this.f13781z.mo55004a(i)));
        }
    }

    /* renamed from: d */
    private String m55024d(int i) {
        String str = this.f13780y;
        if (str == null) {
            str = f13743d;
        }
        Formatter formatter = this.f13765a;
        if (formatter == null || !formatter.locale().equals(Locale.getDefault())) {
            int length = str.length() + String.valueOf(this.f13773r).length();
            StringBuilder sb = this.f13750A;
            if (sb == null) {
                this.f13750A = new StringBuilder(length);
            } else {
                sb.ensureCapacity(length);
            }
            this.f13765a = new Formatter(this.f13750A, Locale.getDefault());
        } else {
            this.f13750A.setLength(0);
        }
        return this.f13765a.format(str, Integer.valueOf(i)).toString();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f13760K = motionEvent.getX();
            m55034a(motionEvent, m55020h());
        } else if (action == 1) {
            if (!m55019i() && this.f13778w) {
                m55034a(motionEvent, false);
                m55035a(motionEvent);
            }
            m55018j();
        } else if (action != 2) {
            if (action == 3) {
                m55018j();
            }
        } else if (m55019i()) {
            m55035a(motionEvent);
        } else if (Math.abs(motionEvent.getX() - this.f13760K) > this.f13761L) {
            m55034a(motionEvent, false);
        }
        return true;
    }

    /* renamed from: h */
    private boolean m55020h() {
        return C4716b.m54968a(getParent());
    }

    /* renamed from: a */
    private boolean m55034a(MotionEvent motionEvent, boolean z) {
        Rect rect = this.f13755F;
        this.f13766k.copyBounds(rect);
        int i = this.f13772q;
        rect.inset(-i, -i);
        this.f13752C = rect.contains((int) motionEvent.getX(), (int) motionEvent.getY());
        if (!this.f13752C && this.f13778w && !z) {
            this.f13752C = true;
            this.f13753D = (rect.width() / 2) - this.f13772q;
            m55035a(motionEvent);
            this.f13766k.copyBounds(rect);
            int i2 = this.f13772q;
            rect.inset(-i2, -i2);
        }
        if (this.f13752C) {
            setPressed(true);
            m55016l();
            m55039a(motionEvent.getX(), motionEvent.getY());
            this.f13753D = (int) ((motionEvent.getX() - rect.left) - this.f13772q);
            AbstractC4712c cVar = this.f13751B;
            if (cVar != null) {
                cVar.onStartTrackingTouch(this);
            }
        }
        return this.f13752C;
    }

    /* renamed from: i */
    private boolean m55019i() {
        return this.f13752C;
    }

    /* renamed from: j */
    private void m55018j() {
        AbstractC4712c cVar = this.f13751B;
        if (cVar != null) {
            cVar.onStopTrackingTouch(this);
        }
        this.f13752C = false;
        setPressed(false);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        boolean z;
        if (isEnabled()) {
            int animatedProgress = getAnimatedProgress();
            if (i != 21) {
                if (i == 22) {
                    if (animatedProgress < this.f13773r) {
                        m55030b(animatedProgress + this.f13776u);
                    }
                }
            } else if (animatedProgress > this.f13774s) {
                m55030b(animatedProgress - this.f13776u);
            }
            z = true;
            return !z || super.onKeyDown(i, keyEvent);
        }
        z = false;
        if (!z) {
        }
    }

    private int getAnimatedProgress() {
        return m55027c() ? getAnimationTarget() : this.f13775t;
    }

    /* renamed from: c */
    boolean m55027c() {
        AbstractC4713a aVar = this.f13757H;
        return aVar != null && aVar.mo54976b();
    }

    /* renamed from: b */
    void m55030b(int i) {
        float animationPosition = m55027c() ? getAnimationPosition() : getProgress();
        int i2 = this.f13774s;
        if (i >= i2 && i <= (i2 = this.f13773r)) {
            i2 = i;
        }
        AbstractC4713a aVar = this.f13757H;
        if (aVar != null) {
            aVar.mo54978a();
        }
        this.f13759J = i2;
        this.f13757H = AbstractC4713a.m54980a(animationPosition, i2, new AbstractC4713a.AbstractC4714a() { // from class: com.faceunity.beautycontrolview.seekbar.DiscreteSeekBar.1
            @Override // com.faceunity.beautycontrolview.seekbar.internal.p160a.AbstractC4713a.AbstractC4714a
            /* renamed from: a */
            public void mo54979a(float f) {
                DiscreteSeekBar.this.setAnimationPosition(f);
            }
        });
        this.f13757H.mo54977a(250);
        this.f13757H.mo54975c();
    }

    private int getAnimationTarget() {
        return this.f13759J;
    }

    void setAnimationPosition(float f) {
        this.f13758I = f;
        int i = this.f13774s;
        m55040a((f - i) / (this.f13773r - i));
    }

    float getAnimationPosition() {
        return this.f13758I;
    }

    /* renamed from: a */
    private void m55035a(MotionEvent motionEvent) {
        m55039a(motionEvent.getX(), motionEvent.getY());
        int width = this.f13766k.getBounds().width() / 2;
        int i = this.f13772q;
        int x = (((int) motionEvent.getX()) - this.f13753D) + width;
        int paddingLeft = getPaddingLeft() + width + i;
        int width2 = getWidth() - ((getPaddingRight() + width) + i);
        if (x < paddingLeft) {
            x = paddingLeft;
        } else if (x > width2) {
            x = width2;
        }
        float f = (x - paddingLeft) / (width2 - paddingLeft);
        if (m55025d()) {
            f = 1.0f - f;
        }
        int i2 = this.f13773r;
        int i3 = this.f13774s;
        m55036a(Math.round((f * (i2 - i3)) + i3), true);
    }

    /* renamed from: a */
    private void m55040a(float f) {
        int i;
        int width = this.f13766k.getBounds().width() / 2;
        int i2 = this.f13772q;
        int width2 = (getWidth() - ((getPaddingRight() + width) + i2)) - ((getPaddingLeft() + width) + i2);
        int i3 = this.f13773r;
        int round = Math.round(((i3 - i) * f) + this.f13774s);
        if (round != getProgress()) {
            this.f13775t = round;
            m55029b(this.f13775t, true);
            m55026c(round);
        }
        float f2 = width2;
        int i4 = this.f13762M;
        int i5 = this.f13774s;
        m55037a((int) ((((i4 - i5) / (this.f13773r - i5)) * f2) + 0.5f), (int) ((f * f2) + 0.5f));
    }

    /* renamed from: k */
    private void m55017k() {
        int intrinsicWidth = this.f13766k.getIntrinsicWidth();
        int i = this.f13772q;
        int i2 = intrinsicWidth / 2;
        int width = (getWidth() - ((getPaddingRight() + i2) + i)) - ((getPaddingLeft() + i2) + i);
        int i3 = this.f13775t;
        int i4 = this.f13774s;
        int i5 = this.f13773r;
        float f = (i3 - i4) / (i5 - i4);
        float f2 = (this.f13762M - i4) / (i5 - i4);
        float f3 = width;
        m55037a((int) ((f2 * f3) + 0.5f), (int) ((f * f3) + 0.5f));
    }

    /* renamed from: a */
    private void m55037a(int i, int i2) {
        int paddingLeft = i + getPaddingLeft() + this.f13772q;
        int paddingLeft2 = i2 + getPaddingLeft() + this.f13772q;
        int min = Math.min(paddingLeft, paddingLeft2);
        int max = Math.max(paddingLeft, paddingLeft2);
        int intrinsicWidth = this.f13766k.getIntrinsicWidth();
        int i3 = intrinsicWidth / 2;
        this.f13766k.copyBounds(this.f13754E);
        this.f13766k.setBounds(paddingLeft2, this.f13754E.top, intrinsicWidth + paddingLeft2, this.f13754E.bottom);
        this.f13768m.getBounds().left = min + i3;
        this.f13768m.getBounds().right = max + i3;
        Rect rect = this.f13755F;
        this.f13766k.copyBounds(rect);
        if (!isInEditMode()) {
            this.f13756G.m54998a(rect.centerX());
        }
        Rect rect2 = this.f13754E;
        int i4 = this.f13772q;
        rect2.inset(-i4, -i4);
        int i5 = this.f13772q;
        rect.inset(-i5, -i5);
        this.f13754E.union(rect);
        C4716b.m54973a(this.f13769n, rect.left, rect.top, rect.right, rect.bottom);
        invalidate(this.f13754E);
    }

    /* renamed from: a */
    private void m55039a(float f, float f2) {
        DrawableCompat.setHotspot(this.f13769n, f, f2);
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return drawable == this.f13766k || drawable == this.f13767l || drawable == this.f13768m || drawable == this.f13769n || super.verifyDrawable(drawable);
    }

    /* renamed from: l */
    private void m55016l() {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public void m55015m() {
        if (!isInEditMode()) {
            this.f13766k.m54926a();
            this.f13756G.m54995a(this, this.f13766k.getBounds());
            m55032a(true);
        }
    }

    /* renamed from: n */
    private void m55014n() {
        removeCallbacks(this.f13763N);
        if (!isInEditMode()) {
            this.f13756G.m54988b();
            m55032a(false);
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f13763N);
        if (!isInEditMode()) {
            this.f13756G.m54986c();
        }
    }

    /* renamed from: d */
    public boolean m55025d() {
        return ViewCompat.getLayoutDirection(this) == 1 && this.f13777v;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        CustomState customState = new CustomState(super.onSaveInstanceState());
        customState.f13785a = getProgress();
        customState.f13786b = this.f13773r;
        customState.f13787c = this.f13774s;
        return customState;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable == null || !parcelable.getClass().equals(CustomState.class)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        CustomState customState = (CustomState) parcelable;
        setMin(customState.f13787c);
        setMax(customState.f13786b);
        m55036a(customState.f13785a, false);
        super.onRestoreInstanceState(customState.getSuperState());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public static class CustomState extends View.BaseSavedState {
        public static final Parcelable.Creator<CustomState> CREATOR = new Parcelable.Creator<CustomState>() { // from class: com.faceunity.beautycontrolview.seekbar.DiscreteSeekBar.CustomState.1
            /* renamed from: a */
            public CustomState[] newArray(int i) {
                return new CustomState[i];
            }

            /* renamed from: a */
            public CustomState createFromParcel(Parcel parcel) {
                return new CustomState(parcel);
            }
        };

        /* renamed from: a */
        private int f13785a;

        /* renamed from: b */
        private int f13786b;

        /* renamed from: c */
        private int f13787c;

        public CustomState(Parcel parcel) {
            super(parcel);
            this.f13785a = parcel.readInt();
            this.f13786b = parcel.readInt();
            this.f13787c = parcel.readInt();
        }

        public CustomState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f13785a);
            parcel.writeInt(this.f13786b);
            parcel.writeInt(this.f13787c);
        }
    }
}
