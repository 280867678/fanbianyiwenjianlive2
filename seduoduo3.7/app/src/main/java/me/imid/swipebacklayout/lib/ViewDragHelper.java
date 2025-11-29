package me.imid.swipebacklayout.lib;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.VelocityTrackerCompat;
import androidx.core.widget.ScrollerCompat;
import java.util.Arrays;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class ViewDragHelper {

    /* renamed from: a */
    public static final Interpolator f41009a = new Interpolator() { // from class: me.imid.swipebacklayout.lib.ViewDragHelper.1
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };

    /* renamed from: b */
    public int f41010b;

    /* renamed from: c */
    public int f41011c;

    /* renamed from: e */
    public float[] f41013e;

    /* renamed from: f */
    public float[] f41014f;

    /* renamed from: g */
    public float[] f41015g;

    /* renamed from: h */
    public float[] f41016h;

    /* renamed from: i */
    public int[] f41017i;

    /* renamed from: j */
    public int[] f41018j;

    /* renamed from: k */
    public int[] f41019k;

    /* renamed from: l */
    public int f41020l;
    @Nullable

    /* renamed from: m */
    public VelocityTracker f41021m;

    /* renamed from: n */
    public float f41022n;

    /* renamed from: o */
    public float f41023o;

    /* renamed from: p */
    public int f41024p;

    /* renamed from: q */
    public int f41025q;

    /* renamed from: r */
    public ScrollerCompat f41026r;
    @Nullable

    /* renamed from: s */
    public final Callback f41027s;
    @Nullable

    /* renamed from: t */
    public View f41028t;

    /* renamed from: u */
    public boolean f41029u;
    @Nullable

    /* renamed from: v */
    public final ViewGroup f41030v;

    /* renamed from: d */
    public int f41012d = -1;

    /* renamed from: w */
    public final Runnable f41031w = new Runnable() { // from class: me.imid.swipebacklayout.lib.ViewDragHelper.2
        @Override // java.lang.Runnable
        public void run() {
            ViewDragHelper.this.m3574d(0);
        }
    };

    /* loaded from: classes.dex */
    public static abstract class Callback {
        /* renamed from: a */
        public int m3568a(int i) {
            return i;
        }

        /* renamed from: a */
        public int mo3566a(View view) {
            return 0;
        }

        /* renamed from: a */
        public int mo3563a(View view, int i, int i2) {
            return 0;
        }

        /* renamed from: a */
        public void m3567a(int i, int i2) {
        }

        /* renamed from: a */
        public void mo3565a(View view, float f, float f2) {
        }

        /* renamed from: a */
        public void m3564a(View view, int i) {
        }

        /* renamed from: a */
        public void mo3562a(View view, int i, int i2, int i3, int i4) {
        }

        /* renamed from: b */
        public int mo3559b(View view) {
            return 0;
        }

        /* renamed from: b */
        public int mo3557b(View view, int i, int i2) {
            return 0;
        }

        /* renamed from: b */
        public void m3560b(int i, int i2) {
        }

        /* renamed from: b */
        public boolean m3561b(int i) {
            return false;
        }

        /* renamed from: b */
        public abstract boolean mo3558b(View view, int i);

        /* renamed from: c */
        public void mo3556c(int i) {
        }
    }

    public ViewDragHelper(@NonNull Context context, @Nullable ViewGroup viewGroup, @Nullable Callback callback) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        } else if (callback != null) {
            this.f41030v = viewGroup;
            this.f41027s = callback;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            this.f41024p = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
            this.f41011c = viewConfiguration.getScaledTouchSlop();
            this.f41022n = viewConfiguration.getScaledMaximumFlingVelocity();
            this.f41023o = viewConfiguration.getScaledMinimumFlingVelocity();
            this.f41026r = ScrollerCompat.m39201a(context, f41009a);
        } else {
            throw new IllegalArgumentException("Callback may not be null");
        }
    }

    @NonNull
    /* renamed from: a */
    public static ViewDragHelper m3592a(@NonNull ViewGroup viewGroup, Callback callback) {
        return new ViewDragHelper(viewGroup.getContext(), viewGroup, callback);
    }

    /* renamed from: b */
    public void m3589b(float f) {
        this.f41022n = f;
    }

    /* renamed from: c */
    public void m3579c(float f) {
        this.f41023o = f;
    }

    /* renamed from: d */
    public void m3574d(int i) {
        if (this.f41010b != i) {
            this.f41010b = i;
            this.f41027s.mo3556c(i);
            if (i == 0) {
                this.f41028t = null;
            }
        }
    }

    /* renamed from: e */
    public void m3572e(int i) {
        this.f41024p = i;
    }

    /* renamed from: f */
    public void m3570f(int i) {
        this.f41025q = i;
    }

    /* renamed from: a */
    public void m3595a(@NonNull View view, int i) {
        if (view.getParent() == this.f41030v) {
            this.f41028t = view;
            this.f41012d = i;
            this.f41027s.m3564a(view, i);
            m3574d(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f41030v + ")");
    }

    /* renamed from: b */
    public boolean m3581b(View view, int i, int i2) {
        this.f41028t = view;
        this.f41012d = -1;
        return m3584b(i, i2, 0, 0);
    }

    /* renamed from: c */
    public int m3580c() {
        return this.f41010b;
    }

    /* renamed from: e */
    public boolean m3571e(int i, int i2) {
        return m3578c(i2) && (i & this.f41017i[i2]) != 0;
    }

    /* renamed from: f */
    public boolean m3569f(int i, int i2) {
        if (this.f41029u) {
            return m3584b(i, i2, (int) VelocityTrackerCompat.m39678a(this.f41021m, this.f41012d), (int) VelocityTrackerCompat.m39677b(this.f41021m, this.f41012d));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* renamed from: c */
    public boolean m3578c(int i) {
        return ((1 << i) & this.f41020l) != 0;
    }

    /* renamed from: c */
    public boolean m3576c(@NonNull MotionEvent motionEvent) {
        View b;
        View b2;
        int b3 = MotionEventCompat.m39711b(motionEvent);
        int a = MotionEventCompat.m39713a(motionEvent);
        if (b3 == 0) {
            m3607a();
        }
        if (this.f41021m == null) {
            this.f41021m = VelocityTracker.obtain();
        }
        this.f41021m.addMovement(motionEvent);
        if (b3 != 0) {
            if (b3 != 1) {
                if (b3 == 2) {
                    int c = MotionEventCompat.m39709c(motionEvent);
                    for (int i = 0; i < c; i++) {
                        int b4 = MotionEventCompat.m39710b(motionEvent, i);
                        float c2 = MotionEventCompat.m39708c(motionEvent, i);
                        float d = MotionEventCompat.m39707d(motionEvent, i);
                        float f = c2 - this.f41013e[b4];
                        float f2 = d - this.f41014f[b4];
                        m3603a(f, f2, b4);
                        if (this.f41010b == 1 || ((b = m3586b((int) c2, (int) d)) != null && m3596a(b, f, f2) && m3582b(b, b4))) {
                            break;
                        }
                    }
                    m3583b(motionEvent);
                } else if (b3 != 3) {
                    if (b3 == 5) {
                        int b5 = MotionEventCompat.m39710b(motionEvent, a);
                        float c3 = MotionEventCompat.m39708c(motionEvent, a);
                        float d2 = MotionEventCompat.m39707d(motionEvent, a);
                        m3588b(c3, d2, b5);
                        int i2 = this.f41010b;
                        if (i2 == 0) {
                            int i3 = this.f41017i[b5];
                            int i4 = this.f41025q;
                            if ((i3 & i4) != 0) {
                                this.f41027s.m3560b(i3 & i4, b5);
                            }
                        } else if (i2 == 2 && (b2 = m3586b((int) c3, (int) d2)) == this.f41028t) {
                            m3582b(b2, b5);
                        }
                    } else if (b3 == 6) {
                        m3601a(MotionEventCompat.m39710b(motionEvent, a));
                    }
                }
            }
            m3607a();
        } else {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int b6 = MotionEventCompat.m39710b(motionEvent, 0);
            m3588b(x, y, b6);
            View b7 = m3586b((int) x, (int) y);
            if (b7 == this.f41028t && this.f41010b == 2) {
                m3582b(b7, b6);
            }
            int i5 = this.f41017i[b6];
            int i6 = this.f41025q;
            if ((i5 & i6) != 0) {
                this.f41027s.m3560b(i5 & i6, b6);
            }
        }
        return this.f41010b == 1;
    }

    /* renamed from: b */
    public final boolean m3584b(int i, int i2, int i3, int i4) {
        int left = this.f41028t.getLeft();
        int top = this.f41028t.getTop();
        int i5 = i - left;
        int i6 = i2 - top;
        if (i5 == 0 && i6 == 0) {
            this.f41026r.m39203a();
            m3574d(0);
            return false;
        }
        this.f41026r.m39202a(left, top, i5, i6, m3593a(this.f41028t, i5, i6, i3, i4));
        m3574d(2);
        return true;
    }

    /* renamed from: d */
    public final void m3575d() {
        this.f41021m.computeCurrentVelocity(1000, this.f41022n);
        m3605a(m3604a(VelocityTrackerCompat.m39678a(this.f41021m, this.f41012d), this.f41023o, this.f41022n), m3604a(VelocityTrackerCompat.m39677b(this.f41021m, this.f41012d), this.f41023o, this.f41022n));
    }

    /* renamed from: a */
    public void m3607a() {
        this.f41012d = -1;
        m3590b();
        VelocityTracker velocityTracker = this.f41021m;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f41021m = null;
        }
    }

    /* renamed from: b */
    public final int m3585b(int i, int i2, int i3) {
        int i4;
        if (i == 0) {
            return 0;
        }
        int width = this.f41030v.getWidth();
        float f = width / 2;
        float a = f + (m3606a(Math.min(1.0f, Math.abs(i) / width)) * f);
        int abs = Math.abs(i2);
        if (abs > 0) {
            i4 = Math.round(Math.abs(a / abs) * 1000.0f) * 4;
        } else {
            i4 = (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f);
        }
        return Math.min(i4, (int) IjkMediaCodecInfo.RANK_LAST_CHANCE);
    }

    /* renamed from: a */
    public final int m3593a(View view, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        float f4;
        int a = m3599a(i3, (int) this.f41023o, (int) this.f41022n);
        int a2 = m3599a(i4, (int) this.f41023o, (int) this.f41022n);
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
        return (int) ((m3585b(i, a, this.f41027s.mo3566a(view)) * f5) + (m3585b(i2, a2, this.f41027s.mo3559b(view)) * (f4 / f3)));
    }

    /* renamed from: d */
    public boolean m3573d(int i, int i2) {
        return m3594a(this.f41028t, i, i2);
    }

    /* renamed from: b */
    public final void m3590b() {
        float[] fArr = this.f41013e;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f41014f, 0.0f);
            Arrays.fill(this.f41015g, 0.0f);
            Arrays.fill(this.f41016h, 0.0f);
            Arrays.fill(this.f41017i, 0);
            Arrays.fill(this.f41018j, 0);
            Arrays.fill(this.f41019k, 0);
            this.f41020l = 0;
        }
    }

    /* renamed from: a */
    public final int m3599a(int i, int i2, int i3) {
        int abs = Math.abs(i);
        if (abs < i2) {
            return 0;
        }
        return abs > i3 ? i > 0 ? i3 : -i3 : i;
    }

    /* renamed from: a */
    public final float m3604a(float f, float f2, float f3) {
        float abs = Math.abs(f);
        if (abs < f2) {
            return 0.0f;
        }
        return abs > f3 ? f > 0.0f ? f3 : -f3 : f;
    }

    /* renamed from: a */
    public final float m3606a(float f) {
        return (float) Math.sin((float) ((f - 0.5f) * 0.4712389167638204d));
    }

    /* renamed from: a */
    public boolean m3591a(boolean z) {
        if (this.f41010b == 2) {
            boolean b = this.f41026r.m39200b();
            int c = this.f41026r.m39199c();
            int d = this.f41026r.m39198d();
            int left = c - this.f41028t.getLeft();
            int top = d - this.f41028t.getTop();
            if (left != 0) {
                this.f41028t.offsetLeftAndRight(left);
            }
            if (top != 0) {
                this.f41028t.offsetTopAndBottom(top);
            }
            if (!(left == 0 && top == 0)) {
                this.f41027s.mo3562a(this.f41028t, c, d, left, top);
            }
            if (b && c == this.f41026r.m39197e() && d == this.f41026r.m39196f()) {
                this.f41026r.m39203a();
                b = this.f41026r.m39195g();
            }
            if (!b) {
                if (z) {
                    this.f41030v.post(this.f41031w);
                } else {
                    m3574d(0);
                }
            }
        }
        return this.f41010b == 2;
    }

    /* renamed from: b */
    public final void m3587b(int i) {
        float[] fArr = this.f41013e;
        if (fArr == null || fArr.length <= i) {
            int i2 = i + 1;
            float[] fArr2 = new float[i2];
            float[] fArr3 = new float[i2];
            float[] fArr4 = new float[i2];
            float[] fArr5 = new float[i2];
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int[] iArr3 = new int[i2];
            float[] fArr6 = this.f41013e;
            if (fArr6 != null) {
                System.arraycopy(fArr6, 0, fArr2, 0, fArr6.length);
                float[] fArr7 = this.f41014f;
                System.arraycopy(fArr7, 0, fArr3, 0, fArr7.length);
                float[] fArr8 = this.f41015g;
                System.arraycopy(fArr8, 0, fArr4, 0, fArr8.length);
                float[] fArr9 = this.f41016h;
                System.arraycopy(fArr9, 0, fArr5, 0, fArr9.length);
                int[] iArr4 = this.f41017i;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f41018j;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f41019k;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f41013e = fArr2;
            this.f41014f = fArr3;
            this.f41015g = fArr4;
            this.f41016h = fArr5;
            this.f41017i = iArr;
            this.f41018j = iArr2;
            this.f41019k = iArr3;
        }
    }

    /* renamed from: a */
    public final void m3605a(float f, float f2) {
        this.f41029u = true;
        this.f41027s.mo3565a(this.f41028t, f, f2);
        this.f41029u = false;
        if (this.f41010b == 1) {
            m3574d(0);
        }
    }

    /* renamed from: a */
    public final void m3601a(int i) {
        float[] fArr = this.f41013e;
        if (fArr != null) {
            fArr[i] = 0.0f;
            this.f41014f[i] = 0.0f;
            this.f41015g[i] = 0.0f;
            this.f41016h[i] = 0.0f;
            this.f41017i[i] = 0;
            this.f41018j[i] = 0;
            this.f41019k[i] = 0;
            this.f41020l = (~(1 << i)) & this.f41020l;
        }
    }

    /* renamed from: c */
    public final int m3577c(int i, int i2) {
        int i3 = i < this.f41030v.getLeft() + this.f41024p ? 1 : 0;
        if (i2 < this.f41030v.getTop() + this.f41024p) {
            i3 = 4;
        }
        if (i > this.f41030v.getRight() - this.f41024p) {
            i3 = 2;
        }
        if (i2 > this.f41030v.getBottom() - this.f41024p) {
            return 8;
        }
        return i3;
    }

    /* renamed from: b */
    public final void m3588b(float f, float f2, int i) {
        m3587b(i);
        float[] fArr = this.f41013e;
        this.f41015g[i] = f;
        fArr[i] = f;
        float[] fArr2 = this.f41014f;
        this.f41016h[i] = f2;
        fArr2[i] = f2;
        this.f41017i[i] = m3577c((int) f, (int) f2);
        this.f41020l |= 1 << i;
    }

    /* renamed from: a */
    public void m3597a(@NonNull MotionEvent motionEvent) {
        int i;
        int b = MotionEventCompat.m39711b(motionEvent);
        int a = MotionEventCompat.m39713a(motionEvent);
        if (b == 0) {
            m3607a();
        }
        if (this.f41021m == null) {
            this.f41021m = VelocityTracker.obtain();
        }
        this.f41021m.addMovement(motionEvent);
        int i2 = 0;
        if (b == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int b2 = MotionEventCompat.m39710b(motionEvent, 0);
            View b3 = m3586b((int) x, (int) y);
            m3588b(x, y, b2);
            m3582b(b3, b2);
            int i3 = this.f41017i[b2];
            int i4 = this.f41025q;
            if ((i3 & i4) != 0) {
                this.f41027s.m3560b(i3 & i4, b2);
            }
        } else if (b == 1) {
            if (this.f41010b == 1) {
                m3575d();
            }
            m3607a();
        } else if (b != 2) {
            if (b == 3) {
                if (this.f41010b == 1) {
                    m3605a(0.0f, 0.0f);
                }
                m3607a();
            } else if (b == 5) {
                int b4 = MotionEventCompat.m39710b(motionEvent, a);
                float c = MotionEventCompat.m39708c(motionEvent, a);
                float d = MotionEventCompat.m39707d(motionEvent, a);
                m3588b(c, d, b4);
                if (this.f41010b == 0) {
                    m3582b(m3586b((int) c, (int) d), b4);
                    int i5 = this.f41017i[b4];
                    int i6 = this.f41025q;
                    if ((i5 & i6) != 0) {
                        this.f41027s.m3560b(i5 & i6, b4);
                    }
                } else if (m3573d((int) c, (int) d)) {
                    m3582b(this.f41028t, b4);
                }
            } else if (b == 6) {
                int b5 = MotionEventCompat.m39710b(motionEvent, a);
                if (this.f41010b == 1 && b5 == this.f41012d) {
                    int c2 = MotionEventCompat.m39709c(motionEvent);
                    while (true) {
                        if (i2 >= c2) {
                            i = -1;
                            break;
                        }
                        int b6 = MotionEventCompat.m39710b(motionEvent, i2);
                        if (b6 != this.f41012d) {
                            View b7 = m3586b((int) MotionEventCompat.m39708c(motionEvent, i2), (int) MotionEventCompat.m39707d(motionEvent, i2));
                            View view = this.f41028t;
                            if (b7 == view && m3582b(view, b6)) {
                                i = this.f41012d;
                                break;
                            }
                        }
                        i2++;
                    }
                    if (i == -1) {
                        m3575d();
                    }
                }
                m3601a(b5);
            }
        } else if (this.f41010b == 1) {
            int a2 = MotionEventCompat.m39712a(motionEvent, this.f41012d);
            float c3 = MotionEventCompat.m39708c(motionEvent, a2);
            float d2 = MotionEventCompat.m39707d(motionEvent, a2);
            float[] fArr = this.f41015g;
            int i7 = this.f41012d;
            int i8 = (int) (c3 - fArr[i7]);
            int i9 = (int) (d2 - this.f41016h[i7]);
            m3598a(this.f41028t.getLeft() + i8, this.f41028t.getTop() + i9, i8, i9);
            m3583b(motionEvent);
        } else {
            int c4 = MotionEventCompat.m39709c(motionEvent);
            while (i2 < c4) {
                int b8 = MotionEventCompat.m39710b(motionEvent, i2);
                float c5 = MotionEventCompat.m39708c(motionEvent, i2);
                float d3 = MotionEventCompat.m39707d(motionEvent, i2);
                float f = c5 - this.f41013e[b8];
                float f2 = d3 - this.f41014f[b8];
                m3603a(f, f2, b8);
                if (this.f41010b != 1) {
                    View b9 = m3586b((int) c5, (int) d3);
                    if (m3596a(b9, f, f2) && m3582b(b9, b8)) {
                        break;
                    }
                    i2++;
                } else {
                    break;
                }
            }
            m3583b(motionEvent);
        }
    }

    /* renamed from: b */
    public final void m3583b(@NonNull MotionEvent motionEvent) {
        int c = MotionEventCompat.m39709c(motionEvent);
        for (int i = 0; i < c; i++) {
            int b = MotionEventCompat.m39710b(motionEvent, i);
            float c2 = MotionEventCompat.m39708c(motionEvent, i);
            float d = MotionEventCompat.m39707d(motionEvent, i);
            this.f41015g[b] = c2;
            this.f41016h[b] = d;
        }
    }

    /* renamed from: b */
    public boolean m3582b(@Nullable View view, int i) {
        if (view == this.f41028t && this.f41012d == i) {
            return true;
        }
        if (view == null || !this.f41027s.mo3558b(view, i)) {
            return false;
        }
        this.f41012d = i;
        m3595a(view, i);
        return true;
    }

    @Nullable
    /* renamed from: b */
    public View m3586b(int i, int i2) {
        for (int childCount = this.f41030v.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f41030v.getChildAt(this.f41027s.m3568a(childCount));
            if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: a */
    public final void m3603a(float f, float f2, int i) {
        int i2 = 1;
        if (!m3602a(f, f2, i, 1)) {
            i2 = 0;
        }
        if (m3602a(f2, f, i, 4)) {
            i2 |= 4;
        }
        if (m3602a(f, f2, i, 2)) {
            i2 |= 2;
        }
        if (m3602a(f2, f, i, 8)) {
            i2 |= 8;
        }
        if (i2 != 0) {
            int[] iArr = this.f41018j;
            iArr[i] = iArr[i] | i2;
            this.f41027s.m3567a(i2, i);
        }
    }

    /* renamed from: a */
    public final boolean m3602a(float f, float f2, int i, int i2) {
        float abs = Math.abs(f);
        float abs2 = Math.abs(f2);
        if ((this.f41017i[i] & i2) != i2 || (this.f41025q & i2) == 0 || (this.f41019k[i] & i2) == i2 || (this.f41018j[i] & i2) == i2) {
            return false;
        }
        int i3 = this.f41011c;
        if (abs <= i3 && abs2 <= i3) {
            return false;
        }
        if (abs >= abs2 * 0.5f || !this.f41027s.m3561b(i2)) {
            return (this.f41018j[i] & i2) == 0 && abs > ((float) this.f41011c);
        }
        int[] iArr = this.f41019k;
        iArr[i] = iArr[i] | i2;
        return false;
    }

    /* renamed from: a */
    public final boolean m3596a(@Nullable View view, float f, float f2) {
        if (view == null) {
            return false;
        }
        boolean z = this.f41027s.mo3566a(view) > 0;
        boolean z2 = this.f41027s.mo3559b(view) > 0;
        if (!z || !z2) {
            return z ? Math.abs(f) > ((float) this.f41011c) : z2 && Math.abs(f2) > ((float) this.f41011c);
        }
        int i = this.f41011c;
        return (f * f) + (f2 * f2) > ((float) (i * i));
    }

    /* renamed from: a */
    public boolean m3600a(int i, int i2) {
        if (!m3578c(i2)) {
            return false;
        }
        boolean z = (i & 1) == 1;
        boolean z2 = (i & 2) == 2;
        float f = this.f41015g[i2] - this.f41013e[i2];
        float f2 = this.f41016h[i2] - this.f41014f[i2];
        if (!z || !z2) {
            return z ? Math.abs(f) > ((float) this.f41011c) : z2 && Math.abs(f2) > ((float) this.f41011c);
        }
        int i3 = this.f41011c;
        return (f * f) + (f2 * f2) > ((float) (i3 * i3));
    }

    /* renamed from: a */
    public final void m3598a(int i, int i2, int i3, int i4) {
        int left = this.f41028t.getLeft();
        int top = this.f41028t.getTop();
        if (i3 != 0) {
            i = this.f41027s.mo3563a(this.f41028t, i, i3);
            this.f41028t.offsetLeftAndRight(i - left);
        }
        int i5 = i;
        if (i4 != 0) {
            i2 = this.f41027s.mo3557b(this.f41028t, i2, i4);
            this.f41028t.offsetTopAndBottom(i2 - top);
        }
        int i6 = i2;
        if (i3 != 0 || i4 != 0) {
            this.f41027s.mo3562a(this.f41028t, i5, i6, i5 - left, i6 - top);
        }
    }

    /* renamed from: a */
    public boolean m3594a(@Nullable View view, int i, int i2) {
        return view != null && i >= view.getLeft() && i < view.getRight() && i2 >= view.getTop() && i2 < view.getBottom();
    }
}
