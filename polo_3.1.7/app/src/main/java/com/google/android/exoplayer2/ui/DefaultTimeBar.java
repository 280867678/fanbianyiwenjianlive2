package com.google.android.exoplayer2.ui;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.annotation.ColorInt;
import android.support.annotation.Nullable;
import android.support.v4.view.ViewCompat;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.exoplayer2.ui.DefaultTimeBar;
import e.j.a.a.u0.f;
import e.j.a.a.w0.e;
import e.j.a.a.w0.i0;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes.dex */
public class DefaultTimeBar extends View implements f {
    public int A;
    public long B;
    public int C;
    public boolean D;
    public long E;
    public long F;
    public long G;
    public long H;
    public int I;
    @Nullable
    public long[] J;
    @Nullable
    public boolean[] K;
    @Nullable
    public final Drawable l;
    public final int m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;
    public final int t;
    public final StringBuilder u;
    public final Formatter v;
    public final Runnable w;

    /* renamed from: b  reason: collision with root package name */
    public final Rect f2577b = new Rect();

    /* renamed from: c  reason: collision with root package name */
    public final Rect f2578c = new Rect();

    /* renamed from: d  reason: collision with root package name */
    public final Rect f2579d = new Rect();

    /* renamed from: e  reason: collision with root package name */
    public final Rect f2580e = new Rect();

    /* renamed from: f  reason: collision with root package name */
    public final Paint f2581f = new Paint();

    /* renamed from: g  reason: collision with root package name */
    public final Paint f2582g = new Paint();

    /* renamed from: h  reason: collision with root package name */
    public final Paint f2583h = new Paint();

    /* renamed from: i  reason: collision with root package name */
    public final Paint f2584i = new Paint();
    public final Paint j = new Paint();
    public final Paint k = new Paint();
    public final CopyOnWriteArraySet<f.a> x = new CopyOnWriteArraySet<>();
    public final int[] y = new int[2];
    public final Point z = new Point();

    public DefaultTimeBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.k.setAntiAlias(true);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.t = a(displayMetrics, -50);
        int a2 = a(displayMetrics, 4);
        int a3 = a(displayMetrics, 26);
        int a4 = a(displayMetrics, 4);
        int a5 = a(displayMetrics, 12);
        int a6 = a(displayMetrics, 0);
        int a7 = a(displayMetrics, 16);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.DefaultTimeBar, 0, 0);
            try {
                this.l = obtainStyledAttributes.getDrawable(R$styleable.DefaultTimeBar_scrubber_drawable);
                if (this.l != null) {
                    a(this.l);
                    a3 = Math.max(this.l.getMinimumHeight(), a3);
                }
                this.m = obtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_bar_height, a2);
                this.n = obtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_touch_target_height, a3);
                this.o = obtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_ad_marker_width, a4);
                this.p = obtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_scrubber_enabled_size, a5);
                this.q = obtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_scrubber_disabled_size, a6);
                this.r = obtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_scrubber_dragged_size, a7);
                int i2 = obtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_played_color, -1);
                int i3 = obtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_scrubber_color, c(i2));
                int i4 = obtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_buffered_color, a(i2));
                int i5 = obtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_unplayed_color, d(i2));
                int i6 = obtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_ad_marker_color, -1291845888);
                int i7 = obtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_played_ad_marker_color, b(i6));
                this.f2581f.setColor(i2);
                this.k.setColor(i3);
                this.f2582g.setColor(i4);
                this.f2583h.setColor(i5);
                this.f2584i.setColor(i6);
                this.j.setColor(i7);
            } finally {
                obtainStyledAttributes.recycle();
            }
        } else {
            this.m = a2;
            this.n = a3;
            this.o = a4;
            this.p = a5;
            this.q = a6;
            this.r = a7;
            this.f2581f.setColor(-1);
            this.k.setColor(c(-1));
            this.f2582g.setColor(a(-1));
            this.f2583h.setColor(d(-1));
            this.f2584i.setColor(-1291845888);
            this.l = null;
        }
        this.u = new StringBuilder();
        this.v = new Formatter(this.u, Locale.getDefault());
        this.w = new Runnable() { // from class: e.j.a.a.u0.b
            @Override // java.lang.Runnable
            public final void run() {
                DefaultTimeBar.this.a();
            }
        };
        Drawable drawable = this.l;
        if (drawable != null) {
            this.s = (drawable.getMinimumWidth() + 1) / 2;
        } else {
            this.s = (Math.max(this.q, Math.max(this.p, this.r)) + 1) / 2;
        }
        this.F = -9223372036854775807L;
        this.B = -9223372036854775807L;
        this.A = 20;
        setFocusable(true);
        if (i0.f10860a >= 16) {
            b();
        }
    }

    public static int a(int i2) {
        return (i2 & ViewCompat.MEASURED_SIZE_MASK) | (-872415232);
    }

    public static int b(int i2) {
        return (i2 & ViewCompat.MEASURED_SIZE_MASK) | 855638016;
    }

    public static int c(int i2) {
        return i2 | (-16777216);
    }

    public static int d(int i2) {
        return (i2 & ViewCompat.MEASURED_SIZE_MASK) | 855638016;
    }

    private long getPositionIncrement() {
        long j = this.B;
        if (j != -9223372036854775807L) {
            return j;
        }
        long j2 = this.F;
        if (j2 == -9223372036854775807L) {
            return 0L;
        }
        return j2 / this.A;
    }

    private String getProgressText() {
        return i0.a(this.u, this.v, this.G);
    }

    private long getScrubberPosition() {
        if (this.f2578c.width() <= 0 || this.F == -9223372036854775807L) {
            return 0L;
        }
        return (this.f2580e.width() * this.F) / this.f2578c.width();
    }

    public /* synthetic */ void a() {
        a(false);
    }

    @Override // e.j.a.a.u0.f
    public void addListener(f.a aVar) {
        this.x.add(aVar);
    }

    @TargetApi(16)
    public final void b() {
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    public final void c() {
        this.D = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator<f.a> it = this.x.iterator();
        while (it.hasNext()) {
            it.next().b(this, getScrubberPosition());
        }
    }

    public final void d() {
        this.f2579d.set(this.f2578c);
        this.f2580e.set(this.f2578c);
        long j = this.D ? this.E : this.G;
        if (this.F > 0) {
            int width = (int) ((this.f2578c.width() * this.H) / this.F);
            Rect rect = this.f2579d;
            Rect rect2 = this.f2578c;
            rect.right = Math.min(rect2.left + width, rect2.right);
            int width2 = (int) ((this.f2578c.width() * j) / this.F);
            Rect rect3 = this.f2580e;
            Rect rect4 = this.f2578c;
            rect3.right = Math.min(rect4.left + width2, rect4.right);
        } else {
            Rect rect5 = this.f2579d;
            int i2 = this.f2578c.left;
            rect5.right = i2;
            this.f2580e.right = i2;
        }
        invalidate(this.f2577b);
    }

    @Override // android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        e();
    }

    public final void e() {
        Drawable drawable = this.l;
        if (drawable != null && drawable.isStateful() && this.l.setState(getDrawableState())) {
            invalidate();
        }
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.l;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        b(canvas);
        a(canvas);
        canvas.restore();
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
    @TargetApi(21)
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.SeekBar");
        accessibilityNodeInfo.setContentDescription(getProgressText());
        if (this.F > 0) {
            int i2 = i0.f10860a;
            if (i2 >= 21) {
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
            } else if (i2 >= 16) {
                accessibilityNodeInfo.addAction(4096);
                accessibilityNodeInfo.addAction(8192);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onKeyDown(int r5, android.view.KeyEvent r6) {
        /*
            r4 = this;
            boolean r0 = r4.isEnabled()
            if (r0 == 0) goto L_0x0036
            long r0 = r4.getPositionIncrement()
            r2 = 66
            r3 = 1
            if (r5 == r2) goto L_0x0027
            switch(r5) {
                case 21: goto L_0x0013;
                case 22: goto L_0x0014;
                case 23: goto L_0x0027;
                default: goto L_0x0012;
            }
        L_0x0012:
            goto L_0x0036
        L_0x0013:
            long r0 = -r0
        L_0x0014:
            boolean r0 = r4.a(r0)
            if (r0 == 0) goto L_0x0036
            java.lang.Runnable r5 = r4.w
            r4.removeCallbacks(r5)
            java.lang.Runnable r5 = r4.w
            r0 = 1000(0x3e8, double:4.94E-321)
            r4.postDelayed(r5, r0)
            return r3
        L_0x0027:
            boolean r0 = r4.D
            if (r0 == 0) goto L_0x0036
            java.lang.Runnable r5 = r4.w
            r4.removeCallbacks(r5)
            java.lang.Runnable r5 = r4.w
            r5.run()
            return r3
        L_0x0036:
            boolean r5 = super.onKeyDown(r5, r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.DefaultTimeBar.onKeyDown(int, android.view.KeyEvent):boolean");
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int i6 = ((i5 - i3) - this.n) / 2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = (i4 - i2) - getPaddingRight();
        int i7 = this.n;
        int i8 = ((i7 - this.m) / 2) + i6;
        this.f2577b.set(paddingLeft, i6, paddingRight, i7 + i6);
        Rect rect = this.f2578c;
        Rect rect2 = this.f2577b;
        int i9 = rect2.left;
        int i10 = this.s;
        rect.set(i9 + i10, i8, rect2.right - i10, this.m + i8);
        d();
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        if (mode == 0) {
            size = this.n;
        } else if (mode != 1073741824) {
            size = Math.min(this.n, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i2), size);
        e();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i2) {
        Drawable drawable = this.l;
        if (drawable != null && a(drawable, i2)) {
            invalidate();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0026, code lost:
        if (r3 != 3) goto L_0x0090;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            boolean r0 = r7.isEnabled()
            r1 = 0
            if (r0 == 0) goto L_0x0090
            long r2 = r7.F
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 > 0) goto L_0x0011
            goto L_0x0090
        L_0x0011:
            android.graphics.Point r0 = r7.a(r8)
            int r2 = r0.x
            int r0 = r0.y
            int r3 = r8.getAction()
            r4 = 1
            if (r3 == 0) goto L_0x0075
            r5 = 3
            if (r3 == r4) goto L_0x0066
            r6 = 2
            if (r3 == r6) goto L_0x0029
            if (r3 == r5) goto L_0x0066
            goto L_0x0090
        L_0x0029:
            boolean r8 = r7.D
            if (r8 == 0) goto L_0x0090
            int r8 = r7.t
            if (r0 >= r8) goto L_0x003b
            int r8 = r7.C
            int r2 = r2 - r8
            int r2 = r2 / r5
            int r8 = r8 + r2
            float r8 = (float) r8
            r7.a(r8)
            goto L_0x0041
        L_0x003b:
            r7.C = r2
            float r8 = (float) r2
            r7.a(r8)
        L_0x0041:
            long r0 = r7.getScrubberPosition()
            r7.E = r0
            java.util.concurrent.CopyOnWriteArraySet<e.j.a.a.u0.f$a> r8 = r7.x
            java.util.Iterator r8 = r8.iterator()
        L_0x004d:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L_0x005f
            java.lang.Object r0 = r8.next()
            e.j.a.a.u0.f$a r0 = (e.j.a.a.u0.f.a) r0
            long r1 = r7.E
            r0.a(r7, r1)
            goto L_0x004d
        L_0x005f:
            r7.d()
            r7.invalidate()
            return r4
        L_0x0066:
            boolean r0 = r7.D
            if (r0 == 0) goto L_0x0090
            int r8 = r8.getAction()
            if (r8 != r5) goto L_0x0071
            r1 = 1
        L_0x0071:
            r7.a(r1)
            return r4
        L_0x0075:
            float r8 = (float) r2
            float r0 = (float) r0
            boolean r0 = r7.a(r8, r0)
            if (r0 == 0) goto L_0x0090
            r7.a(r8)
            r7.c()
            long r0 = r7.getScrubberPosition()
            r7.E = r0
            r7.d()
            r7.invalidate()
            return r4
        L_0x0090:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.DefaultTimeBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    @TargetApi(16)
    public boolean performAccessibilityAction(int i2, @Nullable Bundle bundle) {
        if (super.performAccessibilityAction(i2, bundle)) {
            return true;
        }
        if (this.F <= 0) {
            return false;
        }
        if (i2 == 8192) {
            if (a(-getPositionIncrement())) {
                a(false);
            }
        } else if (i2 != 4096) {
            return false;
        } else {
            if (a(getPositionIncrement())) {
                a(false);
            }
        }
        sendAccessibilityEvent(4);
        return true;
    }

    @Override // e.j.a.a.u0.f
    public void removeListener(f.a aVar) {
        this.x.remove(aVar);
    }

    @Override // e.j.a.a.u0.f
    public void setAdGroupTimesMs(@Nullable long[] jArr, @Nullable boolean[] zArr, int i2) {
        e.a(i2 == 0 || !(jArr == null || zArr == null));
        this.I = i2;
        this.J = jArr;
        this.K = zArr;
        d();
    }

    public void setAdMarkerColor(@ColorInt int i2) {
        this.f2584i.setColor(i2);
        invalidate(this.f2577b);
    }

    public void setBufferedColor(@ColorInt int i2) {
        this.f2582g.setColor(i2);
        invalidate(this.f2577b);
    }

    @Override // e.j.a.a.u0.f
    public void setBufferedPosition(long j) {
        this.H = j;
        d();
    }

    @Override // e.j.a.a.u0.f
    public void setDuration(long j) {
        this.F = j;
        if (this.D && j == -9223372036854775807L) {
            a(true);
        }
        d();
    }

    @Override // android.view.View, e.j.a.a.u0.f
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (this.D && !z) {
            a(true);
        }
    }

    public void setKeyCountIncrement(int i2) {
        e.a(i2 > 0);
        this.A = i2;
        this.B = -9223372036854775807L;
    }

    public void setKeyTimeIncrement(long j) {
        e.a(j > 0);
        this.A = -1;
        this.B = j;
    }

    public void setPlayedAdMarkerColor(@ColorInt int i2) {
        this.j.setColor(i2);
        invalidate(this.f2577b);
    }

    public void setPlayedColor(@ColorInt int i2) {
        this.f2581f.setColor(i2);
        invalidate(this.f2577b);
    }

    @Override // e.j.a.a.u0.f
    public void setPosition(long j) {
        this.G = j;
        setContentDescription(getProgressText());
        d();
    }

    public void setScrubberColor(@ColorInt int i2) {
        this.k.setColor(i2);
        invalidate(this.f2577b);
    }

    public void setUnplayedColor(@ColorInt int i2) {
        this.f2583h.setColor(i2);
        invalidate(this.f2577b);
    }

    public final void a(boolean z) {
        this.D = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator<f.a> it = this.x.iterator();
        while (it.hasNext()) {
            it.next().a(this, getScrubberPosition(), z);
        }
    }

    public final void b(Canvas canvas) {
        int height = this.f2578c.height();
        int centerY = this.f2578c.centerY() - (height / 2);
        int i2 = height + centerY;
        if (this.F <= 0) {
            Rect rect = this.f2578c;
            canvas.drawRect(rect.left, centerY, rect.right, i2, this.f2583h);
            return;
        }
        Rect rect2 = this.f2579d;
        int i3 = rect2.left;
        int i4 = rect2.right;
        int max = Math.max(Math.max(this.f2578c.left, i4), this.f2580e.right);
        int i5 = this.f2578c.right;
        if (max < i5) {
            canvas.drawRect(max, centerY, i5, i2, this.f2583h);
        }
        int max2 = Math.max(i3, this.f2580e.right);
        if (i4 > max2) {
            canvas.drawRect(max2, centerY, i4, i2, this.f2582g);
        }
        if (this.f2580e.width() > 0) {
            Rect rect3 = this.f2580e;
            canvas.drawRect(rect3.left, centerY, rect3.right, i2, this.f2581f);
        }
        if (this.I != 0) {
            long[] jArr = this.J;
            e.a(jArr);
            long[] jArr2 = jArr;
            boolean[] zArr = this.K;
            e.a(zArr);
            boolean[] zArr2 = zArr;
            int i6 = this.o / 2;
            for (int i7 = 0; i7 < this.I; i7++) {
                long b2 = i0.b(jArr2[i7], 0L, this.F);
                Rect rect4 = this.f2578c;
                int min = rect4.left + Math.min(rect4.width() - this.o, Math.max(0, ((int) ((this.f2578c.width() * b2) / this.F)) - i6));
                canvas.drawRect(min, centerY, min + this.o, i2, zArr2[i7] ? this.j : this.f2584i);
            }
        }
    }

    public final void a(float f2) {
        Rect rect = this.f2580e;
        Rect rect2 = this.f2578c;
        rect.right = i0.a((int) f2, rect2.left, rect2.right);
    }

    public final Point a(MotionEvent motionEvent) {
        getLocationOnScreen(this.y);
        this.z.set(((int) motionEvent.getRawX()) - this.y[0], ((int) motionEvent.getRawY()) - this.y[1]);
        return this.z;
    }

    public final boolean a(float f2, float f3) {
        return this.f2577b.contains((int) f2, (int) f3);
    }

    public final void a(Canvas canvas) {
        int i2;
        if (this.F > 0) {
            Rect rect = this.f2580e;
            int a2 = i0.a(rect.right, rect.left, this.f2578c.right);
            int centerY = this.f2580e.centerY();
            Drawable drawable = this.l;
            if (drawable == null) {
                if (this.D || isFocused()) {
                    i2 = this.r;
                } else {
                    i2 = isEnabled() ? this.p : this.q;
                }
                canvas.drawCircle(a2, centerY, i2 / 2, this.k);
                return;
            }
            int intrinsicWidth = drawable.getIntrinsicWidth() / 2;
            int intrinsicHeight = this.l.getIntrinsicHeight() / 2;
            this.l.setBounds(a2 - intrinsicWidth, centerY - intrinsicHeight, a2 + intrinsicWidth, centerY + intrinsicHeight);
            this.l.draw(canvas);
        }
    }

    public final boolean a(long j) {
        if (this.F <= 0) {
            return false;
        }
        long scrubberPosition = getScrubberPosition();
        this.E = i0.b(scrubberPosition + j, 0L, this.F);
        if (this.E == scrubberPosition) {
            return false;
        }
        if (!this.D) {
            c();
        }
        Iterator<f.a> it = this.x.iterator();
        while (it.hasNext()) {
            it.next().a(this, this.E);
        }
        d();
        return true;
    }

    public final boolean a(Drawable drawable) {
        return i0.f10860a >= 23 && a(drawable, getLayoutDirection());
    }

    public static boolean a(Drawable drawable, int i2) {
        return i0.f10860a >= 23 && drawable.setLayoutDirection(i2);
    }

    public static int a(DisplayMetrics displayMetrics, int i2) {
        return (int) ((i2 * displayMetrics.density) + 0.5f);
    }
}
