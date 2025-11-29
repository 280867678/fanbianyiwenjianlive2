package com.google.android.exoplayer2.p002ui;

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
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.p002ui.DefaultTimeBar;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import tencent.p681v6.C5817h0;
import tencent.p681v6.C5819i0;
import tencent.p681v6.TimeBar;
import tencent.p774y6.C6958m0;

/* renamed from: com.google.android.exoplayer2.ui.DefaultTimeBar */
/* loaded from: classes.dex */
public class DefaultTimeBar extends View implements TimeBar {

    /* renamed from: A */
    public int f1585A;

    /* renamed from: B */
    public long f1586B;

    /* renamed from: C */
    public int f1587C;

    /* renamed from: D */
    public Rect f1588D;

    /* renamed from: O */
    public ValueAnimator f1589O;

    /* renamed from: P */
    public float f1590P;

    /* renamed from: Q */
    public boolean f1591Q;

    /* renamed from: R */
    public boolean f1592R;

    /* renamed from: S */
    public long f1593S;

    /* renamed from: T */
    public long f1594T;

    /* renamed from: U */
    public long f1595U;

    /* renamed from: V */
    public long f1596V;

    /* renamed from: W */
    public int f1597W;

    /* renamed from: a */
    public final Rect f1598a;

    /* renamed from: a0 */
    public long[] f1599a0;

    /* renamed from: b */
    public final Rect f1600b;

    /* renamed from: b0 */
    public boolean[] f1601b0;

    /* renamed from: c */
    public final Rect f1602c;

    /* renamed from: d */
    public final Rect f1603d;

    /* renamed from: e */
    public final Paint f1604e;

    /* renamed from: f */
    public final Paint f1605f;

    /* renamed from: g */
    public final Paint f1606g;

    /* renamed from: h */
    public final Paint f1607h;

    /* renamed from: i */
    public final Paint f1608i;

    /* renamed from: j */
    public final Paint f1609j;

    /* renamed from: k */
    public final Drawable f1610k;

    /* renamed from: l */
    public final int f1611l;

    /* renamed from: m */
    public final int f1612m;

    /* renamed from: n */
    public final int f1613n;

    /* renamed from: o */
    public final int f1614o;

    /* renamed from: p */
    public final int f1615p;

    /* renamed from: q */
    public final int f1616q;

    /* renamed from: r */
    public final int f1617r;

    /* renamed from: s */
    public final int f1618s;

    /* renamed from: t */
    public final int f1619t;

    /* renamed from: u */
    public final StringBuilder f1620u;

    /* renamed from: v */
    public final Formatter f1621v;

    /* renamed from: w */
    public final Runnable f1622w;

    /* renamed from: x */
    public final CopyOnWriteArraySet<TimeBar.AbstractC5837a> f1623x;

    /* renamed from: y */
    public final Point f1624y;

    /* renamed from: z */
    public final float f1625z;

    public DefaultTimeBar(Context context) {
        this(context, null);
    }

    /* renamed from: c */
    public static int m12007c(float f, int i) {
        return (int) ((i * f) + 0.5f);
    }

    private long getPositionIncrement() {
        long j = this.f1586B;
        if (j != -9223372036854775807L) {
            return j;
        }
        long j2 = this.f1594T;
        if (j2 == -9223372036854775807L) {
            return 0L;
        }
        return j2 / this.f1585A;
    }

    private String getProgressText() {
        return C6958m0.m652A(this.f1620u, this.f1621v, this.f1595U);
    }

    private long getScrubberPosition() {
        if (this.f1600b.width() <= 0 || this.f1594T == -9223372036854775807L) {
            return 0L;
        }
        return (this.f1603d.width() * this.f1594T) / this.f1600b.width();
    }

    @Override // tencent.p681v6.TimeBar
    /* renamed from: a */
    public void mo2394a(long[] jArr, boolean[] zArr, int i) {
        C5817h0.m2460f(i == 0 || !(jArr == null || zArr == null));
        this.f1597W = i;
        this.f1599a0 = jArr;
        this.f1601b0 = zArr;
        m12001i();
    }

    @Override // tencent.p681v6.TimeBar
    /* renamed from: b */
    public void mo2393b(TimeBar.AbstractC5837a aVar) {
        this.f1623x.add(aVar);
    }

    /* renamed from: d */
    public void m12006d(boolean z) {
        if (this.f1589O.isStarted()) {
            this.f1589O.cancel();
        }
        this.f1591Q = z;
        this.f1590P = 0.0f;
        invalidate(this.f1598a);
    }

    @Override // android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        m12000j();
    }

    /* renamed from: e */
    public final void m12005e(float f) {
        Rect rect = this.f1603d;
        Rect rect2 = this.f1600b;
        rect.right = C6958m0.m620i((int) f, rect2.left, rect2.right);
    }

    /* renamed from: f */
    public final boolean m12004f(long j) {
        long j2 = this.f1594T;
        if (j2 <= 0) {
            return false;
        }
        long j3 = this.f1592R ? this.f1593S : this.f1595U;
        long j4 = C6958m0.m619j(j3 + j, 0L, j2);
        if (j4 == j3) {
            return false;
        }
        if (!this.f1592R) {
            m12003g(j4);
        } else {
            m11999k(j4);
        }
        m12001i();
        return true;
    }

    /* renamed from: g */
    public final void m12003g(long j) {
        this.f1593S = j;
        this.f1592R = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator<TimeBar.AbstractC5837a> it = this.f1623x.iterator();
        while (it.hasNext()) {
            it.next().mo2391b(this, j);
        }
    }

    @Override // tencent.p681v6.TimeBar
    public long getPreferredUpdateDelay() {
        int width = (int) (this.f1600b.width() / this.f1625z);
        if (width != 0) {
            long j = this.f1594T;
            if (!(j == 0 || j == -9223372036854775807L)) {
                return j / width;
            }
        }
        return RecyclerView.FOREVER_NS;
    }

    /* renamed from: h */
    public final void m12002h(boolean z) {
        removeCallbacks(this.f1622w);
        this.f1592R = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator<TimeBar.AbstractC5837a> it = this.f1623x.iterator();
        while (it.hasNext()) {
            it.next().mo2390c(this, this.f1593S, z);
        }
    }

    /* renamed from: i */
    public final void m12001i() {
        this.f1602c.set(this.f1600b);
        this.f1603d.set(this.f1600b);
        long j = this.f1592R ? this.f1593S : this.f1595U;
        if (this.f1594T > 0) {
            Rect rect = this.f1602c;
            Rect rect2 = this.f1600b;
            rect.right = Math.min(rect2.left + ((int) ((this.f1600b.width() * this.f1596V) / this.f1594T)), rect2.right);
            int width = (int) ((this.f1600b.width() * j) / this.f1594T);
            Rect rect3 = this.f1603d;
            Rect rect4 = this.f1600b;
            rect3.right = Math.min(rect4.left + width, rect4.right);
        } else {
            Rect rect5 = this.f1602c;
            int i = this.f1600b.left;
            rect5.right = i;
            this.f1603d.right = i;
        }
        invalidate(this.f1598a);
    }

    /* renamed from: j */
    public final void m12000j() {
        Drawable drawable = this.f1610k;
        if (drawable != null && drawable.isStateful() && this.f1610k.setState(getDrawableState())) {
            invalidate();
        }
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f1610k;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    /* renamed from: k */
    public final void m11999k(long j) {
        if (this.f1593S != j) {
            this.f1593S = j;
            Iterator<TimeBar.AbstractC5837a> it = this.f1623x.iterator();
            while (it.hasNext()) {
                it.next().mo2392a(this, j);
            }
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Drawable drawable;
        int i;
        int min;
        canvas.save();
        int height = this.f1600b.height();
        int centerY = this.f1600b.centerY() - (height / 2);
        int i2 = height + centerY;
        if (this.f1594T <= 0) {
            Rect rect = this.f1600b;
            canvas.drawRect(rect.left, centerY, rect.right, i2, this.f1606g);
        } else {
            Rect rect2 = this.f1602c;
            int i3 = rect2.left;
            int i4 = rect2.right;
            int max = Math.max(Math.max(this.f1600b.left, i4), this.f1603d.right);
            int i5 = this.f1600b.right;
            if (max < i5) {
                canvas.drawRect(max, centerY, i5, i2, this.f1606g);
            }
            int max2 = Math.max(i3, this.f1603d.right);
            if (i4 > max2) {
                canvas.drawRect(max2, centerY, i4, i2, this.f1605f);
            }
            if (this.f1603d.width() > 0) {
                Rect rect3 = this.f1603d;
                canvas.drawRect(rect3.left, centerY, rect3.right, i2, this.f1604e);
            }
            if (this.f1597W != 0) {
                long[] jArr = this.f1599a0;
                Objects.requireNonNull(jArr);
                boolean[] zArr = this.f1601b0;
                Objects.requireNonNull(zArr);
                int i6 = this.f1614o / 2;
                for (int i7 = 0; i7 < this.f1597W; i7++) {
                    long j = C6958m0.m619j(jArr[i7], 0L, this.f1594T);
                    Rect rect4 = this.f1600b;
                    canvas.drawRect(Math.min(rect4.width() - this.f1614o, Math.max(0, ((int) ((this.f1600b.width() * j) / this.f1594T)) - i6)) + rect4.left, centerY, min + this.f1614o, i2, zArr[i7] ? this.f1608i : this.f1607h);
                }
            }
        }
        if (this.f1594T > 0) {
            Rect rect5 = this.f1603d;
            int i8 = C6958m0.m620i(rect5.right, rect5.left, this.f1600b.right);
            int centerY2 = this.f1603d.centerY();
            if (this.f1610k == null) {
                if (this.f1592R || isFocused()) {
                    i = this.f1617r;
                } else {
                    i = isEnabled() ? this.f1615p : this.f1616q;
                }
                canvas.drawCircle(i8, centerY2, (int) ((i * this.f1590P) / 2.0f), this.f1609j);
            } else {
                int intrinsicWidth = ((int) (drawable.getIntrinsicWidth() * this.f1590P)) / 2;
                int intrinsicHeight = ((int) (this.f1610k.getIntrinsicHeight() * this.f1590P)) / 2;
                this.f1610k.setBounds(i8 - intrinsicWidth, centerY2 - intrinsicHeight, i8 + intrinsicWidth, centerY2 + intrinsicHeight);
                this.f1610k.draw(canvas);
            }
        }
        canvas.restore();
    }

    @Override // android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (this.f1592R && !z) {
            m12002h(false);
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
        if (this.f1594T > 0) {
            if (C6958m0.f26345a >= 21) {
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
                return;
            }
            accessibilityNodeInfo.addAction(RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT);
            accessibilityNodeInfo.addAction(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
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
            boolean r0 = r4.m12004f(r0)
            if (r0 == 0) goto L30
            java.lang.Runnable r5 = r4.f1622w
            r4.removeCallbacks(r5)
            java.lang.Runnable r5 = r4.f1622w
            r0 = 1000(0x3e8, double:4.94E-321)
            r4.postDelayed(r5, r0)
            return r3
        L27:
            boolean r0 = r4.f1592R
            if (r0 == 0) goto L30
            r5 = 0
            r4.m12002h(r5)
            return r3
        L30:
            boolean r5 = super.onKeyDown(r5, r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.p002ui.DefaultTimeBar.onKeyDown(int, android.view.KeyEvent):boolean");
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        Rect rect;
        int i7 = i3 - i;
        int i8 = i4 - i2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = i7 - getPaddingRight();
        int i9 = this.f1591Q ? 0 : this.f1618s;
        if (this.f1613n == 1) {
            i6 = (i8 - getPaddingBottom()) - this.f1612m;
            int i10 = this.f1611l;
            i5 = ((i8 - getPaddingBottom()) - i10) - Math.max(i9 - (i10 / 2), 0);
        } else {
            i6 = (i8 - this.f1612m) / 2;
            i5 = (i8 - this.f1611l) / 2;
        }
        this.f1598a.set(paddingLeft, i6, paddingRight, this.f1612m + i6);
        Rect rect2 = this.f1600b;
        Rect rect3 = this.f1598a;
        rect2.set(rect3.left + i9, i5, rect3.right - i9, this.f1611l + i5);
        if (C6958m0.f26345a >= 29 && !((rect = this.f1588D) != null && rect.width() == i7 && this.f1588D.height() == i8)) {
            Rect rect4 = new Rect(0, 0, i7, i8);
            this.f1588D = rect4;
            setSystemGestureExclusionRects(Collections.singletonList(rect4));
        }
        m12001i();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == 0) {
            size = this.f1612m;
        } else if (mode != 1073741824) {
            size = Math.min(this.f1612m, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        m12000j();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        Drawable drawable = this.f1610k;
        if (drawable != null) {
            if (C6958m0.f26345a >= 23 && drawable.setLayoutDirection(i)) {
                invalidate();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0033, code lost:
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
            if (r0 == 0) goto L89
            long r2 = r7.f1594T
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 > 0) goto L11
            goto L89
        L11:
            android.graphics.Point r0 = r7.f1624y
            float r2 = r8.getX()
            int r2 = (int) r2
            float r3 = r8.getY()
            int r3 = (int) r3
            r0.set(r2, r3)
            android.graphics.Point r0 = r7.f1624y
            int r2 = r0.x
            int r0 = r0.y
            int r3 = r8.getAction()
            r4 = 1
            if (r3 == 0) goto L6c
            r5 = 3
            if (r3 == r4) goto L5d
            r6 = 2
            if (r3 == r6) goto L36
            if (r3 == r5) goto L5d
            goto L89
        L36:
            boolean r8 = r7.f1592R
            if (r8 == 0) goto L89
            int r8 = r7.f1619t
            if (r0 >= r8) goto L49
            int r8 = r7.f1587C
            int r8 = tencent.p583s1.outline.m3593x(r2, r8, r5, r8)
            float r8 = (float) r8
            r7.m12005e(r8)
            goto L4f
        L49:
            r7.f1587C = r2
            float r8 = (float) r2
            r7.m12005e(r8)
        L4f:
            long r0 = r7.getScrubberPosition()
            r7.m11999k(r0)
            r7.m12001i()
            r7.invalidate()
            return r4
        L5d:
            boolean r0 = r7.f1592R
            if (r0 == 0) goto L89
            int r8 = r8.getAction()
            if (r8 != r5) goto L68
            r1 = r4
        L68:
            r7.m12002h(r1)
            return r4
        L6c:
            float r8 = (float) r2
            float r0 = (float) r0
            android.graphics.Rect r2 = r7.f1598a
            int r3 = (int) r8
            int r0 = (int) r0
            boolean r0 = r2.contains(r3, r0)
            if (r0 == 0) goto L89
            r7.m12005e(r8)
            long r0 = r7.getScrubberPosition()
            r7.m12003g(r0)
            r7.m12001i()
            r7.invalidate()
            return r4
        L89:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.p002ui.DefaultTimeBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i, Bundle bundle) {
        if (super.performAccessibilityAction(i, bundle)) {
            return true;
        }
        if (this.f1594T <= 0) {
            return false;
        }
        if (i == 8192) {
            if (m12004f(-getPositionIncrement())) {
                m12002h(false);
            }
        } else if (i != 4096) {
            return false;
        } else {
            if (m12004f(getPositionIncrement())) {
                m12002h(false);
            }
        }
        sendAccessibilityEvent(4);
        return true;
    }

    public void setAdMarkerColor(int i) {
        this.f1607h.setColor(i);
        invalidate(this.f1598a);
    }

    public void setBufferedColor(int i) {
        this.f1605f.setColor(i);
        invalidate(this.f1598a);
    }

    @Override // tencent.p681v6.TimeBar
    public void setBufferedPosition(long j) {
        this.f1596V = j;
        m12001i();
    }

    @Override // tencent.p681v6.TimeBar
    public void setDuration(long j) {
        this.f1594T = j;
        if (this.f1592R && j == -9223372036854775807L) {
            m12002h(true);
        }
        m12001i();
    }

    @Override // android.view.View, tencent.p681v6.TimeBar
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (this.f1592R && !z) {
            m12002h(true);
        }
    }

    public void setKeyCountIncrement(int i) {
        C5817h0.m2460f(i > 0);
        this.f1585A = i;
        this.f1586B = -9223372036854775807L;
    }

    public void setKeyTimeIncrement(long j) {
        C5817h0.m2460f(j > 0);
        this.f1585A = -1;
        this.f1586B = j;
    }

    public void setPlayedAdMarkerColor(int i) {
        this.f1608i.setColor(i);
        invalidate(this.f1598a);
    }

    public void setPlayedColor(int i) {
        this.f1604e.setColor(i);
        invalidate(this.f1598a);
    }

    @Override // tencent.p681v6.TimeBar
    public void setPosition(long j) {
        this.f1595U = j;
        setContentDescription(getProgressText());
        m12001i();
    }

    public void setScrubberColor(int i) {
        this.f1609j.setColor(i);
        invalidate(this.f1598a);
    }

    public void setUnplayedColor(int i) {
        this.f1606g.setColor(i);
        invalidate(this.f1598a);
    }

    public DefaultTimeBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DefaultTimeBar(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, attributeSet, 0);
    }

    public DefaultTimeBar(Context context, AttributeSet attributeSet, int i, AttributeSet attributeSet2, int i2) {
        super(context, attributeSet, i);
        this.f1598a = new Rect();
        this.f1600b = new Rect();
        this.f1602c = new Rect();
        this.f1603d = new Rect();
        Paint paint = new Paint();
        this.f1604e = paint;
        Paint paint2 = new Paint();
        this.f1605f = paint2;
        Paint paint3 = new Paint();
        this.f1606g = paint3;
        Paint paint4 = new Paint();
        this.f1607h = paint4;
        Paint paint5 = new Paint();
        this.f1608i = paint5;
        Paint paint6 = new Paint();
        this.f1609j = paint6;
        paint6.setAntiAlias(true);
        this.f1623x = new CopyOnWriteArraySet<>();
        this.f1624y = new Point();
        float f = context.getResources().getDisplayMetrics().density;
        this.f1625z = f;
        this.f1619t = m12007c(f, -50);
        int c = m12007c(f, 4);
        int c2 = m12007c(f, 26);
        int c3 = m12007c(f, 4);
        int c4 = m12007c(f, 12);
        int c5 = m12007c(f, 0);
        int c6 = m12007c(f, 16);
        if (attributeSet2 != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, C5819i0.f22368b, i, i2);
            try {
                Drawable drawable = obtainStyledAttributes.getDrawable(10);
                this.f1610k = drawable;
                if (drawable != null) {
                    int i3 = C6958m0.f26345a;
                    if (i3 >= 23) {
                        int layoutDirection = getLayoutDirection();
                        if (i3 < 23 || !drawable.setLayoutDirection(layoutDirection)) {
                        }
                    }
                    c2 = Math.max(drawable.getMinimumHeight(), c2);
                }
                this.f1611l = obtainStyledAttributes.getDimensionPixelSize(3, c);
                this.f1612m = obtainStyledAttributes.getDimensionPixelSize(12, c2);
                this.f1613n = obtainStyledAttributes.getInt(2, 0);
                this.f1614o = obtainStyledAttributes.getDimensionPixelSize(1, c3);
                this.f1615p = obtainStyledAttributes.getDimensionPixelSize(11, c4);
                this.f1616q = obtainStyledAttributes.getDimensionPixelSize(8, c5);
                this.f1617r = obtainStyledAttributes.getDimensionPixelSize(9, c6);
                int i4 = obtainStyledAttributes.getInt(6, -1);
                int i5 = obtainStyledAttributes.getInt(7, -1);
                int i6 = obtainStyledAttributes.getInt(4, -855638017);
                int i7 = obtainStyledAttributes.getInt(13, 872415231);
                int i8 = obtainStyledAttributes.getInt(0, -1291845888);
                int i9 = obtainStyledAttributes.getInt(5, 872414976);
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
            this.f1611l = c;
            this.f1612m = c2;
            this.f1613n = 0;
            this.f1614o = c3;
            this.f1615p = c4;
            this.f1616q = c5;
            this.f1617r = c6;
            paint.setColor(-1);
            paint6.setColor(-1);
            paint2.setColor(-855638017);
            paint3.setColor(872415231);
            paint4.setColor(-1291845888);
            paint5.setColor(872414976);
            this.f1610k = null;
        }
        StringBuilder sb = new StringBuilder();
        this.f1620u = sb;
        this.f1621v = new Formatter(sb, Locale.getDefault());
        this.f1622w = new Runnable() { // from class: tencent.v6.b
            @Override // java.lang.Runnable
            public final void run() {
                DefaultTimeBar.this.m12002h(false);
            }
        };
        Drawable drawable2 = this.f1610k;
        if (drawable2 != null) {
            this.f1618s = (drawable2.getMinimumWidth() + 1) / 2;
        } else {
            this.f1618s = (Math.max(this.f1616q, Math.max(this.f1615p, this.f1617r)) + 1) / 2;
        }
        this.f1590P = 1.0f;
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f1589O = valueAnimator;
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: tencent.v6.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                DefaultTimeBar defaultTimeBar = DefaultTimeBar.this;
                Objects.requireNonNull(defaultTimeBar);
                defaultTimeBar.f1590P = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                defaultTimeBar.invalidate(defaultTimeBar.f1598a);
            }
        });
        this.f1594T = -9223372036854775807L;
        this.f1586B = -9223372036854775807L;
        this.f1585A = 20;
        setFocusable(true);
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }
}
