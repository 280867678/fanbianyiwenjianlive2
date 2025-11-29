package androidx.recyclerview.widget;

import android.animation.Animator;
import android.graphics.Canvas;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import p006b.p028g.p038l.C1150w;
import p006b.p057p.C1265b;

/* renamed from: androidx.recyclerview.widget.h */
/* loaded from: classes.dex */
public class C0751h extends RecyclerView.AbstractC0690o implements RecyclerView.AbstractC0692q {

    /* renamed from: androidx.recyclerview.widget.h$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0752a {
        private static final int ABS_HORIZONTAL_DIR_FLAGS = 789516;

        /* renamed from: DEFAULT_DRAG_ANIMATION_DURATION */
        public static final int f3819xf7b9b4dc = 200;

        /* renamed from: DEFAULT_SWIPE_ANIMATION_DURATION */
        public static final int f3820xd98461b2 = 250;

        /* renamed from: DRAG_SCROLL_ACCELERATION_LIMIT_TIME_MS */
        private static final long f3821xd2d1169c = 2000;
        static final int RELATIVE_DIR_FLAGS = 3158064;
        private static final Interpolator sDragScrollInterpolator = new animationInterpolatorC0753a();
        private static final Interpolator sDragViewScrollCapInterpolator = new animationInterpolatorC0754b();
        private int mCachedMaxScrollSpeed = -1;

        /* renamed from: androidx.recyclerview.widget.h$a$a  reason: invalid class name */
        /* loaded from: classes.dex */
        class animationInterpolatorC0753a implements Interpolator {
            animationInterpolatorC0753a() {
            }

            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                return f * f * f * f * f;
            }
        }

        /* renamed from: androidx.recyclerview.widget.h$a$b  reason: invalid class name */
        /* loaded from: classes.dex */
        class animationInterpolatorC0754b implements Interpolator {
            animationInterpolatorC0754b() {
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

        public static AbstractC0757i getDefaultUIUtil() {
            return C0758j.f3833a;
        }

        private int getMaxDragScroll(RecyclerView recyclerView) {
            if (this.mCachedMaxScrollSpeed == -1) {
                this.mCachedMaxScrollSpeed = recyclerView.getResources().getDimensionPixelSize(C1265b.f6116d);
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
            C0758j.f3833a.mo23180a(abstractC0675d0.itemView);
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
            return convertToAbsoluteDirection(getMovementFlags(recyclerView, abstractC0675d0), C1150w.m21599B(recyclerView));
        }

        public long getAnimationDuration(RecyclerView recyclerView, int i, float f, float f2) {
            RecyclerView.AbstractC0685m itemAnimator = recyclerView.getItemAnimator();
            return itemAnimator == null ? i == 8 ? 200L : 250L : i == 8 ? itemAnimator.m23548n() : itemAnimator.m23547o();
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
            if (j <= f3821xd2d1169c) {
                f = ((float) j) / 2000.0f;
            }
            int interpolation = (int) (signum * sDragScrollInterpolator.getInterpolation(f));
            return interpolation == 0 ? i2 > 0 ? 1 : -1 : interpolation;
        }

        public abstract boolean isItemViewSwipeEnabled();

        public abstract boolean isLongPressDragEnabled();

        public void onChildDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.AbstractC0675d0 abstractC0675d0, float f, float f2, int i, boolean z) {
            C0758j.f3833a.mo23177d(canvas, recyclerView, abstractC0675d0.itemView, f, f2, i, z);
        }

        public void onChildDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.AbstractC0675d0 abstractC0675d0, float f, float f2, int i, boolean z) {
            C0758j.f3833a.mo23178c(canvas, recyclerView, abstractC0675d0.itemView, f, f2, i, z);
        }

        void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.AbstractC0675d0 abstractC0675d0, List<C0755b> list, int i, float f, float f2) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                C0755b c0755b = list.get(i2);
                c0755b.m23182b();
                int save = canvas.save();
                onChildDraw(canvas, recyclerView, c0755b.f3826e, c0755b.f3829h, c0755b.f3830i, c0755b.f3827f, false);
                canvas.restoreToCount(save);
            }
            if (abstractC0675d0 != null) {
                int save2 = canvas.save();
                onChildDraw(canvas, recyclerView, abstractC0675d0, f, f2, i, true);
                canvas.restoreToCount(save2);
            }
        }

        void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.AbstractC0675d0 abstractC0675d0, List<C0755b> list, int i, float f, float f2) {
            int size = list.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                C0755b c0755b = list.get(i2);
                int save = canvas.save();
                onChildDrawOver(canvas, recyclerView, c0755b.f3826e, c0755b.f3829h, c0755b.f3830i, c0755b.f3827f, false);
                canvas.restoreToCount(save);
            }
            if (abstractC0675d0 != null) {
                int save2 = canvas.save();
                onChildDrawOver(canvas, recyclerView, abstractC0675d0, f, f2, i, true);
                canvas.restoreToCount(save2);
            }
            for (int i3 = size - 1; i3 >= 0; i3--) {
                C0755b c0755b2 = list.get(i3);
                boolean z2 = c0755b2.f3831j;
                if (z2 && !c0755b2.f3828g) {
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
            if (layoutManager instanceof AbstractC0756c) {
                ((AbstractC0756c) layoutManager).mo23181g(abstractC0675d0.itemView, abstractC0675d02.itemView, i3, i4);
                return;
            }
            if (layoutManager.mo5292v()) {
                if (layoutManager.m23624b0(abstractC0675d02.itemView) <= recyclerView.getPaddingLeft()) {
                    recyclerView.m23719l1(i2);
                }
                if (layoutManager.m23621e0(abstractC0675d02.itemView) >= recyclerView.getWidth() - recyclerView.getPaddingRight()) {
                    recyclerView.m23719l1(i2);
                }
            }
            if (!layoutManager.mo5270w()) {
                return;
            }
            if (layoutManager.m23620f0(abstractC0675d02.itemView) <= recyclerView.getPaddingTop()) {
                recyclerView.m23719l1(i2);
            }
            if (layoutManager.m23627Z(abstractC0675d02.itemView) < recyclerView.getHeight() - recyclerView.getPaddingBottom()) {
                return;
            }
            recyclerView.m23719l1(i2);
        }

        public void onSelectedChanged(RecyclerView.AbstractC0675d0 abstractC0675d0, int i) {
            if (abstractC0675d0 != null) {
                C0758j.f3833a.mo23179b(abstractC0675d0.itemView);
            }
        }

        public abstract void onSwiped(RecyclerView.AbstractC0675d0 abstractC0675d0, int i);
    }

    /* renamed from: androidx.recyclerview.widget.h$b */
    /* loaded from: classes.dex */
    static class C0755b implements Animator.AnimatorListener {

        /* renamed from: a */
        final float f3822a;

        /* renamed from: b */
        final float f3823b;

        /* renamed from: c */
        final float f3824c;

        /* renamed from: d */
        final float f3825d;

        /* renamed from: e */
        final RecyclerView.AbstractC0675d0 f3826e;

        /* renamed from: f */
        final int f3827f;

        /* renamed from: g */
        boolean f3828g;

        /* renamed from: h */
        float f3829h;

        /* renamed from: i */
        float f3830i;

        /* renamed from: j */
        boolean f3831j;

        /* renamed from: k */
        private float f3832k;

        /* renamed from: a */
        public void m23183a(float f) {
            this.f3832k = f;
        }

        /* renamed from: b */
        public void m23182b() {
            float f = this.f3822a;
            float f2 = this.f3824c;
            this.f3829h = f == f2 ? this.f3826e.itemView.getTranslationX() : f + (this.f3832k * (f2 - f));
            float f3 = this.f3823b;
            float f4 = this.f3825d;
            this.f3830i = f3 == f4 ? this.f3826e.itemView.getTranslationY() : f3 + (this.f3832k * (f4 - f3));
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            m23183a(1.0f);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f3831j) {
                this.f3826e.setIsRecyclable(true);
            }
            this.f3831j = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* renamed from: androidx.recyclerview.widget.h$c */
    /* loaded from: classes.dex */
    public interface AbstractC0756c {
        /* renamed from: g */
        void mo23181g(View view, View view2, int i, int i2);
    }
}
