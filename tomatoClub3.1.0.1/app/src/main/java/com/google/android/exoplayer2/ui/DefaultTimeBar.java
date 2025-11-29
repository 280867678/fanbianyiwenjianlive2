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
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.exoplayer2.ui.c;
import com.google.android.exoplayer2.util.a0;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes.dex */
public class DefaultTimeBar extends View implements c {
    private long A;
    private int B;
    private boolean C;
    private long D;
    private long E;
    private long F;
    private long G;
    private int H;
    @Nullable
    private long[] I;
    @Nullable
    private boolean[] J;
    @Nullable
    private final Drawable k;
    private final int l;
    private final int m;
    private final int n;
    private final int o;
    private final int p;

    /* renamed from: q  reason: collision with root package name */
    private final int f71q;
    private final int r;
    private final int s;
    private final StringBuilder t;
    private final Formatter u;
    private final Runnable v;
    private int z;
    private final Rect a = new Rect();
    private final Rect b = new Rect();
    private final Rect c = new Rect();
    private final Rect d = new Rect();
    private final Paint e = new Paint();
    private final Paint f = new Paint();
    private final Paint g = new Paint();
    private final Paint h = new Paint();
    private final Paint i = new Paint();
    private final Paint j = new Paint();
    private final CopyOnWriteArraySet<c.a> w = new CopyOnWriteArraySet<>();
    private final int[] x = new int[2];
    private final Point y = new Point();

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
        this.j.setAntiAlias(true);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.s = a(displayMetrics, -50);
        int a2 = a(displayMetrics, 4);
        int a3 = a(displayMetrics, 26);
        int a4 = a(displayMetrics, 4);
        int a5 = a(displayMetrics, 12);
        int a6 = a(displayMetrics, 0);
        int a7 = a(displayMetrics, 16);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.DefaultTimeBar, 0, 0);
            try {
                this.k = obtainStyledAttributes.getDrawable(R$styleable.DefaultTimeBar_scrubber_drawable);
                if (this.k != null) {
                    a(this.k);
                    a3 = Math.max(this.k.getMinimumHeight(), a3);
                }
                this.l = obtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_bar_height, a2);
                this.m = obtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_touch_target_height, a3);
                this.n = obtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_ad_marker_width, a4);
                this.o = obtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_scrubber_enabled_size, a5);
                this.p = obtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_scrubber_disabled_size, a6);
                this.f71q = obtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_scrubber_dragged_size, a7);
                int i = obtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_played_color, -1);
                int i2 = obtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_scrubber_color, c(i));
                int i3 = obtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_buffered_color, a(i));
                int i4 = obtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_unplayed_color, d(i));
                int i5 = obtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_ad_marker_color, -1291845888);
                int i6 = obtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_played_ad_marker_color, b(i5));
                this.e.setColor(i);
                this.j.setColor(i2);
                this.f.setColor(i3);
                this.g.setColor(i4);
                this.h.setColor(i5);
                this.i.setColor(i6);
            } finally {
                obtainStyledAttributes.recycle();
            }
        } else {
            this.l = a2;
            this.m = a3;
            this.n = a4;
            this.o = a5;
            this.p = a6;
            this.f71q = a7;
            this.e.setColor(-1);
            this.j.setColor(c(-1));
            this.f.setColor(a(-1));
            this.g.setColor(d(-1));
            this.h.setColor(-1291845888);
            this.k = null;
        }
        this.t = new StringBuilder();
        this.u = new Formatter(this.t, Locale.getDefault());
        this.v = new a();
        Drawable drawable = this.k;
        if (drawable != null) {
            this.r = (drawable.getMinimumWidth() + 1) / 2;
        } else {
            this.r = (Math.max(this.p, Math.max(this.o, this.f71q)) + 1) / 2;
        }
        this.E = -9223372036854775807L;
        this.A = -9223372036854775807L;
        this.z = 20;
        setFocusable(true);
        if (a0.a >= 16) {
            a();
        }
    }

    public static int a(int i) {
        return (i & ViewCompat.MEASURED_SIZE_MASK) | (-872415232);
    }

    public static int b(int i) {
        return (i & ViewCompat.MEASURED_SIZE_MASK) | 855638016;
    }

    private void b() {
        this.C = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator<c.a> it2 = this.w.iterator();
        while (it2.hasNext()) {
            it2.next().b(this, getScrubberPosition());
        }
    }

    public static int c(int i) {
        return i | ViewCompat.MEASURED_STATE_MASK;
    }

    private void c() {
        this.c.set(this.b);
        this.d.set(this.b);
        long j = this.C ? this.D : this.F;
        if (this.E > 0) {
            int width = (int) ((this.b.width() * this.G) / this.E);
            Rect rect = this.c;
            Rect rect2 = this.b;
            rect.right = Math.min(rect2.left + width, rect2.right);
            int width2 = (int) ((this.b.width() * j) / this.E);
            Rect rect3 = this.d;
            Rect rect4 = this.b;
            rect3.right = Math.min(rect4.left + width2, rect4.right);
        } else {
            Rect rect5 = this.c;
            int i = this.b.left;
            rect5.right = i;
            this.d.right = i;
        }
        invalidate(this.a);
    }

    public static int d(int i) {
        return (i & ViewCompat.MEASURED_SIZE_MASK) | 855638016;
    }

    private void d() {
        Drawable drawable = this.k;
        if (drawable != null && drawable.isStateful() && this.k.setState(getDrawableState())) {
            invalidate();
        }
    }

    private long getPositionIncrement() {
        long j = this.A;
        if (j != -9223372036854775807L) {
            return j;
        }
        long j2 = this.E;
        if (j2 == -9223372036854775807L) {
            return 0L;
        }
        return j2 / this.z;
    }

    private String getProgressText() {
        return a0.a(this.t, this.u, this.F);
    }

    private long getScrubberPosition() {
        if (this.b.width() <= 0 || this.E == -9223372036854775807L) {
            return 0L;
        }
        return (this.d.width() * this.E) / this.b.width();
    }

    @Override // com.google.android.exoplayer2.ui.c
    public void addListener(c.a aVar) {
        this.w.add(aVar);
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        d();
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.k;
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
        if (this.E > 0) {
            int i = a0.a;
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
    */
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (isEnabled()) {
            long positionIncrement = getPositionIncrement();
            if (i != 66) {
                switch (i) {
                    case 21:
                        positionIncrement = -positionIncrement;
                        if (a(positionIncrement)) {
                            removeCallbacks(this.v);
                            postDelayed(this.v, 1000L);
                            return true;
                        }
                        break;
                    case 22:
                        if (a(positionIncrement)) {
                        }
                        break;
                }
            }
            if (this.C) {
                removeCallbacks(this.v);
                this.v.run();
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = ((i4 - i2) - this.m) / 2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = (i3 - i) - getPaddingRight();
        int i6 = this.m;
        int i7 = ((i6 - this.l) / 2) + i5;
        this.a.set(paddingLeft, i5, paddingRight, i6 + i5);
        Rect rect = this.b;
        Rect rect2 = this.a;
        int i8 = rect2.left;
        int i9 = this.r;
        rect.set(i8 + i9, i7, rect2.right - i9, this.l + i7);
        c();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == 0) {
            size = this.m;
        } else if (mode != 1073741824) {
            size = Math.min(this.m, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        d();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        Drawable drawable = this.k;
        if (drawable != null && a(drawable, i)) {
            invalidate();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0026, code lost:
        if (r3 != 3) goto L36;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (isEnabled() && this.E > 0) {
            Point a2 = a(motionEvent);
            int i = a2.x;
            int i2 = a2.y;
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action == 2) {
                        if (this.C) {
                            if (i2 < this.s) {
                                int i3 = this.B;
                                a(i3 + ((i - i3) / 3));
                            } else {
                                this.B = i;
                                a(i);
                            }
                            this.D = getScrubberPosition();
                            Iterator<c.a> it2 = this.w.iterator();
                            while (it2.hasNext()) {
                                it2.next().a(this, this.D);
                            }
                            c();
                            invalidate();
                            return true;
                        }
                    }
                }
                if (this.C) {
                    if (motionEvent.getAction() == 3) {
                        z = true;
                    }
                    a(z);
                    return true;
                }
            } else {
                float f = i;
                if (a(f, i2)) {
                    a(f);
                    b();
                    this.D = getScrubberPosition();
                    c();
                    invalidate();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.View
    @TargetApi(16)
    public boolean performAccessibilityAction(int i, @Nullable Bundle bundle) {
        if (super.performAccessibilityAction(i, bundle)) {
            return true;
        }
        if (this.E <= 0) {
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

    @Override // com.google.android.exoplayer2.ui.c
    public void removeListener(c.a aVar) {
        this.w.remove(aVar);
    }

    @Override // com.google.android.exoplayer2.ui.c
    public void setAdGroupTimesMs(@Nullable long[] jArr, @Nullable boolean[] zArr, int i) {
        com.google.android.exoplayer2.util.a.a(i == 0 || !(jArr == null || zArr == null));
        this.H = i;
        this.I = jArr;
        this.J = zArr;
        c();
    }

    public void setAdMarkerColor(@ColorInt int i) {
        this.h.setColor(i);
        invalidate(this.a);
    }

    public void setBufferedColor(@ColorInt int i) {
        this.f.setColor(i);
        invalidate(this.a);
    }

    @Override // com.google.android.exoplayer2.ui.c
    public void setBufferedPosition(long j) {
        this.G = j;
        c();
    }

    @Override // com.google.android.exoplayer2.ui.c
    public void setDuration(long j) {
        this.E = j;
        if (this.C && j == -9223372036854775807L) {
            a(true);
        }
        c();
    }

    @Override // android.view.View, com.google.android.exoplayer2.ui.c
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (this.C && !z) {
            a(true);
        }
    }

    public void setKeyCountIncrement(int i) {
        com.google.android.exoplayer2.util.a.a(i > 0);
        this.z = i;
        this.A = -9223372036854775807L;
    }

    public void setKeyTimeIncrement(long j) {
        com.google.android.exoplayer2.util.a.a(j > 0);
        this.z = -1;
        this.A = j;
    }

    public void setPlayedAdMarkerColor(@ColorInt int i) {
        this.i.setColor(i);
        invalidate(this.a);
    }

    public void setPlayedColor(@ColorInt int i) {
        this.e.setColor(i);
        invalidate(this.a);
    }

    @Override // com.google.android.exoplayer2.ui.c
    public void setPosition(long j) {
        this.F = j;
        setContentDescription(getProgressText());
        c();
    }

    public void setScrubberColor(@ColorInt int i) {
        this.j.setColor(i);
        invalidate(this.a);
    }

    public void setUnplayedColor(@ColorInt int i) {
        this.g.setColor(i);
        invalidate(this.a);
    }

    @TargetApi(16)
    private void a() {
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z) {
        this.C = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator<c.a> it2 = this.w.iterator();
        while (it2.hasNext()) {
            it2.next().a(this, getScrubberPosition(), z);
        }
    }

    private void b(Canvas canvas) {
        int height = this.b.height();
        int centerY = this.b.centerY() - (height / 2);
        int i = height + centerY;
        if (this.E <= 0) {
            Rect rect = this.b;
            canvas.drawRect(rect.left, centerY, rect.right, i, this.g);
            return;
        }
        Rect rect2 = this.c;
        int i2 = rect2.left;
        int i3 = rect2.right;
        int max = Math.max(Math.max(this.b.left, i3), this.d.right);
        int i4 = this.b.right;
        if (max < i4) {
            canvas.drawRect(max, centerY, i4, i, this.g);
        }
        int max2 = Math.max(i2, this.d.right);
        if (i3 > max2) {
            canvas.drawRect(max2, centerY, i3, i, this.f);
        }
        if (this.d.width() > 0) {
            Rect rect3 = this.d;
            canvas.drawRect(rect3.left, centerY, rect3.right, i, this.e);
        }
        if (this.H != 0) {
            long[] jArr = this.I;
            com.google.android.exoplayer2.util.a.a(jArr);
            long[] jArr2 = jArr;
            boolean[] zArr = this.J;
            com.google.android.exoplayer2.util.a.a(zArr);
            boolean[] zArr2 = zArr;
            int i5 = this.n / 2;
            for (int i6 = 0; i6 < this.H; i6++) {
                long b = a0.b(jArr2[i6], 0L, this.E);
                Rect rect4 = this.b;
                int min = rect4.left + Math.min(rect4.width() - this.n, Math.max(0, ((int) ((this.b.width() * b) / this.E)) - i5));
                canvas.drawRect(min, centerY, min + this.n, i, zArr2[i6] ? this.i : this.h);
            }
        }
    }

    private void a(float f) {
        Rect rect = this.d;
        Rect rect2 = this.b;
        rect.right = a0.a((int) f, rect2.left, rect2.right);
    }

    private Point a(MotionEvent motionEvent) {
        getLocationOnScreen(this.x);
        this.y.set(((int) motionEvent.getRawX()) - this.x[0], ((int) motionEvent.getRawY()) - this.x[1]);
        return this.y;
    }

    private boolean a(float f, float f2) {
        return this.a.contains((int) f, (int) f2);
    }

    private void a(Canvas canvas) {
        int i;
        if (this.E > 0) {
            Rect rect = this.d;
            int a2 = a0.a(rect.right, rect.left, this.b.right);
            int centerY = this.d.centerY();
            Drawable drawable = this.k;
            if (drawable == null) {
                if (this.C || isFocused()) {
                    i = this.f71q;
                } else {
                    i = isEnabled() ? this.o : this.p;
                }
                canvas.drawCircle(a2, centerY, i / 2, this.j);
                return;
            }
            int intrinsicWidth = drawable.getIntrinsicWidth() / 2;
            int intrinsicHeight = this.k.getIntrinsicHeight() / 2;
            this.k.setBounds(a2 - intrinsicWidth, centerY - intrinsicHeight, a2 + intrinsicWidth, centerY + intrinsicHeight);
            this.k.draw(canvas);
        }
    }

    private boolean a(long j) {
        if (this.E <= 0) {
            return false;
        }
        long scrubberPosition = getScrubberPosition();
        this.D = a0.b(scrubberPosition + j, 0L, this.E);
        if (this.D == scrubberPosition) {
            return false;
        }
        if (!this.C) {
            b();
        }
        Iterator<c.a> it2 = this.w.iterator();
        while (it2.hasNext()) {
            it2.next().a(this, this.D);
        }
        c();
        return true;
    }

    private boolean a(Drawable drawable) {
        return a0.a >= 23 && a(drawable, getLayoutDirection());
    }

    private static boolean a(Drawable drawable, int i) {
        return a0.a >= 23 && drawable.setLayoutDirection(i);
    }

    private static int a(DisplayMetrics displayMetrics, int i) {
        return (int) ((i * displayMetrics.density) + 0.5f);
    }
}
