package com.google.android.exoplayer2.p217ui;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0237k;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import co.tinode.tinodesdk.basic.PopupList;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.p217ui.AbstractC6731g;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: com.google.android.exoplayer2.ui.DefaultTimeBar */
/* loaded from: classes4.dex */
public class DefaultTimeBar extends View implements AbstractC6731g {

    /* renamed from: a */
    public static final int f21873a = 4;

    /* renamed from: b */
    public static final int f21874b = 26;

    /* renamed from: c */
    public static final int f21875c = 4;

    /* renamed from: d */
    public static final int f21876d = 12;

    /* renamed from: e */
    public static final int f21877e = 0;

    /* renamed from: f */
    public static final int f21878f = 16;

    /* renamed from: g */
    public static final int f21879g = -1;

    /* renamed from: h */
    public static final int f21880h = -1291845888;

    /* renamed from: i */
    private static final int f21881i = -50;

    /* renamed from: j */
    private static final int f21882j = 3;

    /* renamed from: k */
    private static final long f21883k = 1000;

    /* renamed from: l */
    private static final int f21884l = 20;

    /* renamed from: m */
    private static final String f21885m = "android.widget.SeekBar";

    /* renamed from: A */
    private final int f21886A;

    /* renamed from: B */
    private final int f21887B;

    /* renamed from: C */
    private final int f21888C;

    /* renamed from: D */
    private final int f21889D;

    /* renamed from: E */
    private final int f21890E;

    /* renamed from: F */
    private final int f21891F;

    /* renamed from: G */
    private final StringBuilder f21892G;

    /* renamed from: H */
    private final Formatter f21893H;

    /* renamed from: I */
    private final Runnable f21894I;

    /* renamed from: M */
    private int f21898M;

    /* renamed from: N */
    private long f21899N;

    /* renamed from: O */
    private int f21900O;

    /* renamed from: P */
    private boolean f21901P;

    /* renamed from: Q */
    private long f21902Q;

    /* renamed from: R */
    private long f21903R;

    /* renamed from: S */
    private long f21904S;

    /* renamed from: T */
    private long f21905T;

    /* renamed from: U */
    private int f21906U;
    @AbstractC0209ag

    /* renamed from: V */
    private long[] f21907V;
    @AbstractC0209ag

    /* renamed from: W */
    private boolean[] f21908W;
    @AbstractC0209ag

    /* renamed from: x */
    private final Drawable f21919x;

    /* renamed from: y */
    private final int f21920y;

    /* renamed from: z */
    private final int f21921z;

    /* renamed from: n */
    private final Rect f21909n = new Rect();

    /* renamed from: o */
    private final Rect f21910o = new Rect();

    /* renamed from: p */
    private final Rect f21911p = new Rect();

    /* renamed from: q */
    private final Rect f21912q = new Rect();

    /* renamed from: r */
    private final Paint f21913r = new Paint();

    /* renamed from: s */
    private final Paint f21914s = new Paint();

    /* renamed from: t */
    private final Paint f21915t = new Paint();

    /* renamed from: u */
    private final Paint f21916u = new Paint();

    /* renamed from: v */
    private final Paint f21917v = new Paint();

    /* renamed from: w */
    private final Paint f21918w = new Paint();

    /* renamed from: J */
    private final CopyOnWriteArraySet<AbstractC6731g.AbstractC6732a> f21895J = new CopyOnWriteArraySet<>();

    /* renamed from: K */
    private final int[] f21896K = new int[2];

    /* renamed from: L */
    private final Point f21897L = new Point();

    /* renamed from: a */
    public static int m48298a(int i) {
        return i | (-16777216);
    }

    /* renamed from: b */
    public static int m48288b(int i) {
        return (i & 16777215) | 855638016;
    }

    /* renamed from: c */
    public static int m48285c(int i) {
        return (i & 16777215) | PopupList.DEFAULT_NORMAL_BACKGROUND_COLOR;
    }

    /* renamed from: d */
    public static int m48283d(int i) {
        return (i & 16777215) | 855638016;
    }

    public DefaultTimeBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21918w.setAntiAlias(true);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.f21891F = m48293a(displayMetrics, (int) f21881i);
        int a = m48293a(displayMetrics, 4);
        int a2 = m48293a(displayMetrics, 26);
        int a3 = m48293a(displayMetrics, 4);
        int a4 = m48293a(displayMetrics, 12);
        int a5 = m48293a(displayMetrics, 0);
        int a6 = m48293a(displayMetrics, 16);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C6709R.styleable.DefaultTimeBar, 0, 0);
            try {
                this.f21919x = obtainStyledAttributes.getDrawable(C6709R.styleable.DefaultTimeBar_scrubber_drawable);
                if (this.f21919x != null) {
                    m48295a(this.f21919x);
                    a2 = Math.max(this.f21919x.getMinimumHeight(), a2);
                }
                this.f21920y = obtainStyledAttributes.getDimensionPixelSize(C6709R.styleable.DefaultTimeBar_bar_height, a);
                this.f21921z = obtainStyledAttributes.getDimensionPixelSize(C6709R.styleable.DefaultTimeBar_touch_target_height, a2);
                this.f21886A = obtainStyledAttributes.getDimensionPixelSize(C6709R.styleable.DefaultTimeBar_ad_marker_width, a3);
                this.f21887B = obtainStyledAttributes.getDimensionPixelSize(C6709R.styleable.DefaultTimeBar_scrubber_enabled_size, a4);
                this.f21888C = obtainStyledAttributes.getDimensionPixelSize(C6709R.styleable.DefaultTimeBar_scrubber_disabled_size, a5);
                this.f21889D = obtainStyledAttributes.getDimensionPixelSize(C6709R.styleable.DefaultTimeBar_scrubber_dragged_size, a6);
                int i = obtainStyledAttributes.getInt(C6709R.styleable.DefaultTimeBar_played_color, -1);
                int i2 = obtainStyledAttributes.getInt(C6709R.styleable.DefaultTimeBar_scrubber_color, m48298a(i));
                int i3 = obtainStyledAttributes.getInt(C6709R.styleable.DefaultTimeBar_buffered_color, m48285c(i));
                int i4 = obtainStyledAttributes.getInt(C6709R.styleable.DefaultTimeBar_unplayed_color, m48288b(i));
                int i5 = obtainStyledAttributes.getInt(C6709R.styleable.DefaultTimeBar_ad_marker_color, f21880h);
                int i6 = obtainStyledAttributes.getInt(C6709R.styleable.DefaultTimeBar_played_ad_marker_color, m48283d(i5));
                this.f21913r.setColor(i);
                this.f21918w.setColor(i2);
                this.f21914s.setColor(i3);
                this.f21915t.setColor(i4);
                this.f21916u.setColor(i5);
                this.f21917v.setColor(i6);
            } finally {
                obtainStyledAttributes.recycle();
            }
        } else {
            this.f21920y = a;
            this.f21921z = a2;
            this.f21886A = a3;
            this.f21887B = a4;
            this.f21888C = a5;
            this.f21889D = a6;
            this.f21913r.setColor(-1);
            this.f21918w.setColor(m48298a(-1));
            this.f21914s.setColor(m48285c(-1));
            this.f21915t.setColor(m48288b(-1));
            this.f21916u.setColor(f21880h);
            this.f21919x = null;
        }
        this.f21892G = new StringBuilder();
        this.f21893H = new Formatter(this.f21892G, Locale.getDefault());
        this.f21894I = new Runnable() { // from class: com.google.android.exoplayer2.ui.DefaultTimeBar.1
            @Override // java.lang.Runnable
            public void run() {
                DefaultTimeBar.this.m48290a(false);
            }
        };
        Drawable drawable = this.f21919x;
        if (drawable != null) {
            this.f21890E = (drawable.getMinimumWidth() + 1) / 2;
        } else {
            this.f21890E = (Math.max(this.f21888C, Math.max(this.f21887B, this.f21889D)) + 1) / 2;
        }
        this.f21903R = C6011c.f17743b;
        this.f21899N = C6011c.f17743b;
        this.f21898M = 20;
        setFocusable(true);
        if (C6812ad.f22479a >= 16) {
            m48301a();
        }
    }

    public void setPlayedColor(@AbstractC0237k int i) {
        this.f21913r.setColor(i);
        invalidate(this.f21909n);
    }

    public void setScrubberColor(@AbstractC0237k int i) {
        this.f21918w.setColor(i);
        invalidate(this.f21909n);
    }

    public void setBufferedColor(@AbstractC0237k int i) {
        this.f21914s.setColor(i);
        invalidate(this.f21909n);
    }

    public void setUnplayedColor(@AbstractC0237k int i) {
        this.f21915t.setColor(i);
        invalidate(this.f21909n);
    }

    public void setAdMarkerColor(@AbstractC0237k int i) {
        this.f21916u.setColor(i);
        invalidate(this.f21909n);
    }

    public void setPlayedAdMarkerColor(@AbstractC0237k int i) {
        this.f21917v.setColor(i);
        invalidate(this.f21909n);
    }

    @Override // com.google.android.exoplayer2.p217ui.AbstractC6731g
    public void addListener(AbstractC6731g.AbstractC6732a aVar) {
        this.f21895J.add(aVar);
    }

    @Override // com.google.android.exoplayer2.p217ui.AbstractC6731g
    public void removeListener(AbstractC6731g.AbstractC6732a aVar) {
        this.f21895J.remove(aVar);
    }

    @Override // com.google.android.exoplayer2.p217ui.AbstractC6731g
    public void setKeyTimeIncrement(long j) {
        C6808a.m47824a(j > 0);
        this.f21898M = -1;
        this.f21899N = j;
    }

    @Override // com.google.android.exoplayer2.p217ui.AbstractC6731g
    public void setKeyCountIncrement(int i) {
        C6808a.m47824a(i > 0);
        this.f21898M = i;
        this.f21899N = C6011c.f17743b;
    }

    @Override // com.google.android.exoplayer2.p217ui.AbstractC6731g
    public void setPosition(long j) {
        this.f21904S = j;
        setContentDescription(getProgressText());
        m48286c();
    }

    @Override // com.google.android.exoplayer2.p217ui.AbstractC6731g
    public void setBufferedPosition(long j) {
        this.f21905T = j;
        m48286c();
    }

    @Override // com.google.android.exoplayer2.p217ui.AbstractC6731g
    public void setDuration(long j) {
        this.f21903R = j;
        if (this.f21901P && j == C6011c.f17743b) {
            m48290a(true);
        }
        m48286c();
    }

    @Override // com.google.android.exoplayer2.p217ui.AbstractC6731g
    public void setAdGroupTimesMs(@AbstractC0209ag long[] jArr, @AbstractC0209ag boolean[] zArr, int i) {
        C6808a.m47824a(i == 0 || !(jArr == null || zArr == null));
        this.f21906U = i;
        this.f21907V = jArr;
        this.f21908W = zArr;
        m48286c();
    }

    @Override // android.view.View, com.google.android.exoplayer2.p217ui.AbstractC6731g
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (this.f21901P && !z) {
            m48290a(true);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        m48296a(canvas);
        m48287b(canvas);
        canvas.restore();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0026, code lost:
        if (r3 != 3) goto L36;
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
            if (r0 == 0) goto L90
            long r2 = r7.f21903R
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 > 0) goto L11
            goto L90
        L11:
            android.graphics.Point r0 = r7.m48292a(r8)
            int r2 = r0.x
            int r0 = r0.y
            int r3 = r8.getAction()
            r4 = 1
            if (r3 == 0) goto L75
            r5 = 3
            if (r3 == r4) goto L66
            r6 = 2
            if (r3 == r6) goto L29
            if (r3 == r5) goto L66
            goto L90
        L29:
            boolean r8 = r7.f21901P
            if (r8 == 0) goto L90
            int r8 = r7.f21891F
            if (r0 >= r8) goto L3b
            int r8 = r7.f21900O
            int r2 = r2 - r8
            int r2 = r2 / r5
            int r8 = r8 + r2
            float r8 = (float) r8
            r7.m48300a(r8)
            goto L41
        L3b:
            r7.f21900O = r2
            float r8 = (float) r2
            r7.m48300a(r8)
        L41:
            long r0 = r7.getScrubberPosition()
            r7.f21902Q = r0
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.ui.g$a> r8 = r7.f21895J
            java.util.Iterator r8 = r8.iterator()
        L4d:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L5f
            java.lang.Object r0 = r8.next()
            com.google.android.exoplayer2.ui.g$a r0 = (com.google.android.exoplayer2.p217ui.AbstractC6731g.AbstractC6732a) r0
            long r1 = r7.f21902Q
            r0.mo48092b(r7, r1)
            goto L4d
        L5f:
            r7.m48286c()
            r7.invalidate()
            return r4
        L66:
            boolean r0 = r7.f21901P
            if (r0 == 0) goto L90
            int r8 = r8.getAction()
            if (r8 != r5) goto L71
            r1 = 1
        L71:
            r7.m48290a(r1)
            return r4
        L75:
            float r8 = (float) r2
            float r0 = (float) r0
            boolean r0 = r7.m48299a(r8, r0)
            if (r0 == 0) goto L90
            r7.m48300a(r8)
            r7.m48289b()
            long r0 = r7.getScrubberPosition()
            r7.f21902Q = r0
            r7.m48286c()
            r7.invalidate()
            return r4
        L90:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.p217ui.DefaultTimeBar.onTouchEvent(android.view.MotionEvent):boolean");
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
            if (r0 == 0) goto L36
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
            goto L36
        L13:
            long r0 = -r0
        L14:
            boolean r0 = r4.m48297a(r0)
            if (r0 == 0) goto L36
            java.lang.Runnable r5 = r4.f21894I
            r4.removeCallbacks(r5)
            java.lang.Runnable r5 = r4.f21894I
            r0 = 1000(0x3e8, double:4.94E-321)
            r4.postDelayed(r5, r0)
            return r3
        L27:
            boolean r0 = r4.f21901P
            if (r0 == 0) goto L36
            java.lang.Runnable r5 = r4.f21894I
            r4.removeCallbacks(r5)
            java.lang.Runnable r5 = r4.f21894I
            r5.run()
            return r3
        L36:
            boolean r5 = super.onKeyDown(r5, r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.p217ui.DefaultTimeBar.onKeyDown(int, android.view.KeyEvent):boolean");
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        m48284d();
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f21919x;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == 0) {
            size = this.f21921z;
        } else if (mode != 1073741824) {
            size = Math.min(this.f21921z, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        m48284d();
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = ((i4 - i2) - this.f21921z) / 2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = (i3 - i) - getPaddingRight();
        int i6 = this.f21921z;
        int i7 = ((i6 - this.f21920y) / 2) + i5;
        this.f21909n.set(paddingLeft, i5, paddingRight, i6 + i5);
        this.f21910o.set(this.f21909n.left + this.f21890E, i7, this.f21909n.right - this.f21890E, this.f21920y + i7);
        m48286c();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        Drawable drawable = this.f21919x;
        if (drawable != null && m48294a(drawable, i)) {
            invalidate();
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 4) {
            accessibilityEvent.getText().add(getProgressText());
        }
        accessibilityEvent.setClassName(f21885m);
    }

    @Override // android.view.View
    @TargetApi(21)
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(f21885m);
        accessibilityNodeInfo.setContentDescription(getProgressText());
        if (this.f21903R > 0) {
            if (C6812ad.f22479a >= 21) {
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
            } else if (C6812ad.f22479a >= 16) {
                accessibilityNodeInfo.addAction(4096);
                accessibilityNodeInfo.addAction(8192);
            }
        }
    }

    @Override // android.view.View
    @TargetApi(16)
    public boolean performAccessibilityAction(int i, @AbstractC0209ag Bundle bundle) {
        if (super.performAccessibilityAction(i, bundle)) {
            return true;
        }
        if (this.f21903R <= 0) {
            return false;
        }
        if (i == 8192) {
            if (m48297a(-getPositionIncrement())) {
                m48290a(false);
            }
        } else if (i != 4096) {
            return false;
        } else {
            if (m48297a(getPositionIncrement())) {
                m48290a(false);
            }
        }
        sendAccessibilityEvent(4);
        return true;
    }

    @TargetApi(16)
    /* renamed from: a */
    private void m48301a() {
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    /* renamed from: b */
    private void m48289b() {
        this.f21901P = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator<AbstractC6731g.AbstractC6732a> it2 = this.f21895J.iterator();
        while (it2.hasNext()) {
            it2.next().mo48094a(this, getScrubberPosition());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m48290a(boolean z) {
        this.f21901P = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator<AbstractC6731g.AbstractC6732a> it2 = this.f21895J.iterator();
        while (it2.hasNext()) {
            it2.next().mo48093a(this, getScrubberPosition(), z);
        }
    }

    /* renamed from: c */
    private void m48286c() {
        this.f21911p.set(this.f21910o);
        this.f21912q.set(this.f21910o);
        long j = this.f21901P ? this.f21902Q : this.f21904S;
        if (this.f21903R > 0) {
            this.f21911p.right = Math.min(this.f21910o.left + ((int) ((this.f21910o.width() * this.f21905T) / this.f21903R)), this.f21910o.right);
            this.f21912q.right = Math.min(this.f21910o.left + ((int) ((this.f21910o.width() * j) / this.f21903R)), this.f21910o.right);
        } else {
            this.f21911p.right = this.f21910o.left;
            this.f21912q.right = this.f21910o.left;
        }
        invalidate(this.f21909n);
    }

    /* renamed from: a */
    private void m48300a(float f) {
        this.f21912q.right = C6812ad.m47797a((int) f, this.f21910o.left, this.f21910o.right);
    }

    /* renamed from: a */
    private Point m48292a(MotionEvent motionEvent) {
        getLocationOnScreen(this.f21896K);
        this.f21897L.set(((int) motionEvent.getRawX()) - this.f21896K[0], ((int) motionEvent.getRawY()) - this.f21896K[1]);
        return this.f21897L;
    }

    private long getScrubberPosition() {
        if (this.f21910o.width() <= 0 || this.f21903R == C6011c.f17743b) {
            return 0L;
        }
        return (this.f21912q.width() * this.f21903R) / this.f21910o.width();
    }

    /* renamed from: a */
    private boolean m48299a(float f, float f2) {
        return this.f21909n.contains((int) f, (int) f2);
    }

    /* renamed from: a */
    private void m48296a(Canvas canvas) {
        int height = this.f21910o.height();
        int centerY = this.f21910o.centerY() - (height / 2);
        int i = height + centerY;
        if (this.f21903R <= 0) {
            canvas.drawRect(this.f21910o.left, centerY, this.f21910o.right, i, this.f21915t);
            return;
        }
        int i2 = this.f21911p.left;
        int i3 = this.f21911p.right;
        int max = Math.max(Math.max(this.f21910o.left, i3), this.f21912q.right);
        if (max < this.f21910o.right) {
            canvas.drawRect(max, centerY, this.f21910o.right, i, this.f21915t);
        }
        int max2 = Math.max(i2, this.f21912q.right);
        if (i3 > max2) {
            canvas.drawRect(max2, centerY, i3, i, this.f21914s);
        }
        if (this.f21912q.width() > 0) {
            canvas.drawRect(this.f21912q.left, centerY, this.f21912q.right, i, this.f21913r);
        }
        if (this.f21906U != 0) {
            long[] jArr = (long[]) C6808a.m47828a(this.f21907V);
            boolean[] zArr = (boolean[]) C6808a.m47828a(this.f21908W);
            int i4 = this.f21886A / 2;
            for (int i5 = 0; i5 < this.f21906U; i5++) {
                int min = this.f21910o.left + Math.min(this.f21910o.width() - this.f21886A, Math.max(0, ((int) ((this.f21910o.width() * C6812ad.m47794a(jArr[i5], 0L, this.f21903R)) / this.f21903R)) - i4));
                canvas.drawRect(min, centerY, min + this.f21886A, i, zArr[i5] ? this.f21917v : this.f21916u);
            }
        }
    }

    /* renamed from: b */
    private void m48287b(Canvas canvas) {
        int i;
        if (this.f21903R > 0) {
            int a = C6812ad.m47797a(this.f21912q.right, this.f21912q.left, this.f21910o.right);
            int centerY = this.f21912q.centerY();
            Drawable drawable = this.f21919x;
            if (drawable == null) {
                if (this.f21901P || isFocused()) {
                    i = this.f21889D;
                } else {
                    i = isEnabled() ? this.f21887B : this.f21888C;
                }
                canvas.drawCircle(a, centerY, i / 2, this.f21918w);
                return;
            }
            int intrinsicWidth = drawable.getIntrinsicWidth() / 2;
            int intrinsicHeight = this.f21919x.getIntrinsicHeight() / 2;
            this.f21919x.setBounds(a - intrinsicWidth, centerY - intrinsicHeight, a + intrinsicWidth, centerY + intrinsicHeight);
            this.f21919x.draw(canvas);
        }
    }

    /* renamed from: d */
    private void m48284d() {
        Drawable drawable = this.f21919x;
        if (drawable != null && drawable.isStateful() && this.f21919x.setState(getDrawableState())) {
            invalidate();
        }
    }

    private String getProgressText() {
        return C6812ad.m47773a(this.f21892G, this.f21893H, this.f21904S);
    }

    private long getPositionIncrement() {
        long j = this.f21899N;
        if (j != C6011c.f17743b) {
            return j;
        }
        long j2 = this.f21903R;
        if (j2 == C6011c.f17743b) {
            return 0L;
        }
        return j2 / this.f21898M;
    }

    /* renamed from: a */
    private boolean m48297a(long j) {
        if (this.f21903R <= 0) {
            return false;
        }
        long scrubberPosition = getScrubberPosition();
        this.f21902Q = C6812ad.m47794a(scrubberPosition + j, 0L, this.f21903R);
        if (this.f21902Q == scrubberPosition) {
            return false;
        }
        if (!this.f21901P) {
            m48289b();
        }
        Iterator<AbstractC6731g.AbstractC6732a> it2 = this.f21895J.iterator();
        while (it2.hasNext()) {
            it2.next().mo48092b(this, this.f21902Q);
        }
        m48286c();
        return true;
    }

    /* renamed from: a */
    private boolean m48295a(Drawable drawable) {
        return C6812ad.f22479a >= 23 && m48294a(drawable, getLayoutDirection());
    }

    /* renamed from: a */
    private static boolean m48294a(Drawable drawable, int i) {
        return C6812ad.f22479a >= 23 && drawable.setLayoutDirection(i);
    }

    /* renamed from: a */
    private static int m48293a(DisplayMetrics displayMetrics, int i) {
        return (int) ((i * displayMetrics.density) + 0.5f);
    }
}
