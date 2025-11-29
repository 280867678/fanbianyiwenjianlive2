package com.google.android.exoplayer2.p327ui;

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
import com.google.android.exoplayer2.p327ui.AbstractC4552u0;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: com.google.android.exoplayer2.ui.DefaultTimeBar */
/* loaded from: classes.dex */
public class DefaultTimeBar extends View implements AbstractC4552u0 {

    /* renamed from: A */
    private int f16799A;

    /* renamed from: B */
    private long f16800B;

    /* renamed from: C */
    private int f16801C;

    /* renamed from: D */
    private Rect f16802D;

    /* renamed from: G */
    private ValueAnimator f16803G;

    /* renamed from: H */
    private float f16804H;

    /* renamed from: I */
    private boolean f16805I;

    /* renamed from: J */
    private boolean f16806J;

    /* renamed from: K */
    private long f16807K;

    /* renamed from: L */
    private long f16808L;

    /* renamed from: M */
    private long f16809M;

    /* renamed from: N */
    private long f16810N;

    /* renamed from: O */
    private int f16811O;

    /* renamed from: P */
    private long[] f16812P;

    /* renamed from: Q */
    private boolean[] f16813Q;

    /* renamed from: a */
    private final Rect f16814a;

    /* renamed from: b */
    private final Rect f16815b;

    /* renamed from: c */
    private final Rect f16816c;

    /* renamed from: d */
    private final Rect f16817d;

    /* renamed from: e */
    private final Paint f16818e;

    /* renamed from: f */
    private final Paint f16819f;

    /* renamed from: g */
    private final Paint f16820g;

    /* renamed from: h */
    private final Paint f16821h;

    /* renamed from: i */
    private final Paint f16822i;

    /* renamed from: j */
    private final Paint f16823j;

    /* renamed from: k */
    private final Drawable f16824k;

    /* renamed from: l */
    private final int f16825l;

    /* renamed from: m */
    private final int f16826m;

    /* renamed from: n */
    private final int f16827n;

    /* renamed from: o */
    private final int f16828o;

    /* renamed from: p */
    private final int f16829p;

    /* renamed from: q */
    private final int f16830q;

    /* renamed from: r */
    private final int f16831r;

    /* renamed from: s */
    private final int f16832s;

    /* renamed from: t */
    private final int f16833t;

    /* renamed from: u */
    private final StringBuilder f16834u;

    /* renamed from: v */
    private final Formatter f16835v;

    /* renamed from: w */
    private final Runnable f16836w;

    /* renamed from: x */
    private final CopyOnWriteArraySet<AbstractC4552u0.AbstractC4553a> f16837x;

    /* renamed from: y */
    private final Point f16838y;

    /* renamed from: z */
    private final float f16839z;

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
        this.f16814a = new Rect();
        this.f16815b = new Rect();
        this.f16816c = new Rect();
        this.f16817d = new Rect();
        Paint paint = new Paint();
        this.f16818e = paint;
        Paint paint2 = new Paint();
        this.f16819f = paint2;
        Paint paint3 = new Paint();
        this.f16820g = paint3;
        Paint paint4 = new Paint();
        this.f16821h = paint4;
        Paint paint5 = new Paint();
        this.f16822i = paint5;
        Paint paint6 = new Paint();
        this.f16823j = paint6;
        paint6.setAntiAlias(true);
        this.f16837x = new CopyOnWriteArraySet<>();
        this.f16838y = new Point();
        float f = context.getResources().getDisplayMetrics().density;
        this.f16839z = f;
        this.f16833t = m12579c(f, -50);
        int m12579c = m12579c(f, 4);
        int m12579c2 = m12579c(f, 26);
        int m12579c3 = m12579c(f, 4);
        int m12579c4 = m12579c(f, 12);
        int m12579c5 = m12579c(f, 0);
        int m12579c6 = m12579c(f, 16);
        if (attributeSet2 != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, C4517p0.f17267d, i, i2);
            try {
                Drawable drawable = obtainStyledAttributes.getDrawable(C4517p0.f17289o);
                this.f16824k = drawable;
                if (drawable != null) {
                    m12565q(drawable);
                    m12579c2 = Math.max(drawable.getMinimumHeight(), m12579c2);
                }
                this.f16825l = obtainStyledAttributes.getDimensionPixelSize(C4517p0.f17275h, m12579c);
                this.f16826m = obtainStyledAttributes.getDimensionPixelSize(C4517p0.f17293q, m12579c2);
                this.f16827n = obtainStyledAttributes.getInt(C4517p0.f17273g, 0);
                this.f16828o = obtainStyledAttributes.getDimensionPixelSize(C4517p0.f17271f, m12579c3);
                this.f16829p = obtainStyledAttributes.getDimensionPixelSize(C4517p0.f17291p, m12579c4);
                this.f16830q = obtainStyledAttributes.getDimensionPixelSize(C4517p0.f17285m, m12579c5);
                this.f16831r = obtainStyledAttributes.getDimensionPixelSize(C4517p0.f17287n, m12579c6);
                int i4 = obtainStyledAttributes.getInt(C4517p0.f17281k, -1);
                int i5 = obtainStyledAttributes.getInt(C4517p0.f17283l, -1);
                int i6 = obtainStyledAttributes.getInt(C4517p0.f17277i, -855638017);
                int i7 = obtainStyledAttributes.getInt(C4517p0.f17295r, 872415231);
                int i8 = obtainStyledAttributes.getInt(C4517p0.f17269e, -1291845888);
                int i9 = obtainStyledAttributes.getInt(C4517p0.f17279j, 872414976);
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
            this.f16825l = m12579c;
            this.f16826m = m12579c2;
            this.f16827n = 0;
            this.f16828o = m12579c3;
            this.f16829p = m12579c4;
            this.f16830q = m12579c5;
            this.f16831r = m12579c6;
            paint.setColor(-1);
            paint6.setColor(-1);
            paint2.setColor(-855638017);
            paint3.setColor(872415231);
            paint4.setColor(-1291845888);
            paint5.setColor(872414976);
            this.f16824k = null;
        }
        StringBuilder sb = new StringBuilder();
        this.f16834u = sb;
        this.f16835v = new Formatter(sb, Locale.getDefault());
        this.f16836w = new Runnable() { // from class: com.google.android.exoplayer2.ui.b
            @Override // java.lang.Runnable
            public final void run() {
                DefaultTimeBar.this.m12572j();
            }
        };
        Drawable drawable2 = this.f16824k;
        if (drawable2 != null) {
            max = drawable2.getMinimumWidth();
            i3 = 1;
        } else {
            i3 = 1;
            max = Math.max(this.f16830q, Math.max(this.f16829p, this.f16831r));
        }
        this.f16832s = (max + i3) / 2;
        this.f16804H = 1.0f;
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f16803G = valueAnimator;
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.exoplayer2.ui.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                DefaultTimeBar.this.m12570l(valueAnimator2);
            }
        });
        this.f16808L = -9223372036854775807L;
        this.f16800B = -9223372036854775807L;
        this.f16799A = 20;
        setFocusable(true);
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    /* renamed from: c */
    private static int m12579c(float f, int i) {
        return (int) ((i * f) + 0.5f);
    }

    /* renamed from: d */
    private void m12578d(Canvas canvas) {
        if (this.f16808L <= 0) {
            return;
        }
        Rect rect = this.f16817d;
        int m18378q = C2500p0.m18378q(rect.right, rect.left, this.f16815b.right);
        int centerY = this.f16817d.centerY();
        Drawable drawable = this.f16824k;
        if (drawable == null) {
            canvas.drawCircle(m18378q, centerY, (int) ((((this.f16806J || isFocused()) ? this.f16831r : isEnabled() ? this.f16829p : this.f16830q) * this.f16804H) / 2.0f), this.f16823j);
            return;
        }
        int intrinsicWidth = ((int) (drawable.getIntrinsicWidth() * this.f16804H)) / 2;
        int intrinsicHeight = ((int) (this.f16824k.getIntrinsicHeight() * this.f16804H)) / 2;
        this.f16824k.setBounds(m18378q - intrinsicWidth, centerY - intrinsicHeight, m18378q + intrinsicWidth, centerY + intrinsicHeight);
        this.f16824k.draw(canvas);
    }

    /* renamed from: e */
    private void m12577e(Canvas canvas) {
        int height = this.f16815b.height();
        int centerY = this.f16815b.centerY() - (height / 2);
        int i = height + centerY;
        if (this.f16808L <= 0) {
            Rect rect = this.f16815b;
            canvas.drawRect(rect.left, centerY, rect.right, i, this.f16820g);
            return;
        }
        Rect rect2 = this.f16816c;
        int i2 = rect2.left;
        int i3 = rect2.right;
        int max = Math.max(Math.max(this.f16815b.left, i3), this.f16817d.right);
        int i4 = this.f16815b.right;
        if (max < i4) {
            canvas.drawRect(max, centerY, i4, i, this.f16820g);
        }
        int max2 = Math.max(i2, this.f16817d.right);
        if (i3 > max2) {
            canvas.drawRect(max2, centerY, i3, i, this.f16819f);
        }
        if (this.f16817d.width() > 0) {
            Rect rect3 = this.f16817d;
            canvas.drawRect(rect3.left, centerY, rect3.right, i, this.f16818e);
        }
        if (this.f16811O == 0) {
            return;
        }
        long[] jArr = (long[]) C2469f.m18567e(this.f16812P);
        boolean[] zArr = (boolean[]) C2469f.m18567e(this.f16813Q);
        int i5 = this.f16828o / 2;
        for (int i6 = 0; i6 < this.f16811O; i6++) {
            long m18376r = C2500p0.m18376r(jArr[i6], 0L, this.f16808L);
            Rect rect4 = this.f16815b;
            int min = rect4.left + Math.min(rect4.width() - this.f16828o, Math.max(0, ((int) ((this.f16815b.width() * m18376r) / this.f16808L)) - i5));
            canvas.drawRect(min, centerY, min + this.f16828o, i, zArr[i6] ? this.f16822i : this.f16821h);
        }
    }

    private long getPositionIncrement() {
        long j = this.f16800B;
        if (j == -9223372036854775807L) {
            long j2 = this.f16808L;
            if (j2 != -9223372036854775807L) {
                return j2 / this.f16799A;
            }
            return 0L;
        }
        return j;
    }

    private String getProgressText() {
        return C2500p0.m18403d0(this.f16834u, this.f16835v, this.f16809M);
    }

    private long getScrubberPosition() {
        if (this.f16815b.width() <= 0 || this.f16808L == -9223372036854775807L) {
            return 0L;
        }
        return (this.f16817d.width() * this.f16808L) / this.f16815b.width();
    }

    /* renamed from: h */
    private boolean m12574h(float f, float f2) {
        return this.f16814a.contains((int) f, (int) f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public /* synthetic */ void m12572j() {
        m12559w(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public /* synthetic */ void m12570l(ValueAnimator valueAnimator) {
        this.f16804H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        invalidate(this.f16814a);
    }

    /* renamed from: m */
    private void m12569m(float f) {
        Rect rect = this.f16817d;
        Rect rect2 = this.f16815b;
        rect.right = C2500p0.m18378q((int) f, rect2.left, rect2.right);
    }

    /* renamed from: n */
    private static int m12568n(float f, int i) {
        return (int) (i / f);
    }

    /* renamed from: o */
    private Point m12567o(MotionEvent motionEvent) {
        this.f16838y.set((int) motionEvent.getX(), (int) motionEvent.getY());
        return this.f16838y;
    }

    /* renamed from: p */
    private boolean m12566p(long j) {
        long j2 = this.f16808L;
        if (j2 <= 0) {
            return false;
        }
        long j3 = this.f16806J ? this.f16807K : this.f16809M;
        long m18376r = C2500p0.m18376r(j3 + j, 0L, j2);
        if (m18376r == j3) {
            return false;
        }
        if (!this.f16806J) {
            m12560v(m18376r);
        } else {
            m12556z(m18376r);
        }
        m12558x();
        return true;
    }

    /* renamed from: q */
    private boolean m12565q(Drawable drawable) {
        return C2500p0.f10500a >= 23 && m12564r(drawable, getLayoutDirection());
    }

    /* renamed from: r */
    private static boolean m12564r(Drawable drawable, int i) {
        return C2500p0.f10500a >= 23 && drawable.setLayoutDirection(i);
    }

    /* renamed from: s */
    private void m12563s(int i, int i2) {
        Rect rect = this.f16802D;
        if (rect != null && rect.width() == i && this.f16802D.height() == i2) {
            return;
        }
        Rect rect2 = new Rect(0, 0, i, i2);
        this.f16802D = rect2;
        setSystemGestureExclusionRects(Collections.singletonList(rect2));
    }

    /* renamed from: v */
    private void m12560v(long j) {
        this.f16807K = j;
        this.f16806J = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator<AbstractC4552u0.AbstractC4553a> it = this.f16837x.iterator();
        while (it.hasNext()) {
            it.next().mo12161c(this, j);
        }
    }

    /* renamed from: w */
    private void m12559w(boolean z) {
        removeCallbacks(this.f16836w);
        this.f16806J = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator<AbstractC4552u0.AbstractC4553a> it = this.f16837x.iterator();
        while (it.hasNext()) {
            it.next().mo12162b(this, this.f16807K, z);
        }
    }

    /* renamed from: x */
    private void m12558x() {
        this.f16816c.set(this.f16815b);
        this.f16817d.set(this.f16815b);
        long j = this.f16806J ? this.f16807K : this.f16809M;
        if (this.f16808L > 0) {
            int width = (int) ((this.f16815b.width() * this.f16810N) / this.f16808L);
            Rect rect = this.f16816c;
            Rect rect2 = this.f16815b;
            rect.right = Math.min(rect2.left + width, rect2.right);
            int width2 = (int) ((this.f16815b.width() * j) / this.f16808L);
            Rect rect3 = this.f16817d;
            Rect rect4 = this.f16815b;
            rect3.right = Math.min(rect4.left + width2, rect4.right);
        } else {
            Rect rect5 = this.f16816c;
            int i = this.f16815b.left;
            rect5.right = i;
            this.f16817d.right = i;
        }
        invalidate(this.f16814a);
    }

    /* renamed from: y */
    private void m12557y() {
        Drawable drawable = this.f16824k;
        if (drawable == null || !drawable.isStateful() || !this.f16824k.setState(getDrawableState())) {
            return;
        }
        invalidate();
    }

    /* renamed from: z */
    private void m12556z(long j) {
        if (this.f16807K == j) {
            return;
        }
        this.f16807K = j;
        Iterator<AbstractC4552u0.AbstractC4553a> it = this.f16837x.iterator();
        while (it.hasNext()) {
            it.next().mo12163a(this, j);
        }
    }

    @Override // com.google.android.exoplayer2.p327ui.AbstractC4552u0
    /* renamed from: a */
    public void mo12165a(long[] jArr, boolean[] zArr, int i) {
        C2469f.m18571a(i == 0 || !(jArr == null || zArr == null));
        this.f16811O = i;
        this.f16812P = jArr;
        this.f16813Q = zArr;
        m12558x();
    }

    @Override // com.google.android.exoplayer2.p327ui.AbstractC4552u0
    /* renamed from: b */
    public void mo12164b(AbstractC4552u0.AbstractC4553a abstractC4553a) {
        C2469f.m18567e(abstractC4553a);
        this.f16837x.add(abstractC4553a);
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        m12557y();
    }

    /* renamed from: f */
    public void m12576f(long j) {
        if (this.f16803G.isStarted()) {
            this.f16803G.cancel();
        }
        this.f16803G.setFloatValues(this.f16804H, 0.0f);
        this.f16803G.setDuration(j);
        this.f16803G.start();
    }

    /* renamed from: g */
    public void m12575g(boolean z) {
        if (this.f16803G.isStarted()) {
            this.f16803G.cancel();
        }
        this.f16805I = z;
        this.f16804H = 0.0f;
        invalidate(this.f16814a);
    }

    @Override // com.google.android.exoplayer2.p327ui.AbstractC4552u0
    public long getPreferredUpdateDelay() {
        int m12568n = m12568n(this.f16839z, this.f16815b.width());
        if (m12568n != 0) {
            long j = this.f16808L;
            if (j != 0 && j != -9223372036854775807L) {
                return j / m12568n;
            }
        }
        return Long.MAX_VALUE;
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f16824k;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        m12577e(canvas);
        m12578d(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (!this.f16806J || z) {
            return;
        }
        m12559w(false);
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
        if (this.f16808L <= 0) {
            return;
        }
        if (C2500p0.f10500a >= 21) {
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
                        if (m12566p(positionIncrement)) {
                            removeCallbacks(this.f16836w);
                            postDelayed(this.f16836w, 1000L);
                            return true;
                        }
                        break;
                    case 22:
                        if (m12566p(positionIncrement)) {
                        }
                        break;
                }
            }
            if (this.f16806J) {
                m12559w(false);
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
        int i9 = this.f16805I ? 0 : this.f16832s;
        if (this.f16827n == 1) {
            i5 = (i8 - getPaddingBottom()) - this.f16826m;
            int i10 = this.f16825l;
            i6 = ((i8 - getPaddingBottom()) - i10) - Math.max(i9 - (i10 / 2), 0);
        } else {
            i5 = (i8 - this.f16826m) / 2;
            i6 = (i8 - this.f16825l) / 2;
        }
        this.f16814a.set(paddingLeft, i5, paddingRight, this.f16826m + i5);
        Rect rect = this.f16815b;
        Rect rect2 = this.f16814a;
        rect.set(rect2.left + i9, i6, rect2.right - i9, this.f16825l + i6);
        if (C2500p0.f10500a >= 29) {
            m12563s(i7, i8);
        }
        m12558x();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == 0) {
            size = this.f16826m;
        } else if (mode != 1073741824) {
            size = Math.min(this.f16826m, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        m12557y();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        Drawable drawable = this.f16824k;
        if (drawable == null || !m12564r(drawable, i)) {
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
        if (isEnabled() && this.f16808L > 0) {
            Point m12567o = m12567o(motionEvent);
            int i = m12567o.x;
            int i2 = m12567o.y;
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action == 2) {
                        if (this.f16806J) {
                            if (i2 < this.f16833t) {
                                int i3 = this.f16801C;
                                f = i3 + ((i - i3) / 3);
                            } else {
                                this.f16801C = i;
                                f = i;
                            }
                            m12569m(f);
                            m12556z(getScrubberPosition());
                            m12558x();
                            invalidate();
                            return true;
                        }
                    }
                }
                if (this.f16806J) {
                    if (motionEvent.getAction() == 3) {
                        z = true;
                    }
                    m12559w(z);
                    return true;
                }
            } else {
                float f2 = i;
                if (m12574h(f2, i2)) {
                    m12569m(f2);
                    m12560v(getScrubberPosition());
                    m12558x();
                    invalidate();
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001f, code lost:
        if (m12566p(-getPositionIncrement()) != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0021, code lost:
        m12559w(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
        sendAccessibilityEvent(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0031, code lost:
        if (m12566p(getPositionIncrement()) != false) goto L12;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean performAccessibilityAction(int i, Bundle bundle) {
        if (super.performAccessibilityAction(i, bundle)) {
            return true;
        }
        if (this.f16808L <= 0) {
            return false;
        }
        if (i != 8192) {
            if (i != 4096) {
                return false;
            }
        }
    }

    public void setAdMarkerColor(int i) {
        this.f16821h.setColor(i);
        invalidate(this.f16814a);
    }

    public void setBufferedColor(int i) {
        this.f16819f.setColor(i);
        invalidate(this.f16814a);
    }

    @Override // com.google.android.exoplayer2.p327ui.AbstractC4552u0
    public void setBufferedPosition(long j) {
        this.f16810N = j;
        m12558x();
    }

    @Override // com.google.android.exoplayer2.p327ui.AbstractC4552u0
    public void setDuration(long j) {
        this.f16808L = j;
        if (this.f16806J && j == -9223372036854775807L) {
            m12559w(true);
        }
        m12558x();
    }

    @Override // android.view.View, com.google.android.exoplayer2.p327ui.AbstractC4552u0
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (!this.f16806J || z) {
            return;
        }
        m12559w(true);
    }

    public void setKeyCountIncrement(int i) {
        C2469f.m18571a(i > 0);
        this.f16799A = i;
        this.f16800B = -9223372036854775807L;
    }

    public void setKeyTimeIncrement(long j) {
        C2469f.m18571a(j > 0);
        this.f16799A = -1;
        this.f16800B = j;
    }

    public void setPlayedAdMarkerColor(int i) {
        this.f16822i.setColor(i);
        invalidate(this.f16814a);
    }

    public void setPlayedColor(int i) {
        this.f16818e.setColor(i);
        invalidate(this.f16814a);
    }

    @Override // com.google.android.exoplayer2.p327ui.AbstractC4552u0
    public void setPosition(long j) {
        this.f16809M = j;
        setContentDescription(getProgressText());
        m12558x();
    }

    public void setScrubberColor(int i) {
        this.f16823j.setColor(i);
        invalidate(this.f16814a);
    }

    public void setUnplayedColor(int i) {
        this.f16820g.setColor(i);
        invalidate(this.f16814a);
    }

    /* renamed from: t */
    public void m12562t() {
        if (this.f16803G.isStarted()) {
            this.f16803G.cancel();
        }
        this.f16805I = false;
        this.f16804H = 1.0f;
        invalidate(this.f16814a);
    }

    /* renamed from: u */
    public void m12561u(long j) {
        if (this.f16803G.isStarted()) {
            this.f16803G.cancel();
        }
        this.f16805I = false;
        this.f16803G.setFloatValues(this.f16804H, 1.0f);
        this.f16803G.setDuration(j);
        this.f16803G.start();
    }
}
