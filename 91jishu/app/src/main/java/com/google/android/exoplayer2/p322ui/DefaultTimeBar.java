package com.google.android.exoplayer2.p322ui;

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
import com.google.android.exoplayer2.p322ui.AbstractC4479u0;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: com.google.android.exoplayer2.ui.DefaultTimeBar */
/* loaded from: classes.dex */
public class DefaultTimeBar extends View implements AbstractC4479u0 {

    /* renamed from: A */
    private int f16626A;

    /* renamed from: B */
    private long f16627B;

    /* renamed from: C */
    private int f16628C;

    /* renamed from: D */
    private Rect f16629D;

    /* renamed from: G */
    private ValueAnimator f16630G;

    /* renamed from: H */
    private float f16631H;

    /* renamed from: I */
    private boolean f16632I;

    /* renamed from: J */
    private boolean f16633J;

    /* renamed from: K */
    private long f16634K;

    /* renamed from: L */
    private long f16635L;

    /* renamed from: M */
    private long f16636M;

    /* renamed from: N */
    private long f16637N;

    /* renamed from: O */
    private int f16638O;

    /* renamed from: P */
    private long[] f16639P;

    /* renamed from: Q */
    private boolean[] f16640Q;

    /* renamed from: a */
    private final Rect f16641a;

    /* renamed from: b */
    private final Rect f16642b;

    /* renamed from: c */
    private final Rect f16643c;

    /* renamed from: d */
    private final Rect f16644d;

    /* renamed from: e */
    private final Paint f16645e;

    /* renamed from: f */
    private final Paint f16646f;

    /* renamed from: g */
    private final Paint f16647g;

    /* renamed from: h */
    private final Paint f16648h;

    /* renamed from: i */
    private final Paint f16649i;

    /* renamed from: j */
    private final Paint f16650j;

    /* renamed from: k */
    private final Drawable f16651k;

    /* renamed from: l */
    private final int f16652l;

    /* renamed from: m */
    private final int f16653m;

    /* renamed from: n */
    private final int f16654n;

    /* renamed from: o */
    private final int f16655o;

    /* renamed from: p */
    private final int f16656p;

    /* renamed from: q */
    private final int f16657q;

    /* renamed from: r */
    private final int f16658r;

    /* renamed from: s */
    private final int f16659s;

    /* renamed from: t */
    private final int f16660t;

    /* renamed from: u */
    private final StringBuilder f16661u;

    /* renamed from: v */
    private final Formatter f16662v;

    /* renamed from: w */
    private final Runnable f16663w;

    /* renamed from: x */
    private final CopyOnWriteArraySet<AbstractC4479u0.AbstractC4480a> f16664x;

    /* renamed from: y */
    private final Point f16665y;

    /* renamed from: z */
    private final float f16666z;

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
        this.f16641a = new Rect();
        this.f16642b = new Rect();
        this.f16643c = new Rect();
        this.f16644d = new Rect();
        Paint paint = new Paint();
        this.f16645e = paint;
        Paint paint2 = new Paint();
        this.f16646f = paint2;
        Paint paint3 = new Paint();
        this.f16647g = paint3;
        Paint paint4 = new Paint();
        this.f16648h = paint4;
        Paint paint5 = new Paint();
        this.f16649i = paint5;
        Paint paint6 = new Paint();
        this.f16650j = paint6;
        paint6.setAntiAlias(true);
        this.f16664x = new CopyOnWriteArraySet<>();
        this.f16665y = new Point();
        float f = context.getResources().getDisplayMetrics().density;
        this.f16666z = f;
        this.f16660t = m11669c(f, -50);
        int m11669c = m11669c(f, 4);
        int m11669c2 = m11669c(f, 26);
        int m11669c3 = m11669c(f, 4);
        int m11669c4 = m11669c(f, 12);
        int m11669c5 = m11669c(f, 0);
        int m11669c6 = m11669c(f, 16);
        if (attributeSet2 != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, C4444p0.f17094d, i, i2);
            try {
                Drawable drawable = obtainStyledAttributes.getDrawable(C4444p0.f17116o);
                this.f16651k = drawable;
                if (drawable != null) {
                    m11655q(drawable);
                    m11669c2 = Math.max(drawable.getMinimumHeight(), m11669c2);
                }
                this.f16652l = obtainStyledAttributes.getDimensionPixelSize(C4444p0.f17102h, m11669c);
                this.f16653m = obtainStyledAttributes.getDimensionPixelSize(C4444p0.f17120q, m11669c2);
                this.f16654n = obtainStyledAttributes.getInt(C4444p0.f17100g, 0);
                this.f16655o = obtainStyledAttributes.getDimensionPixelSize(C4444p0.f17098f, m11669c3);
                this.f16656p = obtainStyledAttributes.getDimensionPixelSize(C4444p0.f17118p, m11669c4);
                this.f16657q = obtainStyledAttributes.getDimensionPixelSize(C4444p0.f17112m, m11669c5);
                this.f16658r = obtainStyledAttributes.getDimensionPixelSize(C4444p0.f17114n, m11669c6);
                int i4 = obtainStyledAttributes.getInt(C4444p0.f17108k, -1);
                int i5 = obtainStyledAttributes.getInt(C4444p0.f17110l, -1);
                int i6 = obtainStyledAttributes.getInt(C4444p0.f17104i, -855638017);
                int i7 = obtainStyledAttributes.getInt(C4444p0.f17122r, 872415231);
                int i8 = obtainStyledAttributes.getInt(C4444p0.f17096e, -1291845888);
                int i9 = obtainStyledAttributes.getInt(C4444p0.f17106j, 872414976);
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
            this.f16652l = m11669c;
            this.f16653m = m11669c2;
            this.f16654n = 0;
            this.f16655o = m11669c3;
            this.f16656p = m11669c4;
            this.f16657q = m11669c5;
            this.f16658r = m11669c6;
            paint.setColor(-1);
            paint6.setColor(-1);
            paint2.setColor(-855638017);
            paint3.setColor(872415231);
            paint4.setColor(-1291845888);
            paint5.setColor(872414976);
            this.f16651k = null;
        }
        StringBuilder sb = new StringBuilder();
        this.f16661u = sb;
        this.f16662v = new Formatter(sb, Locale.getDefault());
        this.f16663w = new Runnable() { // from class: com.google.android.exoplayer2.ui.b
            @Override // java.lang.Runnable
            public final void run() {
                DefaultTimeBar.this.m11662j();
            }
        };
        Drawable drawable2 = this.f16651k;
        if (drawable2 != null) {
            max = drawable2.getMinimumWidth();
            i3 = 1;
        } else {
            i3 = 1;
            max = Math.max(this.f16657q, Math.max(this.f16656p, this.f16658r));
        }
        this.f16659s = (max + i3) / 2;
        this.f16631H = 1.0f;
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f16630G = valueAnimator;
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.exoplayer2.ui.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                DefaultTimeBar.this.m11660l(valueAnimator2);
            }
        });
        this.f16635L = -9223372036854775807L;
        this.f16627B = -9223372036854775807L;
        this.f16626A = 20;
        setFocusable(true);
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    /* renamed from: c */
    private static int m11669c(float f, int i) {
        return (int) ((i * f) + 0.5f);
    }

    /* renamed from: d */
    private void m11668d(Canvas canvas) {
        if (this.f16635L <= 0) {
            return;
        }
        Rect rect = this.f16644d;
        int m17371q = C2476p0.m17371q(rect.right, rect.left, this.f16642b.right);
        int centerY = this.f16644d.centerY();
        Drawable drawable = this.f16651k;
        if (drawable == null) {
            canvas.drawCircle(m17371q, centerY, (int) ((((this.f16633J || isFocused()) ? this.f16658r : isEnabled() ? this.f16656p : this.f16657q) * this.f16631H) / 2.0f), this.f16650j);
            return;
        }
        int intrinsicWidth = ((int) (drawable.getIntrinsicWidth() * this.f16631H)) / 2;
        int intrinsicHeight = ((int) (this.f16651k.getIntrinsicHeight() * this.f16631H)) / 2;
        this.f16651k.setBounds(m17371q - intrinsicWidth, centerY - intrinsicHeight, m17371q + intrinsicWidth, centerY + intrinsicHeight);
        this.f16651k.draw(canvas);
    }

    /* renamed from: e */
    private void m11667e(Canvas canvas) {
        int height = this.f16642b.height();
        int centerY = this.f16642b.centerY() - (height / 2);
        int i = height + centerY;
        if (this.f16635L <= 0) {
            Rect rect = this.f16642b;
            canvas.drawRect(rect.left, centerY, rect.right, i, this.f16647g);
            return;
        }
        Rect rect2 = this.f16643c;
        int i2 = rect2.left;
        int i3 = rect2.right;
        int max = Math.max(Math.max(this.f16642b.left, i3), this.f16644d.right);
        int i4 = this.f16642b.right;
        if (max < i4) {
            canvas.drawRect(max, centerY, i4, i, this.f16647g);
        }
        int max2 = Math.max(i2, this.f16644d.right);
        if (i3 > max2) {
            canvas.drawRect(max2, centerY, i3, i, this.f16646f);
        }
        if (this.f16644d.width() > 0) {
            Rect rect3 = this.f16644d;
            canvas.drawRect(rect3.left, centerY, rect3.right, i, this.f16645e);
        }
        if (this.f16638O == 0) {
            return;
        }
        long[] jArr = (long[]) C2445f.m17560e(this.f16639P);
        boolean[] zArr = (boolean[]) C2445f.m17560e(this.f16640Q);
        int i5 = this.f16655o / 2;
        for (int i6 = 0; i6 < this.f16638O; i6++) {
            long m17369r = C2476p0.m17369r(jArr[i6], 0L, this.f16635L);
            Rect rect4 = this.f16642b;
            int min = rect4.left + Math.min(rect4.width() - this.f16655o, Math.max(0, ((int) ((this.f16642b.width() * m17369r) / this.f16635L)) - i5));
            canvas.drawRect(min, centerY, min + this.f16655o, i, zArr[i6] ? this.f16649i : this.f16648h);
        }
    }

    private long getPositionIncrement() {
        long j = this.f16627B;
        if (j == -9223372036854775807L) {
            long j2 = this.f16635L;
            if (j2 != -9223372036854775807L) {
                return j2 / this.f16626A;
            }
            return 0L;
        }
        return j;
    }

    private String getProgressText() {
        return C2476p0.m17396d0(this.f16661u, this.f16662v, this.f16636M);
    }

    private long getScrubberPosition() {
        if (this.f16642b.width() <= 0 || this.f16635L == -9223372036854775807L) {
            return 0L;
        }
        return (this.f16644d.width() * this.f16635L) / this.f16642b.width();
    }

    /* renamed from: h */
    private boolean m11664h(float f, float f2) {
        return this.f16641a.contains((int) f, (int) f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public /* synthetic */ void m11662j() {
        m11649w(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public /* synthetic */ void m11660l(ValueAnimator valueAnimator) {
        this.f16631H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        invalidate(this.f16641a);
    }

    /* renamed from: m */
    private void m11659m(float f) {
        Rect rect = this.f16644d;
        Rect rect2 = this.f16642b;
        rect.right = C2476p0.m17371q((int) f, rect2.left, rect2.right);
    }

    /* renamed from: n */
    private static int m11658n(float f, int i) {
        return (int) (i / f);
    }

    /* renamed from: o */
    private Point m11657o(MotionEvent motionEvent) {
        this.f16665y.set((int) motionEvent.getX(), (int) motionEvent.getY());
        return this.f16665y;
    }

    /* renamed from: p */
    private boolean m11656p(long j) {
        long j2 = this.f16635L;
        if (j2 <= 0) {
            return false;
        }
        long j3 = this.f16633J ? this.f16634K : this.f16636M;
        long m17369r = C2476p0.m17369r(j3 + j, 0L, j2);
        if (m17369r == j3) {
            return false;
        }
        if (!this.f16633J) {
            m11650v(m17369r);
        } else {
            m11646z(m17369r);
        }
        m11648x();
        return true;
    }

    /* renamed from: q */
    private boolean m11655q(Drawable drawable) {
        return C2476p0.f10472a >= 23 && m11654r(drawable, getLayoutDirection());
    }

    /* renamed from: r */
    private static boolean m11654r(Drawable drawable, int i) {
        return C2476p0.f10472a >= 23 && drawable.setLayoutDirection(i);
    }

    /* renamed from: s */
    private void m11653s(int i, int i2) {
        Rect rect = this.f16629D;
        if (rect != null && rect.width() == i && this.f16629D.height() == i2) {
            return;
        }
        Rect rect2 = new Rect(0, 0, i, i2);
        this.f16629D = rect2;
        setSystemGestureExclusionRects(Collections.singletonList(rect2));
    }

    /* renamed from: v */
    private void m11650v(long j) {
        this.f16634K = j;
        this.f16633J = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator<AbstractC4479u0.AbstractC4480a> it = this.f16664x.iterator();
        while (it.hasNext()) {
            it.next().mo11251c(this, j);
        }
    }

    /* renamed from: w */
    private void m11649w(boolean z) {
        removeCallbacks(this.f16663w);
        this.f16633J = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator<AbstractC4479u0.AbstractC4480a> it = this.f16664x.iterator();
        while (it.hasNext()) {
            it.next().mo11252b(this, this.f16634K, z);
        }
    }

    /* renamed from: x */
    private void m11648x() {
        this.f16643c.set(this.f16642b);
        this.f16644d.set(this.f16642b);
        long j = this.f16633J ? this.f16634K : this.f16636M;
        if (this.f16635L > 0) {
            int width = (int) ((this.f16642b.width() * this.f16637N) / this.f16635L);
            Rect rect = this.f16643c;
            Rect rect2 = this.f16642b;
            rect.right = Math.min(rect2.left + width, rect2.right);
            int width2 = (int) ((this.f16642b.width() * j) / this.f16635L);
            Rect rect3 = this.f16644d;
            Rect rect4 = this.f16642b;
            rect3.right = Math.min(rect4.left + width2, rect4.right);
        } else {
            Rect rect5 = this.f16643c;
            int i = this.f16642b.left;
            rect5.right = i;
            this.f16644d.right = i;
        }
        invalidate(this.f16641a);
    }

    /* renamed from: y */
    private void m11647y() {
        Drawable drawable = this.f16651k;
        if (drawable == null || !drawable.isStateful() || !this.f16651k.setState(getDrawableState())) {
            return;
        }
        invalidate();
    }

    /* renamed from: z */
    private void m11646z(long j) {
        if (this.f16634K == j) {
            return;
        }
        this.f16634K = j;
        Iterator<AbstractC4479u0.AbstractC4480a> it = this.f16664x.iterator();
        while (it.hasNext()) {
            it.next().mo11253a(this, j);
        }
    }

    @Override // com.google.android.exoplayer2.p322ui.AbstractC4479u0
    /* renamed from: a */
    public void mo11255a(long[] jArr, boolean[] zArr, int i) {
        C2445f.m17564a(i == 0 || !(jArr == null || zArr == null));
        this.f16638O = i;
        this.f16639P = jArr;
        this.f16640Q = zArr;
        m11648x();
    }

    @Override // com.google.android.exoplayer2.p322ui.AbstractC4479u0
    /* renamed from: b */
    public void mo11254b(AbstractC4479u0.AbstractC4480a abstractC4480a) {
        C2445f.m17560e(abstractC4480a);
        this.f16664x.add(abstractC4480a);
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        m11647y();
    }

    /* renamed from: f */
    public void m11666f(long j) {
        if (this.f16630G.isStarted()) {
            this.f16630G.cancel();
        }
        this.f16630G.setFloatValues(this.f16631H, 0.0f);
        this.f16630G.setDuration(j);
        this.f16630G.start();
    }

    /* renamed from: g */
    public void m11665g(boolean z) {
        if (this.f16630G.isStarted()) {
            this.f16630G.cancel();
        }
        this.f16632I = z;
        this.f16631H = 0.0f;
        invalidate(this.f16641a);
    }

    @Override // com.google.android.exoplayer2.p322ui.AbstractC4479u0
    public long getPreferredUpdateDelay() {
        int m11658n = m11658n(this.f16666z, this.f16642b.width());
        if (m11658n != 0) {
            long j = this.f16635L;
            if (j != 0 && j != -9223372036854775807L) {
                return j / m11658n;
            }
        }
        return Long.MAX_VALUE;
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f16651k;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        m11667e(canvas);
        m11668d(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (!this.f16633J || z) {
            return;
        }
        m11649w(false);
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
        if (this.f16635L <= 0) {
            return;
        }
        if (C2476p0.f10472a >= 21) {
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
                        if (m11656p(positionIncrement)) {
                            removeCallbacks(this.f16663w);
                            postDelayed(this.f16663w, 1000L);
                            return true;
                        }
                        break;
                    case 22:
                        if (m11656p(positionIncrement)) {
                        }
                        break;
                }
            }
            if (this.f16633J) {
                m11649w(false);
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
        int i9 = this.f16632I ? 0 : this.f16659s;
        if (this.f16654n == 1) {
            i5 = (i8 - getPaddingBottom()) - this.f16653m;
            int i10 = this.f16652l;
            i6 = ((i8 - getPaddingBottom()) - i10) - Math.max(i9 - (i10 / 2), 0);
        } else {
            i5 = (i8 - this.f16653m) / 2;
            i6 = (i8 - this.f16652l) / 2;
        }
        this.f16641a.set(paddingLeft, i5, paddingRight, this.f16653m + i5);
        Rect rect = this.f16642b;
        Rect rect2 = this.f16641a;
        rect.set(rect2.left + i9, i6, rect2.right - i9, this.f16652l + i6);
        if (C2476p0.f10472a >= 29) {
            m11653s(i7, i8);
        }
        m11648x();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == 0) {
            size = this.f16653m;
        } else if (mode != 1073741824) {
            size = Math.min(this.f16653m, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        m11647y();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        Drawable drawable = this.f16651k;
        if (drawable == null || !m11654r(drawable, i)) {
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
        if (isEnabled() && this.f16635L > 0) {
            Point m11657o = m11657o(motionEvent);
            int i = m11657o.x;
            int i2 = m11657o.y;
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action == 2) {
                        if (this.f16633J) {
                            if (i2 < this.f16660t) {
                                int i3 = this.f16628C;
                                f = i3 + ((i - i3) / 3);
                            } else {
                                this.f16628C = i;
                                f = i;
                            }
                            m11659m(f);
                            m11646z(getScrubberPosition());
                            m11648x();
                            invalidate();
                            return true;
                        }
                    }
                }
                if (this.f16633J) {
                    if (motionEvent.getAction() == 3) {
                        z = true;
                    }
                    m11649w(z);
                    return true;
                }
            } else {
                float f2 = i;
                if (m11664h(f2, i2)) {
                    m11659m(f2);
                    m11650v(getScrubberPosition());
                    m11648x();
                    invalidate();
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001f, code lost:
        if (m11656p(-getPositionIncrement()) != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0021, code lost:
        m11649w(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
        sendAccessibilityEvent(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0031, code lost:
        if (m11656p(getPositionIncrement()) != false) goto L12;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean performAccessibilityAction(int i, Bundle bundle) {
        if (super.performAccessibilityAction(i, bundle)) {
            return true;
        }
        if (this.f16635L <= 0) {
            return false;
        }
        if (i != 8192) {
            if (i != 4096) {
                return false;
            }
        }
    }

    public void setAdMarkerColor(int i) {
        this.f16648h.setColor(i);
        invalidate(this.f16641a);
    }

    public void setBufferedColor(int i) {
        this.f16646f.setColor(i);
        invalidate(this.f16641a);
    }

    @Override // com.google.android.exoplayer2.p322ui.AbstractC4479u0
    public void setBufferedPosition(long j) {
        this.f16637N = j;
        m11648x();
    }

    @Override // com.google.android.exoplayer2.p322ui.AbstractC4479u0
    public void setDuration(long j) {
        this.f16635L = j;
        if (this.f16633J && j == -9223372036854775807L) {
            m11649w(true);
        }
        m11648x();
    }

    @Override // android.view.View, com.google.android.exoplayer2.p322ui.AbstractC4479u0
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (!this.f16633J || z) {
            return;
        }
        m11649w(true);
    }

    public void setKeyCountIncrement(int i) {
        C2445f.m17564a(i > 0);
        this.f16626A = i;
        this.f16627B = -9223372036854775807L;
    }

    public void setKeyTimeIncrement(long j) {
        C2445f.m17564a(j > 0);
        this.f16626A = -1;
        this.f16627B = j;
    }

    public void setPlayedAdMarkerColor(int i) {
        this.f16649i.setColor(i);
        invalidate(this.f16641a);
    }

    public void setPlayedColor(int i) {
        this.f16645e.setColor(i);
        invalidate(this.f16641a);
    }

    @Override // com.google.android.exoplayer2.p322ui.AbstractC4479u0
    public void setPosition(long j) {
        this.f16636M = j;
        setContentDescription(getProgressText());
        m11648x();
    }

    public void setScrubberColor(int i) {
        this.f16650j.setColor(i);
        invalidate(this.f16641a);
    }

    public void setUnplayedColor(int i) {
        this.f16647g.setColor(i);
        invalidate(this.f16641a);
    }

    /* renamed from: t */
    public void m11652t() {
        if (this.f16630G.isStarted()) {
            this.f16630G.cancel();
        }
        this.f16632I = false;
        this.f16631H = 1.0f;
        invalidate(this.f16641a);
    }

    /* renamed from: u */
    public void m11651u(long j) {
        if (this.f16630G.isStarted()) {
            this.f16630G.cancel();
        }
        this.f16632I = false;
        this.f16630G.setFloatValues(this.f16631H, 1.0f);
        this.f16630G.setDuration(j);
        this.f16630G.start();
    }
}
