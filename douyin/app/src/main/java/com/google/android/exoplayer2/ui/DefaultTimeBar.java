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
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ui.f;
import com.google.android.exoplayer2.util.b0;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes.dex */
public class DefaultTimeBar extends View implements f {
    public static final int Y0 = 4;
    public static final int Z0 = 26;
    public static final int a1 = 4;
    public static final int b1 = 12;
    public static final int c1 = 0;
    public static final int d1 = 16;
    public static final int e1 = -1;
    public static final int f1 = -1291845888;
    private static final int g1 = -50;
    private static final int h1 = 3;
    private static final long i1 = 1000;
    private static final int j1 = 20;
    private static final String k1 = "android.widget.SeekBar";
    private final int A0;
    private final int B0;
    private final int C0;
    private final int D0;
    private final int E0;
    private final int F0;
    private final int G0;
    private final StringBuilder H0;
    private final Formatter I0;
    private final Runnable J0;
    private int N0;
    private long O0;
    private int P0;
    private boolean Q0;
    private long R0;
    private long S0;
    private long T0;
    private long U0;
    private int V0;
    @Nullable
    private long[] W0;
    @Nullable
    private boolean[] X0;
    @Nullable
    private final Drawable y0;
    private final int z0;
    private final Rect o0 = new Rect();
    private final Rect p0 = new Rect();
    private final Rect q0 = new Rect();
    private final Rect r0 = new Rect();
    private final Paint s0 = new Paint();
    private final Paint t0 = new Paint();
    private final Paint u0 = new Paint();
    private final Paint v0 = new Paint();
    private final Paint w0 = new Paint();
    private final Paint x0 = new Paint();
    private final CopyOnWriteArraySet<f.a> K0 = new CopyOnWriteArraySet<>();
    private final int[] L0 = new int[2];
    private final Point M0 = new Point();

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DefaultTimeBar.this.a(false);
        }
    }

    public DefaultTimeBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.x0.setAntiAlias(true);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.G0 = a(displayMetrics, (int) g1);
        int a2 = a(displayMetrics, 4);
        int a3 = a(displayMetrics, 26);
        int a4 = a(displayMetrics, 4);
        int a5 = a(displayMetrics, 12);
        int a6 = a(displayMetrics, 0);
        int a7 = a(displayMetrics, 16);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.DefaultTimeBar, 0, 0);
            try {
                this.y0 = obtainStyledAttributes.getDrawable(R.styleable.DefaultTimeBar_scrubber_drawable);
                if (this.y0 != null) {
                    a(this.y0);
                    a3 = Math.max(this.y0.getMinimumHeight(), a3);
                }
                this.z0 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.DefaultTimeBar_bar_height, a2);
                this.A0 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.DefaultTimeBar_touch_target_height, a3);
                this.B0 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.DefaultTimeBar_ad_marker_width, a4);
                this.C0 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.DefaultTimeBar_scrubber_enabled_size, a5);
                this.D0 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.DefaultTimeBar_scrubber_disabled_size, a6);
                this.E0 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.DefaultTimeBar_scrubber_dragged_size, a7);
                int i = obtainStyledAttributes.getInt(R.styleable.DefaultTimeBar_played_color, -1);
                int i2 = obtainStyledAttributes.getInt(R.styleable.DefaultTimeBar_scrubber_color, c(i));
                int i3 = obtainStyledAttributes.getInt(R.styleable.DefaultTimeBar_buffered_color, a(i));
                int i4 = obtainStyledAttributes.getInt(R.styleable.DefaultTimeBar_unplayed_color, d(i));
                int i5 = obtainStyledAttributes.getInt(R.styleable.DefaultTimeBar_ad_marker_color, f1);
                int i6 = obtainStyledAttributes.getInt(R.styleable.DefaultTimeBar_played_ad_marker_color, b(i5));
                this.s0.setColor(i);
                this.x0.setColor(i2);
                this.t0.setColor(i3);
                this.u0.setColor(i4);
                this.v0.setColor(i5);
                this.w0.setColor(i6);
            } finally {
                obtainStyledAttributes.recycle();
            }
        } else {
            this.z0 = a2;
            this.A0 = a3;
            this.B0 = a4;
            this.C0 = a5;
            this.D0 = a6;
            this.E0 = a7;
            this.s0.setColor(-1);
            this.x0.setColor(c(-1));
            this.t0.setColor(a(-1));
            this.u0.setColor(d(-1));
            this.v0.setColor(f1);
            this.y0 = null;
        }
        this.H0 = new StringBuilder();
        this.I0 = new Formatter(this.H0, Locale.getDefault());
        this.J0 = new a();
        Drawable drawable = this.y0;
        if (drawable != null) {
            this.F0 = (drawable.getMinimumWidth() + 1) / 2;
        } else {
            this.F0 = (Math.max(this.D0, Math.max(this.C0, this.E0)) + 1) / 2;
        }
        this.S0 = C.f4435b;
        this.O0 = C.f4435b;
        this.N0 = 20;
        setFocusable(true);
        if (b0.f5637a >= 16) {
            a();
        }
    }

    public static int a(int i) {
        return (i & ViewCompat.s) | (-872415232);
    }

    public static int b(int i) {
        return (i & ViewCompat.s) | 855638016;
    }

    public static int c(int i) {
        return i | ViewCompat.t;
    }

    private void c() {
        this.q0.set(this.p0);
        this.r0.set(this.p0);
        long j = this.Q0 ? this.R0 : this.T0;
        if (this.S0 > 0) {
            int width = (int) ((this.p0.width() * this.U0) / this.S0);
            Rect rect = this.q0;
            Rect rect2 = this.p0;
            rect.right = Math.min(rect2.left + width, rect2.right);
            int width2 = (int) ((this.p0.width() * j) / this.S0);
            Rect rect3 = this.r0;
            Rect rect4 = this.p0;
            rect3.right = Math.min(rect4.left + width2, rect4.right);
        } else {
            Rect rect5 = this.q0;
            int i = this.p0.left;
            rect5.right = i;
            this.r0.right = i;
        }
        invalidate(this.o0);
    }

    public static int d(int i) {
        return (i & ViewCompat.s) | 855638016;
    }

    private void d() {
        Drawable drawable = this.y0;
        if (drawable != null && drawable.isStateful() && this.y0.setState(getDrawableState())) {
            invalidate();
        }
    }

    private long getPositionIncrement() {
        long j = this.O0;
        if (j != C.f4435b) {
            return j;
        }
        long j2 = this.S0;
        if (j2 == C.f4435b) {
            return 0L;
        }
        return j2 / this.N0;
    }

    private String getProgressText() {
        return b0.a(this.H0, this.I0, this.T0);
    }

    private long getScrubberPosition() {
        if (this.p0.width() <= 0 || this.S0 == C.f4435b) {
            return 0L;
        }
        return (this.r0.width() * this.S0) / this.p0.width();
    }

    @Override // com.google.android.exoplayer2.ui.f
    public void b(f.a aVar) {
        this.K0.add(aVar);
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        d();
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.y0;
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
        accessibilityEvent.setClassName(k1);
    }

    @Override // android.view.View
    @TargetApi(21)
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(k1);
        accessibilityNodeInfo.setContentDescription(getProgressText());
        if (this.S0 > 0) {
            int i = b0.f5637a;
            if (i >= 21) {
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
            } else if (i >= 16) {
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
            java.lang.Runnable r5 = r4.J0
            r4.removeCallbacks(r5)
            java.lang.Runnable r5 = r4.J0
            r0 = 1000(0x3e8, double:4.94E-321)
            r4.postDelayed(r5, r0)
            return r3
        L_0x0027:
            boolean r0 = r4.Q0
            if (r0 == 0) goto L_0x0036
            java.lang.Runnable r5 = r4.J0
            r4.removeCallbacks(r5)
            java.lang.Runnable r5 = r4.J0
            r5.run()
            return r3
        L_0x0036:
            boolean r5 = super.onKeyDown(r5, r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.DefaultTimeBar.onKeyDown(int, android.view.KeyEvent):boolean");
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = ((i4 - i2) - this.A0) / 2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = (i3 - i) - getPaddingRight();
        int i6 = this.A0;
        int i7 = ((i6 - this.z0) / 2) + i5;
        this.o0.set(paddingLeft, i5, paddingRight, i6 + i5);
        Rect rect = this.p0;
        Rect rect2 = this.o0;
        int i8 = rect2.left;
        int i9 = this.F0;
        rect.set(i8 + i9, i7, rect2.right - i9, this.z0 + i7);
        c();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == 0) {
            size = this.A0;
        } else if (mode != 1073741824) {
            size = Math.min(this.A0, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        d();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        Drawable drawable = this.y0;
        if (drawable != null && a(drawable, i)) {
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
            long r2 = r7.S0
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
            boolean r8 = r7.Q0
            if (r8 == 0) goto L_0x0090
            int r8 = r7.G0
            if (r0 >= r8) goto L_0x003b
            int r8 = r7.P0
            int r2 = r2 - r8
            int r2 = r2 / r5
            int r8 = r8 + r2
            float r8 = (float) r8
            r7.a(r8)
            goto L_0x0041
        L_0x003b:
            r7.P0 = r2
            float r8 = (float) r2
            r7.a(r8)
        L_0x0041:
            long r0 = r7.getScrubberPosition()
            r7.R0 = r0
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.ui.f$a> r8 = r7.K0
            java.util.Iterator r8 = r8.iterator()
        L_0x004d:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L_0x005f
            java.lang.Object r0 = r8.next()
            com.google.android.exoplayer2.ui.f$a r0 = (com.google.android.exoplayer2.ui.f.a) r0
            long r1 = r7.R0
            r0.a(r7, r1)
            goto L_0x004d
        L_0x005f:
            r7.c()
            r7.invalidate()
            return r4
        L_0x0066:
            boolean r0 = r7.Q0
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
            r7.b()
            long r0 = r7.getScrubberPosition()
            r7.R0 = r0
            r7.c()
            r7.invalidate()
            return r4
        L_0x0090:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.DefaultTimeBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    @TargetApi(16)
    public boolean performAccessibilityAction(int i, @Nullable Bundle bundle) {
        if (super.performAccessibilityAction(i, bundle)) {
            return true;
        }
        if (this.S0 <= 0) {
            return false;
        }
        if (i == 8192) {
            if (a(-getPositionIncrement())) {
                a(false);
            }
        } else if (i != 4096) {
            return false;
        } else {
            if (a(getPositionIncrement())) {
                a(false);
            }
        }
        sendAccessibilityEvent(4);
        return true;
    }

    public void setAdMarkerColor(@ColorInt int i) {
        this.v0.setColor(i);
        invalidate(this.o0);
    }

    public void setBufferedColor(@ColorInt int i) {
        this.t0.setColor(i);
        invalidate(this.o0);
    }

    @Override // com.google.android.exoplayer2.ui.f
    public void setBufferedPosition(long j) {
        this.U0 = j;
        c();
    }

    @Override // com.google.android.exoplayer2.ui.f
    public void setDuration(long j) {
        this.S0 = j;
        if (this.Q0 && j == C.f4435b) {
            a(true);
        }
        c();
    }

    @Override // android.view.View, com.google.android.exoplayer2.ui.f
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (this.Q0 && !z) {
            a(true);
        }
    }

    @Override // com.google.android.exoplayer2.ui.f
    public void setKeyCountIncrement(int i) {
        com.google.android.exoplayer2.util.a.a(i > 0);
        this.N0 = i;
        this.O0 = C.f4435b;
    }

    @Override // com.google.android.exoplayer2.ui.f
    public void setKeyTimeIncrement(long j) {
        com.google.android.exoplayer2.util.a.a(j > 0);
        this.N0 = -1;
        this.O0 = j;
    }

    public void setPlayedAdMarkerColor(@ColorInt int i) {
        this.w0.setColor(i);
        invalidate(this.o0);
    }

    public void setPlayedColor(@ColorInt int i) {
        this.s0.setColor(i);
        invalidate(this.o0);
    }

    @Override // com.google.android.exoplayer2.ui.f
    public void setPosition(long j) {
        this.T0 = j;
        setContentDescription(getProgressText());
        c();
    }

    public void setScrubberColor(@ColorInt int i) {
        this.x0.setColor(i);
        invalidate(this.o0);
    }

    public void setUnplayedColor(@ColorInt int i) {
        this.u0.setColor(i);
        invalidate(this.o0);
    }

    private void b() {
        this.Q0 = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator<f.a> it = this.K0.iterator();
        while (it.hasNext()) {
            it.next().b(this, getScrubberPosition());
        }
    }

    @Override // com.google.android.exoplayer2.ui.f
    public void a(f.a aVar) {
        this.K0.remove(aVar);
    }

    @Override // com.google.android.exoplayer2.ui.f
    public void a(@Nullable long[] jArr, @Nullable boolean[] zArr, int i) {
        com.google.android.exoplayer2.util.a.a(i == 0 || !(jArr == null || zArr == null));
        this.V0 = i;
        this.W0 = jArr;
        this.X0 = zArr;
        c();
    }

    @TargetApi(16)
    private void a() {
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    private void b(Canvas canvas) {
        int height = this.p0.height();
        int centerY = this.p0.centerY() - (height / 2);
        int i = height + centerY;
        if (this.S0 <= 0) {
            Rect rect = this.p0;
            canvas.drawRect(rect.left, centerY, rect.right, i, this.u0);
            return;
        }
        Rect rect2 = this.q0;
        int i2 = rect2.left;
        int i3 = rect2.right;
        int max = Math.max(Math.max(this.p0.left, i3), this.r0.right);
        int i4 = this.p0.right;
        if (max < i4) {
            canvas.drawRect(max, centerY, i4, i, this.u0);
        }
        int max2 = Math.max(i2, this.r0.right);
        if (i3 > max2) {
            canvas.drawRect(max2, centerY, i3, i, this.t0);
        }
        if (this.r0.width() > 0) {
            Rect rect3 = this.r0;
            canvas.drawRect(rect3.left, centerY, rect3.right, i, this.s0);
        }
        if (this.V0 != 0) {
            long[] jArr = (long[]) com.google.android.exoplayer2.util.a.a(this.W0);
            boolean[] zArr = (boolean[]) com.google.android.exoplayer2.util.a.a(this.X0);
            int i5 = this.B0 / 2;
            for (int i6 = 0; i6 < this.V0; i6++) {
                long b2 = b0.b(jArr[i6], 0L, this.S0);
                Rect rect4 = this.p0;
                int min = rect4.left + Math.min(rect4.width() - this.B0, Math.max(0, ((int) ((this.p0.width() * b2) / this.S0)) - i5));
                canvas.drawRect(min, centerY, min + this.B0, i, zArr[i6] ? this.w0 : this.v0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z) {
        this.Q0 = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator<f.a> it = this.K0.iterator();
        while (it.hasNext()) {
            it.next().a(this, getScrubberPosition(), z);
        }
    }

    private void a(float f) {
        Rect rect = this.r0;
        Rect rect2 = this.p0;
        rect.right = b0.a((int) f, rect2.left, rect2.right);
    }

    private Point a(MotionEvent motionEvent) {
        getLocationOnScreen(this.L0);
        this.M0.set(((int) motionEvent.getRawX()) - this.L0[0], ((int) motionEvent.getRawY()) - this.L0[1]);
        return this.M0;
    }

    private boolean a(float f, float f2) {
        return this.o0.contains((int) f, (int) f2);
    }

    private void a(Canvas canvas) {
        int i;
        if (this.S0 > 0) {
            Rect rect = this.r0;
            int a2 = b0.a(rect.right, rect.left, this.p0.right);
            int centerY = this.r0.centerY();
            Drawable drawable = this.y0;
            if (drawable == null) {
                if (this.Q0 || isFocused()) {
                    i = this.E0;
                } else {
                    i = isEnabled() ? this.C0 : this.D0;
                }
                canvas.drawCircle(a2, centerY, i / 2, this.x0);
                return;
            }
            int intrinsicWidth = drawable.getIntrinsicWidth() / 2;
            int intrinsicHeight = this.y0.getIntrinsicHeight() / 2;
            this.y0.setBounds(a2 - intrinsicWidth, centerY - intrinsicHeight, a2 + intrinsicWidth, centerY + intrinsicHeight);
            this.y0.draw(canvas);
        }
    }

    private boolean a(long j) {
        if (this.S0 <= 0) {
            return false;
        }
        long scrubberPosition = getScrubberPosition();
        this.R0 = b0.b(scrubberPosition + j, 0L, this.S0);
        if (this.R0 == scrubberPosition) {
            return false;
        }
        if (!this.Q0) {
            b();
        }
        Iterator<f.a> it = this.K0.iterator();
        while (it.hasNext()) {
            it.next().a(this, this.R0);
        }
        c();
        return true;
    }

    private boolean a(Drawable drawable) {
        return b0.f5637a >= 23 && a(drawable, getLayoutDirection());
    }

    private static boolean a(Drawable drawable, int i) {
        return b0.f5637a >= 23 && drawable.setLayoutDirection(i);
    }

    private static int a(DisplayMetrics displayMetrics, int i) {
        return (int) ((i * displayMetrics.density) + 0.5f);
    }
}
