package com.google.android.exoplayer2.p013ui;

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
import android.support.p001v4.view.ViewCompat;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.exoplayer2.p013ui.DefaultTimeBar;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import p067e.p170j.p171a.p172a.p215u0.TimeBar;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: com.google.android.exoplayer2.ui.DefaultTimeBar */
/* loaded from: classes.dex */
public class DefaultTimeBar extends View implements TimeBar {

    /* renamed from: A */
    public int f3599A;

    /* renamed from: B */
    public long f3600B;

    /* renamed from: C */
    public int f3601C;

    /* renamed from: D */
    public boolean f3602D;

    /* renamed from: E */
    public long f3603E;

    /* renamed from: F */
    public long f3604F;

    /* renamed from: G */
    public long f3605G;

    /* renamed from: H */
    public long f3606H;

    /* renamed from: I */
    public int f3607I;
    @Nullable

    /* renamed from: J */
    public long[] f3608J;
    @Nullable

    /* renamed from: K */
    public boolean[] f3609K;
    @Nullable

    /* renamed from: l */
    public final Drawable f3620l;

    /* renamed from: m */
    public final int f3621m;

    /* renamed from: n */
    public final int f3622n;

    /* renamed from: o */
    public final int f3623o;

    /* renamed from: p */
    public final int f3624p;

    /* renamed from: q */
    public final int f3625q;

    /* renamed from: r */
    public final int f3626r;

    /* renamed from: s */
    public final int f3627s;

    /* renamed from: t */
    public final int f3628t;

    /* renamed from: u */
    public final StringBuilder f3629u;

    /* renamed from: v */
    public final Formatter f3630v;

    /* renamed from: w */
    public final Runnable f3631w;

    /* renamed from: b */
    public final Rect f3610b = new Rect();

    /* renamed from: c */
    public final Rect f3611c = new Rect();

    /* renamed from: d */
    public final Rect f3612d = new Rect();

    /* renamed from: e */
    public final Rect f3613e = new Rect();

    /* renamed from: f */
    public final Paint f3614f = new Paint();

    /* renamed from: g */
    public final Paint f3615g = new Paint();

    /* renamed from: h */
    public final Paint f3616h = new Paint();

    /* renamed from: i */
    public final Paint f3617i = new Paint();

    /* renamed from: j */
    public final Paint f3618j = new Paint();

    /* renamed from: k */
    public final Paint f3619k = new Paint();

    /* renamed from: x */
    public final CopyOnWriteArraySet<TimeBar.AbstractC4610a> f3632x = new CopyOnWriteArraySet<>();

    /* renamed from: y */
    public final int[] f3633y = new int[2];

    /* renamed from: z */
    public final Point f3634z = new Point();

    public DefaultTimeBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3619k.setAntiAlias(true);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.f3628t = m19022a(displayMetrics, -50);
        int a = m19022a(displayMetrics, 4);
        int a2 = m19022a(displayMetrics, 26);
        int a3 = m19022a(displayMetrics, 4);
        int a4 = m19022a(displayMetrics, 12);
        int a5 = m19022a(displayMetrics, 0);
        int a6 = m19022a(displayMetrics, 16);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.DefaultTimeBar, 0, 0);
            try {
                this.f3620l = obtainStyledAttributes.getDrawable(R$styleable.DefaultTimeBar_scrubber_drawable);
                if (this.f3620l != null) {
                    m19024a(this.f3620l);
                    a2 = Math.max(this.f3620l.getMinimumHeight(), a2);
                }
                this.f3621m = obtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_bar_height, a);
                this.f3622n = obtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_touch_target_height, a2);
                this.f3623o = obtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_ad_marker_width, a3);
                this.f3624p = obtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_scrubber_enabled_size, a4);
                this.f3625q = obtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_scrubber_disabled_size, a5);
                this.f3626r = obtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_scrubber_dragged_size, a6);
                int i = obtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_played_color, -1);
                int i2 = obtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_scrubber_color, m19015c(i));
                int i3 = obtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_buffered_color, m19027a(i));
                int i4 = obtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_unplayed_color, m19013d(i));
                int i5 = obtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_ad_marker_color, -1291845888);
                int i6 = obtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_played_ad_marker_color, m19018b(i5));
                this.f3614f.setColor(i);
                this.f3619k.setColor(i2);
                this.f3615g.setColor(i3);
                this.f3616h.setColor(i4);
                this.f3617i.setColor(i5);
                this.f3618j.setColor(i6);
            } finally {
                obtainStyledAttributes.recycle();
            }
        } else {
            this.f3621m = a;
            this.f3622n = a2;
            this.f3623o = a3;
            this.f3624p = a4;
            this.f3625q = a5;
            this.f3626r = a6;
            this.f3614f.setColor(-1);
            this.f3619k.setColor(m19015c(-1));
            this.f3615g.setColor(m19027a(-1));
            this.f3616h.setColor(m19013d(-1));
            this.f3617i.setColor(-1291845888);
            this.f3620l = null;
        }
        this.f3629u = new StringBuilder();
        this.f3630v = new Formatter(this.f3629u, Locale.getDefault());
        this.f3631w = new Runnable() { // from class: e.j.a.a.u0.b
            @Override // java.lang.Runnable
            public final void run() {
                DefaultTimeBar.this.m19030a();
            }
        };
        Drawable drawable = this.f3620l;
        if (drawable != null) {
            this.f3627s = (drawable.getMinimumWidth() + 1) / 2;
        } else {
            this.f3627s = (Math.max(this.f3625q, Math.max(this.f3624p, this.f3626r)) + 1) / 2;
        }
        this.f3604F = -9223372036854775807L;
        this.f3600B = -9223372036854775807L;
        this.f3599A = 20;
        setFocusable(true);
        if (C4643i0.f16423a >= 16) {
            m19019b();
        }
    }

    /* renamed from: a */
    public static int m19027a(int i) {
        return (i & ViewCompat.MEASURED_SIZE_MASK) | (-872415232);
    }

    /* renamed from: b */
    public static int m19018b(int i) {
        return (i & ViewCompat.MEASURED_SIZE_MASK) | 855638016;
    }

    /* renamed from: c */
    public static int m19015c(int i) {
        return i | (-16777216);
    }

    /* renamed from: d */
    public static int m19013d(int i) {
        return (i & ViewCompat.MEASURED_SIZE_MASK) | 855638016;
    }

    private long getPositionIncrement() {
        long j = this.f3600B;
        if (j != -9223372036854775807L) {
            return j;
        }
        long j2 = this.f3604F;
        if (j2 == -9223372036854775807L) {
            return 0L;
        }
        return j2 / this.f3599A;
    }

    private String getProgressText() {
        return C4643i0.m6258a(this.f3629u, this.f3630v, this.f3605G);
    }

    private long getScrubberPosition() {
        if (this.f3611c.width() <= 0 || this.f3604F == -9223372036854775807L) {
            return 0L;
        }
        return (this.f3613e.width() * this.f3604F) / this.f3611c.width();
    }

    /* renamed from: a */
    public /* synthetic */ void m19030a() {
        m19020a(false);
    }

    @Override // p067e.p170j.p171a.p172a.p215u0.TimeBar
    public void addListener(TimeBar.AbstractC4610a aVar) {
        this.f3632x.add(aVar);
    }

    @TargetApi(16)
    /* renamed from: b */
    public final void m19019b() {
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    /* renamed from: c */
    public final void m19016c() {
        this.f3602D = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator<TimeBar.AbstractC4610a> it = this.f3632x.iterator();
        while (it.hasNext()) {
            it.next().mo6610b(this, getScrubberPosition());
        }
    }

    /* renamed from: d */
    public final void m19014d() {
        this.f3612d.set(this.f3611c);
        this.f3613e.set(this.f3611c);
        long j = this.f3602D ? this.f3603E : this.f3605G;
        if (this.f3604F > 0) {
            int width = (int) ((this.f3611c.width() * this.f3606H) / this.f3604F);
            Rect rect = this.f3612d;
            Rect rect2 = this.f3611c;
            rect.right = Math.min(rect2.left + width, rect2.right);
            int width2 = (int) ((this.f3611c.width() * j) / this.f3604F);
            Rect rect3 = this.f3613e;
            Rect rect4 = this.f3611c;
            rect3.right = Math.min(rect4.left + width2, rect4.right);
        } else {
            Rect rect5 = this.f3612d;
            int i = this.f3611c.left;
            rect5.right = i;
            this.f3613e.right = i;
        }
        invalidate(this.f3610b);
    }

    @Override // android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        m19012e();
    }

    /* renamed from: e */
    public final void m19012e() {
        Drawable drawable = this.f3620l;
        if (drawable != null && drawable.isStateful() && this.f3620l.setState(getDrawableState())) {
            invalidate();
        }
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f3620l;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        m19017b(canvas);
        m19025a(canvas);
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
        if (this.f3604F > 0) {
            int i = C4643i0.f16423a;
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
            boolean r0 = r4.m19026a(r0)
            if (r0 == 0) goto L_0x0036
            java.lang.Runnable r5 = r4.f3631w
            r4.removeCallbacks(r5)
            java.lang.Runnable r5 = r4.f3631w
            r0 = 1000(0x3e8, double:4.94E-321)
            r4.postDelayed(r5, r0)
            return r3
        L_0x0027:
            boolean r0 = r4.f3602D
            if (r0 == 0) goto L_0x0036
            java.lang.Runnable r5 = r4.f3631w
            r4.removeCallbacks(r5)
            java.lang.Runnable r5 = r4.f3631w
            r5.run()
            return r3
        L_0x0036:
            boolean r5 = super.onKeyDown(r5, r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.p013ui.DefaultTimeBar.onKeyDown(int, android.view.KeyEvent):boolean");
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = ((i4 - i2) - this.f3622n) / 2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = (i3 - i) - getPaddingRight();
        int i6 = this.f3622n;
        int i7 = ((i6 - this.f3621m) / 2) + i5;
        this.f3610b.set(paddingLeft, i5, paddingRight, i6 + i5);
        Rect rect = this.f3611c;
        Rect rect2 = this.f3610b;
        int i8 = rect2.left;
        int i9 = this.f3627s;
        rect.set(i8 + i9, i7, rect2.right - i9, this.f3621m + i7);
        m19014d();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == 0) {
            size = this.f3622n;
        } else if (mode != 1073741824) {
            size = Math.min(this.f3622n, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        m19012e();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        Drawable drawable = this.f3620l;
        if (drawable != null && m19023a(drawable, i)) {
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
            long r2 = r7.f3604F
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 > 0) goto L_0x0011
            goto L_0x0090
        L_0x0011:
            android.graphics.Point r0 = r7.m19021a(r8)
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
            boolean r8 = r7.f3602D
            if (r8 == 0) goto L_0x0090
            int r8 = r7.f3628t
            if (r0 >= r8) goto L_0x003b
            int r8 = r7.f3601C
            int r2 = r2 - r8
            int r2 = r2 / r5
            int r8 = r8 + r2
            float r8 = (float) r8
            r7.m19029a(r8)
            goto L_0x0041
        L_0x003b:
            r7.f3601C = r2
            float r8 = (float) r2
            r7.m19029a(r8)
        L_0x0041:
            long r0 = r7.getScrubberPosition()
            r7.f3603E = r0
            java.util.concurrent.CopyOnWriteArraySet<e.j.a.a.u0.f$a> r8 = r7.f3632x
            java.util.Iterator r8 = r8.iterator()
        L_0x004d:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L_0x005f
            java.lang.Object r0 = r8.next()
            e.j.a.a.u0.f$a r0 = (p067e.p170j.p171a.p172a.p215u0.TimeBar.AbstractC4610a) r0
            long r1 = r7.f3603E
            r0.mo6612a(r7, r1)
            goto L_0x004d
        L_0x005f:
            r7.m19014d()
            r7.invalidate()
            return r4
        L_0x0066:
            boolean r0 = r7.f3602D
            if (r0 == 0) goto L_0x0090
            int r8 = r8.getAction()
            if (r8 != r5) goto L_0x0071
            r1 = 1
        L_0x0071:
            r7.m19020a(r1)
            return r4
        L_0x0075:
            float r8 = (float) r2
            float r0 = (float) r0
            boolean r0 = r7.m19028a(r8, r0)
            if (r0 == 0) goto L_0x0090
            r7.m19029a(r8)
            r7.m19016c()
            long r0 = r7.getScrubberPosition()
            r7.f3603E = r0
            r7.m19014d()
            r7.invalidate()
            return r4
        L_0x0090:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.p013ui.DefaultTimeBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    @TargetApi(16)
    public boolean performAccessibilityAction(int i, @Nullable Bundle bundle) {
        if (super.performAccessibilityAction(i, bundle)) {
            return true;
        }
        if (this.f3604F <= 0) {
            return false;
        }
        if (i == 8192) {
            if (m19026a(-getPositionIncrement())) {
                m19020a(false);
            }
        } else if (i != 4096) {
            return false;
        } else {
            if (m19026a(getPositionIncrement())) {
                m19020a(false);
            }
        }
        sendAccessibilityEvent(4);
        return true;
    }

    @Override // p067e.p170j.p171a.p172a.p215u0.TimeBar
    public void removeListener(TimeBar.AbstractC4610a aVar) {
        this.f3632x.remove(aVar);
    }

    @Override // p067e.p170j.p171a.p172a.p215u0.TimeBar
    public void setAdGroupTimesMs(@Nullable long[] jArr, @Nullable boolean[] zArr, int i) {
        Assertions.m6343a(i == 0 || !(jArr == null || zArr == null));
        this.f3607I = i;
        this.f3608J = jArr;
        this.f3609K = zArr;
        m19014d();
    }

    public void setAdMarkerColor(@ColorInt int i) {
        this.f3617i.setColor(i);
        invalidate(this.f3610b);
    }

    public void setBufferedColor(@ColorInt int i) {
        this.f3615g.setColor(i);
        invalidate(this.f3610b);
    }

    @Override // p067e.p170j.p171a.p172a.p215u0.TimeBar
    public void setBufferedPosition(long j) {
        this.f3606H = j;
        m19014d();
    }

    @Override // p067e.p170j.p171a.p172a.p215u0.TimeBar
    public void setDuration(long j) {
        this.f3604F = j;
        if (this.f3602D && j == -9223372036854775807L) {
            m19020a(true);
        }
        m19014d();
    }

    @Override // android.view.View, p067e.p170j.p171a.p172a.p215u0.TimeBar
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (this.f3602D && !z) {
            m19020a(true);
        }
    }

    public void setKeyCountIncrement(int i) {
        Assertions.m6343a(i > 0);
        this.f3599A = i;
        this.f3600B = -9223372036854775807L;
    }

    public void setKeyTimeIncrement(long j) {
        Assertions.m6343a(j > 0);
        this.f3599A = -1;
        this.f3600B = j;
    }

    public void setPlayedAdMarkerColor(@ColorInt int i) {
        this.f3618j.setColor(i);
        invalidate(this.f3610b);
    }

    public void setPlayedColor(@ColorInt int i) {
        this.f3614f.setColor(i);
        invalidate(this.f3610b);
    }

    @Override // p067e.p170j.p171a.p172a.p215u0.TimeBar
    public void setPosition(long j) {
        this.f3605G = j;
        setContentDescription(getProgressText());
        m19014d();
    }

    public void setScrubberColor(@ColorInt int i) {
        this.f3619k.setColor(i);
        invalidate(this.f3610b);
    }

    public void setUnplayedColor(@ColorInt int i) {
        this.f3616h.setColor(i);
        invalidate(this.f3610b);
    }

    /* renamed from: a */
    public final void m19020a(boolean z) {
        this.f3602D = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator<TimeBar.AbstractC4610a> it = this.f3632x.iterator();
        while (it.hasNext()) {
            it.next().mo6611a(this, getScrubberPosition(), z);
        }
    }

    /* renamed from: b */
    public final void m19017b(Canvas canvas) {
        int height = this.f3611c.height();
        int centerY = this.f3611c.centerY() - (height / 2);
        int i = height + centerY;
        if (this.f3604F <= 0) {
            Rect rect = this.f3611c;
            canvas.drawRect(rect.left, centerY, rect.right, i, this.f3616h);
            return;
        }
        Rect rect2 = this.f3612d;
        int i2 = rect2.left;
        int i3 = rect2.right;
        int max = Math.max(Math.max(this.f3611c.left, i3), this.f3613e.right);
        int i4 = this.f3611c.right;
        if (max < i4) {
            canvas.drawRect(max, centerY, i4, i, this.f3616h);
        }
        int max2 = Math.max(i2, this.f3613e.right);
        if (i3 > max2) {
            canvas.drawRect(max2, centerY, i3, i, this.f3615g);
        }
        if (this.f3613e.width() > 0) {
            Rect rect3 = this.f3613e;
            canvas.drawRect(rect3.left, centerY, rect3.right, i, this.f3614f);
        }
        if (this.f3607I != 0) {
            long[] jArr = this.f3608J;
            Assertions.m6345a(jArr);
            long[] jArr2 = jArr;
            boolean[] zArr = this.f3609K;
            Assertions.m6345a(zArr);
            boolean[] zArr2 = zArr;
            int i5 = this.f3623o / 2;
            for (int i6 = 0; i6 < this.f3607I; i6++) {
                long b = C4643i0.m6241b(jArr2[i6], 0L, this.f3604F);
                Rect rect4 = this.f3611c;
                int min = rect4.left + Math.min(rect4.width() - this.f3623o, Math.max(0, ((int) ((this.f3611c.width() * b) / this.f3604F)) - i5));
                canvas.drawRect(min, centerY, min + this.f3623o, i, zArr2[i6] ? this.f3618j : this.f3617i);
            }
        }
    }

    /* renamed from: a */
    public final void m19029a(float f) {
        Rect rect = this.f3613e;
        Rect rect2 = this.f3611c;
        rect.right = C4643i0.m6283a((int) f, rect2.left, rect2.right);
    }

    /* renamed from: a */
    public final Point m19021a(MotionEvent motionEvent) {
        getLocationOnScreen(this.f3633y);
        this.f3634z.set(((int) motionEvent.getRawX()) - this.f3633y[0], ((int) motionEvent.getRawY()) - this.f3633y[1]);
        return this.f3634z;
    }

    /* renamed from: a */
    public final boolean m19028a(float f, float f2) {
        return this.f3610b.contains((int) f, (int) f2);
    }

    /* renamed from: a */
    public final void m19025a(Canvas canvas) {
        int i;
        if (this.f3604F > 0) {
            Rect rect = this.f3613e;
            int a = C4643i0.m6283a(rect.right, rect.left, this.f3611c.right);
            int centerY = this.f3613e.centerY();
            Drawable drawable = this.f3620l;
            if (drawable == null) {
                if (this.f3602D || isFocused()) {
                    i = this.f3626r;
                } else {
                    i = isEnabled() ? this.f3624p : this.f3625q;
                }
                canvas.drawCircle(a, centerY, i / 2, this.f3619k);
                return;
            }
            int intrinsicWidth = drawable.getIntrinsicWidth() / 2;
            int intrinsicHeight = this.f3620l.getIntrinsicHeight() / 2;
            this.f3620l.setBounds(a - intrinsicWidth, centerY - intrinsicHeight, a + intrinsicWidth, centerY + intrinsicHeight);
            this.f3620l.draw(canvas);
        }
    }

    /* renamed from: a */
    public final boolean m19026a(long j) {
        if (this.f3604F <= 0) {
            return false;
        }
        long scrubberPosition = getScrubberPosition();
        this.f3603E = C4643i0.m6241b(scrubberPosition + j, 0L, this.f3604F);
        if (this.f3603E == scrubberPosition) {
            return false;
        }
        if (!this.f3602D) {
            m19016c();
        }
        Iterator<TimeBar.AbstractC4610a> it = this.f3632x.iterator();
        while (it.hasNext()) {
            it.next().mo6612a(this, this.f3603E);
        }
        m19014d();
        return true;
    }

    /* renamed from: a */
    public final boolean m19024a(Drawable drawable) {
        return C4643i0.f16423a >= 23 && m19023a(drawable, getLayoutDirection());
    }

    /* renamed from: a */
    public static boolean m19023a(Drawable drawable, int i) {
        return C4643i0.f16423a >= 23 && drawable.setLayoutDirection(i);
    }

    /* renamed from: a */
    public static int m19022a(DisplayMetrics displayMetrics, int i) {
        return (int) ((i * displayMetrics.density) + 0.5f);
    }
}
