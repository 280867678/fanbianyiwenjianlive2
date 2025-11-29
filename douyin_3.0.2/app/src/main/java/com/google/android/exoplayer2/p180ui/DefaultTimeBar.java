package com.google.android.exoplayer2.p180ui;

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
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.p180ui.TimeBar;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: com.google.android.exoplayer2.ui.DefaultTimeBar */
/* loaded from: classes.dex */
public class DefaultTimeBar extends View implements TimeBar {

    /* renamed from: a */
    public static final int f17724a = 4;

    /* renamed from: b */
    public static final int f17725b = 26;

    /* renamed from: c */
    public static final int f17726c = 4;

    /* renamed from: d */
    public static final int f17727d = 12;

    /* renamed from: e */
    public static final int f17728e = 0;

    /* renamed from: f */
    public static final int f17729f = 16;

    /* renamed from: g */
    public static final int f17730g = -1;

    /* renamed from: h */
    public static final int f17731h = -1291845888;

    /* renamed from: i */
    private static final int f17732i = -50;

    /* renamed from: j */
    private static final int f17733j = 3;

    /* renamed from: k */
    private static final long f17734k = 1000;

    /* renamed from: l */
    private static final int f17735l = 20;

    /* renamed from: m */
    private static final String f17736m = "android.widget.SeekBar";

    /* renamed from: A */
    private final int f17737A;

    /* renamed from: B */
    private final int f17738B;

    /* renamed from: C */
    private final int f17739C;

    /* renamed from: D */
    private final int f17740D;

    /* renamed from: E */
    private final int f17741E;

    /* renamed from: F */
    private final int f17742F;

    /* renamed from: G */
    private final StringBuilder f17743G;

    /* renamed from: H */
    private final Formatter f17744H;

    /* renamed from: I */
    private final Runnable f17745I;

    /* renamed from: M */
    private int f17749M;

    /* renamed from: N */
    private long f17750N;

    /* renamed from: O */
    private int f17751O;

    /* renamed from: P */
    private boolean f17752P;

    /* renamed from: Q */
    private long f17753Q;

    /* renamed from: R */
    private long f17754R;

    /* renamed from: S */
    private long f17755S;

    /* renamed from: T */
    private long f17756T;

    /* renamed from: U */
    private int f17757U;
    @Nullable

    /* renamed from: V */
    private long[] f17758V;
    @Nullable

    /* renamed from: W */
    private boolean[] f17759W;
    @Nullable

    /* renamed from: x */
    private final Drawable f17770x;

    /* renamed from: y */
    private final int f17771y;

    /* renamed from: z */
    private final int f17772z;

    /* renamed from: n */
    private final Rect f17760n = new Rect();

    /* renamed from: o */
    private final Rect f17761o = new Rect();

    /* renamed from: p */
    private final Rect f17762p = new Rect();

    /* renamed from: q */
    private final Rect f17763q = new Rect();

    /* renamed from: r */
    private final Paint f17764r = new Paint();

    /* renamed from: s */
    private final Paint f17765s = new Paint();

    /* renamed from: t */
    private final Paint f17766t = new Paint();

    /* renamed from: u */
    private final Paint f17767u = new Paint();

    /* renamed from: v */
    private final Paint f17768v = new Paint();

    /* renamed from: w */
    private final Paint f17769w = new Paint();

    /* renamed from: J */
    private final CopyOnWriteArraySet<TimeBar.AbstractC2469a> f17746J = new CopyOnWriteArraySet<>();

    /* renamed from: K */
    private final int[] f17747K = new int[2];

    /* renamed from: L */
    private final Point f17748L = new Point();

    /* renamed from: a */
    public static int m20880a(int i) {
        return i | ViewCompat.f3799s;
    }

    /* renamed from: b */
    public static int m20870b(int i) {
        return (i & ViewCompat.f3798r) | 855638016;
    }

    /* renamed from: c */
    public static int m20867c(int i) {
        return (i & ViewCompat.f3798r) | (-872415232);
    }

    /* renamed from: d */
    public static int m20865d(int i) {
        return (i & ViewCompat.f3798r) | 855638016;
    }

    public DefaultTimeBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17769w.setAntiAlias(true);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.f17742F = m20875a(displayMetrics, (int) f17732i);
        int a = m20875a(displayMetrics, 4);
        int a2 = m20875a(displayMetrics, 26);
        int a3 = m20875a(displayMetrics, 4);
        int a4 = m20875a(displayMetrics, 12);
        int a5 = m20875a(displayMetrics, 0);
        int a6 = m20875a(displayMetrics, 16);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C2462R.styleable.DefaultTimeBar, 0, 0);
            try {
                this.f17770x = obtainStyledAttributes.getDrawable(C2462R.styleable.DefaultTimeBar_scrubber_drawable);
                if (this.f17770x != null) {
                    m20877a(this.f17770x);
                    a2 = Math.max(this.f17770x.getMinimumHeight(), a2);
                }
                this.f17771y = obtainStyledAttributes.getDimensionPixelSize(C2462R.styleable.DefaultTimeBar_bar_height, a);
                this.f17772z = obtainStyledAttributes.getDimensionPixelSize(C2462R.styleable.DefaultTimeBar_touch_target_height, a2);
                this.f17737A = obtainStyledAttributes.getDimensionPixelSize(C2462R.styleable.DefaultTimeBar_ad_marker_width, a3);
                this.f17738B = obtainStyledAttributes.getDimensionPixelSize(C2462R.styleable.DefaultTimeBar_scrubber_enabled_size, a4);
                this.f17739C = obtainStyledAttributes.getDimensionPixelSize(C2462R.styleable.DefaultTimeBar_scrubber_disabled_size, a5);
                this.f17740D = obtainStyledAttributes.getDimensionPixelSize(C2462R.styleable.DefaultTimeBar_scrubber_dragged_size, a6);
                int i = obtainStyledAttributes.getInt(C2462R.styleable.DefaultTimeBar_played_color, -1);
                int i2 = obtainStyledAttributes.getInt(C2462R.styleable.DefaultTimeBar_scrubber_color, m20880a(i));
                int i3 = obtainStyledAttributes.getInt(C2462R.styleable.DefaultTimeBar_buffered_color, m20867c(i));
                int i4 = obtainStyledAttributes.getInt(C2462R.styleable.DefaultTimeBar_unplayed_color, m20870b(i));
                int i5 = obtainStyledAttributes.getInt(C2462R.styleable.DefaultTimeBar_ad_marker_color, f17731h);
                int i6 = obtainStyledAttributes.getInt(C2462R.styleable.DefaultTimeBar_played_ad_marker_color, m20865d(i5));
                this.f17764r.setColor(i);
                this.f17769w.setColor(i2);
                this.f17765s.setColor(i3);
                this.f17766t.setColor(i4);
                this.f17767u.setColor(i5);
                this.f17768v.setColor(i6);
            } finally {
                obtainStyledAttributes.recycle();
            }
        } else {
            this.f17771y = a;
            this.f17772z = a2;
            this.f17737A = a3;
            this.f17738B = a4;
            this.f17739C = a5;
            this.f17740D = a6;
            this.f17764r.setColor(-1);
            this.f17769w.setColor(m20880a(-1));
            this.f17765s.setColor(m20867c(-1));
            this.f17766t.setColor(m20870b(-1));
            this.f17767u.setColor(f17731h);
            this.f17770x = null;
        }
        this.f17743G = new StringBuilder();
        this.f17744H = new Formatter(this.f17743G, Locale.getDefault());
        this.f17745I = new Runnable() { // from class: com.google.android.exoplayer2.ui.DefaultTimeBar.1
            @Override // java.lang.Runnable
            public void run() {
                DefaultTimeBar.this.m20872a(false);
            }
        };
        Drawable drawable = this.f17770x;
        if (drawable != null) {
            this.f17741E = (drawable.getMinimumWidth() + 1) / 2;
        } else {
            this.f17741E = (Math.max(this.f17739C, Math.max(this.f17738B, this.f17740D)) + 1) / 2;
        }
        this.f17754R = C2061C.f13111b;
        this.f17750N = C2061C.f13111b;
        this.f17749M = 20;
        setFocusable(true);
        if (C2493ab.f18334a >= 16) {
            m20883a();
        }
    }

    public void setPlayedColor(@ColorInt int i) {
        this.f17764r.setColor(i);
        invalidate(this.f17760n);
    }

    public void setScrubberColor(@ColorInt int i) {
        this.f17769w.setColor(i);
        invalidate(this.f17760n);
    }

    public void setBufferedColor(@ColorInt int i) {
        this.f17765s.setColor(i);
        invalidate(this.f17760n);
    }

    public void setUnplayedColor(@ColorInt int i) {
        this.f17766t.setColor(i);
        invalidate(this.f17760n);
    }

    public void setAdMarkerColor(@ColorInt int i) {
        this.f17767u.setColor(i);
        invalidate(this.f17760n);
    }

    public void setPlayedAdMarkerColor(@ColorInt int i) {
        this.f17768v.setColor(i);
        invalidate(this.f17760n);
    }

    @Override // com.google.android.exoplayer2.p180ui.TimeBar
    /* renamed from: a */
    public void mo20670a(TimeBar.AbstractC2469a aVar) {
        this.f17746J.add(aVar);
    }

    @Override // com.google.android.exoplayer2.p180ui.TimeBar
    /* renamed from: b */
    public void mo20668b(TimeBar.AbstractC2469a aVar) {
        this.f17746J.remove(aVar);
    }

    @Override // com.google.android.exoplayer2.p180ui.TimeBar
    public void setKeyTimeIncrement(long j) {
        Assertions.m20402a(j > 0);
        this.f17749M = -1;
        this.f17750N = j;
    }

    @Override // com.google.android.exoplayer2.p180ui.TimeBar
    public void setKeyCountIncrement(int i) {
        Assertions.m20402a(i > 0);
        this.f17749M = i;
        this.f17750N = C2061C.f13111b;
    }

    @Override // com.google.android.exoplayer2.p180ui.TimeBar
    public void setPosition(long j) {
        this.f17755S = j;
        setContentDescription(getProgressText());
        m20868c();
    }

    @Override // com.google.android.exoplayer2.p180ui.TimeBar
    public void setBufferedPosition(long j) {
        this.f17756T = j;
        m20868c();
    }

    @Override // com.google.android.exoplayer2.p180ui.TimeBar
    public void setDuration(long j) {
        this.f17754R = j;
        if (this.f17752P && j == C2061C.f13111b) {
            m20872a(true);
        }
        m20868c();
    }

    @Override // com.google.android.exoplayer2.p180ui.TimeBar
    /* renamed from: a */
    public void mo20669a(@Nullable long[] jArr, @Nullable boolean[] zArr, int i) {
        Assertions.m20402a(i == 0 || !(jArr == null || zArr == null));
        this.f17757U = i;
        this.f17758V = jArr;
        this.f17759W = zArr;
        m20868c();
    }

    @Override // android.view.View, com.google.android.exoplayer2.p180ui.TimeBar
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (this.f17752P && !z) {
            m20872a(true);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        m20878a(canvas);
        m20869b(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (!isEnabled() || this.f17754R <= 0) {
            return false;
        }
        Point a = m20874a(motionEvent);
        int i = a.x;
        int i2 = a.y;
        switch (motionEvent.getAction()) {
            case 0:
                float f = i;
                if (m20881a(f, i2)) {
                    m20882a(f);
                    m20871b();
                    this.f17753Q = getScrubberPosition();
                    m20868c();
                    invalidate();
                    return true;
                }
                break;
            case 1:
            case 3:
                if (this.f17752P) {
                    if (motionEvent.getAction() == 3) {
                        z = true;
                    }
                    m20872a(z);
                    return true;
                }
                break;
            case 2:
                if (this.f17752P) {
                    if (i2 < this.f17742F) {
                        int i3 = this.f17751O;
                        m20882a(i3 + ((i - i3) / 3));
                    } else {
                        this.f17751O = i;
                        m20882a(i);
                    }
                    this.f17753Q = getScrubberPosition();
                    Iterator<TimeBar.AbstractC2469a> it = this.f17746J.iterator();
                    while (it.hasNext()) {
                        it.next().mo20665b(this, this.f17753Q);
                    }
                    m20868c();
                    invalidate();
                    return true;
                }
                break;
        }
        return false;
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
            boolean r0 = r4.m20879a(r0)
            if (r0 == 0) goto L_0x0036
            java.lang.Runnable r5 = r4.f17745I
            r4.removeCallbacks(r5)
            java.lang.Runnable r5 = r4.f17745I
            r0 = 1000(0x3e8, double:4.94E-321)
            r4.postDelayed(r5, r0)
            return r3
        L_0x0027:
            boolean r0 = r4.f17752P
            if (r0 == 0) goto L_0x0036
            java.lang.Runnable r5 = r4.f17745I
            r4.removeCallbacks(r5)
            java.lang.Runnable r5 = r4.f17745I
            r5.run()
            return r3
        L_0x0036:
            boolean r5 = super.onKeyDown(r5, r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.p180ui.DefaultTimeBar.onKeyDown(int, android.view.KeyEvent):boolean");
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        m20866d();
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f17770x;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == 0) {
            size = this.f17772z;
        } else if (mode != 1073741824) {
            size = Math.min(this.f17772z, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        m20866d();
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = ((i4 - i2) - this.f17772z) / 2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = (i3 - i) - getPaddingRight();
        int i6 = this.f17772z;
        int i7 = ((i6 - this.f17771y) / 2) + i5;
        this.f17760n.set(paddingLeft, i5, paddingRight, i6 + i5);
        this.f17761o.set(this.f17760n.left + this.f17741E, i7, this.f17760n.right - this.f17741E, this.f17771y + i7);
        m20868c();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        Drawable drawable = this.f17770x;
        if (drawable != null && m20876a(drawable, i)) {
            invalidate();
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 4) {
            accessibilityEvent.getText().add(getProgressText());
        }
        accessibilityEvent.setClassName(f17736m);
    }

    @Override // android.view.View
    @TargetApi(21)
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(f17736m);
        accessibilityNodeInfo.setContentDescription(getProgressText());
        if (this.f17754R > 0) {
            if (C2493ab.f18334a >= 21) {
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
            } else if (C2493ab.f18334a >= 16) {
                accessibilityNodeInfo.addAction(4096);
                accessibilityNodeInfo.addAction(8192);
            }
        }
    }

    @Override // android.view.View
    @TargetApi(16)
    public boolean performAccessibilityAction(int i, @Nullable Bundle bundle) {
        if (super.performAccessibilityAction(i, bundle)) {
            return true;
        }
        if (this.f17754R <= 0) {
            return false;
        }
        if (i == 8192) {
            if (m20879a(-getPositionIncrement())) {
                m20872a(false);
            }
        } else if (i != 4096) {
            return false;
        } else {
            if (m20879a(getPositionIncrement())) {
                m20872a(false);
            }
        }
        sendAccessibilityEvent(4);
        return true;
    }

    @TargetApi(16)
    /* renamed from: a */
    private void m20883a() {
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    /* renamed from: b */
    private void m20871b() {
        this.f17752P = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator<TimeBar.AbstractC2469a> it = this.f17746J.iterator();
        while (it.hasNext()) {
            it.next().mo20667a(this, getScrubberPosition());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m20872a(boolean z) {
        this.f17752P = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator<TimeBar.AbstractC2469a> it = this.f17746J.iterator();
        while (it.hasNext()) {
            it.next().mo20666a(this, getScrubberPosition(), z);
        }
    }

    /* renamed from: c */
    private void m20868c() {
        this.f17762p.set(this.f17761o);
        this.f17763q.set(this.f17761o);
        long j = this.f17752P ? this.f17753Q : this.f17755S;
        if (this.f17754R > 0) {
            this.f17762p.right = Math.min(this.f17761o.left + ((int) ((this.f17761o.width() * this.f17756T) / this.f17754R)), this.f17761o.right);
            this.f17763q.right = Math.min(this.f17761o.left + ((int) ((this.f17761o.width() * j) / this.f17754R)), this.f17761o.right);
        } else {
            this.f17762p.right = this.f17761o.left;
            this.f17763q.right = this.f17761o.left;
        }
        invalidate(this.f17760n);
    }

    /* renamed from: a */
    private void m20882a(float f) {
        this.f17763q.right = C2493ab.m20389a((int) f, this.f17761o.left, this.f17761o.right);
    }

    /* renamed from: a */
    private Point m20874a(MotionEvent motionEvent) {
        getLocationOnScreen(this.f17747K);
        this.f17748L.set(((int) motionEvent.getRawX()) - this.f17747K[0], ((int) motionEvent.getRawY()) - this.f17747K[1]);
        return this.f17748L;
    }

    private long getScrubberPosition() {
        if (this.f17761o.width() <= 0 || this.f17754R == C2061C.f13111b) {
            return 0L;
        }
        return (this.f17763q.width() * this.f17754R) / this.f17761o.width();
    }

    /* renamed from: a */
    private boolean m20881a(float f, float f2) {
        return this.f17760n.contains((int) f, (int) f2);
    }

    /* renamed from: a */
    private void m20878a(Canvas canvas) {
        int height = this.f17761o.height();
        int centerY = this.f17761o.centerY() - (height / 2);
        int i = height + centerY;
        if (this.f17754R <= 0) {
            canvas.drawRect(this.f17761o.left, centerY, this.f17761o.right, i, this.f17766t);
            return;
        }
        int i2 = this.f17762p.left;
        int i3 = this.f17762p.right;
        int max = Math.max(Math.max(this.f17761o.left, i3), this.f17763q.right);
        if (max < this.f17761o.right) {
            canvas.drawRect(max, centerY, this.f17761o.right, i, this.f17766t);
        }
        int max2 = Math.max(i2, this.f17763q.right);
        if (i3 > max2) {
            canvas.drawRect(max2, centerY, i3, i, this.f17765s);
        }
        if (this.f17763q.width() > 0) {
            canvas.drawRect(this.f17763q.left, centerY, this.f17763q.right, i, this.f17764r);
        }
        if (this.f17757U != 0) {
            long[] jArr = (long[]) Assertions.m20406a(this.f17758V);
            boolean[] zArr = (boolean[]) Assertions.m20406a(this.f17759W);
            int i4 = this.f17737A / 2;
            for (int i5 = 0; i5 < this.f17757U; i5++) {
                int min = this.f17761o.left + Math.min(this.f17761o.width() - this.f17737A, Math.max(0, ((int) ((this.f17761o.width() * C2493ab.m20386a(jArr[i5], 0L, this.f17754R)) / this.f17754R)) - i4));
                canvas.drawRect(min, centerY, min + this.f17737A, i, zArr[i5] ? this.f17768v : this.f17767u);
            }
        }
    }

    /* renamed from: b */
    private void m20869b(Canvas canvas) {
        int i;
        if (this.f17754R > 0) {
            int a = C2493ab.m20389a(this.f17763q.right, this.f17763q.left, this.f17761o.right);
            int centerY = this.f17763q.centerY();
            Drawable drawable = this.f17770x;
            if (drawable == null) {
                if (this.f17752P || isFocused()) {
                    i = this.f17740D;
                } else {
                    i = isEnabled() ? this.f17738B : this.f17739C;
                }
                canvas.drawCircle(a, centerY, i / 2, this.f17769w);
                return;
            }
            int intrinsicWidth = drawable.getIntrinsicWidth() / 2;
            int intrinsicHeight = this.f17770x.getIntrinsicHeight() / 2;
            this.f17770x.setBounds(a - intrinsicWidth, centerY - intrinsicHeight, a + intrinsicWidth, centerY + intrinsicHeight);
            this.f17770x.draw(canvas);
        }
    }

    /* renamed from: d */
    private void m20866d() {
        Drawable drawable = this.f17770x;
        if (drawable != null && drawable.isStateful() && this.f17770x.setState(getDrawableState())) {
            invalidate();
        }
    }

    private String getProgressText() {
        return C2493ab.m20365a(this.f17743G, this.f17744H, this.f17755S);
    }

    private long getPositionIncrement() {
        long j = this.f17750N;
        if (j != C2061C.f13111b) {
            return j;
        }
        long j2 = this.f17754R;
        if (j2 == C2061C.f13111b) {
            return 0L;
        }
        return j2 / this.f17749M;
    }

    /* renamed from: a */
    private boolean m20879a(long j) {
        if (this.f17754R <= 0) {
            return false;
        }
        long scrubberPosition = getScrubberPosition();
        this.f17753Q = C2493ab.m20386a(scrubberPosition + j, 0L, this.f17754R);
        if (this.f17753Q == scrubberPosition) {
            return false;
        }
        if (!this.f17752P) {
            m20871b();
        }
        Iterator<TimeBar.AbstractC2469a> it = this.f17746J.iterator();
        while (it.hasNext()) {
            it.next().mo20665b(this, this.f17753Q);
        }
        m20868c();
        return true;
    }

    /* renamed from: a */
    private boolean m20877a(Drawable drawable) {
        return C2493ab.f18334a >= 23 && m20876a(drawable, getLayoutDirection());
    }

    /* renamed from: a */
    private static boolean m20876a(Drawable drawable, int i) {
        return C2493ab.f18334a >= 23 && drawable.setLayoutDirection(i);
    }

    /* renamed from: a */
    private static int m20875a(DisplayMetrics displayMetrics, int i) {
        return (int) ((i * displayMetrics.density) + 0.5f);
    }
}
