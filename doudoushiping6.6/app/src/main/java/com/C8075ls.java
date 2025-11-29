package com;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import java.util.Arrays;

/* compiled from: ۖۖۖۢۢۢۖۢۖۢۢۖۖۖۖۖۖۢۢۖۖۖۖۢۢۢۖۖۖۖ */
/* renamed from: com.ls */
/* loaded from: classes6.dex */
public class C8075ls {

    /* renamed from: w */
    public static final Interpolator f26263w = new animationInterpolatorC8072lp();

    /* renamed from: a */
    public int f26264a;

    /* renamed from: b */
    public int f26265b;

    /* renamed from: d */
    public float[] f26267d;

    /* renamed from: e */
    public float[] f26268e;

    /* renamed from: f */
    public float[] f26269f;

    /* renamed from: g */
    public float[] f26270g;

    /* renamed from: h */
    public int[] f26271h;

    /* renamed from: i */
    public int[] f26272i;

    /* renamed from: j */
    public int[] f26273j;

    /* renamed from: k */
    public int f26274k;

    /* renamed from: l */
    public VelocityTracker f26275l;

    /* renamed from: m */
    public float f26276m;

    /* renamed from: n */
    public float f26277n;

    /* renamed from: o */
    public int f26278o;

    /* renamed from: p */
    public int f26279p;

    /* renamed from: q */
    public OverScroller f26280q;

    /* renamed from: r */
    public final AbstractC8074lr f26281r;

    /* renamed from: s */
    public View f26282s;

    /* renamed from: t */
    public boolean f26283t;

    /* renamed from: u */
    public final ViewGroup f26284u;

    /* renamed from: c */
    public int f26266c = -1;

    /* renamed from: v */
    public final Runnable f26285v = new RunnableC8073lq(this);

    public C8075ls(Context context, ViewGroup viewGroup, AbstractC8074lr lrVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        } else if (lrVar != null) {
            this.f26284u = viewGroup;
            this.f26281r = lrVar;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            this.f26278o = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
            this.f26265b = viewConfiguration.getScaledTouchSlop();
            this.f26276m = viewConfiguration.getScaledMaximumFlingVelocity();
            this.f26277n = viewConfiguration.getScaledMinimumFlingVelocity();
            this.f26280q = new OverScroller(context, f26263w);
        } else {
            throw new IllegalArgumentException("Callback may not be null");
        }
    }

    /* renamed from: a */
    public final float m43497a(float f, float f2, float f3) {
        float abs = Math.abs(f);
        if (abs < f2) {
            return 0.0f;
        }
        return abs > f3 ? f > 0.0f ? f3 : -f3 : f;
    }

    /* renamed from: a */
    public final int m43492a(int i, int i2, int i3) {
        int abs = Math.abs(i);
        if (abs < i2) {
            return 0;
        }
        return abs > i3 ? i > 0 ? i3 : -i3 : i;
    }

    /* renamed from: a */
    public void m43499a() {
        m43484b();
        if (this.f26264a == 2) {
            int currX = this.f26280q.getCurrX();
            int currY = this.f26280q.getCurrY();
            this.f26280q.abortAnimation();
            int currX2 = this.f26280q.getCurrX();
            int currY2 = this.f26280q.getCurrY();
            this.f26281r.m43504a(this.f26282s, currX2, currY2, currX2 - currX, currY2 - currY);
        }
        m43473d(0);
    }

    /* renamed from: a */
    public final void m43498a(float f, float f2) {
        this.f26283t = true;
        this.f26281r.m43507a(this.f26282s, f, f2);
        this.f26283t = false;
        if (this.f26264a == 1) {
            m43473d(0);
        }
    }

    /* renamed from: a */
    public final void m43496a(float f, float f2, int i) {
        int i2 = 1;
        if (!m43495a(f, f2, i, 1)) {
            i2 = 0;
        }
        if (m43495a(f2, f, i, 4)) {
            i2 |= 4;
        }
        if (m43495a(f, f2, i, 2)) {
            i2 |= 2;
        }
        if (m43495a(f2, f, i, 8)) {
            i2 |= 8;
        }
        if (i2 != 0) {
            int[] iArr = this.f26272i;
            iArr[i] = iArr[i] | i2;
            this.f26281r.m43509a(i2, i);
        }
    }

    /* renamed from: a */
    public final void m43494a(int i) {
        if (this.f26267d != null && m43482b(i)) {
            this.f26267d[i] = 0.0f;
            this.f26268e[i] = 0.0f;
            this.f26269f[i] = 0.0f;
            this.f26270g[i] = 0.0f;
            this.f26271h[i] = 0;
            this.f26272i[i] = 0;
            this.f26273j[i] = 0;
            this.f26274k = ((1 << i) ^ (-1)) & this.f26274k;
        }
    }

    /* renamed from: a */
    public void m43488a(View view, int i) {
        if (view.getParent() == this.f26284u) {
            this.f26282s = view;
            this.f26266c = i;
            this.f26281r.m43506a(view, i);
            m43473d(1);
            return;
        }
        StringBuilder a = C7565hQ.m44562a("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (");
        a.append(this.f26284u);
        a.append(")");
        throw new IllegalArgumentException(a.toString());
    }

    /* renamed from: a */
    public final boolean m43495a(float f, float f2, int i, int i2) {
        float abs = Math.abs(f);
        float abs2 = Math.abs(f2);
        if ((this.f26271h[i] & i2) != i2 || (this.f26279p & i2) == 0 || (this.f26273j[i] & i2) == i2 || (this.f26272i[i] & i2) == i2) {
            return false;
        }
        int i3 = this.f26265b;
        if (abs <= i3 && abs2 <= i3) {
            return false;
        }
        if (abs >= abs2 * 0.5f || !this.f26281r.m43510a(i2)) {
            return (this.f26272i[i] & i2) == 0 && abs > ((float) this.f26265b);
        }
        int[] iArr = this.f26273j;
        iArr[i] = iArr[i] | i2;
        return false;
    }

    /* renamed from: a */
    public final boolean m43489a(View view, float f, float f2) {
        if (view == null) {
            return false;
        }
        boolean z = this.f26281r.m43508a(view) > 0;
        if (this.f26281r != null) {
            return z && Math.abs(f) > ((float) this.f26265b);
        }
        throw null;
    }

    /* renamed from: a */
    public boolean m43487a(View view, int i, int i2) {
        return view != null && i >= view.getLeft() && i < view.getRight() && i2 >= view.getTop() && i2 < view.getBottom();
    }

    /* renamed from: a */
    public boolean m43485a(boolean z) {
        if (this.f26264a == 2) {
            boolean computeScrollOffset = this.f26280q.computeScrollOffset();
            int currX = this.f26280q.getCurrX();
            int currY = this.f26280q.getCurrY();
            int left = currX - this.f26282s.getLeft();
            int top2 = currY - this.f26282s.getTop();
            if (left != 0) {
                C7558hJ.m44579c(this.f26282s, left);
            }
            if (top2 != 0) {
                C7558hJ.m44577d(this.f26282s, top2);
            }
            if (!(left == 0 && top2 == 0)) {
                this.f26281r.m43504a(this.f26282s, currX, currY, left, top2);
            }
            if (computeScrollOffset && currX == this.f26280q.getFinalX() && currY == this.f26280q.getFinalY()) {
                this.f26280q.abortAnimation();
                computeScrollOffset = false;
            }
            if (!computeScrollOffset) {
                if (z) {
                    this.f26284u.post(this.f26285v);
                } else {
                    m43473d(0);
                }
            }
        }
        return this.f26264a == 2;
    }

    /* renamed from: b */
    public void m43484b() {
        this.f26266c = -1;
        float[] fArr = this.f26267d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f26268e, 0.0f);
            Arrays.fill(this.f26269f, 0.0f);
            Arrays.fill(this.f26270g, 0.0f);
            Arrays.fill(this.f26271h, 0);
            Arrays.fill(this.f26272i, 0);
            Arrays.fill(this.f26273j, 0);
            this.f26274k = 0;
        }
        VelocityTracker velocityTracker = this.f26275l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f26275l = null;
        }
    }

    /* renamed from: b */
    public final void m43479b(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = motionEvent.getPointerId(i);
            if (m43475c(pointerId)) {
                float x = motionEvent.getX(i);
                float y = motionEvent.getY(i);
                this.f26269f[pointerId] = x;
                this.f26270g[pointerId] = y;
            }
        }
    }

    /* renamed from: b */
    public boolean m43482b(int i) {
        return ((1 << i) & this.f26274k) != 0;
    }

    /* renamed from: b */
    public boolean m43481b(int i, int i2) {
        if (this.f26283t) {
            return m43491a(i, i2, (int) this.f26275l.getXVelocity(this.f26266c), (int) this.f26275l.getYVelocity(this.f26266c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* renamed from: b */
    public boolean m43478b(View view, int i) {
        if (view == this.f26282s && this.f26266c == i) {
            return true;
        }
        if (view == null || !this.f26281r.m43501b(view, i)) {
            return false;
        }
        this.f26266c = i;
        m43488a(view, i);
        return true;
    }

    /* renamed from: b */
    public boolean m43477b(View view, int i, int i2) {
        this.f26282s = view;
        this.f26266c = -1;
        boolean a = m43491a(i, i2, 0, 0);
        if (!a && this.f26264a == 0 && this.f26282s != null) {
            this.f26282s = null;
        }
        return a;
    }

    /* renamed from: c */
    public final void m43476c() {
        this.f26275l.computeCurrentVelocity(1000, this.f26276m);
        m43498a(m43497a(this.f26275l.getXVelocity(this.f26266c), this.f26277n, this.f26276m), m43497a(this.f26275l.getYVelocity(this.f26266c), this.f26277n, this.f26276m));
    }

    /* renamed from: c */
    public final boolean m43475c(int i) {
        return m43482b(i);
    }

    /* renamed from: c */
    public boolean m43474c(MotionEvent motionEvent) {
        View a;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m43484b();
        }
        if (this.f26275l == null) {
            this.f26275l = VelocityTracker.obtain();
        }
        this.f26275l.addMovement(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked == 5) {
                            int pointerId = motionEvent.getPointerId(actionIndex);
                            float x = motionEvent.getX(actionIndex);
                            float y = motionEvent.getY(actionIndex);
                            m43483b(x, y, pointerId);
                            int i = this.f26264a;
                            if (i == 0) {
                                int i2 = this.f26271h[pointerId];
                                int i3 = this.f26279p;
                                if ((i2 & i3) != 0) {
                                    this.f26281r.m43502b(i2 & i3, pointerId);
                                }
                            } else if (i == 2 && (a = m43493a((int) x, (int) y)) == this.f26282s) {
                                m43478b(a, pointerId);
                            }
                        } else if (actionMasked == 6) {
                            m43494a(motionEvent.getPointerId(actionIndex));
                        }
                    }
                } else if (!(this.f26267d == null || this.f26268e == null)) {
                    int pointerCount = motionEvent.getPointerCount();
                    for (int i4 = 0; i4 < pointerCount; i4++) {
                        int pointerId2 = motionEvent.getPointerId(i4);
                        if (m43475c(pointerId2)) {
                            float x2 = motionEvent.getX(i4);
                            float y2 = motionEvent.getY(i4);
                            float f = x2 - this.f26267d[pointerId2];
                            float f2 = y2 - this.f26268e[pointerId2];
                            View a2 = m43493a((int) x2, (int) y2);
                            boolean z = a2 != null && m43489a(a2, f, f2);
                            if (z) {
                                int left = a2.getLeft();
                                int i5 = (int) f;
                                int a3 = this.f26281r.m43505a(a2, left + i5, i5);
                                int i6 = (int) f2;
                                this.f26281r.m43500b(a2, a2.getTop() + i6, i6);
                                int a4 = this.f26281r.m43508a(a2);
                                if (this.f26281r != null) {
                                    if (a4 != 0) {
                                        if (a4 > 0 && a3 == left) {
                                            break;
                                        }
                                    } else {
                                        break;
                                    }
                                } else {
                                    throw null;
                                }
                            }
                            m43496a(f, f2, pointerId2);
                            if (this.f26264a != 1) {
                                if (z && m43478b(a2, pointerId2)) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                    }
                    m43479b(motionEvent);
                }
            }
            m43484b();
        } else {
            float x3 = motionEvent.getX();
            float y3 = motionEvent.getY();
            int pointerId3 = motionEvent.getPointerId(0);
            m43483b(x3, y3, pointerId3);
            View a5 = m43493a((int) x3, (int) y3);
            if (a5 == this.f26282s && this.f26264a == 2) {
                m43478b(a5, pointerId3);
            }
            int i7 = this.f26271h[pointerId3];
            int i8 = this.f26279p;
            if ((i7 & i8) != 0) {
                this.f26281r.m43502b(i7 & i8, pointerId3);
            }
        }
        return this.f26264a == 1;
    }

    /* renamed from: d */
    public void m43473d(int i) {
        this.f26284u.removeCallbacks(this.f26285v);
        if (this.f26264a != i) {
            this.f26264a = i;
            this.f26281r.m43503b(i);
            if (this.f26264a == 0) {
                this.f26282s = null;
            }
        }
    }

    /* renamed from: a */
    public static C8075ls m43486a(ViewGroup viewGroup, float f, AbstractC8074lr lrVar) {
        C8075ls lsVar = new C8075ls(viewGroup.getContext(), viewGroup, lrVar);
        lsVar.f26265b = (int) ((1.0f / f) * lsVar.f26265b);
        return lsVar;
    }

    /* renamed from: b */
    public final int m43480b(int i, int i2, int i3) {
        int width;
        if (i == 0) {
            return 0;
        }
        float width2 = this.f26284u.getWidth() / 2;
        float sin = (((float) Math.sin((Math.min(1.0f, Math.abs(i) / width) - 0.5f) * 0.47123894f)) * width2) + width2;
        int abs = Math.abs(i2);
        return Math.min(abs > 0 ? Math.round(Math.abs(sin / abs) * 1000.0f) * 4 : (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f), 600);
    }

    /* renamed from: a */
    public View m43493a(int i, int i2) {
        int childCount = this.f26284u.getChildCount();
        while (true) {
            childCount--;
            if (childCount < 0) {
                return null;
            }
            ViewGroup viewGroup = this.f26284u;
            if (this.f26281r != null) {
                View childAt = viewGroup.getChildAt(childCount);
                if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                    return childAt;
                }
            } else {
                throw null;
            }
        }
    }

    /* renamed from: a */
    public final boolean m43491a(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        float f4;
        int left = this.f26282s.getLeft();
        int top2 = this.f26282s.getTop();
        int i5 = i - left;
        int i6 = i2 - top2;
        if (i5 == 0 && i6 == 0) {
            this.f26280q.abortAnimation();
            m43473d(0);
            return false;
        }
        View view = this.f26282s;
        int a = m43492a(i3, (int) this.f26277n, (int) this.f26276m);
        int a2 = m43492a(i4, (int) this.f26277n, (int) this.f26276m);
        int abs = Math.abs(i5);
        int abs2 = Math.abs(i6);
        int abs3 = Math.abs(a);
        int abs4 = Math.abs(a2);
        int i7 = abs3 + abs4;
        int i8 = abs + abs2;
        if (a != 0) {
            f2 = abs3;
            f = i7;
        } else {
            f2 = abs;
            f = i8;
        }
        float f5 = f2 / f;
        if (a2 != 0) {
            f4 = abs4;
            f3 = i7;
        } else {
            f4 = abs2;
            f3 = i8;
        }
        float f6 = f4 / f3;
        int b = m43480b(i5, a, this.f26281r.m43508a(view));
        if (this.f26281r != null) {
            this.f26280q.startScroll(left, top2, i5, i6, (int) ((m43480b(i6, a2, 0) * f6) + (b * f5)));
            m43473d(2);
            return true;
        }
        throw null;
    }

    /* renamed from: b */
    public final void m43483b(float f, float f2, int i) {
        float[] fArr = this.f26267d;
        int i2 = 0;
        if (fArr == null || fArr.length <= i) {
            int i3 = i + 1;
            float[] fArr2 = new float[i3];
            float[] fArr3 = new float[i3];
            float[] fArr4 = new float[i3];
            float[] fArr5 = new float[i3];
            int[] iArr = new int[i3];
            int[] iArr2 = new int[i3];
            int[] iArr3 = new int[i3];
            float[] fArr6 = this.f26267d;
            if (fArr6 != null) {
                System.arraycopy(fArr6, 0, fArr2, 0, fArr6.length);
                float[] fArr7 = this.f26268e;
                System.arraycopy(fArr7, 0, fArr3, 0, fArr7.length);
                float[] fArr8 = this.f26269f;
                System.arraycopy(fArr8, 0, fArr4, 0, fArr8.length);
                float[] fArr9 = this.f26270g;
                System.arraycopy(fArr9, 0, fArr5, 0, fArr9.length);
                int[] iArr4 = this.f26271h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f26272i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f26273j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f26267d = fArr2;
            this.f26268e = fArr3;
            this.f26269f = fArr4;
            this.f26270g = fArr5;
            this.f26271h = iArr;
            this.f26272i = iArr2;
            this.f26273j = iArr3;
        }
        float[] fArr10 = this.f26267d;
        this.f26269f[i] = f;
        fArr10[i] = f;
        float[] fArr11 = this.f26268e;
        this.f26270g[i] = f2;
        fArr11[i] = f2;
        int[] iArr7 = this.f26271h;
        int i4 = (int) f;
        int i5 = (int) f2;
        if (i4 < this.f26284u.getLeft() + this.f26278o) {
            i2 = 1;
        }
        if (i5 < this.f26284u.getTop() + this.f26278o) {
            i2 |= 4;
        }
        if (i4 > this.f26284u.getRight() - this.f26278o) {
            i2 |= 2;
        }
        if (i5 > this.f26284u.getBottom() - this.f26278o) {
            i2 |= 8;
        }
        iArr7[i] = i2;
        this.f26274k |= 1 << i;
    }

    /* renamed from: a */
    public void m43490a(MotionEvent motionEvent) {
        int i;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m43484b();
        }
        if (this.f26275l == null) {
            this.f26275l = VelocityTracker.obtain();
        }
        this.f26275l.addMovement(motionEvent);
        int i2 = 0;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (this.f26264a != 1) {
                        int pointerCount = motionEvent.getPointerCount();
                        while (i2 < pointerCount) {
                            int pointerId = motionEvent.getPointerId(i2);
                            if (m43475c(pointerId)) {
                                float x = motionEvent.getX(i2);
                                float y = motionEvent.getY(i2);
                                float f = x - this.f26267d[pointerId];
                                float f2 = y - this.f26268e[pointerId];
                                m43496a(f, f2, pointerId);
                                if (this.f26264a != 1) {
                                    View a = m43493a((int) x, (int) y);
                                    if (m43489a(a, f, f2) && m43478b(a, pointerId)) {
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            }
                            i2++;
                        }
                    } else if (m43475c(this.f26266c)) {
                        int findPointerIndex = motionEvent.findPointerIndex(this.f26266c);
                        float x2 = motionEvent.getX(findPointerIndex);
                        float y2 = motionEvent.getY(findPointerIndex);
                        float[] fArr = this.f26269f;
                        int i3 = this.f26266c;
                        int i4 = (int) (x2 - fArr[i3]);
                        int i5 = (int) (y2 - this.f26270g[i3]);
                        int left = this.f26282s.getLeft() + i4;
                        int top2 = this.f26282s.getTop() + i5;
                        int left2 = this.f26282s.getLeft();
                        int top3 = this.f26282s.getTop();
                        if (i4 != 0) {
                            left = this.f26281r.m43505a(this.f26282s, left, i4);
                            C7558hJ.m44579c(this.f26282s, left - left2);
                        }
                        int i6 = left;
                        if (i5 != 0) {
                            top2 = this.f26281r.m43500b(this.f26282s, top2, i5);
                            C7558hJ.m44577d(this.f26282s, top2 - top3);
                        }
                        int i7 = top2;
                        if (!(i4 == 0 && i5 == 0)) {
                            this.f26281r.m43504a(this.f26282s, i6, i7, i6 - left2, i7 - top3);
                        }
                    } else {
                        return;
                    }
                    m43479b(motionEvent);
                    return;
                } else if (actionMasked != 3) {
                    if (actionMasked == 5) {
                        int pointerId2 = motionEvent.getPointerId(actionIndex);
                        float x3 = motionEvent.getX(actionIndex);
                        float y3 = motionEvent.getY(actionIndex);
                        m43483b(x3, y3, pointerId2);
                        if (this.f26264a == 0) {
                            m43478b(m43493a((int) x3, (int) y3), pointerId2);
                            int i8 = this.f26271h[pointerId2];
                            int i9 = this.f26279p;
                            if ((i8 & i9) != 0) {
                                this.f26281r.m43502b(i8 & i9, pointerId2);
                                return;
                            }
                            return;
                        }
                        if (m43487a(this.f26282s, (int) x3, (int) y3)) {
                            m43478b(this.f26282s, pointerId2);
                            return;
                        }
                        return;
                    } else if (actionMasked == 6) {
                        int pointerId3 = motionEvent.getPointerId(actionIndex);
                        if (this.f26264a == 1 && pointerId3 == this.f26266c) {
                            int pointerCount2 = motionEvent.getPointerCount();
                            while (true) {
                                if (i2 >= pointerCount2) {
                                    i = -1;
                                    break;
                                }
                                int pointerId4 = motionEvent.getPointerId(i2);
                                if (pointerId4 != this.f26266c) {
                                    View a2 = m43493a((int) motionEvent.getX(i2), (int) motionEvent.getY(i2));
                                    View view = this.f26282s;
                                    if (a2 == view && m43478b(view, pointerId4)) {
                                        i = this.f26266c;
                                        break;
                                    }
                                }
                                i2++;
                            }
                            if (i == -1) {
                                m43476c();
                            }
                        }
                        m43494a(pointerId3);
                        return;
                    } else {
                        return;
                    }
                } else if (this.f26264a == 1) {
                    m43498a(0.0f, 0.0f);
                }
            } else if (this.f26264a == 1) {
                m43476c();
            }
            m43484b();
            return;
        }
        float x4 = motionEvent.getX();
        float y4 = motionEvent.getY();
        int pointerId5 = motionEvent.getPointerId(0);
        View a3 = m43493a((int) x4, (int) y4);
        m43483b(x4, y4, pointerId5);
        m43478b(a3, pointerId5);
        int i10 = this.f26271h[pointerId5];
        int i11 = this.f26279p;
        if ((i10 & i11) != 0) {
            this.f26281r.m43502b(i10 & i11, pointerId5);
        }
    }
}
