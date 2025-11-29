package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import p006b.p028g.p038l.C1103d;
import p006b.p028g.p038l.C1158w;
import p006b.p057p.C1273b;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: androidx.recyclerview.widget.h */
/* loaded from: classes.dex */
public class C0751h extends RecyclerView.AbstractC0690o implements RecyclerView.AbstractC0692q {

    /* renamed from: A */
    private C0760g f3819A;

    /* renamed from: C */
    private Rect f3821C;

    /* renamed from: D */
    private long f3822D;

    /* renamed from: d */
    float f3826d;

    /* renamed from: e */
    float f3827e;

    /* renamed from: f */
    private float f3828f;

    /* renamed from: g */
    private float f3829g;

    /* renamed from: h */
    float f3830h;

    /* renamed from: i */
    float f3831i;

    /* renamed from: j */
    private float f3832j;

    /* renamed from: k */
    private float f3833k;

    /* renamed from: m */
    AbstractC0757f f3835m;

    /* renamed from: o */
    int f3837o;

    /* renamed from: q */
    private int f3839q;

    /* renamed from: r */
    RecyclerView f3840r;

    /* renamed from: t */
    VelocityTracker f3842t;

    /* renamed from: u */
    private List<RecyclerView.AbstractC0675d0> f3843u;

    /* renamed from: v */
    private List<Integer> f3844v;

    /* renamed from: z */
    C1103d f3848z;

    /* renamed from: a */
    final List<View> f3823a = new ArrayList();

    /* renamed from: b */
    private final float[] f3824b = new float[2];

    /* renamed from: c */
    RecyclerView.AbstractC0675d0 f3825c = null;

    /* renamed from: l */
    int f3834l = -1;

    /* renamed from: n */
    private int f3836n = 0;

    /* renamed from: p */
    List<C0761h> f3838p = new ArrayList();

    /* renamed from: s */
    final Runnable f3841s = new RunnableC0752a();

    /* renamed from: w */
    private RecyclerView.AbstractC0683k f3845w = null;

    /* renamed from: x */
    View f3846x = null;

    /* renamed from: y */
    int f3847y = -1;

    /* renamed from: B */
    private final RecyclerView.AbstractC0694s f3820B = new C0753b();

    /* renamed from: androidx.recyclerview.widget.h$a */
    /* loaded from: classes.dex */
    class RunnableC0752a implements Runnable {
        RunnableC0752a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0751h c0751h = C0751h.this;
            if (c0751h.f3825c == null || !c0751h.m24216B()) {
                return;
            }
            C0751h c0751h2 = C0751h.this;
            RecyclerView.AbstractC0675d0 abstractC0675d0 = c0751h2.f3825c;
            if (abstractC0675d0 != null) {
                c0751h2.m24194w(abstractC0675d0);
            }
            C0751h c0751h3 = C0751h.this;
            c0751h3.f3840r.removeCallbacks(c0751h3.f3841s);
            C1158w.m22590f0(C0751h.this.f3840r, this);
        }
    }

    /* renamed from: androidx.recyclerview.widget.h$b */
    /* loaded from: classes.dex */
    class C0753b implements RecyclerView.AbstractC0694s {
        C0753b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0694s
        public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
            int findPointerIndex;
            C0761h m24201p;
            C0751h.this.f3848z.m22852a(motionEvent);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                C0751h.this.f3834l = motionEvent.getPointerId(0);
                C0751h.this.f3826d = motionEvent.getX();
                C0751h.this.f3827e = motionEvent.getY();
                C0751h.this.m24193x();
                C0751h c0751h = C0751h.this;
                if (c0751h.f3825c == null && (m24201p = c0751h.m24201p(motionEvent)) != null) {
                    C0751h c0751h2 = C0751h.this;
                    c0751h2.f3826d -= m24201p.f3872j;
                    c0751h2.f3827e -= m24201p.f3873k;
                    c0751h2.m24202o(m24201p.f3867e, true);
                    if (C0751h.this.f3823a.remove(m24201p.f3867e.itemView)) {
                        C0751h c0751h3 = C0751h.this;
                        c0751h3.f3835m.clearView(c0751h3.f3840r, m24201p.f3867e);
                    }
                    C0751h.this.m24215C(m24201p.f3867e, m24201p.f3868f);
                    C0751h c0751h4 = C0751h.this;
                    c0751h4.m24209I(motionEvent, c0751h4.f3837o, 0);
                }
            } else if (actionMasked == 3 || actionMasked == 1) {
                C0751h c0751h5 = C0751h.this;
                c0751h5.f3834l = -1;
                c0751h5.m24215C(null, 0);
            } else {
                int i = C0751h.this.f3834l;
                if (i != -1 && (findPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                    C0751h.this.m24205l(actionMasked, motionEvent, findPointerIndex);
                }
            }
            VelocityTracker velocityTracker = C0751h.this.f3842t;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            return C0751h.this.f3825c != null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0694s
        /* renamed from: onRequestDisallowInterceptTouchEvent */
        public void mo13815x839c8bb2(boolean z) {
            if (!z) {
                return;
            }
            C0751h.this.m24215C(null, 0);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0694s
        public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
            C0751h.this.f3848z.m22852a(motionEvent);
            VelocityTracker velocityTracker = C0751h.this.f3842t;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            if (C0751h.this.f3834l == -1) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            int findPointerIndex = motionEvent.findPointerIndex(C0751h.this.f3834l);
            if (findPointerIndex >= 0) {
                C0751h.this.m24205l(actionMasked, motionEvent, findPointerIndex);
            }
            C0751h c0751h = C0751h.this;
            RecyclerView.AbstractC0675d0 abstractC0675d0 = c0751h.f3825c;
            if (abstractC0675d0 == null) {
                return;
            }
            int i = 0;
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (findPointerIndex < 0) {
                        return;
                    }
                    c0751h.m24209I(motionEvent, c0751h.f3837o, findPointerIndex);
                    C0751h.this.m24194w(abstractC0675d0);
                    C0751h c0751h2 = C0751h.this;
                    c0751h2.f3840r.removeCallbacks(c0751h2.f3841s);
                    C0751h.this.f3841s.run();
                    C0751h.this.f3840r.invalidate();
                    return;
                } else if (actionMasked != 3) {
                    if (actionMasked != 6) {
                        return;
                    }
                    int actionIndex = motionEvent.getActionIndex();
                    int pointerId = motionEvent.getPointerId(actionIndex);
                    C0751h c0751h3 = C0751h.this;
                    if (pointerId != c0751h3.f3834l) {
                        return;
                    }
                    if (actionIndex == 0) {
                        i = 1;
                    }
                    c0751h3.f3834l = motionEvent.getPointerId(i);
                    C0751h c0751h4 = C0751h.this;
                    c0751h4.m24209I(motionEvent, c0751h4.f3837o, actionIndex);
                    return;
                } else {
                    VelocityTracker velocityTracker2 = c0751h.f3842t;
                    if (velocityTracker2 != null) {
                        velocityTracker2.clear();
                    }
                }
            }
            C0751h.this.m24215C(null, 0);
            C0751h.this.f3834l = -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.h$c */
    /* loaded from: classes.dex */
    public class C0754c extends C0761h {

        /* renamed from: o */
        final /* synthetic */ int f3851o;

        /* renamed from: p */
        final /* synthetic */ RecyclerView.AbstractC0675d0 f3852p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0754c(RecyclerView.AbstractC0675d0 abstractC0675d0, int i, int i2, float f, float f2, float f3, float f4, int i3, RecyclerView.AbstractC0675d0 abstractC0675d02) {
            super(abstractC0675d0, i, i2, f, f2, f3, f4);
            this.f3851o = i3;
            this.f3852p = abstractC0675d02;
        }

        @Override // androidx.recyclerview.widget.C0751h.C0761h, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (this.f3874l) {
                return;
            }
            if (this.f3851o <= 0) {
                C0751h c0751h = C0751h.this;
                c0751h.f3835m.clearView(c0751h.f3840r, this.f3852p);
            } else {
                C0751h.this.f3823a.add(this.f3852p.itemView);
                this.f3871i = true;
                int i = this.f3851o;
                if (i > 0) {
                    C0751h.this.m24192y(this, i);
                }
            }
            C0751h c0751h2 = C0751h.this;
            View view = c0751h2.f3846x;
            View view2 = this.f3852p.itemView;
            if (view != view2) {
                return;
            }
            c0751h2.m24217A(view2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.h$d */
    /* loaded from: classes.dex */
    public class RunnableC0755d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C0761h f3854a;

        /* renamed from: b */
        final /* synthetic */ int f3855b;

        RunnableC0755d(C0761h c0761h, int i) {
            this.f3854a = c0761h;
            this.f3855b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = C0751h.this.f3840r;
            if (recyclerView == null || !recyclerView.isAttachedToWindow()) {
                return;
            }
            C0761h c0761h = this.f3854a;
            if (c0761h.f3874l || c0761h.f3867e.getAbsoluteAdapterPosition() == -1) {
                return;
            }
            RecyclerView.AbstractC0685m itemAnimator = C0751h.this.f3840r.getItemAnimator();
            if ((itemAnimator == null || !itemAnimator.m24581q(null)) && !C0751h.this.m24196u()) {
                C0751h.this.f3835m.onSwiped(this.f3854a.f3867e, this.f3855b);
            } else {
                C0751h.this.f3840r.post(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.h$e */
    /* loaded from: classes.dex */
    public class C0756e implements RecyclerView.AbstractC0683k {
        C0756e() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0683k
        /* renamed from: a */
        public int mo24190a(int i, int i2) {
            C0751h c0751h = C0751h.this;
            View view = c0751h.f3846x;
            if (view == null) {
                return i2;
            }
            int i3 = c0751h.f3847y;
            if (i3 == -1) {
                i3 = c0751h.f3840r.indexOfChild(view);
                C0751h.this.f3847y = i3;
            }
            return i2 == i + (-1) ? i3 : i2 < i3 ? i2 : i2 + 1;
        }
    }

    /* renamed from: androidx.recyclerview.widget.h$f */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0757f {
        private static final int ABS_HORIZONTAL_DIR_FLAGS = 789516;

        /* renamed from: DEFAULT_DRAG_ANIMATION_DURATION */
        public static final int f3858xf7b9b4dc = 200;

        /* renamed from: DEFAULT_SWIPE_ANIMATION_DURATION */
        public static final int f3859xd98461b2 = 250;

        /* renamed from: DRAG_SCROLL_ACCELERATION_LIMIT_TIME_MS */
        private static final long f3860xd2d1169c = 2000;
        static final int RELATIVE_DIR_FLAGS = 3158064;
        private static final Interpolator sDragScrollInterpolator = new animationInterpolatorC0758a();
        private static final Interpolator sDragViewScrollCapInterpolator = new animationInterpolatorC0759b();
        private int mCachedMaxScrollSpeed = -1;

        /* renamed from: androidx.recyclerview.widget.h$f$a  reason: invalid class name */
        /* loaded from: classes.dex */
        class animationInterpolatorC0758a implements Interpolator {
            animationInterpolatorC0758a() {
            }

            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                return f * f * f * f * f;
            }
        }

        /* renamed from: androidx.recyclerview.widget.h$f$b  reason: invalid class name */
        /* loaded from: classes.dex */
        class animationInterpolatorC0759b implements Interpolator {
            animationInterpolatorC0759b() {
            }

            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                float f2 = f - 1.0f;
                return (f2 * f2 * f2 * f2 * f2) + 1.0f;
            }
        }

        public static int convertToRelativeDirection(int i, int i2) {
            int i3;
            int i4 = i & ABS_HORIZONTAL_DIR_FLAGS;
            if (i4 == 0) {
                return i;
            }
            int i5 = i & (~i4);
            if (i2 == 0) {
                i3 = i4 << 2;
            } else {
                int i6 = i4 << 1;
                i5 |= (-789517) & i6;
                i3 = (i6 & ABS_HORIZONTAL_DIR_FLAGS) << 2;
            }
            return i5 | i3;
        }

        public static AbstractC0764i getDefaultUIUtil() {
            return C0765j.f3878a;
        }

        private int getMaxDragScroll(RecyclerView recyclerView) {
            if (this.mCachedMaxScrollSpeed == -1) {
                this.mCachedMaxScrollSpeed = recyclerView.getResources().getDimensionPixelSize(C1273b.f6101d);
            }
            return this.mCachedMaxScrollSpeed;
        }

        public static int makeFlag(int i, int i2) {
            return i2 << (i * 8);
        }

        public static int makeMovementFlags(int i, int i2) {
            int makeFlag = makeFlag(0, i2 | i);
            return makeFlag(2, i) | makeFlag(1, i2) | makeFlag;
        }

        public boolean canDropOver(RecyclerView recyclerView, RecyclerView.AbstractC0675d0 abstractC0675d0, RecyclerView.AbstractC0675d0 abstractC0675d02) {
            return true;
        }

        public RecyclerView.AbstractC0675d0 chooseDropTarget(RecyclerView.AbstractC0675d0 abstractC0675d0, List<RecyclerView.AbstractC0675d0> list, int i, int i2) {
            int bottom;
            int abs;
            int top;
            int abs2;
            int left;
            int abs3;
            int right;
            int abs4;
            int width = i + abstractC0675d0.itemView.getWidth();
            int height = i2 + abstractC0675d0.itemView.getHeight();
            int left2 = i - abstractC0675d0.itemView.getLeft();
            int top2 = i2 - abstractC0675d0.itemView.getTop();
            int size = list.size();
            RecyclerView.AbstractC0675d0 abstractC0675d02 = null;
            int i3 = -1;
            for (int i4 = 0; i4 < size; i4++) {
                RecyclerView.AbstractC0675d0 abstractC0675d03 = list.get(i4);
                if (left2 > 0 && (right = abstractC0675d03.itemView.getRight() - width) < 0 && abstractC0675d03.itemView.getRight() > abstractC0675d0.itemView.getRight() && (abs4 = Math.abs(right)) > i3) {
                    abstractC0675d02 = abstractC0675d03;
                    i3 = abs4;
                }
                if (left2 < 0 && (left = abstractC0675d03.itemView.getLeft() - i) > 0 && abstractC0675d03.itemView.getLeft() < abstractC0675d0.itemView.getLeft() && (abs3 = Math.abs(left)) > i3) {
                    abstractC0675d02 = abstractC0675d03;
                    i3 = abs3;
                }
                if (top2 < 0 && (top = abstractC0675d03.itemView.getTop() - i2) > 0 && abstractC0675d03.itemView.getTop() < abstractC0675d0.itemView.getTop() && (abs2 = Math.abs(top)) > i3) {
                    abstractC0675d02 = abstractC0675d03;
                    i3 = abs2;
                }
                if (top2 > 0 && (bottom = abstractC0675d03.itemView.getBottom() - height) < 0 && abstractC0675d03.itemView.getBottom() > abstractC0675d0.itemView.getBottom() && (abs = Math.abs(bottom)) > i3) {
                    abstractC0675d02 = abstractC0675d03;
                    i3 = abs;
                }
            }
            return abstractC0675d02;
        }

        public void clearView(RecyclerView recyclerView, RecyclerView.AbstractC0675d0 abstractC0675d0) {
            C0765j.f3878a.mo24182a(abstractC0675d0.itemView);
        }

        public int convertToAbsoluteDirection(int i, int i2) {
            int i3;
            int i4 = i & RELATIVE_DIR_FLAGS;
            if (i4 == 0) {
                return i;
            }
            int i5 = i & (~i4);
            if (i2 == 0) {
                i3 = i4 >> 2;
            } else {
                int i6 = i4 >> 1;
                i5 |= (-3158065) & i6;
                i3 = (i6 & RELATIVE_DIR_FLAGS) >> 2;
            }
            return i5 | i3;
        }

        final int getAbsoluteMovementFlags(RecyclerView recyclerView, RecyclerView.AbstractC0675d0 abstractC0675d0) {
            return convertToAbsoluteDirection(getMovementFlags(recyclerView, abstractC0675d0), C1158w.m22644B(recyclerView));
        }

        public long getAnimationDuration(RecyclerView recyclerView, int i, float f, float f2) {
            RecyclerView.AbstractC0685m itemAnimator = recyclerView.getItemAnimator();
            return itemAnimator == null ? i == 8 ? 200L : 250L : i == 8 ? itemAnimator.m24583n() : itemAnimator.m24582o();
        }

        public int getBoundingBoxMargin() {
            return 0;
        }

        public abstract float getMoveThreshold(RecyclerView.AbstractC0675d0 abstractC0675d0);

        public abstract int getMovementFlags(RecyclerView recyclerView, RecyclerView.AbstractC0675d0 abstractC0675d0);

        public float getSwipeEscapeVelocity(float f) {
            return f;
        }

        public abstract float getSwipeThreshold(RecyclerView.AbstractC0675d0 abstractC0675d0);

        public float getSwipeVelocityThreshold(float f) {
            return f;
        }

        boolean hasDragFlag(RecyclerView recyclerView, RecyclerView.AbstractC0675d0 abstractC0675d0) {
            return (getAbsoluteMovementFlags(recyclerView, abstractC0675d0) & 16711680) != 0;
        }

        boolean hasSwipeFlag(RecyclerView recyclerView, RecyclerView.AbstractC0675d0 abstractC0675d0) {
            return (getAbsoluteMovementFlags(recyclerView, abstractC0675d0) & 65280) != 0;
        }

        public int interpolateOutOfBoundsScroll(RecyclerView recyclerView, int i, int i2, int i3, long j) {
            float f = 1.0f;
            int signum = (int) (((int) Math.signum(i2)) * getMaxDragScroll(recyclerView) * sDragViewScrollCapInterpolator.getInterpolation(Math.min(1.0f, (Math.abs(i2) * 1.0f) / i)));
            if (j <= f3860xd2d1169c) {
                f = ((float) j) / 2000.0f;
            }
            int interpolation = (int) (signum * sDragScrollInterpolator.getInterpolation(f));
            return interpolation == 0 ? i2 > 0 ? 1 : -1 : interpolation;
        }

        public abstract boolean isItemViewSwipeEnabled();

        public abstract boolean isLongPressDragEnabled();

        public void onChildDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.AbstractC0675d0 abstractC0675d0, float f, float f2, int i, boolean z) {
            C0765j.f3878a.mo24179d(canvas, recyclerView, abstractC0675d0.itemView, f, f2, i, z);
        }

        public void onChildDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.AbstractC0675d0 abstractC0675d0, float f, float f2, int i, boolean z) {
            C0765j.f3878a.mo24180c(canvas, recyclerView, abstractC0675d0.itemView, f, f2, i, z);
        }

        void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.AbstractC0675d0 abstractC0675d0, List<C0761h> list, int i, float f, float f2) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                C0761h c0761h = list.get(i2);
                c0761h.m24184e();
                int save = canvas.save();
                onChildDraw(canvas, recyclerView, c0761h.f3867e, c0761h.f3872j, c0761h.f3873k, c0761h.f3868f, false);
                canvas.restoreToCount(save);
            }
            if (abstractC0675d0 != null) {
                int save2 = canvas.save();
                onChildDraw(canvas, recyclerView, abstractC0675d0, f, f2, i, true);
                canvas.restoreToCount(save2);
            }
        }

        void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.AbstractC0675d0 abstractC0675d0, List<C0761h> list, int i, float f, float f2) {
            int size = list.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                C0761h c0761h = list.get(i2);
                int save = canvas.save();
                onChildDrawOver(canvas, recyclerView, c0761h.f3867e, c0761h.f3872j, c0761h.f3873k, c0761h.f3868f, false);
                canvas.restoreToCount(save);
            }
            if (abstractC0675d0 != null) {
                int save2 = canvas.save();
                onChildDrawOver(canvas, recyclerView, abstractC0675d0, f, f2, i, true);
                canvas.restoreToCount(save2);
            }
            for (int i3 = size - 1; i3 >= 0; i3--) {
                C0761h c0761h2 = list.get(i3);
                boolean z2 = c0761h2.f3875m;
                if (z2 && !c0761h2.f3871i) {
                    list.remove(i3);
                } else if (!z2) {
                    z = true;
                }
            }
            if (z) {
                recyclerView.invalidate();
            }
        }

        public abstract boolean onMove(RecyclerView recyclerView, RecyclerView.AbstractC0675d0 abstractC0675d0, RecyclerView.AbstractC0675d0 abstractC0675d02);

        public void onMoved(RecyclerView recyclerView, RecyclerView.AbstractC0675d0 abstractC0675d0, int i, RecyclerView.AbstractC0675d0 abstractC0675d02, int i2, int i3, int i4) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof AbstractC0763i) {
                ((AbstractC0763i) layoutManager).mo24183g(abstractC0675d0.itemView, abstractC0675d02.itemView, i3, i4);
                return;
            }
            if (layoutManager.mo5423v()) {
                if (layoutManager.m24658b0(abstractC0675d02.itemView) <= recyclerView.getPaddingLeft()) {
                    recyclerView.m24750m1(i2);
                }
                if (layoutManager.m24655e0(abstractC0675d02.itemView) >= recyclerView.getWidth() - recyclerView.getPaddingRight()) {
                    recyclerView.m24750m1(i2);
                }
            }
            if (!layoutManager.mo5400w()) {
                return;
            }
            if (layoutManager.m24654f0(abstractC0675d02.itemView) <= recyclerView.getPaddingTop()) {
                recyclerView.m24750m1(i2);
            }
            if (layoutManager.m24661Z(abstractC0675d02.itemView) < recyclerView.getHeight() - recyclerView.getPaddingBottom()) {
                return;
            }
            recyclerView.m24750m1(i2);
        }

        public void onSelectedChanged(RecyclerView.AbstractC0675d0 abstractC0675d0, int i) {
            if (abstractC0675d0 != null) {
                C0765j.f3878a.mo24181b(abstractC0675d0.itemView);
            }
        }

        public abstract void onSwiped(RecyclerView.AbstractC0675d0 abstractC0675d0, int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.recyclerview.widget.h$g */
    /* loaded from: classes.dex */
    public class C0760g extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a */
        private boolean f3861a = true;

        C0760g() {
        }

        /* renamed from: a */
        void m24189a() {
            this.f3861a = false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            View m24200q;
            RecyclerView.AbstractC0675d0 m24763i0;
            if (!this.f3861a || (m24200q = C0751h.this.m24200q(motionEvent)) == null || (m24763i0 = C0751h.this.f3840r.m24763i0(m24200q)) == null) {
                return;
            }
            C0751h c0751h = C0751h.this;
            if (!c0751h.f3835m.hasDragFlag(c0751h.f3840r, m24763i0)) {
                return;
            }
            int pointerId = motionEvent.getPointerId(0);
            int i = C0751h.this.f3834l;
            if (pointerId != i) {
                return;
            }
            int findPointerIndex = motionEvent.findPointerIndex(i);
            float x = motionEvent.getX(findPointerIndex);
            float y = motionEvent.getY(findPointerIndex);
            C0751h c0751h2 = C0751h.this;
            c0751h2.f3826d = x;
            c0751h2.f3827e = y;
            c0751h2.f3831i = 0.0f;
            c0751h2.f3830h = 0.0f;
            if (!c0751h2.f3835m.isLongPressDragEnabled()) {
                return;
            }
            C0751h.this.m24215C(m24763i0, 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.h$h */
    /* loaded from: classes.dex */
    public static class C0761h implements Animator.AnimatorListener {

        /* renamed from: a */
        final float f3863a;

        /* renamed from: b */
        final float f3864b;

        /* renamed from: c */
        final float f3865c;

        /* renamed from: d */
        final float f3866d;

        /* renamed from: e */
        final RecyclerView.AbstractC0675d0 f3867e;

        /* renamed from: f */
        final int f3868f;

        /* renamed from: g */
        final ValueAnimator f3869g;

        /* renamed from: h */
        final int f3870h;

        /* renamed from: i */
        boolean f3871i;

        /* renamed from: j */
        float f3872j;

        /* renamed from: k */
        float f3873k;

        /* renamed from: l */
        boolean f3874l = false;

        /* renamed from: m */
        boolean f3875m = false;

        /* renamed from: n */
        private float f3876n;

        /* renamed from: androidx.recyclerview.widget.h$h$a */
        /* loaded from: classes.dex */
        class C0762a implements ValueAnimator.AnimatorUpdateListener {
            C0762a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                C0761h.this.m24186c(valueAnimator.getAnimatedFraction());
            }
        }

        C0761h(RecyclerView.AbstractC0675d0 abstractC0675d0, int i, int i2, float f, float f2, float f3, float f4) {
            this.f3868f = i2;
            this.f3870h = i;
            this.f3867e = abstractC0675d0;
            this.f3863a = f;
            this.f3864b = f2;
            this.f3865c = f3;
            this.f3866d = f4;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.f3869g = ofFloat;
            ofFloat.addUpdateListener(new C0762a());
            ofFloat.setTarget(abstractC0675d0.itemView);
            ofFloat.addListener(this);
            m24186c(0.0f);
        }

        /* renamed from: a */
        public void m24188a() {
            this.f3869g.cancel();
        }

        /* renamed from: b */
        public void m24187b(long j) {
            this.f3869g.setDuration(j);
        }

        /* renamed from: c */
        public void m24186c(float f) {
            this.f3876n = f;
        }

        /* renamed from: d */
        public void m24185d() {
            this.f3867e.setIsRecyclable(false);
            this.f3869g.start();
        }

        /* renamed from: e */
        public void m24184e() {
            float f = this.f3863a;
            float f2 = this.f3865c;
            this.f3872j = f == f2 ? this.f3867e.itemView.getTranslationX() : f + (this.f3876n * (f2 - f));
            float f3 = this.f3864b;
            float f4 = this.f3866d;
            this.f3873k = f3 == f4 ? this.f3867e.itemView.getTranslationY() : f3 + (this.f3876n * (f4 - f3));
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            m24186c(1.0f);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f3875m) {
                this.f3867e.setIsRecyclable(true);
            }
            this.f3875m = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* renamed from: androidx.recyclerview.widget.h$i */
    /* loaded from: classes.dex */
    public interface AbstractC0763i {
        /* renamed from: g */
        void mo24183g(View view, View view2, int i, int i2);
    }

    public C0751h(AbstractC0757f abstractC0757f) {
        this.f3835m = abstractC0757f;
    }

    /* renamed from: D */
    private void m24214D() {
        this.f3839q = ViewConfiguration.get(this.f3840r.getContext()).getScaledTouchSlop();
        this.f3840r.m24767h(this);
        this.f3840r.m24758k(this.f3820B);
        this.f3840r.m24761j(this);
        m24212F();
    }

    /* renamed from: F */
    private void m24212F() {
        this.f3819A = new C0760g();
        this.f3848z = new C1103d(this.f3840r.getContext(), this.f3819A);
    }

    /* renamed from: G */
    private void m24211G() {
        C0760g c0760g = this.f3819A;
        if (c0760g != null) {
            c0760g.m24189a();
            this.f3819A = null;
        }
        if (this.f3848z != null) {
            this.f3848z = null;
        }
    }

    /* renamed from: H */
    private int m24210H(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        if (this.f3836n == 2) {
            return 0;
        }
        int movementFlags = this.f3835m.getMovementFlags(this.f3840r, abstractC0675d0);
        int convertToAbsoluteDirection = (this.f3835m.convertToAbsoluteDirection(movementFlags, C1158w.m22644B(this.f3840r)) & 65280) >> 8;
        if (convertToAbsoluteDirection == 0) {
            return 0;
        }
        int i = (movementFlags & 65280) >> 8;
        if (Math.abs(this.f3830h) > Math.abs(this.f3831i)) {
            int m24206k = m24206k(abstractC0675d0, convertToAbsoluteDirection);
            if (m24206k > 0) {
                return (i & m24206k) == 0 ? AbstractC0757f.convertToRelativeDirection(m24206k, C1158w.m22644B(this.f3840r)) : m24206k;
            }
            int m24204m = m24204m(abstractC0675d0, convertToAbsoluteDirection);
            if (m24204m > 0) {
                return m24204m;
            }
        } else {
            int m24204m2 = m24204m(abstractC0675d0, convertToAbsoluteDirection);
            if (m24204m2 > 0) {
                return m24204m2;
            }
            int m24206k2 = m24206k(abstractC0675d0, convertToAbsoluteDirection);
            if (m24206k2 > 0) {
                return (i & m24206k2) == 0 ? AbstractC0757f.convertToRelativeDirection(m24206k2, C1158w.m22644B(this.f3840r)) : m24206k2;
            }
        }
        return 0;
    }

    /* renamed from: i */
    private void m24208i() {
        if (Build.VERSION.SDK_INT >= 21) {
            return;
        }
        if (this.f3845w == null) {
            this.f3845w = new C0756e();
        }
        this.f3840r.setChildDrawingOrderCallback(this.f3845w);
    }

    /* renamed from: k */
    private int m24206k(RecyclerView.AbstractC0675d0 abstractC0675d0, int i) {
        if ((i & 12) != 0) {
            int i2 = 8;
            int i3 = this.f3830h > 0.0f ? 8 : 4;
            VelocityTracker velocityTracker = this.f3842t;
            if (velocityTracker != null && this.f3834l > -1) {
                velocityTracker.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX, this.f3835m.getSwipeVelocityThreshold(this.f3829g));
                float xVelocity = this.f3842t.getXVelocity(this.f3834l);
                float yVelocity = this.f3842t.getYVelocity(this.f3834l);
                if (xVelocity <= 0.0f) {
                    i2 = 4;
                }
                float abs = Math.abs(xVelocity);
                if ((i2 & i) != 0 && i3 == i2 && abs >= this.f3835m.getSwipeEscapeVelocity(this.f3828f) && abs > Math.abs(yVelocity)) {
                    return i2;
                }
            }
            float width = this.f3840r.getWidth() * this.f3835m.getSwipeThreshold(abstractC0675d0);
            if ((i & i3) != 0 && Math.abs(this.f3830h) > width) {
                return i3;
            }
            return 0;
        }
        return 0;
    }

    /* renamed from: m */
    private int m24204m(RecyclerView.AbstractC0675d0 abstractC0675d0, int i) {
        if ((i & 3) != 0) {
            int i2 = 2;
            int i3 = this.f3831i > 0.0f ? 2 : 1;
            VelocityTracker velocityTracker = this.f3842t;
            if (velocityTracker != null && this.f3834l > -1) {
                velocityTracker.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX, this.f3835m.getSwipeVelocityThreshold(this.f3829g));
                float xVelocity = this.f3842t.getXVelocity(this.f3834l);
                float yVelocity = this.f3842t.getYVelocity(this.f3834l);
                if (yVelocity <= 0.0f) {
                    i2 = 1;
                }
                float abs = Math.abs(yVelocity);
                if ((i2 & i) != 0 && i2 == i3 && abs >= this.f3835m.getSwipeEscapeVelocity(this.f3828f) && abs > Math.abs(xVelocity)) {
                    return i2;
                }
            }
            float height = this.f3840r.getHeight() * this.f3835m.getSwipeThreshold(abstractC0675d0);
            if ((i & i3) != 0 && Math.abs(this.f3831i) > height) {
                return i3;
            }
            return 0;
        }
        return 0;
    }

    /* renamed from: n */
    private void m24203n() {
        this.f3840r.m24785a1(this);
        this.f3840r.m24780c1(this.f3820B);
        this.f3840r.m24783b1(this);
        for (int size = this.f3838p.size() - 1; size >= 0; size--) {
            C0761h c0761h = this.f3838p.get(0);
            c0761h.m24188a();
            this.f3835m.clearView(this.f3840r, c0761h.f3867e);
        }
        this.f3838p.clear();
        this.f3846x = null;
        this.f3847y = -1;
        m24191z();
        m24211G();
    }

    /* renamed from: r */
    private List<RecyclerView.AbstractC0675d0> m24199r(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        RecyclerView.AbstractC0675d0 abstractC0675d02 = abstractC0675d0;
        List<RecyclerView.AbstractC0675d0> list = this.f3843u;
        if (list == null) {
            this.f3843u = new ArrayList();
            this.f3844v = new ArrayList();
        } else {
            list.clear();
            this.f3844v.clear();
        }
        int boundingBoxMargin = this.f3835m.getBoundingBoxMargin();
        int round = Math.round(this.f3832j + this.f3830h) - boundingBoxMargin;
        int round2 = Math.round(this.f3833k + this.f3831i) - boundingBoxMargin;
        int i = boundingBoxMargin * 2;
        int width = abstractC0675d02.itemView.getWidth() + round + i;
        int height = abstractC0675d02.itemView.getHeight() + round2 + i;
        int i2 = (round + width) / 2;
        int i3 = (round2 + height) / 2;
        RecyclerView.LayoutManager layoutManager = this.f3840r.getLayoutManager();
        int m24672U = layoutManager.m24672U();
        int i4 = 0;
        while (i4 < m24672U) {
            View m24673T = layoutManager.m24673T(i4);
            if (m24673T != abstractC0675d02.itemView && m24673T.getBottom() >= round2 && m24673T.getTop() <= height && m24673T.getRight() >= round && m24673T.getLeft() <= width) {
                RecyclerView.AbstractC0675d0 m24763i0 = this.f3840r.m24763i0(m24673T);
                if (this.f3835m.canDropOver(this.f3840r, this.f3825c, m24763i0)) {
                    int abs = Math.abs(i2 - ((m24673T.getLeft() + m24673T.getRight()) / 2));
                    int abs2 = Math.abs(i3 - ((m24673T.getTop() + m24673T.getBottom()) / 2));
                    int i5 = (abs * abs) + (abs2 * abs2);
                    int size = this.f3843u.size();
                    int i6 = 0;
                    for (int i7 = 0; i7 < size && i5 > this.f3844v.get(i7).intValue(); i7++) {
                        i6++;
                    }
                    this.f3843u.add(i6, m24763i0);
                    this.f3844v.add(i6, Integer.valueOf(i5));
                }
            }
            i4++;
            abstractC0675d02 = abstractC0675d0;
        }
        return this.f3843u;
    }

    /* renamed from: s */
    private RecyclerView.AbstractC0675d0 m24198s(MotionEvent motionEvent) {
        View m24200q;
        RecyclerView.LayoutManager layoutManager = this.f3840r.getLayoutManager();
        int i = this.f3834l;
        if (i == -1) {
            return null;
        }
        int findPointerIndex = motionEvent.findPointerIndex(i);
        float abs = Math.abs(motionEvent.getX(findPointerIndex) - this.f3826d);
        float abs2 = Math.abs(motionEvent.getY(findPointerIndex) - this.f3827e);
        int i2 = this.f3839q;
        if (abs < i2 && abs2 < i2) {
            return null;
        }
        if (abs > abs2 && layoutManager.mo5423v()) {
            return null;
        }
        if ((abs2 > abs && layoutManager.mo5400w()) || (m24200q = m24200q(motionEvent)) == null) {
            return null;
        }
        return this.f3840r.m24763i0(m24200q);
    }

    /* renamed from: t */
    private void m24197t(float[] fArr) {
        if ((this.f3837o & 12) != 0) {
            fArr[0] = (this.f3832j + this.f3830h) - this.f3825c.itemView.getLeft();
        } else {
            fArr[0] = this.f3825c.itemView.getTranslationX();
        }
        if ((this.f3837o & 3) != 0) {
            fArr[1] = (this.f3833k + this.f3831i) - this.f3825c.itemView.getTop();
        } else {
            fArr[1] = this.f3825c.itemView.getTranslationY();
        }
    }

    /* renamed from: v */
    private static boolean m24195v(View view, float f, float f2, float f3, float f4) {
        return f >= f3 && f <= f3 + ((float) view.getWidth()) && f2 >= f4 && f2 <= f4 + ((float) view.getHeight());
    }

    /* renamed from: z */
    private void m24191z() {
        VelocityTracker velocityTracker = this.f3842t;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f3842t = null;
        }
    }

    /* renamed from: A */
    void m24217A(View view) {
        if (view == this.f3846x) {
            this.f3846x = null;
            if (this.f3845w == null) {
                return;
            }
            this.f3840r.setChildDrawingOrderCallback(null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c1, code lost:
        if (r1 > 0) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0100 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00fd  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    boolean m24216B() {
        int i;
        int i2;
        int i3;
        int width;
        if (this.f3825c == null) {
            this.f3822D = Long.MIN_VALUE;
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.f3822D;
        long j2 = j == Long.MIN_VALUE ? 0L : currentTimeMillis - j;
        RecyclerView.LayoutManager layoutManager = this.f3840r.getLayoutManager();
        if (this.f3821C == null) {
            this.f3821C = new Rect();
        }
        layoutManager.m24624u(this.f3825c.itemView, this.f3821C);
        if (layoutManager.mo5423v()) {
            int i4 = (int) (this.f3832j + this.f3830h);
            int paddingLeft = (i4 - this.f3821C.left) - this.f3840r.getPaddingLeft();
            float f = this.f3830h;
            if (f < 0.0f && paddingLeft < 0) {
                i = paddingLeft;
            } else if (f > 0.0f && (width = ((i4 + this.f3825c.itemView.getWidth()) + this.f3821C.right) - (this.f3840r.getWidth() - this.f3840r.getPaddingRight())) > 0) {
                i = width;
            }
            if (layoutManager.mo5400w()) {
                int i5 = (int) (this.f3833k + this.f3831i);
                int paddingTop = (i5 - this.f3821C.top) - this.f3840r.getPaddingTop();
                float f2 = this.f3831i;
                if (f2 < 0.0f && paddingTop < 0) {
                    i2 = paddingTop;
                } else if (f2 > 0.0f) {
                    i2 = ((i5 + this.f3825c.itemView.getHeight()) + this.f3821C.bottom) - (this.f3840r.getHeight() - this.f3840r.getPaddingBottom());
                }
                if (i != 0) {
                    i = this.f3835m.interpolateOutOfBoundsScroll(this.f3840r, this.f3825c.itemView.getWidth(), i, this.f3840r.getWidth(), j2);
                }
                int i6 = i;
                if (i2 != 0) {
                    i3 = i6;
                    i2 = this.f3835m.interpolateOutOfBoundsScroll(this.f3840r, this.f3825c.itemView.getHeight(), i2, this.f3840r.getHeight(), j2);
                } else {
                    i3 = i6;
                }
                if (i3 != 0 && i2 == 0) {
                    this.f3822D = Long.MIN_VALUE;
                    return false;
                }
                if (this.f3822D == Long.MIN_VALUE) {
                    this.f3822D = currentTimeMillis;
                }
                this.f3840r.scrollBy(i3, i2);
                return true;
            }
            i2 = 0;
            if (i != 0) {
            }
            int i62 = i;
            if (i2 != 0) {
            }
            if (i3 != 0) {
            }
            if (this.f3822D == Long.MIN_VALUE) {
            }
            this.f3840r.scrollBy(i3, i2);
            return true;
        }
        i = 0;
        if (layoutManager.mo5400w()) {
        }
        i2 = 0;
        if (i != 0) {
        }
        int i622 = i;
        if (i2 != 0) {
        }
        if (i3 != 0) {
        }
        if (this.f3822D == Long.MIN_VALUE) {
        }
        this.f3840r.scrollBy(i3, i2);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0137  */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void m24215C(RecyclerView.AbstractC0675d0 abstractC0675d0, int i) {
        boolean z;
        ViewParent parent;
        float signum;
        float f;
        if (abstractC0675d0 == this.f3825c && i == this.f3836n) {
            return;
        }
        this.f3822D = Long.MIN_VALUE;
        int i2 = this.f3836n;
        m24202o(abstractC0675d0, true);
        this.f3836n = i;
        if (i == 2) {
            if (abstractC0675d0 == null) {
                throw new IllegalArgumentException("Must pass a ViewHolder when dragging");
            }
            this.f3846x = abstractC0675d0.itemView;
            m24208i();
        }
        int i3 = (1 << ((i * 8) + 8)) - 1;
        RecyclerView.AbstractC0675d0 abstractC0675d02 = this.f3825c;
        if (abstractC0675d02 != null) {
            if (abstractC0675d02.itemView.getParent() != null) {
                int m24210H = i2 == 2 ? 0 : m24210H(abstractC0675d02);
                m24191z();
                if (m24210H == 1 || m24210H == 2) {
                    signum = Math.signum(this.f3831i) * this.f3840r.getHeight();
                    f = 0.0f;
                } else {
                    f = (m24210H == 4 || m24210H == 8 || m24210H == 16 || m24210H == 32) ? Math.signum(this.f3830h) * this.f3840r.getWidth() : 0.0f;
                    signum = 0.0f;
                }
                int i4 = i2 == 2 ? 8 : m24210H > 0 ? 2 : 4;
                m24197t(this.f3824b);
                float[] fArr = this.f3824b;
                float f2 = fArr[0];
                float f3 = fArr[1];
                C0754c c0754c = new C0754c(abstractC0675d02, i4, i2, f2, f3, f, signum, m24210H, abstractC0675d02);
                c0754c.m24187b(this.f3835m.getAnimationDuration(this.f3840r, i4, f - f2, signum - f3));
                this.f3838p.add(c0754c);
                c0754c.m24185d();
                z = true;
            } else {
                m24217A(abstractC0675d02.itemView);
                this.f3835m.clearView(this.f3840r, abstractC0675d02);
                z = false;
            }
            this.f3825c = null;
        } else {
            z = false;
        }
        if (abstractC0675d0 != null) {
            this.f3837o = (this.f3835m.getAbsoluteMovementFlags(this.f3840r, abstractC0675d0) & i3) >> (this.f3836n * 8);
            this.f3832j = abstractC0675d0.itemView.getLeft();
            this.f3833k = abstractC0675d0.itemView.getTop();
            this.f3825c = abstractC0675d0;
            if (i == 2) {
                abstractC0675d0.itemView.performHapticFeedback(0);
                parent = this.f3840r.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(this.f3825c != null);
                }
                if (!z) {
                    this.f3840r.getLayoutManager().m24701E1();
                }
                this.f3835m.onSelectedChanged(this.f3825c, this.f3836n);
                this.f3840r.invalidate();
            }
        }
        parent = this.f3840r.getParent();
        if (parent != null) {
        }
        if (!z) {
        }
        this.f3835m.onSelectedChanged(this.f3825c, this.f3836n);
        this.f3840r.invalidate();
    }

    /* renamed from: E */
    public void m24213E(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        if (!this.f3835m.hasDragFlag(this.f3840r, abstractC0675d0)) {
            Log.e("ItemTouchHelper", "Start drag has been called but dragging is not enabled");
        } else if (abstractC0675d0.itemView.getParent() != this.f3840r) {
            Log.e("ItemTouchHelper", "Start drag has been called with a view holder which is not a child of the RecyclerView which is controlled by this ItemTouchHelper.");
        } else {
            m24193x();
            this.f3831i = 0.0f;
            this.f3830h = 0.0f;
            m24215C(abstractC0675d0, 2);
        }
    }

    /* renamed from: I */
    void m24209I(MotionEvent motionEvent, int i, int i2) {
        float x = motionEvent.getX(i2);
        float y = motionEvent.getY(i2);
        float f = x - this.f3826d;
        this.f3830h = f;
        this.f3831i = y - this.f3827e;
        if ((i & 4) == 0) {
            this.f3830h = Math.max(0.0f, f);
        }
        if ((i & 8) == 0) {
            this.f3830h = Math.min(0.0f, this.f3830h);
        }
        if ((i & 1) == 0) {
            this.f3831i = Math.max(0.0f, this.f3831i);
        }
        if ((i & 2) == 0) {
            this.f3831i = Math.min(0.0f, this.f3831i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0692q
    /* renamed from: a */
    public void mo5314a(View view) {
        m24217A(view);
        RecyclerView.AbstractC0675d0 m24763i0 = this.f3840r.m24763i0(view);
        if (m24763i0 == null) {
            return;
        }
        RecyclerView.AbstractC0675d0 abstractC0675d0 = this.f3825c;
        if (abstractC0675d0 != null && m24763i0 == abstractC0675d0) {
            m24215C(null, 0);
            return;
        }
        m24202o(m24763i0, false);
        if (!this.f3823a.remove(m24763i0.itemView)) {
            return;
        }
        this.f3835m.clearView(this.f3840r, m24763i0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0692q
    /* renamed from: b */
    public void mo5313b(View view) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0690o
    /* renamed from: d */
    public void mo8193d(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C0669a0 c0669a0) {
        rect.setEmpty();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0690o
    /* renamed from: f */
    public void mo10697f(Canvas canvas, RecyclerView recyclerView, RecyclerView.C0669a0 c0669a0) {
        float f;
        float f2;
        this.f3847y = -1;
        if (this.f3825c != null) {
            m24197t(this.f3824b);
            float[] fArr = this.f3824b;
            float f3 = fArr[0];
            f2 = fArr[1];
            f = f3;
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        this.f3835m.onDraw(canvas, recyclerView, this.f3825c, this.f3838p, this.f3836n, f, f2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0690o
    /* renamed from: h */
    public void mo8192h(Canvas canvas, RecyclerView recyclerView, RecyclerView.C0669a0 c0669a0) {
        float f;
        float f2;
        if (this.f3825c != null) {
            m24197t(this.f3824b);
            float[] fArr = this.f3824b;
            float f3 = fArr[0];
            f2 = fArr[1];
            f = f3;
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        this.f3835m.onDrawOver(canvas, recyclerView, this.f3825c, this.f3838p, this.f3836n, f, f2);
    }

    /* renamed from: j */
    public void m24207j(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f3840r;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            m24203n();
        }
        this.f3840r = recyclerView;
        if (recyclerView == null) {
            return;
        }
        Resources resources = recyclerView.getResources();
        this.f3828f = resources.getDimension(C1273b.f6103f);
        this.f3829g = resources.getDimension(C1273b.f6102e);
        m24214D();
    }

    /* renamed from: l */
    void m24205l(int i, MotionEvent motionEvent, int i2) {
        RecyclerView.AbstractC0675d0 m24198s;
        int absoluteMovementFlags;
        if (this.f3825c != null || i != 2 || this.f3836n == 2 || !this.f3835m.isItemViewSwipeEnabled() || this.f3840r.getScrollState() == 1 || (m24198s = m24198s(motionEvent)) == null || (absoluteMovementFlags = (this.f3835m.getAbsoluteMovementFlags(this.f3840r, m24198s) & 65280) >> 8) == 0) {
            return;
        }
        float x = motionEvent.getX(i2);
        float y = motionEvent.getY(i2);
        float f = x - this.f3826d;
        float f2 = y - this.f3827e;
        float abs = Math.abs(f);
        float abs2 = Math.abs(f2);
        int i3 = this.f3839q;
        if (abs < i3 && abs2 < i3) {
            return;
        }
        if (abs > abs2) {
            if (f < 0.0f && (absoluteMovementFlags & 4) == 0) {
                return;
            }
            if (f > 0.0f && (absoluteMovementFlags & 8) == 0) {
                return;
            }
        } else if (f2 < 0.0f && (absoluteMovementFlags & 1) == 0) {
            return;
        } else {
            if (f2 > 0.0f && (absoluteMovementFlags & 2) == 0) {
                return;
            }
        }
        this.f3831i = 0.0f;
        this.f3830h = 0.0f;
        this.f3834l = motionEvent.getPointerId(0);
        m24215C(m24198s, 1);
    }

    /* renamed from: o */
    void m24202o(RecyclerView.AbstractC0675d0 abstractC0675d0, boolean z) {
        for (int size = this.f3838p.size() - 1; size >= 0; size--) {
            C0761h c0761h = this.f3838p.get(size);
            if (c0761h.f3867e == abstractC0675d0) {
                c0761h.f3874l |= z;
                if (!c0761h.f3875m) {
                    c0761h.m24188a();
                }
                this.f3838p.remove(size);
                return;
            }
        }
    }

    /* renamed from: p */
    C0761h m24201p(MotionEvent motionEvent) {
        if (this.f3838p.isEmpty()) {
            return null;
        }
        View m24200q = m24200q(motionEvent);
        for (int size = this.f3838p.size() - 1; size >= 0; size--) {
            C0761h c0761h = this.f3838p.get(size);
            if (c0761h.f3867e.itemView == m24200q) {
                return c0761h;
            }
        }
        return null;
    }

    /* renamed from: q */
    View m24200q(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        RecyclerView.AbstractC0675d0 abstractC0675d0 = this.f3825c;
        if (abstractC0675d0 != null) {
            View view = abstractC0675d0.itemView;
            if (m24195v(view, x, y, this.f3832j + this.f3830h, this.f3833k + this.f3831i)) {
                return view;
            }
        }
        for (int size = this.f3838p.size() - 1; size >= 0; size--) {
            C0761h c0761h = this.f3838p.get(size);
            View view2 = c0761h.f3867e.itemView;
            if (m24195v(view2, x, y, c0761h.f3872j, c0761h.f3873k)) {
                return view2;
            }
        }
        return this.f3840r.m24803S(x, y);
    }

    /* renamed from: u */
    boolean m24196u() {
        int size = this.f3838p.size();
        for (int i = 0; i < size; i++) {
            if (!this.f3838p.get(i).f3875m) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: w */
    void m24194w(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        if (!this.f3840r.isLayoutRequested() && this.f3836n == 2) {
            float moveThreshold = this.f3835m.getMoveThreshold(abstractC0675d0);
            int i = (int) (this.f3832j + this.f3830h);
            int i2 = (int) (this.f3833k + this.f3831i);
            if (Math.abs(i2 - abstractC0675d0.itemView.getTop()) < abstractC0675d0.itemView.getHeight() * moveThreshold && Math.abs(i - abstractC0675d0.itemView.getLeft()) < abstractC0675d0.itemView.getWidth() * moveThreshold) {
                return;
            }
            List<RecyclerView.AbstractC0675d0> m24199r = m24199r(abstractC0675d0);
            if (m24199r.size() == 0) {
                return;
            }
            RecyclerView.AbstractC0675d0 chooseDropTarget = this.f3835m.chooseDropTarget(abstractC0675d0, m24199r, i, i2);
            if (chooseDropTarget == null) {
                this.f3843u.clear();
                this.f3844v.clear();
                return;
            }
            int absoluteAdapterPosition = chooseDropTarget.getAbsoluteAdapterPosition();
            int absoluteAdapterPosition2 = abstractC0675d0.getAbsoluteAdapterPosition();
            if (!this.f3835m.onMove(this.f3840r, abstractC0675d0, chooseDropTarget)) {
                return;
            }
            this.f3835m.onMoved(this.f3840r, abstractC0675d0, absoluteAdapterPosition2, chooseDropTarget, absoluteAdapterPosition, i, i2);
        }
    }

    /* renamed from: x */
    void m24193x() {
        VelocityTracker velocityTracker = this.f3842t;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.f3842t = VelocityTracker.obtain();
    }

    /* renamed from: y */
    void m24192y(C0761h c0761h, int i) {
        this.f3840r.post(new RunnableC0755d(c0761h, i));
    }
}
