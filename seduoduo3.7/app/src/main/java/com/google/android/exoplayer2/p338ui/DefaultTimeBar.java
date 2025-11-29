package com.google.android.exoplayer2.p338ui;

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
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.p338ui.DefaultTimeBar;
import com.google.android.exoplayer2.p338ui.TimeBar;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: com.google.android.exoplayer2.ui.DefaultTimeBar */
/* loaded from: classes.dex */
public class DefaultTimeBar extends View implements TimeBar {

    /* renamed from: A */
    public int f18694A;

    /* renamed from: B */
    public long f18695B;

    /* renamed from: C */
    public int f18696C;

    /* renamed from: D */
    public Rect f18697D;

    /* renamed from: E */
    public ValueAnimator f18698E;

    /* renamed from: F */
    public float f18699F;

    /* renamed from: G */
    public boolean f18700G;

    /* renamed from: H */
    public boolean f18701H;

    /* renamed from: I */
    public long f18702I;

    /* renamed from: J */
    public long f18703J;

    /* renamed from: K */
    public long f18704K;

    /* renamed from: L */
    public long f18705L;

    /* renamed from: M */
    public int f18706M;
    @Nullable

    /* renamed from: N */
    public long[] f18707N;
    @Nullable

    /* renamed from: O */
    public boolean[] f18708O;

    /* renamed from: a */
    public final Rect f18709a;

    /* renamed from: b */
    public final Rect f18710b;

    /* renamed from: c */
    public final Rect f18711c;

    /* renamed from: d */
    public final Rect f18712d;

    /* renamed from: e */
    public final Paint f18713e;

    /* renamed from: f */
    public final Paint f18714f;

    /* renamed from: g */
    public final Paint f18715g;

    /* renamed from: h */
    public final Paint f18716h;

    /* renamed from: i */
    public final Paint f18717i;

    /* renamed from: j */
    public final Paint f18718j;
    @Nullable

    /* renamed from: k */
    public final Drawable f18719k;

    /* renamed from: l */
    public final int f18720l;

    /* renamed from: m */
    public final int f18721m;

    /* renamed from: n */
    public final int f18722n;

    /* renamed from: o */
    public final int f18723o;

    /* renamed from: p */
    public final int f18724p;

    /* renamed from: q */
    public final int f18725q;

    /* renamed from: r */
    public final int f18726r;

    /* renamed from: s */
    public final int f18727s;

    /* renamed from: t */
    public final int f18728t;

    /* renamed from: u */
    public final StringBuilder f18729u;

    /* renamed from: v */
    public final Formatter f18730v;

    /* renamed from: w */
    public final Runnable f18731w;

    /* renamed from: x */
    public final CopyOnWriteArraySet<TimeBar.OnScrubListener> f18732x;

    /* renamed from: y */
    public final Point f18733y;

    /* renamed from: z */
    public final float f18734z;

    public DefaultTimeBar(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public static int m26414a(float f, int i) {
        return (int) ((i * f) + 0.5f);
    }

    /* renamed from: b */
    public static int m26404b(float f, int i) {
        return (int) (i / f);
    }

    private long getPositionIncrement() {
        long j = this.f18695B;
        if (j != -9223372036854775807L) {
            return j;
        }
        long j2 = this.f18703J;
        if (j2 == -9223372036854775807L) {
            return 0L;
        }
        return j2 / this.f18694A;
    }

    private String getProgressText() {
        return Util.m25328a(this.f18729u, this.f18730v, this.f18704K);
    }

    private long getScrubberPosition() {
        if (this.f18710b.width() <= 0 || this.f18703J == -9223372036854775807L) {
            return 0L;
        }
        return (this.f18712d.width() * this.f18703J) / this.f18710b.width();
    }

    /* renamed from: a */
    public /* synthetic */ void m26417a() {
        m26401b(false);
    }

    /* renamed from: b */
    public void m26405b() {
        if (this.f18698E.isStarted()) {
            this.f18698E.cancel();
        }
        this.f18700G = false;
        this.f18699F = 1.0f;
        invalidate(this.f18709a);
    }

    /* renamed from: c */
    public void m26399c(long j) {
        if (this.f18698E.isStarted()) {
            this.f18698E.cancel();
        }
        this.f18700G = false;
        this.f18698E.setFloatValues(this.f18699F, 1.0f);
        this.f18698E.setDuration(j);
        this.f18698E.start();
    }

    /* renamed from: d */
    public final void m26397d(long j) {
        this.f18702I = j;
        this.f18701H = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator<TimeBar.OnScrubListener> it = this.f18732x.iterator();
        while (it.hasNext()) {
            it.next().mo26050b(this, j);
        }
    }

    @Override // android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        m26398d();
    }

    /* renamed from: e */
    public final void m26396e(long j) {
        if (this.f18702I != j) {
            this.f18702I = j;
            Iterator<TimeBar.OnScrubListener> it = this.f18732x.iterator();
            while (it.hasNext()) {
                it.next().mo26052a(this, j);
            }
        }
    }

    @Override // com.google.android.exoplayer2.p338ui.TimeBar
    public long getPreferredUpdateDelay() {
        int b = m26404b(this.f18734z, this.f18710b.width());
        if (b != 0) {
            long j = this.f18703J;
            if (!(j == 0 || j == -9223372036854775807L)) {
                return j / b;
            }
        }
        return Long.MAX_VALUE;
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f18719k;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        m26402b(canvas);
        m26410a(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public void onFocusChanged(boolean z, int i, @Nullable Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (this.f18701H && !z) {
            m26401b(false);
        }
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
        if (this.f18703J > 0) {
            if (Util.f19577a >= 21) {
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
                return;
            }
            accessibilityNodeInfo.addAction(4096);
            accessibilityNodeInfo.addAction(8192);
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
            if (r0 == 0) goto L30
            long r0 = r4.getPositionIncrement()
            r2 = 66
            r3 = 1
            if (r5 == r2) goto L27
            switch(r5) {
                case 21: goto L13;
                case 22: goto L14;
                case 23: goto L27;
                default: goto L12;
            }
        L12:
            goto L30
        L13:
            long r0 = -r0
        L14:
            boolean r0 = r4.m26403b(r0)
            if (r0 == 0) goto L30
            java.lang.Runnable r5 = r4.f18731w
            r4.removeCallbacks(r5)
            java.lang.Runnable r5 = r4.f18731w
            r0 = 1000(0x3e8, double:4.94E-321)
            r4.postDelayed(r5, r0)
            return r3
        L27:
            boolean r0 = r4.f18701H
            if (r0 == 0) goto L30
            r5 = 0
            r4.m26401b(r5)
            return r3
        L30:
            boolean r5 = super.onKeyDown(r5, r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.p338ui.DefaultTimeBar.onKeyDown(int, android.view.KeyEvent):boolean");
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7 = i3 - i;
        int i8 = i4 - i2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = i7 - getPaddingRight();
        int i9 = this.f18700G ? 0 : this.f18727s;
        if (this.f18722n == 1) {
            i6 = (i8 - getPaddingBottom()) - this.f18721m;
            int i10 = this.f18720l;
            i5 = ((i8 - getPaddingBottom()) - i10) - Math.max(i9 - (i10 / 2), 0);
        } else {
            i6 = (i8 - this.f18721m) / 2;
            i5 = (i8 - this.f18720l) / 2;
        }
        this.f18709a.set(paddingLeft, i6, paddingRight, this.f18721m + i6);
        Rect rect = this.f18710b;
        Rect rect2 = this.f18709a;
        rect.set(rect2.left + i9, i5, rect2.right - i9, this.f18720l + i5);
        if (Util.f19577a >= 29) {
            m26413a(i7, i8);
        }
        m26400c();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == 0) {
            size = this.f18721m;
        } else if (mode != 1073741824) {
            size = Math.min(this.f18721m, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        m26398d();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        Drawable drawable = this.f18719k;
        if (drawable != null && m26408a(drawable, i)) {
            invalidate();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
        if (r3 != 3) goto L32;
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
            if (r0 == 0) goto L76
            long r2 = r7.f18703J
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 > 0) goto L10
            goto L76
        L10:
            android.graphics.Point r0 = r7.m26407a(r8)
            int r2 = r0.x
            int r0 = r0.y
            int r3 = r8.getAction()
            r4 = 1
            if (r3 == 0) goto L5d
            r5 = 3
            if (r3 == r4) goto L4e
            r6 = 2
            if (r3 == r6) goto L28
            if (r3 == r5) goto L4e
            goto L76
        L28:
            boolean r8 = r7.f18701H
            if (r8 == 0) goto L76
            int r8 = r7.f18728t
            if (r0 >= r8) goto L3a
            int r8 = r7.f18696C
            int r2 = r2 - r8
            int r2 = r2 / r5
            int r8 = r8 + r2
            float r8 = (float) r8
            r7.m26416a(r8)
            goto L40
        L3a:
            r7.f18696C = r2
            float r8 = (float) r2
            r7.m26416a(r8)
        L40:
            long r0 = r7.getScrubberPosition()
            r7.m26396e(r0)
            r7.m26400c()
            r7.invalidate()
            return r4
        L4e:
            boolean r0 = r7.f18701H
            if (r0 == 0) goto L76
            int r8 = r8.getAction()
            if (r8 != r5) goto L59
            r1 = 1
        L59:
            r7.m26401b(r1)
            return r4
        L5d:
            float r8 = (float) r2
            float r0 = (float) r0
            boolean r0 = r7.m26415a(r8, r0)
            if (r0 == 0) goto L76
            r7.m26416a(r8)
            long r0 = r7.getScrubberPosition()
            r7.m26397d(r0)
            r7.m26400c()
            r7.invalidate()
            return r4
        L76:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.p338ui.DefaultTimeBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i, @Nullable Bundle bundle) {
        if (super.performAccessibilityAction(i, bundle)) {
            return true;
        }
        if (this.f18703J <= 0) {
            return false;
        }
        if (i == 8192) {
            if (m26403b(-getPositionIncrement())) {
                m26401b(false);
            }
        } else if (i != 4096) {
            return false;
        } else {
            if (m26403b(getPositionIncrement())) {
                m26401b(false);
            }
        }
        sendAccessibilityEvent(4);
        return true;
    }

    public void setAdMarkerColor(@ColorInt int i) {
        this.f18716h.setColor(i);
        invalidate(this.f18709a);
    }

    public void setBufferedColor(@ColorInt int i) {
        this.f18714f.setColor(i);
        invalidate(this.f18709a);
    }

    @Override // com.google.android.exoplayer2.p338ui.TimeBar
    public void setBufferedPosition(long j) {
        this.f18705L = j;
        m26400c();
    }

    @Override // com.google.android.exoplayer2.p338ui.TimeBar
    public void setDuration(long j) {
        this.f18703J = j;
        if (this.f18701H && j == -9223372036854775807L) {
            m26401b(true);
        }
        m26400c();
    }

    @Override // android.view.View, com.google.android.exoplayer2.p338ui.TimeBar
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (this.f18701H && !z) {
            m26401b(true);
        }
    }

    public void setKeyCountIncrement(int i) {
        Assertions.m25714a(i > 0);
        this.f18694A = i;
        this.f18695B = -9223372036854775807L;
    }

    public void setKeyTimeIncrement(long j) {
        Assertions.m25714a(j > 0);
        this.f18694A = -1;
        this.f18695B = j;
    }

    public void setPlayedAdMarkerColor(@ColorInt int i) {
        this.f18717i.setColor(i);
        invalidate(this.f18709a);
    }

    public void setPlayedColor(@ColorInt int i) {
        this.f18713e.setColor(i);
        invalidate(this.f18709a);
    }

    @Override // com.google.android.exoplayer2.p338ui.TimeBar
    public void setPosition(long j) {
        this.f18704K = j;
        setContentDescription(getProgressText());
        m26400c();
    }

    public void setScrubberColor(@ColorInt int i) {
        this.f18718j.setColor(i);
        invalidate(this.f18709a);
    }

    public void setUnplayedColor(@ColorInt int i) {
        this.f18715g.setColor(i);
        invalidate(this.f18709a);
    }

    public DefaultTimeBar(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public /* synthetic */ void m26411a(ValueAnimator valueAnimator) {
        this.f18699F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        invalidate(this.f18709a);
    }

    public DefaultTimeBar(Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, attributeSet);
    }

    public DefaultTimeBar(Context context, @Nullable AttributeSet attributeSet, int i, @Nullable AttributeSet attributeSet2) {
        this(context, attributeSet, i, attributeSet2, 0);
    }

    /* renamed from: a */
    public void m26406a(boolean z) {
        if (this.f18698E.isStarted()) {
            this.f18698E.cancel();
        }
        this.f18700G = z;
        this.f18699F = 0.0f;
        invalidate(this.f18709a);
    }

    public DefaultTimeBar(Context context, @Nullable AttributeSet attributeSet, int i, @Nullable AttributeSet attributeSet2, int i2) {
        super(context, attributeSet, i);
        this.f18709a = new Rect();
        this.f18710b = new Rect();
        this.f18711c = new Rect();
        this.f18712d = new Rect();
        this.f18713e = new Paint();
        this.f18714f = new Paint();
        this.f18715g = new Paint();
        this.f18716h = new Paint();
        this.f18717i = new Paint();
        this.f18718j = new Paint();
        this.f18718j.setAntiAlias(true);
        this.f18732x = new CopyOnWriteArraySet<>();
        this.f18733y = new Point();
        this.f18734z = context.getResources().getDisplayMetrics().density;
        this.f18728t = m26414a(this.f18734z, -50);
        int a = m26414a(this.f18734z, 4);
        int a2 = m26414a(this.f18734z, 26);
        int a3 = m26414a(this.f18734z, 4);
        int a4 = m26414a(this.f18734z, 12);
        int a5 = m26414a(this.f18734z, 0);
        int a6 = m26414a(this.f18734z, 16);
        if (attributeSet2 != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, C3120R.styleable.DefaultTimeBar, i, i2);
            try {
                this.f18719k = obtainStyledAttributes.getDrawable(C3120R.styleable.DefaultTimeBar_scrubber_drawable);
                if (this.f18719k != null) {
                    m26409a(this.f18719k);
                    a2 = Math.max(this.f18719k.getMinimumHeight(), a2);
                }
                this.f18720l = obtainStyledAttributes.getDimensionPixelSize(C3120R.styleable.DefaultTimeBar_bar_height, a);
                this.f18721m = obtainStyledAttributes.getDimensionPixelSize(C3120R.styleable.DefaultTimeBar_touch_target_height, a2);
                this.f18722n = obtainStyledAttributes.getInt(C3120R.styleable.DefaultTimeBar_bar_gravity, 0);
                this.f18723o = obtainStyledAttributes.getDimensionPixelSize(C3120R.styleable.DefaultTimeBar_ad_marker_width, a3);
                this.f18724p = obtainStyledAttributes.getDimensionPixelSize(C3120R.styleable.DefaultTimeBar_scrubber_enabled_size, a4);
                this.f18725q = obtainStyledAttributes.getDimensionPixelSize(C3120R.styleable.DefaultTimeBar_scrubber_disabled_size, a5);
                this.f18726r = obtainStyledAttributes.getDimensionPixelSize(C3120R.styleable.DefaultTimeBar_scrubber_dragged_size, a6);
                int i3 = obtainStyledAttributes.getInt(C3120R.styleable.DefaultTimeBar_played_color, -1);
                int i4 = obtainStyledAttributes.getInt(C3120R.styleable.DefaultTimeBar_scrubber_color, -1);
                int i5 = obtainStyledAttributes.getInt(C3120R.styleable.DefaultTimeBar_buffered_color, -855638017);
                int i6 = obtainStyledAttributes.getInt(C3120R.styleable.DefaultTimeBar_unplayed_color, 872415231);
                int i7 = obtainStyledAttributes.getInt(C3120R.styleable.DefaultTimeBar_ad_marker_color, -1291845888);
                int i8 = obtainStyledAttributes.getInt(C3120R.styleable.DefaultTimeBar_played_ad_marker_color, 872414976);
                this.f18713e.setColor(i3);
                this.f18718j.setColor(i4);
                this.f18714f.setColor(i5);
                this.f18715g.setColor(i6);
                this.f18716h.setColor(i7);
                this.f18717i.setColor(i8);
            } finally {
                obtainStyledAttributes.recycle();
            }
        } else {
            this.f18720l = a;
            this.f18721m = a2;
            this.f18722n = 0;
            this.f18723o = a3;
            this.f18724p = a4;
            this.f18725q = a5;
            this.f18726r = a6;
            this.f18713e.setColor(-1);
            this.f18718j.setColor(-1);
            this.f18714f.setColor(-855638017);
            this.f18715g.setColor(872415231);
            this.f18716h.setColor(-1291845888);
            this.f18717i.setColor(872414976);
            this.f18719k = null;
        }
        this.f18729u = new StringBuilder();
        this.f18730v = new Formatter(this.f18729u, Locale.getDefault());
        this.f18731w = new Runnable() { // from class: c.b.a.a.n.e
            @Override // java.lang.Runnable
            public final void run() {
                DefaultTimeBar.this.m26417a();
            }
        };
        Drawable drawable = this.f18719k;
        if (drawable != null) {
            this.f18727s = (drawable.getMinimumWidth() + 1) / 2;
        } else {
            this.f18727s = (Math.max(this.f18725q, Math.max(this.f18724p, this.f18726r)) + 1) / 2;
        }
        this.f18699F = 1.0f;
        this.f18698E = new ValueAnimator();
        this.f18698E.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: c.b.a.a.n.f
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                DefaultTimeBar.this.m26411a(valueAnimator);
            }
        });
        this.f18703J = -9223372036854775807L;
        this.f18695B = -9223372036854775807L;
        this.f18694A = 20;
        setFocusable(true);
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    /* renamed from: b */
    public final void m26401b(boolean z) {
        removeCallbacks(this.f18731w);
        this.f18701H = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator<TimeBar.OnScrubListener> it = this.f18732x.iterator();
        while (it.hasNext()) {
            it.next().mo26051a(this, this.f18702I, z);
        }
    }

    /* renamed from: c */
    public final void m26400c() {
        this.f18711c.set(this.f18710b);
        this.f18712d.set(this.f18710b);
        long j = this.f18701H ? this.f18702I : this.f18704K;
        if (this.f18703J > 0) {
            int width = (int) ((this.f18710b.width() * this.f18705L) / this.f18703J);
            Rect rect = this.f18711c;
            Rect rect2 = this.f18710b;
            rect.right = Math.min(rect2.left + width, rect2.right);
            int width2 = (int) ((this.f18710b.width() * j) / this.f18703J);
            Rect rect3 = this.f18712d;
            Rect rect4 = this.f18710b;
            rect3.right = Math.min(rect4.left + width2, rect4.right);
        } else {
            Rect rect5 = this.f18711c;
            int i = this.f18710b.left;
            rect5.right = i;
            this.f18712d.right = i;
        }
        invalidate(this.f18709a);
    }

    /* renamed from: d */
    public final void m26398d() {
        Drawable drawable = this.f18719k;
        if (drawable != null && drawable.isStateful() && this.f18719k.setState(getDrawableState())) {
            invalidate();
        }
    }

    /* renamed from: a */
    public void m26412a(long j) {
        if (this.f18698E.isStarted()) {
            this.f18698E.cancel();
        }
        this.f18698E.setFloatValues(this.f18699F, 0.0f);
        this.f18698E.setDuration(j);
        this.f18698E.start();
    }

    @Override // com.google.android.exoplayer2.p338ui.TimeBar
    /* renamed from: a */
    public void mo26054a(TimeBar.OnScrubListener onScrubListener) {
        Assertions.m25717a(onScrubListener);
        this.f18732x.add(onScrubListener);
    }

    /* renamed from: b */
    public final boolean m26403b(long j) {
        if (this.f18703J <= 0) {
            return false;
        }
        long j2 = this.f18701H ? this.f18702I : this.f18704K;
        long b = Util.m25302b(j2 + j, 0L, this.f18703J);
        if (b == j2) {
            return false;
        }
        if (!this.f18701H) {
            m26397d(b);
        } else {
            m26396e(b);
        }
        m26400c();
        return true;
    }

    @Override // com.google.android.exoplayer2.p338ui.TimeBar
    /* renamed from: a */
    public void mo26053a(@Nullable long[] jArr, @Nullable boolean[] zArr, int i) {
        Assertions.m25714a(i == 0 || !(jArr == null || zArr == null));
        this.f18706M = i;
        this.f18707N = jArr;
        this.f18708O = zArr;
        m26400c();
    }

    /* renamed from: a */
    public final void m26416a(float f) {
        Rect rect = this.f18712d;
        Rect rect2 = this.f18710b;
        rect.right = Util.m25361a((int) f, rect2.left, rect2.right);
    }

    /* renamed from: b */
    public final void m26402b(Canvas canvas) {
        int height = this.f18710b.height();
        int centerY = this.f18710b.centerY() - (height / 2);
        int i = height + centerY;
        if (this.f18703J <= 0) {
            Rect rect = this.f18710b;
            canvas.drawRect(rect.left, centerY, rect.right, i, this.f18715g);
            return;
        }
        Rect rect2 = this.f18711c;
        int i2 = rect2.left;
        int i3 = rect2.right;
        int max = Math.max(Math.max(this.f18710b.left, i3), this.f18712d.right);
        int i4 = this.f18710b.right;
        if (max < i4) {
            canvas.drawRect(max, centerY, i4, i, this.f18715g);
        }
        int max2 = Math.max(i2, this.f18712d.right);
        if (i3 > max2) {
            canvas.drawRect(max2, centerY, i3, i, this.f18714f);
        }
        if (this.f18712d.width() > 0) {
            Rect rect3 = this.f18712d;
            canvas.drawRect(rect3.left, centerY, rect3.right, i, this.f18713e);
        }
        if (this.f18706M != 0) {
            long[] jArr = this.f18707N;
            Assertions.m25717a(jArr);
            long[] jArr2 = jArr;
            boolean[] zArr = this.f18708O;
            Assertions.m25717a(zArr);
            boolean[] zArr2 = zArr;
            int i5 = this.f18723o / 2;
            for (int i6 = 0; i6 < this.f18706M; i6++) {
                long b = Util.m25302b(jArr2[i6], 0L, this.f18703J);
                Rect rect4 = this.f18710b;
                int min = rect4.left + Math.min(rect4.width() - this.f18723o, Math.max(0, ((int) ((this.f18710b.width() * b) / this.f18703J)) - i5));
                canvas.drawRect(min, centerY, min + this.f18723o, i, zArr2[i6] ? this.f18717i : this.f18716h);
            }
        }
    }

    /* renamed from: a */
    public final Point m26407a(MotionEvent motionEvent) {
        this.f18733y.set((int) motionEvent.getX(), (int) motionEvent.getY());
        return this.f18733y;
    }

    /* renamed from: a */
    public final boolean m26415a(float f, float f2) {
        return this.f18709a.contains((int) f, (int) f2);
    }

    /* renamed from: a */
    public final void m26410a(Canvas canvas) {
        int i;
        if (this.f18703J > 0) {
            Rect rect = this.f18712d;
            int a = Util.m25361a(rect.right, rect.left, this.f18710b.right);
            int centerY = this.f18712d.centerY();
            Drawable drawable = this.f18719k;
            if (drawable == null) {
                if (this.f18701H || isFocused()) {
                    i = this.f18726r;
                } else {
                    i = isEnabled() ? this.f18724p : this.f18725q;
                }
                canvas.drawCircle(a, centerY, (int) ((i * this.f18699F) / 2.0f), this.f18718j);
                return;
            }
            int intrinsicWidth = ((int) (drawable.getIntrinsicWidth() * this.f18699F)) / 2;
            int intrinsicHeight = ((int) (this.f18719k.getIntrinsicHeight() * this.f18699F)) / 2;
            this.f18719k.setBounds(a - intrinsicWidth, centerY - intrinsicHeight, a + intrinsicWidth, centerY + intrinsicHeight);
            this.f18719k.draw(canvas);
        }
    }

    /* renamed from: a */
    public final void m26413a(int i, int i2) {
        Rect rect = this.f18697D;
        if (rect == null || rect.width() != i || this.f18697D.height() != i2) {
            this.f18697D = new Rect(0, 0, i, i2);
            setSystemGestureExclusionRects(Collections.singletonList(this.f18697D));
        }
    }

    /* renamed from: a */
    public final boolean m26409a(Drawable drawable) {
        return Util.f19577a >= 23 && m26408a(drawable, getLayoutDirection());
    }

    /* renamed from: a */
    public static boolean m26408a(Drawable drawable, int i) {
        return Util.f19577a >= 23 && drawable.setLayoutDirection(i);
    }
}
