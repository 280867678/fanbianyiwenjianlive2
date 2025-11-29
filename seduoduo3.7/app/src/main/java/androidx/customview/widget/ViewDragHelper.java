package androidx.customview.widget;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.annotation.AbstractC0070Px;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import java.util.Arrays;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class ViewDragHelper {

    /* renamed from: a */
    public static final Interpolator f3887a = new Interpolator() { // from class: androidx.customview.widget.ViewDragHelper.1
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };

    /* renamed from: b */
    public int f3888b;

    /* renamed from: c */
    public int f3889c;

    /* renamed from: e */
    public float[] f3891e;

    /* renamed from: f */
    public float[] f3892f;

    /* renamed from: g */
    public float[] f3893g;

    /* renamed from: h */
    public float[] f3894h;

    /* renamed from: i */
    public int[] f3895i;

    /* renamed from: j */
    public int[] f3896j;

    /* renamed from: k */
    public int[] f3897k;

    /* renamed from: l */
    public int f3898l;

    /* renamed from: m */
    public VelocityTracker f3899m;

    /* renamed from: n */
    public float f3900n;

    /* renamed from: o */
    public float f3901o;

    /* renamed from: p */
    public int f3902p;

    /* renamed from: q */
    public int f3903q;

    /* renamed from: r */
    public OverScroller f3904r;

    /* renamed from: s */
    public final Callback f3905s;

    /* renamed from: t */
    public View f3906t;

    /* renamed from: u */
    public boolean f3907u;

    /* renamed from: v */
    public final ViewGroup f3908v;

    /* renamed from: d */
    public int f3890d = -1;

    /* renamed from: w */
    public final Runnable f3909w = new Runnable() { // from class: androidx.customview.widget.ViewDragHelper.2
        @Override // java.lang.Runnable
        public void run() {
            ViewDragHelper.this.m39055f(0);
        }
    };

    /* loaded from: classes.dex */
    public static abstract class Callback {
        /* renamed from: a */
        public int m39051a(int i) {
            return i;
        }

        /* renamed from: a */
        public int mo21599a(@NonNull View view) {
            return 0;
        }

        /* renamed from: a */
        public int mo21450a(@NonNull View view, int i, int i2) {
            return 0;
        }

        /* renamed from: a */
        public void mo36770a(int i, int i2) {
        }

        /* renamed from: a */
        public void mo21451a(@NonNull View view, float f, float f2) {
        }

        /* renamed from: a */
        public void mo21597a(@NonNull View view, int i) {
        }

        /* renamed from: a */
        public void mo21449a(@NonNull View view, int i, int i2, @AbstractC0070Px int i3, @AbstractC0070Px int i4) {
        }

        /* renamed from: b */
        public int mo21448b(@NonNull View view) {
            return 0;
        }

        /* renamed from: b */
        public int mo21446b(@NonNull View view, int i, int i2) {
            return 0;
        }

        /* renamed from: b */
        public void mo38996b(int i, int i2) {
        }

        /* renamed from: b */
        public boolean mo38997b(int i) {
            return false;
        }

        /* renamed from: b */
        public abstract boolean mo21447b(@NonNull View view, int i);

        /* renamed from: c */
        public void mo21445c(int i) {
        }
    }

    public ViewDragHelper(@NonNull Context context, @NonNull ViewGroup viewGroup, @NonNull Callback callback) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        } else if (callback != null) {
            this.f3908v = viewGroup;
            this.f3905s = callback;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            this.f3902p = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
            this.f3889c = viewConfiguration.getScaledTouchSlop();
            this.f3900n = viewConfiguration.getScaledMaximumFlingVelocity();
            this.f3901o = viewConfiguration.getScaledMinimumFlingVelocity();
            this.f3904r = new OverScroller(context, f3887a);
        } else {
            throw new IllegalArgumentException("Callback may not be null");
        }
    }

    /* renamed from: a */
    public static ViewDragHelper m39078a(@NonNull ViewGroup viewGroup, @NonNull Callback callback) {
        return new ViewDragHelper(viewGroup.getContext(), viewGroup, callback);
    }

    /* renamed from: b */
    public void m39075b(float f) {
        this.f3901o = f;
    }

    /* renamed from: c */
    public final void m39066c() {
        float[] fArr = this.f3891e;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f3892f, 0.0f);
            Arrays.fill(this.f3893g, 0.0f);
            Arrays.fill(this.f3894h, 0.0f);
            Arrays.fill(this.f3895i, 0);
            Arrays.fill(this.f3896j, 0);
            Arrays.fill(this.f3897k, 0);
            this.f3898l = 0;
        }
    }

    @Nullable
    /* renamed from: d */
    public View m39062d() {
        return this.f3906t;
    }

    @AbstractC0070Px
    /* renamed from: e */
    public int m39059e() {
        return this.f3902p;
    }

    @AbstractC0070Px
    /* renamed from: f */
    public int m39056f() {
        return this.f3889c;
    }

    /* renamed from: g */
    public int m39054g() {
        return this.f3888b;
    }

    /* renamed from: h */
    public final void m39052h() {
        this.f3899m.computeCurrentVelocity(1000, this.f3900n);
        m39092a(m39091a(this.f3899m.getXVelocity(this.f3890d), this.f3901o, this.f3900n), m39091a(this.f3899m.getYVelocity(this.f3890d), this.f3901o, this.f3900n));
    }

    /* renamed from: a */
    public static ViewDragHelper m39079a(@NonNull ViewGroup viewGroup, float f, @NonNull Callback callback) {
        ViewDragHelper a = m39078a(viewGroup, callback);
        a.f3889c = (int) (a.f3889c * (1.0f / f));
        return a;
    }

    /* renamed from: b */
    public void m39076b() {
        this.f3890d = -1;
        m39066c();
        VelocityTracker velocityTracker = this.f3899m;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f3899m = null;
        }
    }

    /* renamed from: d */
    public boolean m39061d(int i) {
        return ((1 << i) & this.f3898l) != 0;
    }

    /* renamed from: e */
    public boolean m39057e(int i, int i2) {
        if (this.f3907u) {
            return m39070b(i, i2, (int) this.f3899m.getXVelocity(this.f3890d), (int) this.f3899m.getYVelocity(this.f3890d));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* renamed from: f */
    public void m39055f(int i) {
        this.f3908v.removeCallbacks(this.f3909w);
        if (this.f3888b != i) {
            this.f3888b = i;
            this.f3905s.mo21445c(i);
            if (this.f3888b == 0) {
                this.f3906t = null;
            }
        }
    }

    /* renamed from: g */
    public void m39053g(int i) {
        this.f3903q = i;
    }

    /* renamed from: d */
    public boolean m39060d(int i, int i2) {
        return m39081a(this.f3906t, i, i2);
    }

    /* renamed from: a */
    public void m39082a(@NonNull View view, int i) {
        if (view.getParent() == this.f3908v) {
            this.f3906t = view;
            this.f3890d = i;
            this.f3905s.mo21597a(view, i);
            m39055f(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f3908v + ")");
    }

    /* renamed from: b */
    public boolean m39067b(@NonNull View view, int i, int i2) {
        this.f3906t = view;
        this.f3890d = -1;
        boolean b = m39070b(i, i2, 0, 0);
        if (!b && this.f3888b == 0 && this.f3906t != null) {
            this.f3906t = null;
        }
        return b;
    }

    /* renamed from: e */
    public final boolean m39058e(int i) {
        if (m39061d(i)) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    /* renamed from: a */
    public void m39094a() {
        m39076b();
        if (this.f3888b == 2) {
            int currX = this.f3904r.getCurrX();
            int currY = this.f3904r.getCurrY();
            this.f3904r.abortAnimation();
            int currX2 = this.f3904r.getCurrX();
            int currY2 = this.f3904r.getCurrY();
            this.f3905s.mo21449a(this.f3906t, currX2, currY2, currX2 - currX, currY2 - currY);
        }
        m39055f(0);
    }

    /* renamed from: c */
    public final void m39065c(int i) {
        float[] fArr = this.f3891e;
        if (fArr == null || fArr.length <= i) {
            int i2 = i + 1;
            float[] fArr2 = new float[i2];
            float[] fArr3 = new float[i2];
            float[] fArr4 = new float[i2];
            float[] fArr5 = new float[i2];
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int[] iArr3 = new int[i2];
            float[] fArr6 = this.f3891e;
            if (fArr6 != null) {
                System.arraycopy(fArr6, 0, fArr2, 0, fArr6.length);
                float[] fArr7 = this.f3892f;
                System.arraycopy(fArr7, 0, fArr3, 0, fArr7.length);
                float[] fArr8 = this.f3893g;
                System.arraycopy(fArr8, 0, fArr4, 0, fArr8.length);
                float[] fArr9 = this.f3894h;
                System.arraycopy(fArr9, 0, fArr5, 0, fArr9.length);
                int[] iArr4 = this.f3895i;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f3896j;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f3897k;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f3891e = fArr2;
            this.f3892f = fArr3;
            this.f3893g = fArr4;
            this.f3894h = fArr5;
            this.f3895i = iArr;
            this.f3896j = iArr2;
            this.f3897k = iArr3;
        }
    }

    /* renamed from: b */
    public final boolean m39070b(int i, int i2, int i3, int i4) {
        int left = this.f3906t.getLeft();
        int top = this.f3906t.getTop();
        int i5 = i - left;
        int i6 = i2 - top;
        if (i5 == 0 && i6 == 0) {
            this.f3904r.abortAnimation();
            m39055f(0);
            return false;
        }
        this.f3904r.startScroll(left, top, i5, i6, m39080a(this.f3906t, i5, i6, i3, i4));
        m39055f(2);
        return true;
    }

    /* renamed from: a */
    public final int m39080a(View view, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        float f4;
        int a = m39086a(i3, (int) this.f3901o, (int) this.f3900n);
        int a2 = m39086a(i4, (int) this.f3901o, (int) this.f3900n);
        int abs = Math.abs(i);
        int abs2 = Math.abs(i2);
        int abs3 = Math.abs(a);
        int abs4 = Math.abs(a2);
        int i5 = abs3 + abs4;
        int i6 = abs + abs2;
        if (a != 0) {
            f2 = abs3;
            f = i5;
        } else {
            f2 = abs;
            f = i6;
        }
        float f5 = f2 / f;
        if (a2 != 0) {
            f4 = abs4;
            f3 = i5;
        } else {
            f4 = abs2;
            f3 = i6;
        }
        return (int) ((m39071b(i, a, this.f3905s.mo21599a(view)) * f5) + (m39071b(i2, a2, this.f3905s.mo21448b(view)) * (f4 / f3)));
    }

    /* renamed from: b */
    public final int m39071b(int i, int i2, int i3) {
        int i4;
        if (i == 0) {
            return 0;
        }
        int width = this.f3908v.getWidth();
        float f = width / 2;
        float a = f + (m39093a(Math.min(1.0f, Math.abs(i) / width)) * f);
        int abs = Math.abs(i2);
        if (abs > 0) {
            i4 = Math.round(Math.abs(a / abs) * 1000.0f) * 4;
        } else {
            i4 = (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f);
        }
        return Math.min(i4, (int) IjkMediaCodecInfo.RANK_LAST_CHANCE);
    }

    /* renamed from: a */
    public final int m39086a(int i, int i2, int i3) {
        int abs = Math.abs(i);
        if (abs < i2) {
            return 0;
        }
        return abs > i3 ? i > 0 ? i3 : -i3 : i;
    }

    /* renamed from: b */
    public final void m39073b(int i) {
        if (this.f3891e != null && m39061d(i)) {
            this.f3891e[i] = 0.0f;
            this.f3892f[i] = 0.0f;
            this.f3893g[i] = 0.0f;
            this.f3894h[i] = 0.0f;
            this.f3895i[i] = 0;
            this.f3896j[i] = 0;
            this.f3897k[i] = 0;
            this.f3898l = (~(1 << i)) & this.f3898l;
        }
    }

    /* renamed from: a */
    public final float m39091a(float f, float f2, float f3) {
        float abs = Math.abs(f);
        if (abs < f2) {
            return 0.0f;
        }
        return abs > f3 ? f > 0.0f ? f3 : -f3 : f;
    }

    /* renamed from: a */
    public final float m39093a(float f) {
        return (float) Math.sin((f - 0.5f) * 0.47123894f);
    }

    /* renamed from: a */
    public boolean m39077a(boolean z) {
        if (this.f3888b == 2) {
            boolean computeScrollOffset = this.f3904r.computeScrollOffset();
            int currX = this.f3904r.getCurrX();
            int currY = this.f3904r.getCurrY();
            int left = currX - this.f3906t.getLeft();
            int top = currY - this.f3906t.getTop();
            if (left != 0) {
                ViewCompat.m39612d(this.f3906t, left);
            }
            if (top != 0) {
                ViewCompat.m39609e(this.f3906t, top);
            }
            if (!(left == 0 && top == 0)) {
                this.f3905s.mo21449a(this.f3906t, currX, currY, left, top);
            }
            if (computeScrollOffset && currX == this.f3904r.getFinalX() && currY == this.f3904r.getFinalY()) {
                this.f3904r.abortAnimation();
                computeScrollOffset = false;
            }
            if (!computeScrollOffset) {
                if (z) {
                    this.f3908v.post(this.f3909w);
                } else {
                    m39055f(0);
                }
            }
        }
        return this.f3888b == 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00dd, code lost:
        if (r12 != r11) goto L51;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m39063c(@androidx.annotation.NonNull android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.ViewDragHelper.m39063c(android.view.MotionEvent):boolean");
    }

    /* renamed from: b */
    public final void m39074b(float f, float f2, int i) {
        m39065c(i);
        float[] fArr = this.f3891e;
        this.f3893g[i] = f;
        fArr[i] = f;
        float[] fArr2 = this.f3892f;
        this.f3894h[i] = f2;
        fArr2[i] = f2;
        this.f3895i[i] = m39064c((int) f, (int) f2);
        this.f3898l |= 1 << i;
    }

    /* renamed from: b */
    public final void m39069b(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = motionEvent.getPointerId(i);
            if (m39058e(pointerId)) {
                float x = motionEvent.getX(i);
                float y = motionEvent.getY(i);
                this.f3893g[pointerId] = x;
                this.f3894h[pointerId] = y;
            }
        }
    }

    /* renamed from: a */
    public final void m39092a(float f, float f2) {
        this.f3907u = true;
        this.f3905s.mo21451a(this.f3906t, f, f2);
        this.f3907u = false;
        if (this.f3888b == 1) {
            m39055f(0);
        }
    }

    /* renamed from: b */
    public boolean m39068b(View view, int i) {
        if (view == this.f3906t && this.f3890d == i) {
            return true;
        }
        if (view == null || !this.f3905s.mo21447b(view, i)) {
            return false;
        }
        this.f3890d = i;
        m39082a(view, i);
        return true;
    }

    /* renamed from: a */
    public void m39084a(@NonNull MotionEvent motionEvent) {
        int i;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m39076b();
        }
        if (this.f3899m == null) {
            this.f3899m = VelocityTracker.obtain();
        }
        this.f3899m.addMovement(motionEvent);
        int i2 = 0;
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View b = m39072b((int) x, (int) y);
            m39074b(x, y, pointerId);
            m39068b(b, pointerId);
            int i3 = this.f3895i[pointerId];
            int i4 = this.f3903q;
            if ((i3 & i4) != 0) {
                this.f3905s.mo38996b(i3 & i4, pointerId);
            }
        } else if (actionMasked == 1) {
            if (this.f3888b == 1) {
                m39052h();
            }
            m39076b();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                if (this.f3888b == 1) {
                    m39092a(0.0f, 0.0f);
                }
                m39076b();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x2 = motionEvent.getX(actionIndex);
                float y2 = motionEvent.getY(actionIndex);
                m39074b(x2, y2, pointerId2);
                if (this.f3888b == 0) {
                    m39068b(m39072b((int) x2, (int) y2), pointerId2);
                    int i5 = this.f3895i[pointerId2];
                    int i6 = this.f3903q;
                    if ((i5 & i6) != 0) {
                        this.f3905s.mo38996b(i5 & i6, pointerId2);
                    }
                } else if (m39060d((int) x2, (int) y2)) {
                    m39068b(this.f3906t, pointerId2);
                }
            } else if (actionMasked == 6) {
                int pointerId3 = motionEvent.getPointerId(actionIndex);
                if (this.f3888b == 1 && pointerId3 == this.f3890d) {
                    int pointerCount = motionEvent.getPointerCount();
                    while (true) {
                        if (i2 >= pointerCount) {
                            i = -1;
                            break;
                        }
                        int pointerId4 = motionEvent.getPointerId(i2);
                        if (pointerId4 != this.f3890d) {
                            View b2 = m39072b((int) motionEvent.getX(i2), (int) motionEvent.getY(i2));
                            View view = this.f3906t;
                            if (b2 == view && m39068b(view, pointerId4)) {
                                i = this.f3890d;
                                break;
                            }
                        }
                        i2++;
                    }
                    if (i == -1) {
                        m39052h();
                    }
                }
                m39073b(pointerId3);
            }
        } else if (this.f3888b != 1) {
            int pointerCount2 = motionEvent.getPointerCount();
            while (i2 < pointerCount2) {
                int pointerId5 = motionEvent.getPointerId(i2);
                if (m39058e(pointerId5)) {
                    float x3 = motionEvent.getX(i2);
                    float y3 = motionEvent.getY(i2);
                    float f = x3 - this.f3891e[pointerId5];
                    float f2 = y3 - this.f3892f[pointerId5];
                    m39090a(f, f2, pointerId5);
                    if (this.f3888b != 1) {
                        View b3 = m39072b((int) x3, (int) y3);
                        if (m39083a(b3, f, f2) && m39068b(b3, pointerId5)) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                i2++;
            }
            m39069b(motionEvent);
        } else if (m39058e(this.f3890d)) {
            int findPointerIndex = motionEvent.findPointerIndex(this.f3890d);
            float x4 = motionEvent.getX(findPointerIndex);
            float y4 = motionEvent.getY(findPointerIndex);
            float[] fArr = this.f3893g;
            int i7 = this.f3890d;
            int i8 = (int) (x4 - fArr[i7]);
            int i9 = (int) (y4 - this.f3894h[i7]);
            m39085a(this.f3906t.getLeft() + i8, this.f3906t.getTop() + i9, i8, i9);
            m39069b(motionEvent);
        }
    }

    @Nullable
    /* renamed from: b */
    public View m39072b(int i, int i2) {
        for (int childCount = this.f3908v.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f3908v.getChildAt(this.f3905s.m39051a(childCount));
            if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: c */
    public final int m39064c(int i, int i2) {
        int i3 = i < this.f3908v.getLeft() + this.f3902p ? 1 : 0;
        if (i2 < this.f3908v.getTop() + this.f3902p) {
            i3 |= 4;
        }
        if (i > this.f3908v.getRight() - this.f3902p) {
            i3 |= 2;
        }
        return i2 > this.f3908v.getBottom() - this.f3902p ? i3 | 8 : i3;
    }

    /* renamed from: a */
    public final void m39090a(float f, float f2, int i) {
        int i2 = 1;
        if (!m39089a(f, f2, i, 1)) {
            i2 = 0;
        }
        if (m39089a(f2, f, i, 4)) {
            i2 |= 4;
        }
        if (m39089a(f, f2, i, 2)) {
            i2 |= 2;
        }
        if (m39089a(f2, f, i, 8)) {
            i2 |= 8;
        }
        if (i2 != 0) {
            int[] iArr = this.f3896j;
            iArr[i] = iArr[i] | i2;
            this.f3905s.mo36770a(i2, i);
        }
    }

    /* renamed from: a */
    public final boolean m39089a(float f, float f2, int i, int i2) {
        float abs = Math.abs(f);
        float abs2 = Math.abs(f2);
        if ((this.f3895i[i] & i2) != i2 || (this.f3903q & i2) == 0 || (this.f3897k[i] & i2) == i2 || (this.f3896j[i] & i2) == i2) {
            return false;
        }
        int i3 = this.f3889c;
        if (abs <= i3 && abs2 <= i3) {
            return false;
        }
        if (abs >= abs2 * 0.5f || !this.f3905s.mo38997b(i2)) {
            return (this.f3896j[i] & i2) == 0 && abs > ((float) this.f3889c);
        }
        int[] iArr = this.f3897k;
        iArr[i] = iArr[i] | i2;
        return false;
    }

    /* renamed from: a */
    public final boolean m39083a(View view, float f, float f2) {
        if (view == null) {
            return false;
        }
        boolean z = this.f3905s.mo21599a(view) > 0;
        boolean z2 = this.f3905s.mo21448b(view) > 0;
        if (!z || !z2) {
            return z ? Math.abs(f) > ((float) this.f3889c) : z2 && Math.abs(f2) > ((float) this.f3889c);
        }
        int i = this.f3889c;
        return (f * f) + (f2 * f2) > ((float) (i * i));
    }

    /* renamed from: a */
    public boolean m39088a(int i) {
        int length = this.f3891e.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (m39087a(i, i2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public boolean m39087a(int i, int i2) {
        if (!m39061d(i2)) {
            return false;
        }
        boolean z = (i & 1) == 1;
        boolean z2 = (i & 2) == 2;
        float f = this.f3893g[i2] - this.f3891e[i2];
        float f2 = this.f3894h[i2] - this.f3892f[i2];
        if (!z || !z2) {
            return z ? Math.abs(f) > ((float) this.f3889c) : z2 && Math.abs(f2) > ((float) this.f3889c);
        }
        int i3 = this.f3889c;
        return (f * f) + (f2 * f2) > ((float) (i3 * i3));
    }

    /* renamed from: a */
    public final void m39085a(int i, int i2, int i3, int i4) {
        int left = this.f3906t.getLeft();
        int top = this.f3906t.getTop();
        if (i3 != 0) {
            i = this.f3905s.mo21450a(this.f3906t, i, i3);
            ViewCompat.m39612d(this.f3906t, i - left);
        }
        int i5 = i;
        if (i4 != 0) {
            i2 = this.f3905s.mo21446b(this.f3906t, i2, i4);
            ViewCompat.m39609e(this.f3906t, i2 - top);
        }
        int i6 = i2;
        if (i3 != 0 || i4 != 0) {
            this.f3905s.mo21449a(this.f3906t, i5, i6, i5 - left, i6 - top);
        }
    }

    /* renamed from: a */
    public boolean m39081a(@Nullable View view, int i, int i2) {
        return view != null && i >= view.getLeft() && i < view.getRight() && i2 >= view.getTop() && i2 < view.getBottom();
    }
}
