package com.google.android.exoplayer2.p200ui;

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
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.p200ui.TimeBar;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: com.google.android.exoplayer2.ui.DefaultTimeBar */
/* loaded from: classes.dex */
public class DefaultTimeBar extends View implements TimeBar {

    /* renamed from: a */
    public static final int f19750a = 4;

    /* renamed from: b */
    public static final int f19751b = 26;

    /* renamed from: c */
    public static final int f19752c = 4;

    /* renamed from: d */
    public static final int f19753d = 12;

    /* renamed from: e */
    public static final int f19754e = 0;

    /* renamed from: f */
    public static final int f19755f = 16;

    /* renamed from: g */
    public static final int f19756g = -1;

    /* renamed from: h */
    public static final int f19757h = -1291845888;

    /* renamed from: i */
    private static final int f19758i = -50;

    /* renamed from: j */
    private static final int f19759j = 3;

    /* renamed from: k */
    private static final long f19760k = 1000;

    /* renamed from: l */
    private static final int f19761l = 20;

    /* renamed from: m */
    private static final String f19762m = "android.widget.SeekBar";

    /* renamed from: A */
    private final int f19763A;

    /* renamed from: B */
    private final int f19764B;

    /* renamed from: C */
    private final int f19765C;

    /* renamed from: D */
    private final int f19766D;

    /* renamed from: E */
    private final int f19767E;

    /* renamed from: F */
    private final int f19768F;

    /* renamed from: G */
    private final StringBuilder f19769G;

    /* renamed from: H */
    private final Formatter f19770H;

    /* renamed from: I */
    private final Runnable f19771I;

    /* renamed from: M */
    private int f19775M;

    /* renamed from: N */
    private long f19776N;

    /* renamed from: O */
    private int f19777O;

    /* renamed from: P */
    private boolean f19778P;

    /* renamed from: Q */
    private long f19779Q;

    /* renamed from: R */
    private long f19780R;

    /* renamed from: S */
    private long f19781S;

    /* renamed from: T */
    private long f19782T;

    /* renamed from: U */
    private int f19783U;
    @Nullable

    /* renamed from: V */
    private long[] f19784V;
    @Nullable

    /* renamed from: W */
    private boolean[] f19785W;
    @Nullable

    /* renamed from: x */
    private final Drawable f19796x;

    /* renamed from: y */
    private final int f19797y;

    /* renamed from: z */
    private final int f19798z;

    /* renamed from: n */
    private final Rect f19786n = new Rect();

    /* renamed from: o */
    private final Rect f19787o = new Rect();

    /* renamed from: p */
    private final Rect f19788p = new Rect();

    /* renamed from: q */
    private final Rect f19789q = new Rect();

    /* renamed from: r */
    private final Paint f19790r = new Paint();

    /* renamed from: s */
    private final Paint f19791s = new Paint();

    /* renamed from: t */
    private final Paint f19792t = new Paint();

    /* renamed from: u */
    private final Paint f19793u = new Paint();

    /* renamed from: v */
    private final Paint f19794v = new Paint();

    /* renamed from: w */
    private final Paint f19795w = new Paint();

    /* renamed from: J */
    private final CopyOnWriteArraySet<TimeBar.AbstractC2831a> f19772J = new CopyOnWriteArraySet<>();

    /* renamed from: K */
    private final int[] f19773K = new int[2];

    /* renamed from: L */
    private final Point f19774L = new Point();

    /* renamed from: a */
    public static int m23465a(int i) {
        return i | ViewCompat.f5179s;
    }

    /* renamed from: b */
    public static int m23455b(int i) {
        return (i & ViewCompat.f5178r) | 855638016;
    }

    /* renamed from: c */
    public static int m23452c(int i) {
        return (i & ViewCompat.f5178r) | (-872415232);
    }

    /* renamed from: d */
    public static int m23450d(int i) {
        return (i & ViewCompat.f5178r) | 855638016;
    }

    public DefaultTimeBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19795w.setAntiAlias(true);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.f19768F = m23460a(displayMetrics, (int) f19758i);
        int a = m23460a(displayMetrics, 4);
        int a2 = m23460a(displayMetrics, 26);
        int a3 = m23460a(displayMetrics, 4);
        int a4 = m23460a(displayMetrics, 12);
        int a5 = m23460a(displayMetrics, 0);
        int a6 = m23460a(displayMetrics, 16);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C2824R.styleable.DefaultTimeBar, 0, 0);
            try {
                this.f19796x = obtainStyledAttributes.getDrawable(C2824R.styleable.DefaultTimeBar_scrubber_drawable);
                if (this.f19796x != null) {
                    m23462a(this.f19796x);
                    a2 = Math.max(this.f19796x.getMinimumHeight(), a2);
                }
                this.f19797y = obtainStyledAttributes.getDimensionPixelSize(C2824R.styleable.DefaultTimeBar_bar_height, a);
                this.f19798z = obtainStyledAttributes.getDimensionPixelSize(C2824R.styleable.DefaultTimeBar_touch_target_height, a2);
                this.f19763A = obtainStyledAttributes.getDimensionPixelSize(C2824R.styleable.DefaultTimeBar_ad_marker_width, a3);
                this.f19764B = obtainStyledAttributes.getDimensionPixelSize(C2824R.styleable.DefaultTimeBar_scrubber_enabled_size, a4);
                this.f19765C = obtainStyledAttributes.getDimensionPixelSize(C2824R.styleable.DefaultTimeBar_scrubber_disabled_size, a5);
                this.f19766D = obtainStyledAttributes.getDimensionPixelSize(C2824R.styleable.DefaultTimeBar_scrubber_dragged_size, a6);
                int i = obtainStyledAttributes.getInt(C2824R.styleable.DefaultTimeBar_played_color, -1);
                int i2 = obtainStyledAttributes.getInt(C2824R.styleable.DefaultTimeBar_scrubber_color, m23465a(i));
                int i3 = obtainStyledAttributes.getInt(C2824R.styleable.DefaultTimeBar_buffered_color, m23452c(i));
                int i4 = obtainStyledAttributes.getInt(C2824R.styleable.DefaultTimeBar_unplayed_color, m23455b(i));
                int i5 = obtainStyledAttributes.getInt(C2824R.styleable.DefaultTimeBar_ad_marker_color, f19757h);
                int i6 = obtainStyledAttributes.getInt(C2824R.styleable.DefaultTimeBar_played_ad_marker_color, m23450d(i5));
                this.f19790r.setColor(i);
                this.f19795w.setColor(i2);
                this.f19791s.setColor(i3);
                this.f19792t.setColor(i4);
                this.f19793u.setColor(i5);
                this.f19794v.setColor(i6);
            } finally {
                obtainStyledAttributes.recycle();
            }
        } else {
            this.f19797y = a;
            this.f19798z = a2;
            this.f19763A = a3;
            this.f19764B = a4;
            this.f19765C = a5;
            this.f19766D = a6;
            this.f19790r.setColor(-1);
            this.f19795w.setColor(m23465a(-1));
            this.f19791s.setColor(m23452c(-1));
            this.f19792t.setColor(m23455b(-1));
            this.f19793u.setColor(f19757h);
            this.f19796x = null;
        }
        this.f19769G = new StringBuilder();
        this.f19770H = new Formatter(this.f19769G, Locale.getDefault());
        this.f19771I = new Runnable() { // from class: com.google.android.exoplayer2.ui.DefaultTimeBar.1
            @Override // java.lang.Runnable
            public void run() {
                DefaultTimeBar.this.m23457a(false);
            }
        };
        Drawable drawable = this.f19796x;
        if (drawable != null) {
            this.f19767E = (drawable.getMinimumWidth() + 1) / 2;
        } else {
            this.f19767E = (Math.max(this.f19765C, Math.max(this.f19764B, this.f19766D)) + 1) / 2;
        }
        this.f19780R = C2423C.f15137b;
        this.f19776N = C2423C.f15137b;
        this.f19775M = 20;
        setFocusable(true);
        if (C2855ab.f20360a >= 16) {
            m23468a();
        }
    }

    public void setPlayedColor(@ColorInt int i) {
        this.f19790r.setColor(i);
        invalidate(this.f19786n);
    }

    public void setScrubberColor(@ColorInt int i) {
        this.f19795w.setColor(i);
        invalidate(this.f19786n);
    }

    public void setBufferedColor(@ColorInt int i) {
        this.f19791s.setColor(i);
        invalidate(this.f19786n);
    }

    public void setUnplayedColor(@ColorInt int i) {
        this.f19792t.setColor(i);
        invalidate(this.f19786n);
    }

    public void setAdMarkerColor(@ColorInt int i) {
        this.f19793u.setColor(i);
        invalidate(this.f19786n);
    }

    public void setPlayedAdMarkerColor(@ColorInt int i) {
        this.f19794v.setColor(i);
        invalidate(this.f19786n);
    }

    @Override // com.google.android.exoplayer2.p200ui.TimeBar
    /* renamed from: a */
    public void mo23255a(TimeBar.AbstractC2831a aVar) {
        this.f19772J.add(aVar);
    }

    @Override // com.google.android.exoplayer2.p200ui.TimeBar
    /* renamed from: b */
    public void mo23253b(TimeBar.AbstractC2831a aVar) {
        this.f19772J.remove(aVar);
    }

    @Override // com.google.android.exoplayer2.p200ui.TimeBar
    public void setKeyTimeIncrement(long j) {
        Assertions.m22987a(j > 0);
        this.f19775M = -1;
        this.f19776N = j;
    }

    @Override // com.google.android.exoplayer2.p200ui.TimeBar
    public void setKeyCountIncrement(int i) {
        Assertions.m22987a(i > 0);
        this.f19775M = i;
        this.f19776N = C2423C.f15137b;
    }

    @Override // com.google.android.exoplayer2.p200ui.TimeBar
    public void setPosition(long j) {
        this.f19781S = j;
        setContentDescription(getProgressText());
        m23453c();
    }

    @Override // com.google.android.exoplayer2.p200ui.TimeBar
    public void setBufferedPosition(long j) {
        this.f19782T = j;
        m23453c();
    }

    @Override // com.google.android.exoplayer2.p200ui.TimeBar
    public void setDuration(long j) {
        this.f19780R = j;
        if (this.f19778P && j == C2423C.f15137b) {
            m23457a(true);
        }
        m23453c();
    }

    @Override // com.google.android.exoplayer2.p200ui.TimeBar
    /* renamed from: a */
    public void mo23254a(@Nullable long[] jArr, @Nullable boolean[] zArr, int i) {
        Assertions.m22987a(i == 0 || !(jArr == null || zArr == null));
        this.f19783U = i;
        this.f19784V = jArr;
        this.f19785W = zArr;
        m23453c();
    }

    @Override // android.view.View, com.google.android.exoplayer2.p200ui.TimeBar
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (this.f19778P && !z) {
            m23457a(true);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        m23463a(canvas);
        m23454b(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (!isEnabled() || this.f19780R <= 0) {
            return false;
        }
        Point a = m23459a(motionEvent);
        int i = a.x;
        int i2 = a.y;
        switch (motionEvent.getAction()) {
            case 0:
                float f = i;
                if (m23466a(f, i2)) {
                    m23467a(f);
                    m23456b();
                    this.f19779Q = getScrubberPosition();
                    m23453c();
                    invalidate();
                    return true;
                }
                break;
            case 1:
            case 3:
                if (this.f19778P) {
                    if (motionEvent.getAction() == 3) {
                        z = true;
                    }
                    m23457a(z);
                    return true;
                }
                break;
            case 2:
                if (this.f19778P) {
                    if (i2 < this.f19768F) {
                        int i3 = this.f19777O;
                        m23467a(i3 + ((i - i3) / 3));
                    } else {
                        this.f19777O = i;
                        m23467a(i);
                    }
                    this.f19779Q = getScrubberPosition();
                    Iterator<TimeBar.AbstractC2831a> it = this.f19772J.iterator();
                    while (it.hasNext()) {
                        it.next().mo23250b(this, this.f19779Q);
                    }
                    m23453c();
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
            boolean r0 = r4.m23464a(r0)
            if (r0 == 0) goto L_0x0036
            java.lang.Runnable r5 = r4.f19771I
            r4.removeCallbacks(r5)
            java.lang.Runnable r5 = r4.f19771I
            r0 = 1000(0x3e8, double:4.94E-321)
            r4.postDelayed(r5, r0)
            return r3
        L_0x0027:
            boolean r0 = r4.f19778P
            if (r0 == 0) goto L_0x0036
            java.lang.Runnable r5 = r4.f19771I
            r4.removeCallbacks(r5)
            java.lang.Runnable r5 = r4.f19771I
            r5.run()
            return r3
        L_0x0036:
            boolean r5 = super.onKeyDown(r5, r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.p200ui.DefaultTimeBar.onKeyDown(int, android.view.KeyEvent):boolean");
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        m23451d();
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f19796x;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == 0) {
            size = this.f19798z;
        } else if (mode != 1073741824) {
            size = Math.min(this.f19798z, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        m23451d();
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = ((i4 - i2) - this.f19798z) / 2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = (i3 - i) - getPaddingRight();
        int i6 = this.f19798z;
        int i7 = ((i6 - this.f19797y) / 2) + i5;
        this.f19786n.set(paddingLeft, i5, paddingRight, i6 + i5);
        this.f19787o.set(this.f19786n.left + this.f19767E, i7, this.f19786n.right - this.f19767E, this.f19797y + i7);
        m23453c();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        Drawable drawable = this.f19796x;
        if (drawable != null && m23461a(drawable, i)) {
            invalidate();
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 4) {
            accessibilityEvent.getText().add(getProgressText());
        }
        accessibilityEvent.setClassName(f19762m);
    }

    @Override // android.view.View
    @TargetApi(21)
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(f19762m);
        accessibilityNodeInfo.setContentDescription(getProgressText());
        if (this.f19780R > 0) {
            if (C2855ab.f20360a >= 21) {
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
            } else if (C2855ab.f20360a >= 16) {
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
        if (this.f19780R <= 0) {
            return false;
        }
        if (i == 8192) {
            if (m23464a(-getPositionIncrement())) {
                m23457a(false);
            }
        } else if (i != 4096) {
            return false;
        } else {
            if (m23464a(getPositionIncrement())) {
                m23457a(false);
            }
        }
        sendAccessibilityEvent(4);
        return true;
    }

    @TargetApi(16)
    /* renamed from: a */
    private void m23468a() {
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    /* renamed from: b */
    private void m23456b() {
        this.f19778P = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator<TimeBar.AbstractC2831a> it = this.f19772J.iterator();
        while (it.hasNext()) {
            it.next().mo23252a(this, getScrubberPosition());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m23457a(boolean z) {
        this.f19778P = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator<TimeBar.AbstractC2831a> it = this.f19772J.iterator();
        while (it.hasNext()) {
            it.next().mo23251a(this, getScrubberPosition(), z);
        }
    }

    /* renamed from: c */
    private void m23453c() {
        this.f19788p.set(this.f19787o);
        this.f19789q.set(this.f19787o);
        long j = this.f19778P ? this.f19779Q : this.f19781S;
        if (this.f19780R > 0) {
            this.f19788p.right = Math.min(this.f19787o.left + ((int) ((this.f19787o.width() * this.f19782T) / this.f19780R)), this.f19787o.right);
            this.f19789q.right = Math.min(this.f19787o.left + ((int) ((this.f19787o.width() * j) / this.f19780R)), this.f19787o.right);
        } else {
            this.f19788p.right = this.f19787o.left;
            this.f19789q.right = this.f19787o.left;
        }
        invalidate(this.f19786n);
    }

    /* renamed from: a */
    private void m23467a(float f) {
        this.f19789q.right = C2855ab.m22974a((int) f, this.f19787o.left, this.f19787o.right);
    }

    /* renamed from: a */
    private Point m23459a(MotionEvent motionEvent) {
        getLocationOnScreen(this.f19773K);
        this.f19774L.set(((int) motionEvent.getRawX()) - this.f19773K[0], ((int) motionEvent.getRawY()) - this.f19773K[1]);
        return this.f19774L;
    }

    private long getScrubberPosition() {
        if (this.f19787o.width() <= 0 || this.f19780R == C2423C.f15137b) {
            return 0L;
        }
        return (this.f19789q.width() * this.f19780R) / this.f19787o.width();
    }

    /* renamed from: a */
    private boolean m23466a(float f, float f2) {
        return this.f19786n.contains((int) f, (int) f2);
    }

    /* renamed from: a */
    private void m23463a(Canvas canvas) {
        int height = this.f19787o.height();
        int centerY = this.f19787o.centerY() - (height / 2);
        int i = height + centerY;
        if (this.f19780R <= 0) {
            canvas.drawRect(this.f19787o.left, centerY, this.f19787o.right, i, this.f19792t);
            return;
        }
        int i2 = this.f19788p.left;
        int i3 = this.f19788p.right;
        int max = Math.max(Math.max(this.f19787o.left, i3), this.f19789q.right);
        if (max < this.f19787o.right) {
            canvas.drawRect(max, centerY, this.f19787o.right, i, this.f19792t);
        }
        int max2 = Math.max(i2, this.f19789q.right);
        if (i3 > max2) {
            canvas.drawRect(max2, centerY, i3, i, this.f19791s);
        }
        if (this.f19789q.width() > 0) {
            canvas.drawRect(this.f19789q.left, centerY, this.f19789q.right, i, this.f19790r);
        }
        if (this.f19783U != 0) {
            long[] jArr = (long[]) Assertions.m22991a(this.f19784V);
            boolean[] zArr = (boolean[]) Assertions.m22991a(this.f19785W);
            int i4 = this.f19763A / 2;
            for (int i5 = 0; i5 < this.f19783U; i5++) {
                int min = this.f19787o.left + Math.min(this.f19787o.width() - this.f19763A, Math.max(0, ((int) ((this.f19787o.width() * C2855ab.m22971a(jArr[i5], 0L, this.f19780R)) / this.f19780R)) - i4));
                canvas.drawRect(min, centerY, min + this.f19763A, i, zArr[i5] ? this.f19794v : this.f19793u);
            }
        }
    }

    /* renamed from: b */
    private void m23454b(Canvas canvas) {
        int i;
        if (this.f19780R > 0) {
            int a = C2855ab.m22974a(this.f19789q.right, this.f19789q.left, this.f19787o.right);
            int centerY = this.f19789q.centerY();
            Drawable drawable = this.f19796x;
            if (drawable == null) {
                if (this.f19778P || isFocused()) {
                    i = this.f19766D;
                } else {
                    i = isEnabled() ? this.f19764B : this.f19765C;
                }
                canvas.drawCircle(a, centerY, i / 2, this.f19795w);
                return;
            }
            int intrinsicWidth = drawable.getIntrinsicWidth() / 2;
            int intrinsicHeight = this.f19796x.getIntrinsicHeight() / 2;
            this.f19796x.setBounds(a - intrinsicWidth, centerY - intrinsicHeight, a + intrinsicWidth, centerY + intrinsicHeight);
            this.f19796x.draw(canvas);
        }
    }

    /* renamed from: d */
    private void m23451d() {
        Drawable drawable = this.f19796x;
        if (drawable != null && drawable.isStateful() && this.f19796x.setState(getDrawableState())) {
            invalidate();
        }
    }

    private String getProgressText() {
        return C2855ab.m22950a(this.f19769G, this.f19770H, this.f19781S);
    }

    private long getPositionIncrement() {
        long j = this.f19776N;
        if (j != C2423C.f15137b) {
            return j;
        }
        long j2 = this.f19780R;
        if (j2 == C2423C.f15137b) {
            return 0L;
        }
        return j2 / this.f19775M;
    }

    /* renamed from: a */
    private boolean m23464a(long j) {
        if (this.f19780R <= 0) {
            return false;
        }
        long scrubberPosition = getScrubberPosition();
        this.f19779Q = C2855ab.m22971a(scrubberPosition + j, 0L, this.f19780R);
        if (this.f19779Q == scrubberPosition) {
            return false;
        }
        if (!this.f19778P) {
            m23456b();
        }
        Iterator<TimeBar.AbstractC2831a> it = this.f19772J.iterator();
        while (it.hasNext()) {
            it.next().mo23250b(this, this.f19779Q);
        }
        m23453c();
        return true;
    }

    /* renamed from: a */
    private boolean m23462a(Drawable drawable) {
        return C2855ab.f20360a >= 23 && m23461a(drawable, getLayoutDirection());
    }

    /* renamed from: a */
    private static boolean m23461a(Drawable drawable, int i) {
        return C2855ab.f20360a >= 23 && drawable.setLayoutDirection(i);
    }

    /* renamed from: a */
    private static int m23460a(DisplayMetrics displayMetrics, int i) {
        return (int) ((i * displayMetrics.density) + 0.5f);
    }
}
