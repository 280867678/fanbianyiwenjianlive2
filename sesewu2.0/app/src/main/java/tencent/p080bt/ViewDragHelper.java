package tencent.p080bt;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import me.imid.swipebacklayout.lib.SwipeBackLayout;
import tencent.p551r0.ScrollerCompat;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: tencent.bt.b */
/* loaded from: classes.dex */
public class ViewDragHelper {

    /* renamed from: w */
    public static final Interpolator f6212w = new animationInterpolatorC1161a();

    /* renamed from: a */
    public int f6213a;

    /* renamed from: b */
    public int f6214b;

    /* renamed from: d */
    public float[] f6216d;

    /* renamed from: e */
    public float[] f6217e;

    /* renamed from: f */
    public float[] f6218f;

    /* renamed from: g */
    public float[] f6219g;

    /* renamed from: h */
    public int[] f6220h;

    /* renamed from: i */
    public int[] f6221i;

    /* renamed from: j */
    public int[] f6222j;

    /* renamed from: k */
    public int f6223k;

    /* renamed from: l */
    public VelocityTracker f6224l;

    /* renamed from: m */
    public float f6225m;

    /* renamed from: n */
    public float f6226n;

    /* renamed from: o */
    public int f6227o;

    /* renamed from: p */
    public int f6228p;

    /* renamed from: q */
    public ScrollerCompat f6229q;

    /* renamed from: r */
    public final AbstractC1163c f6230r;

    /* renamed from: s */
    public View f6231s;

    /* renamed from: t */
    public boolean f6232t;

    /* renamed from: u */
    public final ViewGroup f6233u;

    /* renamed from: c */
    public int f6215c = -1;

    /* renamed from: v */
    public final Runnable f6234v = new RunnableC1162b();

    /* compiled from: ViewDragHelper.java */
    /* renamed from: tencent.bt.b$a  reason: invalid class name */
    /* loaded from: classes.dex */
    public class animationInterpolatorC1161a implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    /* compiled from: ViewDragHelper.java */
    /* renamed from: tencent.bt.b$b */
    /* loaded from: classes.dex */
    public class RunnableC1162b implements Runnable {
        public RunnableC1162b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewDragHelper.this.m9617p(0);
        }
    }

    /* compiled from: ViewDragHelper.java */
    /* renamed from: tencent.bt.b$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1163c {
        /* renamed from: a */
        public abstract void mo9614a(View view, int i, int i2, int i3, int i4);
    }

    public ViewDragHelper(Context context, ViewGroup viewGroup, AbstractC1163c cVar) {
        if (cVar != null) {
            this.f6233u = viewGroup;
            this.f6230r = cVar;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            this.f6227o = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
            this.f6214b = viewConfiguration.getScaledTouchSlop();
            this.f6225m = viewConfiguration.getScaledMaximumFlingVelocity();
            this.f6226n = viewConfiguration.getScaledMinimumFlingVelocity();
            this.f6229q = new ScrollerCompat(context, f6212w);
            return;
        }
        throw new IllegalArgumentException("Callback may not be null");
    }

    /* renamed from: a */
    public void m9632a() {
        this.f6215c = -1;
        float[] fArr = this.f6216d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f6217e, 0.0f);
            Arrays.fill(this.f6218f, 0.0f);
            Arrays.fill(this.f6219g, 0.0f);
            Arrays.fill(this.f6220h, 0);
            Arrays.fill(this.f6221i, 0);
            Arrays.fill(this.f6222j, 0);
            this.f6223k = 0;
        }
        VelocityTracker velocityTracker = this.f6224l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f6224l = null;
        }
    }

    /* renamed from: b */
    public final boolean m9631b(float f, float f2, int i, int i2) {
        float abs = Math.abs(f);
        float abs2 = Math.abs(f2);
        if ((this.f6220h[i] & i2) != i2 || (this.f6228p & i2) == 0 || (this.f6222j[i] & i2) == i2 || (this.f6221i[i] & i2) == i2) {
            return false;
        }
        int i3 = this.f6214b;
        if (abs <= i3 && abs2 <= i3) {
            return false;
        }
        if (abs < abs2 * 0.5f) {
            Objects.requireNonNull(this.f6230r);
        }
        return (this.f6221i[i] & i2) == 0 && abs > ((float) this.f6214b);
    }

    /* renamed from: c */
    public boolean m9630c(int i, int i2) {
        if (!((this.f6223k & (1 << i2)) != 0)) {
            return false;
        }
        boolean z = (i & 1) == 1;
        boolean z2 = (i & 2) == 2;
        float f = this.f6218f[i2] - this.f6216d[i2];
        float f2 = this.f6219g[i2] - this.f6217e[i2];
        if (!z || !z2) {
            return z ? Math.abs(f) > ((float) this.f6214b) : z2 && Math.abs(f2) > ((float) this.f6214b);
        }
        float f3 = f2 * f2;
        int i3 = this.f6214b;
        return f3 + (f * f) > ((float) (i3 * i3));
    }

    /* renamed from: d */
    public final boolean m9629d(View view, float f, float f2) {
        if (view == null) {
            return false;
        }
        int i = SwipeBackLayout.this.f4940a;
        boolean z = (i & 3) > 0;
        boolean z2 = (i & 8) > 0;
        if (!z || !z2) {
            return z ? Math.abs(f) > ((float) this.f6214b) : z2 && Math.abs(f2) > ((float) this.f6214b);
        }
        float f3 = f2 * f2;
        int i2 = this.f6214b;
        return f3 + (f * f) > ((float) (i2 * i2));
    }

    /* renamed from: e */
    public final float m9628e(float f, float f2, float f3) {
        float abs = Math.abs(f);
        if (abs < f2) {
            return 0.0f;
        }
        return abs > f3 ? f > 0.0f ? f3 : -f3 : f;
    }

    /* renamed from: f */
    public final int m9627f(int i, int i2, int i3) {
        int abs = Math.abs(i);
        if (abs < i2) {
            return 0;
        }
        return abs > i3 ? i > 0 ? i3 : -i3 : i;
    }

    /* renamed from: g */
    public final void m9626g(int i) {
        float[] fArr = this.f6216d;
        if (fArr != null) {
            fArr[i] = 0.0f;
            this.f6217e[i] = 0.0f;
            this.f6218f[i] = 0.0f;
            this.f6219g[i] = 0.0f;
            this.f6220h[i] = 0;
            this.f6221i[i] = 0;
            this.f6222j[i] = 0;
            this.f6223k = (~(1 << i)) & this.f6223k;
        }
    }

    /* renamed from: h */
    public final int m9625h(int i, int i2, int i3) {
        int width;
        int i4;
        if (i == 0) {
            return 0;
        }
        float width2 = this.f6233u.getWidth() / 2;
        float sin = (((float) Math.sin((float) ((Math.min(1.0f, Math.abs(i) / width) - 0.5f) * 0.4712389167638204d))) * width2) + width2;
        int abs = Math.abs(i2);
        if (abs > 0) {
            i4 = Math.round(Math.abs(sin / abs) * 1000.0f) * 4;
        } else {
            i4 = (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f);
        }
        return Math.min(i4, 600);
    }

    /* renamed from: i */
    public final void m9624i(float f, float f2) {
        int i;
        int i2;
        float f3;
        float f4;
        float f5;
        float f6;
        this.f6232t = true;
        AbstractC1163c cVar = this.f6230r;
        View view = this.f6231s;
        SwipeBackLayout.C0795d dVar = (SwipeBackLayout.C0795d) cVar;
        Objects.requireNonNull(dVar);
        int width = view.getWidth();
        int height = view.getHeight();
        SwipeBackLayout swipeBackLayout = SwipeBackLayout.this;
        int i3 = swipeBackLayout.f4956q;
        if ((i3 & 1) != 0) {
            int i4 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i4 > 0 || (i4 == 0 && swipeBackLayout.f4945f > swipeBackLayout.f4941b)) {
                i2 = swipeBackLayout.f4949j.getIntrinsicWidth() + width + 10;
                i = 0;
            }
            i2 = 0;
            i = 0;
        } else if ((i3 & 2) != 0) {
            if (f < 0.0f || (f == 0.0f && swipeBackLayout.f4945f > swipeBackLayout.f4941b)) {
                i2 = -(swipeBackLayout.f4949j.getIntrinsicWidth() + width + 10);
                i = 0;
            }
            i2 = 0;
            i = 0;
        } else if ((i3 & 8) != 0) {
            i = (f2 < 0.0f || (f2 == 0.0f && swipeBackLayout.f4945f > swipeBackLayout.f4941b)) ? -(swipeBackLayout.f4951l.getIntrinsicHeight() + height + 10) : 0;
            i2 = 0;
        } else {
            i2 = 0;
            i = 0;
        }
        ViewDragHelper bVar = SwipeBackLayout.this.f4944e;
        if (bVar.f6232t) {
            int xVelocity = (int) bVar.f6224l.getXVelocity(bVar.f6215c);
            int yVelocity = (int) bVar.f6224l.getYVelocity(bVar.f6215c);
            int left = bVar.f6231s.getLeft();
            int top = bVar.f6231s.getTop();
            int i5 = i2 - left;
            int i6 = i - top;
            if (i5 == 0 && i6 == 0) {
                bVar.f6229q.f18476a.abortAnimation();
                bVar.m9617p(0);
            } else {
                int f7 = bVar.m9627f(xVelocity, (int) bVar.f6226n, (int) bVar.f6225m);
                int f8 = bVar.m9627f(yVelocity, (int) bVar.f6226n, (int) bVar.f6225m);
                int abs = Math.abs(i5);
                int abs2 = Math.abs(i6);
                int abs3 = Math.abs(f7);
                int abs4 = Math.abs(f8);
                int i7 = abs3 + abs4;
                int i8 = abs + abs2;
                if (f7 != 0) {
                    f4 = abs3;
                    f3 = i7;
                } else {
                    f4 = abs;
                    f3 = i8;
                }
                float f9 = f4 / f3;
                if (f8 != 0) {
                    f6 = abs4;
                    f5 = i7;
                } else {
                    f6 = abs2;
                    f5 = i8;
                }
                bVar.f6229q.f18476a.startScroll(left, top, i5, i6, (int) ((bVar.m9625h(i6, f8, SwipeBackLayout.this.f4940a & 8) * (f6 / f5)) + (bVar.m9625h(i5, f7, SwipeBackLayout.this.f4940a & 3) * f9)));
                bVar.m9617p(2);
            }
            SwipeBackLayout.this.invalidate();
            this.f6232t = false;
            if (this.f6213a == 1) {
                m9617p(0);
                return;
            }
            return;
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* renamed from: j */
    public View m9623j(int i, int i2) {
        for (int childCount = this.f6233u.getChildCount() - 1; childCount >= 0; childCount--) {
            ViewGroup viewGroup = this.f6233u;
            Objects.requireNonNull(this.f6230r);
            View childAt = viewGroup.getChildAt(childCount);
            if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: k */
    public boolean m9622k(int i, int i2) {
        return ((this.f6223k & (1 << i2)) != 0) && (i & this.f6220h[i2]) != 0;
    }

    /* renamed from: l */
    public final void m9621l() {
        this.f6224l.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX, this.f6225m);
        m9624i(m9628e(this.f6224l.getXVelocity(this.f6215c), this.f6226n, this.f6225m), m9628e(this.f6224l.getYVelocity(this.f6215c), this.f6226n, this.f6225m));
    }

    /* renamed from: m */
    public final void m9620m(float f, float f2, int i) {
        int i2 = 1;
        if (!m9631b(f, f2, i, 1)) {
            i2 = 0;
        }
        if (m9631b(f2, f, i, 4)) {
            i2 |= 4;
        }
        if (m9631b(f, f2, i, 2)) {
            i2 |= 2;
        }
        if (m9631b(f2, f, i, 8)) {
            i2 |= 8;
        }
        if (i2 != 0) {
            int[] iArr = this.f6221i;
            iArr[i] = iArr[i] | i2;
            Objects.requireNonNull(this.f6230r);
        }
    }

    /* renamed from: n */
    public final void m9619n(float f, float f2, int i) {
        float[] fArr = this.f6216d;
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
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f6217e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f6218f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f6219g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f6220h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f6221i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f6222j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f6216d = fArr2;
            this.f6217e = fArr3;
            this.f6218f = fArr4;
            this.f6219g = fArr5;
            this.f6220h = iArr;
            this.f6221i = iArr2;
            this.f6222j = iArr3;
        }
        float[] fArr9 = this.f6216d;
        this.f6218f[i] = f;
        fArr9[i] = f;
        float[] fArr10 = this.f6217e;
        this.f6219g[i] = f2;
        fArr10[i] = f2;
        int[] iArr7 = this.f6220h;
        int i4 = (int) f;
        int i5 = (int) f2;
        if (i4 < this.f6233u.getLeft() + this.f6227o) {
            i2 = 1;
        }
        if (i5 < this.f6233u.getTop() + this.f6227o) {
            i2 = 4;
        }
        if (i4 > this.f6233u.getRight() - this.f6227o) {
            i2 = 2;
        }
        if (i5 > this.f6233u.getBottom() - this.f6227o) {
            i2 = 8;
        }
        iArr7[i] = i2;
        this.f6223k |= 1 << i;
    }

    /* renamed from: o */
    public final void m9618o(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = motionEvent.getPointerId(i);
            float x = motionEvent.getX(i);
            float y = motionEvent.getY(i);
            this.f6218f[pointerId] = x;
            this.f6219g[pointerId] = y;
        }
    }

    /* renamed from: p */
    public void m9617p(int i) {
        if (this.f6213a != i) {
            this.f6213a = i;
            SwipeBackLayout.C0795d dVar = (SwipeBackLayout.C0795d) this.f6230r;
            List<SwipeBackLayout.AbstractC0793b> list = SwipeBackLayout.this.f4948i;
            if (list != null && !list.isEmpty()) {
                for (SwipeBackLayout.AbstractC0793b bVar : SwipeBackLayout.this.f4948i) {
                    bVar.mo9308d(i, SwipeBackLayout.this.f4945f);
                }
            }
            if (i == 0) {
                this.f6231s = null;
            }
        }
    }

    /* renamed from: q */
    public boolean m9616q(MotionEvent motionEvent) {
        View j;
        View j2;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m9632a();
        }
        if (this.f6224l == null) {
            this.f6224l = VelocityTracker.obtain();
        }
        this.f6224l.addMovement(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int pointerCount = motionEvent.getPointerCount();
                    for (int i = 0; i < pointerCount; i++) {
                        int pointerId = motionEvent.getPointerId(i);
                        float x = motionEvent.getX(i);
                        float y = motionEvent.getY(i);
                        float f = x - this.f6216d[pointerId];
                        float f2 = y - this.f6217e[pointerId];
                        m9620m(f, f2, pointerId);
                        if (this.f6213a == 1 || ((j = m9623j((int) x, (int) y)) != null && m9629d(j, f, f2) && m9615r(j, pointerId))) {
                            break;
                        }
                    }
                    m9618o(motionEvent);
                } else if (actionMasked != 3) {
                    if (actionMasked == 5) {
                        int pointerId2 = motionEvent.getPointerId(actionIndex);
                        float x2 = motionEvent.getX(actionIndex);
                        float y2 = motionEvent.getY(actionIndex);
                        m9619n(x2, y2, pointerId2);
                        int i2 = this.f6213a;
                        if (i2 == 0) {
                            if ((this.f6220h[pointerId2] & this.f6228p) != 0) {
                                Objects.requireNonNull(this.f6230r);
                            }
                        } else if (i2 == 2 && (j2 = m9623j((int) x2, (int) y2)) == this.f6231s) {
                            m9615r(j2, pointerId2);
                        }
                    } else if (actionMasked == 6) {
                        m9626g(motionEvent.getPointerId(actionIndex));
                    }
                }
            }
            m9632a();
        } else {
            float x3 = motionEvent.getX();
            float y3 = motionEvent.getY();
            int pointerId3 = motionEvent.getPointerId(0);
            m9619n(x3, y3, pointerId3);
            View j3 = m9623j((int) x3, (int) y3);
            if (j3 == this.f6231s && this.f6213a == 2) {
                m9615r(j3, pointerId3);
            }
            if ((this.f6220h[pointerId3] & this.f6228p) != 0) {
                Objects.requireNonNull(this.f6230r);
            }
        }
        return this.f6213a == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x009a  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m9615r(android.view.View r10, int r11) {
        /*
            r9 = this;
            android.view.View r0 = r9.f6231s
            r1 = 1
            if (r10 != r0) goto La
            int r0 = r9.f6215c
            if (r0 != r11) goto La
            return r1
        La:
            r0 = 0
            if (r10 == 0) goto Lcb
            tencent.bt.b$c r2 = r9.f6230r
            me.imid.swipebacklayout.lib.SwipeBackLayout$d r2 = (me.imid.swipebacklayout.lib.SwipeBackLayout.C0795d) r2
            me.imid.swipebacklayout.lib.SwipeBackLayout r3 = me.imid.swipebacklayout.lib.SwipeBackLayout.this
            tencent.bt.b r4 = r3.f4944e
            int r3 = r3.f4940a
            boolean r3 = r4.m9622k(r3, r11)
            r4 = 8
            r5 = 2
            if (r3 == 0) goto L76
            me.imid.swipebacklayout.lib.SwipeBackLayout r6 = me.imid.swipebacklayout.lib.SwipeBackLayout.this
            tencent.bt.b r6 = r6.f4944e
            boolean r6 = r6.m9622k(r1, r11)
            if (r6 == 0) goto L2f
            me.imid.swipebacklayout.lib.SwipeBackLayout r6 = me.imid.swipebacklayout.lib.SwipeBackLayout.this
            r6.f4956q = r1
            goto L4c
        L2f:
            me.imid.swipebacklayout.lib.SwipeBackLayout r6 = me.imid.swipebacklayout.lib.SwipeBackLayout.this
            tencent.bt.b r6 = r6.f4944e
            boolean r6 = r6.m9622k(r5, r11)
            if (r6 == 0) goto L3e
            me.imid.swipebacklayout.lib.SwipeBackLayout r6 = me.imid.swipebacklayout.lib.SwipeBackLayout.this
            r6.f4956q = r5
            goto L4c
        L3e:
            me.imid.swipebacklayout.lib.SwipeBackLayout r6 = me.imid.swipebacklayout.lib.SwipeBackLayout.this
            tencent.bt.b r6 = r6.f4944e
            boolean r6 = r6.m9622k(r4, r11)
            if (r6 == 0) goto L4c
            me.imid.swipebacklayout.lib.SwipeBackLayout r6 = me.imid.swipebacklayout.lib.SwipeBackLayout.this
            r6.f4956q = r4
        L4c:
            me.imid.swipebacklayout.lib.SwipeBackLayout r6 = me.imid.swipebacklayout.lib.SwipeBackLayout.this
            java.util.List<me.imid.swipebacklayout.lib.SwipeBackLayout$b> r6 = r6.f4948i
            if (r6 == 0) goto L74
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L74
            me.imid.swipebacklayout.lib.SwipeBackLayout r6 = me.imid.swipebacklayout.lib.SwipeBackLayout.this
            java.util.List<me.imid.swipebacklayout.lib.SwipeBackLayout$b> r6 = r6.f4948i
            java.util.Iterator r6 = r6.iterator()
        L60:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L74
            java.lang.Object r7 = r6.next()
            me.imid.swipebacklayout.lib.SwipeBackLayout$b r7 = (me.imid.swipebacklayout.lib.SwipeBackLayout.AbstractC0793b) r7
            me.imid.swipebacklayout.lib.SwipeBackLayout r8 = me.imid.swipebacklayout.lib.SwipeBackLayout.this
            int r8 = r8.f4956q
            r7.mo9309c(r8)
            goto L60
        L74:
            r2.f4957a = r1
        L76:
            me.imid.swipebacklayout.lib.SwipeBackLayout r2 = me.imid.swipebacklayout.lib.SwipeBackLayout.this
            int r6 = r2.f4940a
            if (r6 == r1) goto L90
            if (r6 != r5) goto L7f
            goto L90
        L7f:
            if (r6 != r4) goto L88
            tencent.bt.b r2 = r2.f4944e
            boolean r2 = r2.m9630c(r1, r11)
            goto L96
        L88:
            r2 = 11
            if (r6 != r2) goto L8e
            r2 = r1
            goto L97
        L8e:
            r2 = r0
            goto L97
        L90:
            tencent.bt.b r2 = r2.f4944e
            boolean r2 = r2.m9630c(r5, r11)
        L96:
            r2 = r2 ^ r1
        L97:
            r2 = r2 & r3
            if (r2 == 0) goto Lcb
            r9.f6215c = r11
            android.view.ViewParent r0 = r10.getParent()
            android.view.ViewGroup r2 = r9.f6233u
            if (r0 != r2) goto Lb1
            r9.f6231s = r10
            r9.f6215c = r11
            tencent.bt.b$c r10 = r9.f6230r
            java.util.Objects.requireNonNull(r10)
            r9.m9617p(r1)
            return r1
        Lb1:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r11 = "captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view ("
            java.lang.StringBuilder r11 = tencent.p583s1.outline.m3646T(r11)
            android.view.ViewGroup r0 = r9.f6233u
            r11.append(r0)
            java.lang.String r0 = ")"
            r11.append(r0)
            java.lang.String r11 = r11.toString()
            r10.<init>(r11)
            throw r10
        Lcb:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p080bt.ViewDragHelper.m9615r(android.view.View, int):boolean");
    }
}
