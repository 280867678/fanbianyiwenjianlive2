package com.google.android.exoplayer2.p323ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.exoplayer2.p323ui.AbstractC4457u0;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: com.google.android.exoplayer2.ui.DefaultTimeBar */
/* loaded from: classes.dex */
public class DefaultTimeBar extends View implements AbstractC4457u0 {

    /* renamed from: A */
    private int f16613A;

    /* renamed from: B */
    private long f16614B;

    /* renamed from: C */
    private int f16615C;

    /* renamed from: D */
    private Rect f16616D;

    /* renamed from: G */
    private ValueAnimator f16617G;

    /* renamed from: H */
    private float f16618H;

    /* renamed from: I */
    private boolean f16619I;

    /* renamed from: J */
    private boolean f16620J;

    /* renamed from: K */
    private long f16621K;

    /* renamed from: L */
    private long f16622L;

    /* renamed from: M */
    private long f16623M;

    /* renamed from: N */
    private long f16624N;

    /* renamed from: O */
    private int f16625O;

    /* renamed from: P */
    private long[] f16626P;

    /* renamed from: Q */
    private boolean[] f16627Q;

    /* renamed from: a */
    private final Rect f16628a;

    /* renamed from: b */
    private final Rect f16629b;

    /* renamed from: c */
    private final Rect f16630c;

    /* renamed from: d */
    private final Rect f16631d;

    /* renamed from: e */
    private final Paint f16632e;

    /* renamed from: f */
    private final Paint f16633f;

    /* renamed from: g */
    private final Paint f16634g;

    /* renamed from: h */
    private final Paint f16635h;

    /* renamed from: i */
    private final Paint f16636i;

    /* renamed from: j */
    private final Paint f16637j;

    /* renamed from: k */
    private final Drawable f16638k;

    /* renamed from: l */
    private final int f16639l;

    /* renamed from: m */
    private final int f16640m;

    /* renamed from: n */
    private final int f16641n;

    /* renamed from: o */
    private final int f16642o;

    /* renamed from: p */
    private final int f16643p;

    /* renamed from: q */
    private final int f16644q;

    /* renamed from: r */
    private final int f16645r;

    /* renamed from: s */
    private final int f16646s;

    /* renamed from: t */
    private final int f16647t;

    /* renamed from: u */
    private final StringBuilder f16648u;

    /* renamed from: v */
    private final Formatter f16649v;

    /* renamed from: w */
    private final Runnable f16650w;

    /* renamed from: x */
    private final CopyOnWriteArraySet<AbstractC4457u0.AbstractC4458a> f16651x;

    /* renamed from: y */
    private final Point f16652y;

    /* renamed from: z */
    private final float f16653z;

    public DefaultTimeBar(Context context) {
        this(context, null);
    }

    public DefaultTimeBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DefaultTimeBar(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, attributeSet);
    }

    public DefaultTimeBar(Context context, AttributeSet attributeSet, int i, AttributeSet attributeSet2) {
        this(context, attributeSet, i, attributeSet2, 0);
    }

    public DefaultTimeBar(Context context, AttributeSet attributeSet, int i, AttributeSet attributeSet2, int i2) {
        super(context, attributeSet, i);
        int i3;
        int max;
        this.f16628a = new Rect();
        this.f16629b = new Rect();
        this.f16630c = new Rect();
        this.f16631d = new Rect();
        Paint paint = new Paint();
        this.f16632e = paint;
        Paint paint2 = new Paint();
        this.f16633f = paint2;
        Paint paint3 = new Paint();
        this.f16634g = paint3;
        Paint paint4 = new Paint();
        this.f16635h = paint4;
        Paint paint5 = new Paint();
        this.f16636i = paint5;
        Paint paint6 = new Paint();
        this.f16637j = paint6;
        paint6.setAntiAlias(true);
        this.f16651x = new CopyOnWriteArraySet<>();
        this.f16652y = new Point();
        float f = context.getResources().getDisplayMetrics().density;
        this.f16653z = f;
        this.f16647t = m18980c(f, -50);
        int m18980c = m18980c(f, 4);
        int m18980c2 = m18980c(f, 26);
        int m18980c3 = m18980c(f, 4);
        int m18980c4 = m18980c(f, 12);
        int m18980c5 = m18980c(f, 0);
        int m18980c6 = m18980c(f, 16);
        if (attributeSet2 != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, C4422p0.f17081d, i, i2);
            try {
                Drawable drawable = obtainStyledAttributes.getDrawable(C4422p0.f17103o);
                this.f16638k = drawable;
                if (drawable != null) {
                    m18990q(drawable);
                    m18980c2 = Math.max(drawable.getMinimumHeight(), m18980c2);
                }
                this.f16639l = obtainStyledAttributes.getDimensionPixelSize(C4422p0.f17089h, m18980c);
                this.f16640m = obtainStyledAttributes.getDimensionPixelSize(C4422p0.f17107q, m18980c2);
                this.f16641n = obtainStyledAttributes.getInt(C4422p0.f17087g, 0);
                this.f16642o = obtainStyledAttributes.getDimensionPixelSize(C4422p0.f17085f, m18980c3);
                this.f16643p = obtainStyledAttributes.getDimensionPixelSize(C4422p0.f17105p, m18980c4);
                this.f16644q = obtainStyledAttributes.getDimensionPixelSize(C4422p0.f17099m, m18980c5);
                this.f16645r = obtainStyledAttributes.getDimensionPixelSize(C4422p0.f17101n, m18980c6);
                int i4 = obtainStyledAttributes.getInt(C4422p0.f17095k, -1);
                int i5 = obtainStyledAttributes.getInt(C4422p0.f17097l, -1);
                int i6 = obtainStyledAttributes.getInt(C4422p0.f17091i, -855638017);
                int i7 = obtainStyledAttributes.getInt(C4422p0.f17109r, 872415231);
                int i8 = obtainStyledAttributes.getInt(C4422p0.f17083e, -1291845888);
                int i9 = obtainStyledAttributes.getInt(C4422p0.f17093j, 872414976);
                paint.setColor(i4);
                paint6.setColor(i5);
                paint2.setColor(i6);
                paint3.setColor(i7);
                paint4.setColor(i8);
                paint5.setColor(i9);
            } finally {
                obtainStyledAttributes.recycle();
            }
        } else {
            this.f16639l = m18980c;
            this.f16640m = m18980c2;
            this.f16641n = 0;
            this.f16642o = m18980c3;
            this.f16643p = m18980c4;
            this.f16644q = m18980c5;
            this.f16645r = m18980c6;
            paint.setColor(-1);
            paint6.setColor(-1);
            paint2.setColor(-855638017);
            paint3.setColor(872415231);
            paint4.setColor(-1291845888);
            paint5.setColor(872414976);
            this.f16638k = null;
        }
        StringBuilder sb = new StringBuilder();
        this.f16648u = sb;
        this.f16649v = new Formatter(sb, Locale.getDefault());
        this.f16650w = new Runnable() { // from class: com.google.android.exoplayer2.ui.b
            @Override // java.lang.Runnable
            public final void run() {
                DefaultTimeBar.this.mo15357j();
            }
        };
        Drawable drawable2 = this.f16638k;
        if (drawable2 != null) {
            max = drawable2.getMinimumWidth();
            i3 = 1;
        } else {
            i3 = 1;
            max = Math.max(this.f16644q, Math.max(this.f16643p, this.f16645r));
        }
        this.f16646s = (max + i3) / 2;
        this.f16618H = 1.0f;
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f16617G = valueAnimator;
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.exoplayer2.ui.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                DefaultTimeBar.this.mo15359l(valueAnimator2);
            }
        });
        this.f16622L = -9223372036854775807L;
        this.f16614B = -9223372036854775807L;
        this.f16613A = 20;
        setFocusable(true);
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    /* renamed from: c */
    private static int m18980c(float f, int i) {
        return (int) ((i * f) + 0.5f);
    }

    /* renamed from: d */
    private void m18981d(Canvas canvas) {
        if (this.f16622L <= 0) {
            return;
        }
        Rect rect = this.f16631d;
        int m11978q = C2458p0.m11978q(rect.right, rect.left, this.f16629b.right);
        int centerY = this.f16631d.centerY();
        Drawable drawable = this.f16638k;
        if (drawable == null) {
            canvas.drawCircle(m11978q, centerY, (int) ((((this.f16620J || isFocused()) ? this.f16645r : isEnabled() ? this.f16643p : this.f16644q) * this.f16618H) / 2.0f), this.f16637j);
            return;
        }
        int intrinsicWidth = ((int) (drawable.getIntrinsicWidth() * this.f16618H)) / 2;
        int intrinsicHeight = ((int) (this.f16638k.getIntrinsicHeight() * this.f16618H)) / 2;
        this.f16638k.setBounds(m11978q - intrinsicWidth, centerY - intrinsicHeight, m11978q + intrinsicWidth, centerY + intrinsicHeight);
        this.f16638k.draw(canvas);
    }

    /* renamed from: e */
    private void m18982e(Canvas canvas) {
        int height = this.f16629b.height();
        int centerY = this.f16629b.centerY() - (height / 2);
        int i = height + centerY;
        if (this.f16622L <= 0) {
            Rect rect = this.f16629b;
            canvas.drawRect(rect.left, centerY, rect.right, i, this.f16634g);
            return;
        }
        Rect rect2 = this.f16630c;
        int i2 = rect2.left;
        int i3 = rect2.right;
        int max = Math.max(Math.max(this.f16629b.left, i3), this.f16631d.right);
        int i4 = this.f16629b.right;
        if (max < i4) {
            canvas.drawRect(max, centerY, i4, i, this.f16634g);
        }
        int max2 = Math.max(i2, this.f16631d.right);
        if (i3 > max2) {
            canvas.drawRect(max2, centerY, i3, i, this.f16633f);
        }
        if (this.f16631d.width() > 0) {
            Rect rect3 = this.f16631d;
            canvas.drawRect(rect3.left, centerY, rect3.right, i, this.f16632e);
        }
        if (this.f16625O == 0) {
            return;
        }
        long[] jArr = (long[]) C2427f.m11766e(this.f16626P);
        boolean[] zArr = (boolean[]) C2427f.m11766e(this.f16627Q);
        int i5 = this.f16642o / 2;
        for (int i6 = 0; i6 < this.f16625O; i6++) {
            long m11980r = C2458p0.m11980r(jArr[i6], 0L, this.f16622L);
            Rect rect4 = this.f16629b;
            int min = rect4.left + Math.min(rect4.width() - this.f16642o, Math.max(0, ((int) ((this.f16629b.width() * m11980r) / this.f16622L)) - i5));
            canvas.drawRect(min, centerY, min + this.f16642o, i, zArr[i6] ? this.f16636i : this.f16635h);
        }
    }

    private long getPositionIncrement() {
        long j = this.f16614B;
        if (j == -9223372036854775807L) {
            long j2 = this.f16622L;
            if (j2 != -9223372036854775807L) {
                return j2 / this.f16613A;
            }
            return 0L;
        }
        return j;
    }

    private String getProgressText() {
        return C2458p0.m11953d0(this.f16648u, this.f16649v, this.f16623M);
    }

    private long getScrubberPosition() {
        if (this.f16629b.width() <= 0 || this.f16622L == -9223372036854775807L) {
            return 0L;
        }
        return (this.f16631d.width() * this.f16622L) / this.f16629b.width();
    }

    /* renamed from: h */
    private boolean m18983h(float f, float f2) {
        return this.f16628a.contains((int) f, (int) f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public /* synthetic */ void mo15357j() {
        m18994w(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public /* synthetic */ void mo15359l(ValueAnimator valueAnimator) {
        this.f16618H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        invalidate(this.f16628a);
    }

    /* renamed from: m */
    private void m18986m(float f) {
        Rect rect = this.f16631d;
        Rect rect2 = this.f16629b;
        rect.right = C2458p0.m11978q((int) f, rect2.left, rect2.right);
    }

    /* renamed from: n */
    private static int m18987n(float f, int i) {
        return (int) (i / f);
    }

    /* renamed from: o */
    private Point m18988o(MotionEvent motionEvent) {
        this.f16652y.set((int) motionEvent.getX(), (int) motionEvent.getY());
        return this.f16652y;
    }

    /* renamed from: p */
    private boolean m18989p(long j) {
        long j2 = this.f16622L;
        if (j2 <= 0) {
            return false;
        }
        long j3 = this.f16620J ? this.f16621K : this.f16623M;
        long m11980r = C2458p0.m11980r(j3 + j, 0L, j2);
        if (m11980r == j3) {
            return false;
        }
        if (!this.f16620J) {
            m18993v(m11980r);
        } else {
            m18997z(m11980r);
        }
        m18995x();
        return true;
    }

    /* renamed from: q */
    private boolean m18990q(Drawable drawable) {
        return C2458p0.f10466a >= 23 && m18991r(drawable, getLayoutDirection());
    }

    /* renamed from: r */
    private static boolean m18991r(Drawable drawable, int i) {
        return C2458p0.f10466a >= 23 && drawable.setLayoutDirection(i);
    }

    /* renamed from: s */
    private void m18992s(int i, int i2) {
        Rect rect = this.f16616D;
        if (rect != null && rect.width() == i && this.f16616D.height() == i2) {
            return;
        }
        Rect rect2 = new Rect(0, 0, i, i2);
        this.f16616D = rect2;
        setSystemGestureExclusionRects(Collections.singletonList(rect2));
    }

    /* renamed from: v */
    private void m18993v(long j) {
        this.f16621K = j;
        this.f16620J = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator<AbstractC4457u0.AbstractC4458a> it = this.f16651x.iterator();
        while (it.hasNext()) {
            it.next().mo15418c(this, j);
        }
    }

    /* renamed from: w */
    private void m18994w(boolean z) {
        removeCallbacks(this.f16650w);
        this.f16620J = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator<AbstractC4457u0.AbstractC4458a> it = this.f16651x.iterator();
        while (it.hasNext()) {
            it.next().mo15417b(this, this.f16621K, z);
        }
    }

    /* renamed from: x */
    private void m18995x() {
        this.f16630c.set(this.f16629b);
        this.f16631d.set(this.f16629b);
        long j = this.f16620J ? this.f16621K : this.f16623M;
        if (this.f16622L > 0) {
            int width = (int) ((this.f16629b.width() * this.f16624N) / this.f16622L);
            Rect rect = this.f16630c;
            Rect rect2 = this.f16629b;
            rect.right = Math.min(rect2.left + width, rect2.right);
            int width2 = (int) ((this.f16629b.width() * j) / this.f16622L);
            Rect rect3 = this.f16631d;
            Rect rect4 = this.f16629b;
            rect3.right = Math.min(rect4.left + width2, rect4.right);
        } else {
            Rect rect5 = this.f16630c;
            int i = this.f16629b.left;
            rect5.right = i;
            this.f16631d.right = i;
        }
        invalidate(this.f16628a);
    }

    /* renamed from: y */
    private void m18996y() {
        Drawable drawable = this.f16638k;
        if (drawable == null || !drawable.isStateful() || !this.f16638k.setState(getDrawableState())) {
            return;
        }
        invalidate();
    }

    /* renamed from: z */
    private void m18997z(long j) {
        if (this.f16621K == j) {
            return;
        }
        this.f16621K = j;
        Iterator<AbstractC4457u0.AbstractC4458a> it = this.f16651x.iterator();
        while (it.hasNext()) {
            it.next().mo15416a(this, j);
        }
    }

    @Override // com.google.android.exoplayer2.p323ui.AbstractC4457u0
    /* renamed from: a */
    public void mo15351a(long[] jArr, boolean[] zArr, int i) {
        C2427f.m11762a(i == 0 || !(jArr == null || zArr == null));
        this.f16625O = i;
        this.f16626P = jArr;
        this.f16627Q = zArr;
        m18995x();
    }

    @Override // com.google.android.exoplayer2.p323ui.AbstractC4457u0
    /* renamed from: b */
    public void mo15352b(AbstractC4457u0.AbstractC4458a abstractC4458a) {
        C2427f.m11766e(abstractC4458a);
        this.f16651x.add(abstractC4458a);
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        m18996y();
    }

    /* renamed from: f */
    public void mo15354f(long j) {
        if (this.f16617G.isStarted()) {
            this.f16617G.cancel();
        }
        this.f16617G.setFloatValues(this.f16618H, 0.0f);
        this.f16617G.setDuration(j);
        this.f16617G.start();
    }

    /* renamed from: g */
    public void mo15355g(boolean z) {
        if (this.f16617G.isStarted()) {
            this.f16617G.cancel();
        }
        this.f16619I = z;
        this.f16618H = 0.0f;
        invalidate(this.f16628a);
    }

    @Override // com.google.android.exoplayer2.p323ui.AbstractC4457u0
    public long getPreferredUpdateDelay() {
        int m18987n = m18987n(this.f16653z, this.f16629b.width());
        if (m18987n != 0) {
            long j = this.f16622L;
            if (j != 0 && j != -9223372036854775807L) {
                return j / m18987n;
            }
        }
        return Long.MAX_VALUE;
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f16638k;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        m18982e(canvas);
        m18981d(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (!this.f16620J || z) {
            return;
        }
        m18994w(false);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 4) {
            accessibilityEvent.getText().add(getProgressText());
        }
        accessibilityEvent.setClassName("android.widget.SeekBar");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.SeekBar");
        accessibilityNodeInfo.setContentDescription(getProgressText());
        if (this.f16622L <= 0) {
            return;
        }
        if (C2458p0.f10466a >= 21) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
            return;
        }
        accessibilityNodeInfo.addAction(4096);
        accessibilityNodeInfo.addAction(8192);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (isEnabled()) {
            long positionIncrement = getPositionIncrement();
            if (i != 66) {
                switch (i) {
                    case 21:
                        positionIncrement = -positionIncrement;
                        if (m18989p(positionIncrement)) {
                            removeCallbacks(this.f16650w);
                            postDelayed(this.f16650w, 1000L);
                            return true;
                        }
                        break;
                    case 22:
                        if (m18989p(positionIncrement)) {
                        }
                        break;
                }
            }
            if (this.f16620J) {
                m18994w(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7 = i3 - i;
        int i8 = i4 - i2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = i7 - getPaddingRight();
        int i9 = this.f16619I ? 0 : this.f16646s;
        if (this.f16641n == 1) {
            i5 = (i8 - getPaddingBottom()) - this.f16640m;
            int i10 = this.f16639l;
            i6 = ((i8 - getPaddingBottom()) - i10) - Math.max(i9 - (i10 / 2), 0);
        } else {
            i5 = (i8 - this.f16640m) / 2;
            i6 = (i8 - this.f16639l) / 2;
        }
        this.f16628a.set(paddingLeft, i5, paddingRight, this.f16640m + i5);
        Rect rect = this.f16629b;
        Rect rect2 = this.f16628a;
        rect.set(rect2.left + i9, i6, rect2.right - i9, this.f16639l + i6);
        if (C2458p0.f10466a >= 29) {
            m18992s(i7, i8);
        }
        m18995x();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == 0) {
            size = this.f16640m;
        } else if (mode != 1073741824) {
            size = Math.min(this.f16640m, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        m18996y();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        Drawable drawable = this.f16638k;
        if (drawable == null || !m18991r(drawable, i)) {
            return;
        }
        invalidate();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
        if (r3 != 3) goto L32;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float f;
        boolean z = false;
        if (isEnabled() && this.f16622L > 0) {
            Point m18988o = m18988o(motionEvent);
            int i = m18988o.x;
            int i2 = m18988o.y;
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action == 2) {
                        if (this.f16620J) {
                            if (i2 < this.f16647t) {
                                int i3 = this.f16615C;
                                f = i3 + ((i - i3) / 3);
                            } else {
                                this.f16615C = i;
                                f = i;
                            }
                            m18986m(f);
                            m18997z(getScrubberPosition());
                            m18995x();
                            invalidate();
                            return true;
                        }
                    }
                }
                if (this.f16620J) {
                    if (motionEvent.getAction() == 3) {
                        z = true;
                    }
                    m18994w(z);
                    return true;
                }
            } else {
                float f2 = i;
                if (m18983h(f2, i2)) {
                    m18986m(f2);
                    m18993v(getScrubberPosition());
                    m18995x();
                    invalidate();
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001f, code lost:
        if (m18989p(-getPositionIncrement()) != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0021, code lost:
        m18994w(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
        sendAccessibilityEvent(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0031, code lost:
        if (m18989p(getPositionIncrement()) != false) goto L12;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean performAccessibilityAction(int i, Bundle bundle) {
        if (super.performAccessibilityAction(i, bundle)) {
            return true;
        }
        if (this.f16622L <= 0) {
            return false;
        }
        if (i != 8192) {
            if (i != 4096) {
                return false;
            }
        }
    }

    public void setAdMarkerColor(int i) {
        this.f16635h.setColor(i);
        invalidate(this.f16628a);
    }

    public void setBufferedColor(int i) {
        this.f16633f.setColor(i);
        invalidate(this.f16628a);
    }

    @Override // com.google.android.exoplayer2.p323ui.AbstractC4457u0
    public void setBufferedPosition(long j) {
        this.f16624N = j;
        m18995x();
    }

    @Override // com.google.android.exoplayer2.p323ui.AbstractC4457u0
    public void setDuration(long j) {
        this.f16622L = j;
        if (this.f16620J && j == -9223372036854775807L) {
            m18994w(true);
        }
        m18995x();
    }

    @Override // android.view.View, com.google.android.exoplayer2.p323ui.AbstractC4457u0
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (!this.f16620J || z) {
            return;
        }
        m18994w(true);
    }

    public void setKeyCountIncrement(int i) {
        C2427f.m11762a(i > 0);
        this.f16613A = i;
        this.f16614B = -9223372036854775807L;
    }

    public void setKeyTimeIncrement(long j) {
        C2427f.m11762a(j > 0);
        this.f16613A = -1;
        this.f16614B = j;
    }

    public void setPlayedAdMarkerColor(int i) {
        this.f16636i.setColor(i);
        invalidate(this.f16628a);
    }

    public void setPlayedColor(int i) {
        this.f16632e.setColor(i);
        invalidate(this.f16628a);
    }

    @Override // com.google.android.exoplayer2.p323ui.AbstractC4457u0
    public void setPosition(long j) {
        this.f16623M = j;
        setContentDescription(getProgressText());
        m18995x();
    }

    public void setScrubberColor(int i) {
        this.f16637j.setColor(i);
        invalidate(this.f16628a);
    }

    public void setUnplayedColor(int i) {
        this.f16634g.setColor(i);
        invalidate(this.f16628a);
    }

    /* renamed from: t */
    public void mo15382t() {
        if (this.f16617G.isStarted()) {
            this.f16617G.cancel();
        }
        this.f16619I = false;
        this.f16618H = 1.0f;
        invalidate(this.f16628a);
    }

    /* renamed from: u */
    public void mo15383u(long j) {
        if (this.f16617G.isStarted()) {
            this.f16617G.cancel();
        }
        this.f16619I = false;
        this.f16617G.setFloatValues(this.f16618H, 1.0f);
        this.f16617G.setDuration(j);
        this.f16617G.start();
    }
}
