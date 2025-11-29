package me.imid.swipebacklayout.lib;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.FrameLayout;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p080bt.C1160a;
import tencent.p080bt.ViewDragHelper;
import tencent.p458o0.ViewCompat;

/* loaded from: classes.dex */
public class SwipeBackLayout extends FrameLayout {

    /* renamed from: r */
    public static final int[] f4939r = {1, 2, 8, 11};

    /* renamed from: a */
    public int f4940a;

    /* renamed from: b */
    public float f4941b;

    /* renamed from: c */
    public boolean f4942c;

    /* renamed from: d */
    public View f4943d;

    /* renamed from: e */
    public ViewDragHelper f4944e;

    /* renamed from: f */
    public float f4945f;

    /* renamed from: g */
    public int f4946g;

    /* renamed from: h */
    public int f4947h;

    /* renamed from: i */
    public List<AbstractC0793b> f4948i;

    /* renamed from: j */
    public Drawable f4949j;

    /* renamed from: k */
    public Drawable f4950k;

    /* renamed from: l */
    public Drawable f4951l;

    /* renamed from: m */
    public float f4952m;

    /* renamed from: n */
    public int f4953n;

    /* renamed from: o */
    public boolean f4954o;

    /* renamed from: p */
    public Rect f4955p;

    /* renamed from: q */
    public int f4956q;

    /* renamed from: me.imid.swipebacklayout.lib.SwipeBackLayout$b */
    /* loaded from: classes.dex */
    public interface AbstractC0793b {
        /* renamed from: b */
        void mo9310b();

        /* renamed from: c */
        void mo9309c(int i);

        /* renamed from: d */
        void mo9308d(int i, float f);
    }

    /* renamed from: me.imid.swipebacklayout.lib.SwipeBackLayout$c */
    /* loaded from: classes.dex */
    public interface AbstractC0794c extends AbstractC0793b {
        /* renamed from: a */
        void mo9311a();
    }

    /* renamed from: me.imid.swipebacklayout.lib.SwipeBackLayout$d */
    /* loaded from: classes.dex */
    public class C0795d extends ViewDragHelper.AbstractC1163c {

        /* renamed from: a */
        public boolean f4957a;

        public C0795d(C0792a aVar) {
        }

        @Override // tencent.p080bt.ViewDragHelper.AbstractC1163c
        /* renamed from: a */
        public void mo9614a(View view, int i, int i2, int i3, int i4) {
            List<AbstractC0793b> list;
            SwipeBackLayout swipeBackLayout = SwipeBackLayout.this;
            int i5 = swipeBackLayout.f4956q;
            if ((i5 & 1) != 0) {
                swipeBackLayout.f4945f = Math.abs(i / (SwipeBackLayout.this.f4949j.getIntrinsicWidth() + swipeBackLayout.f4943d.getWidth()));
            } else if ((i5 & 2) != 0) {
                swipeBackLayout.f4945f = Math.abs(i / (SwipeBackLayout.this.f4950k.getIntrinsicWidth() + swipeBackLayout.f4943d.getWidth()));
            } else if ((i5 & 8) != 0) {
                swipeBackLayout.f4945f = Math.abs(i2 / (SwipeBackLayout.this.f4951l.getIntrinsicHeight() + swipeBackLayout.f4943d.getHeight()));
            }
            SwipeBackLayout swipeBackLayout2 = SwipeBackLayout.this;
            swipeBackLayout2.f4946g = i;
            swipeBackLayout2.f4947h = i2;
            swipeBackLayout2.invalidate();
            SwipeBackLayout swipeBackLayout3 = SwipeBackLayout.this;
            if (swipeBackLayout3.f4945f < swipeBackLayout3.f4941b && !this.f4957a) {
                this.f4957a = true;
            }
            List<AbstractC0793b> list2 = swipeBackLayout3.f4948i;
            if (list2 != null && !list2.isEmpty()) {
                for (AbstractC0793b bVar : SwipeBackLayout.this.f4948i) {
                    SwipeBackLayout swipeBackLayout4 = SwipeBackLayout.this;
                    bVar.mo9308d(swipeBackLayout4.f4944e.f6213a, swipeBackLayout4.f4945f);
                }
            }
            List<AbstractC0793b> list3 = SwipeBackLayout.this.f4948i;
            if (list3 != null && !list3.isEmpty()) {
                SwipeBackLayout swipeBackLayout5 = SwipeBackLayout.this;
                if (swipeBackLayout5.f4944e.f6213a == 1 && swipeBackLayout5.f4945f >= swipeBackLayout5.f4941b && this.f4957a) {
                    this.f4957a = false;
                    for (AbstractC0793b bVar2 : swipeBackLayout5.f4948i) {
                        bVar2.mo9310b();
                    }
                }
            }
            SwipeBackLayout swipeBackLayout6 = SwipeBackLayout.this;
            if (!(swipeBackLayout6.f4945f < 1.0f || (list = swipeBackLayout6.f4948i) == null || list.isEmpty())) {
                for (AbstractC0793b bVar3 : SwipeBackLayout.this.f4948i) {
                    if (bVar3 instanceof AbstractC0794c) {
                        ((AbstractC0794c) bVar3).mo9311a();
                    }
                }
            }
        }
    }

    public SwipeBackLayout(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public void m9984a(int i, int i2) {
        Drawable drawable = getResources().getDrawable(i);
        if ((i2 & 1) != 0) {
            this.f4949j = drawable;
        } else if ((i2 & 2) != 0) {
            this.f4950k = drawable;
        } else if ((i2 & 8) != 0) {
            this.f4951l = drawable;
        }
        invalidate();
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f4952m = 1.0f - this.f4945f;
        ViewDragHelper bVar = this.f4944e;
        boolean z = false;
        if (bVar.f6213a == 2) {
            boolean computeScrollOffset = bVar.f6229q.f18476a.computeScrollOffset();
            int currX = bVar.f6229q.f18476a.getCurrX();
            int currY = bVar.f6229q.f18476a.getCurrY();
            int left = currX - bVar.f6231s.getLeft();
            int top = currY - bVar.f6231s.getTop();
            if (left != 0) {
                bVar.f6231s.offsetLeftAndRight(left);
            }
            if (top != 0) {
                bVar.f6231s.offsetTopAndBottom(top);
            }
            if (!(left == 0 && top == 0)) {
                bVar.f6230r.mo9614a(bVar.f6231s, currX, currY, left, top);
            }
            if (computeScrollOffset && currX == bVar.f6229q.f18476a.getFinalX() && currY == bVar.f6229q.f18476a.getFinalY()) {
                bVar.f6229q.f18476a.abortAnimation();
                computeScrollOffset = bVar.f6229q.f18476a.isFinished();
            }
            if (!computeScrollOffset) {
                bVar.f6233u.post(bVar.f6234v);
            }
        }
        if (bVar.f6213a == 2) {
            z = true;
        }
        if (z) {
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = view == this.f4943d;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (this.f4952m > 0.0f && z && this.f4944e.f6213a != 0) {
            Rect rect = this.f4955p;
            view.getHitRect(rect);
            if ((this.f4940a & 1) != 0) {
                Drawable drawable = this.f4949j;
                drawable.setBounds(rect.left - drawable.getIntrinsicWidth(), rect.top, rect.left, rect.bottom);
                this.f4949j.setAlpha((int) (this.f4952m * 255.0f));
                this.f4949j.draw(canvas);
            }
            if ((this.f4940a & 2) != 0) {
                Drawable drawable2 = this.f4950k;
                int i = rect.right;
                drawable2.setBounds(i, rect.top, drawable2.getIntrinsicWidth() + i, rect.bottom);
                this.f4950k.setAlpha((int) (this.f4952m * 255.0f));
                this.f4950k.draw(canvas);
            }
            if ((this.f4940a & 8) != 0) {
                Drawable drawable3 = this.f4951l;
                int i2 = rect.left;
                int i3 = rect.bottom;
                drawable3.setBounds(i2, i3, rect.right, drawable3.getIntrinsicHeight() + i3);
                this.f4951l.setAlpha((int) (this.f4952m * 255.0f));
                this.f4951l.draw(canvas);
            }
            int i4 = this.f4953n;
            int i5 = (i4 & 16777215) | (((int) ((((-16777216) & i4) >>> 24) * this.f4952m)) << 24);
            int i6 = this.f4956q;
            if ((i6 & 1) != 0) {
                canvas.clipRect(0, 0, view.getLeft(), getHeight());
            } else if ((i6 & 2) != 0) {
                canvas.clipRect(view.getRight(), 0, getRight(), getHeight());
            } else if ((i6 & 8) != 0) {
                canvas.clipRect(view.getLeft(), view.getBottom(), getRight(), getHeight());
            }
            canvas.drawColor(i5);
        }
        return drawChild;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f4942c) {
            return false;
        }
        try {
            return this.f4944e.m9616q(motionEvent);
        } catch (ArrayIndexOutOfBoundsException unused) {
            return false;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f4954o = true;
        View view = this.f4943d;
        if (view != null) {
            int i5 = this.f4946g;
            view.layout(i5, this.f4947h, view.getMeasuredWidth() + i5, this.f4943d.getMeasuredHeight() + this.f4947h);
        }
        this.f4954o = false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int min;
        int i2;
        int i3 = 0;
        if (!this.f4942c) {
            return false;
        }
        ViewDragHelper bVar = this.f4944e;
        Objects.requireNonNull(bVar);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            bVar.m9632a();
        }
        if (bVar.f6224l == null) {
            bVar.f6224l = VelocityTracker.obtain();
        }
        bVar.f6224l.addMovement(motionEvent);
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View j = bVar.m9623j((int) x, (int) y);
            bVar.m9619n(x, y, pointerId);
            bVar.m9615r(j, pointerId);
            if ((bVar.f6220h[pointerId] & bVar.f6228p) != 0) {
                Objects.requireNonNull(bVar.f6230r);
            }
        } else if (actionMasked == 1) {
            if (bVar.f6213a == 1) {
                bVar.m9621l();
            }
            bVar.m9632a();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                if (bVar.f6213a == 1) {
                    bVar.m9624i(0.0f, 0.0f);
                }
                bVar.m9632a();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x2 = motionEvent.getX(actionIndex);
                float y2 = motionEvent.getY(actionIndex);
                bVar.m9619n(x2, y2, pointerId2);
                if (bVar.f6213a == 0) {
                    bVar.m9615r(bVar.m9623j((int) x2, (int) y2), pointerId2);
                    if ((bVar.f6220h[pointerId2] & bVar.f6228p) != 0) {
                        Objects.requireNonNull(bVar.f6230r);
                    }
                } else {
                    int i4 = (int) x2;
                    int i5 = (int) y2;
                    View view = bVar.f6231s;
                    if (view != null && i4 >= view.getLeft() && i4 < view.getRight() && i5 >= view.getTop() && i5 < view.getBottom()) {
                        i3 = 1;
                    }
                    if (i3 != 0) {
                        bVar.m9615r(bVar.f6231s, pointerId2);
                    }
                }
            } else if (actionMasked == 6) {
                int pointerId3 = motionEvent.getPointerId(actionIndex);
                if (bVar.f6213a == 1 && pointerId3 == bVar.f6215c) {
                    int pointerCount = motionEvent.getPointerCount();
                    while (true) {
                        if (i3 >= pointerCount) {
                            i2 = -1;
                            break;
                        }
                        int pointerId4 = motionEvent.getPointerId(i3);
                        if (pointerId4 != bVar.f6215c) {
                            View j2 = bVar.m9623j((int) motionEvent.getX(i3), (int) motionEvent.getY(i3));
                            View view2 = bVar.f6231s;
                            if (j2 == view2 && bVar.m9615r(view2, pointerId4)) {
                                i2 = bVar.f6215c;
                                break;
                            }
                        }
                        i3++;
                    }
                    if (i2 == -1) {
                        bVar.m9621l();
                    }
                }
                bVar.m9626g(pointerId3);
            }
        } else if (bVar.f6213a == 1) {
            int findPointerIndex = motionEvent.findPointerIndex(bVar.f6215c);
            float x3 = motionEvent.getX(findPointerIndex);
            float y3 = motionEvent.getY(findPointerIndex);
            float[] fArr = bVar.f6218f;
            int i6 = bVar.f6215c;
            int i7 = (int) (x3 - fArr[i6]);
            int i8 = (int) (y3 - bVar.f6219g[i6]);
            int left = bVar.f6231s.getLeft() + i7;
            int top = bVar.f6231s.getTop() + i8;
            int left2 = bVar.f6231s.getLeft();
            int top2 = bVar.f6231s.getTop();
            if (i7 != 0) {
                ViewDragHelper.AbstractC1163c cVar = bVar.f6230r;
                View view3 = bVar.f6231s;
                int i9 = SwipeBackLayout.this.f4956q;
                if ((i9 & 1) != 0) {
                    min = Math.min(view3.getWidth(), Math.max(left, 0));
                } else if ((2 & i9) != 0) {
                    min = Math.min(0, Math.max(left, -view3.getWidth()));
                } else {
                    left = 0;
                    bVar.f6231s.offsetLeftAndRight(left - left2);
                }
                left = min;
                bVar.f6231s.offsetLeftAndRight(left - left2);
            }
            int i10 = left;
            if (i8 != 0) {
                ViewDragHelper.AbstractC1163c cVar2 = bVar.f6230r;
                View view4 = bVar.f6231s;
                if ((SwipeBackLayout.this.f4956q & 8) != 0) {
                    i3 = Math.min(0, Math.max(top, -view4.getHeight()));
                }
                bVar.f6231s.offsetTopAndBottom(i3 - top2);
                i = i3;
            } else {
                i = top;
            }
            if (!(i7 == 0 && i8 == 0)) {
                bVar.f6230r.mo9614a(bVar.f6231s, i10, i, i10 - left2, i - top2);
            }
            bVar.m9618o(motionEvent);
        } else {
            int pointerCount2 = motionEvent.getPointerCount();
            while (i3 < pointerCount2) {
                int pointerId5 = motionEvent.getPointerId(i3);
                float x4 = motionEvent.getX(i3);
                float y4 = motionEvent.getY(i3);
                float f = x4 - bVar.f6216d[pointerId5];
                float f2 = y4 - bVar.f6217e[pointerId5];
                bVar.m9620m(f, f2, pointerId5);
                if (bVar.f6213a != 1) {
                    View j3 = bVar.m9623j((int) x4, (int) y4);
                    if (bVar.m9629d(j3, f, f2) && bVar.m9615r(j3, pointerId5)) {
                        break;
                    }
                    i3++;
                } else {
                    break;
                }
            }
            bVar.m9618o(motionEvent);
        }
        return true;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (!this.f4954o) {
            super.requestLayout();
        }
    }

    public void setContentView(View view) {
        this.f4943d = view;
    }

    public void setEdgeSize(int i) {
        this.f4944e.f6227o = i;
    }

    public void setEdgeTrackingEnabled(int i) {
        this.f4940a = i;
        this.f4944e.f6228p = i;
    }

    public void setEnableGesture(boolean z) {
        this.f4942c = z;
    }

    public void setScrimColor(int i) {
        this.f4953n = i;
        invalidate();
    }

    public void setScrollThresHold(float f) {
        if (f >= 1.0f || f <= 0.0f) {
            throw new IllegalArgumentException("Threshold value should be between 0 and 1.0");
        }
        this.f4941b = f;
    }

    @Deprecated
    public void setSwipeListener(AbstractC0793b bVar) {
        if (this.f4948i == null) {
            this.f4948i = new ArrayList();
        }
        this.f4948i.add(bVar);
    }

    public SwipeBackLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.SwipeBackLayoutStyle);
    }

    public SwipeBackLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        this.f4941b = 0.3f;
        this.f4942c = true;
        this.f4953n = -1728053248;
        this.f4955p = new Rect();
        this.f4944e = new ViewDragHelper(getContext(), this, new C0795d(null));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1160a.f6211a, i, R.style.SwipeBackLayout);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(1, -1);
        if (dimensionPixelSize > 0) {
            setEdgeSize(dimensionPixelSize);
        }
        setEdgeTrackingEnabled(f4939r[obtainStyledAttributes.getInt(0, 0)]);
        int resourceId = obtainStyledAttributes.getResourceId(3, R.drawable.shadow_left);
        int resourceId2 = obtainStyledAttributes.getResourceId(4, R.drawable.shadow_right);
        int resourceId3 = obtainStyledAttributes.getResourceId(2, R.drawable.shadow_bottom);
        m9984a(resourceId, 1);
        m9984a(resourceId2, 2);
        m9984a(resourceId3, 8);
        obtainStyledAttributes.recycle();
        float f = getResources().getDisplayMetrics().density * 400.0f;
        ViewDragHelper bVar = this.f4944e;
        bVar.f6226n = f;
        bVar.f6225m = f * 2.0f;
    }
}
