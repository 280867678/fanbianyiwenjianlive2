package androidx.recyclerview.widget;

import android.animation.Animator;
import android.graphics.Canvas;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import p006b.p028g.p038l.C1132w;
import p006b.p057p.C1247b;

/* renamed from: androidx.recyclerview.widget.h */
/* loaded from: classes.dex */
public class C0734h extends RecyclerView.AbstractC0673o implements RecyclerView.AbstractC0675q {

    /* renamed from: androidx.recyclerview.widget.h$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0735a {
        private static final int ABS_HORIZONTAL_DIR_FLAGS = 789516;

        /* renamed from: DEFAULT_DRAG_ANIMATION_DURATION */
        public static final int f28097xf7b9b4dc = 200;

        /* renamed from: DEFAULT_SWIPE_ANIMATION_DURATION */
        public static final int f28098xd98461b2 = 250;

        /* renamed from: DRAG_SCROLL_ACCELERATION_LIMIT_TIME_MS */
        private static final long f28099xd2d1169c = 2000;
        static final int RELATIVE_DIR_FLAGS = 3158064;
        private static final Interpolator sDragScrollInterpolator = new animationInterpolatorC0736a();
        private static final Interpolator sDragViewScrollCapInterpolator = new animationInterpolatorC0737b();
        private int mCachedMaxScrollSpeed = -1;

        /* renamed from: androidx.recyclerview.widget.h$a$a  reason: invalid class name */
        /* loaded from: classes.dex */
        class animationInterpolatorC0736a implements Interpolator {
            animationInterpolatorC0736a() {
            }

            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                return f * f * f * f * f;
            }
        }

        /* renamed from: androidx.recyclerview.widget.h$a$b  reason: invalid class name */
        /* loaded from: classes.dex */
        class animationInterpolatorC0737b implements Interpolator {
            animationInterpolatorC0737b() {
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

        public static AbstractC0740i getDefaultUIUtil() {
            return C0741j.f3827a;
        }

        private int getMaxDragScroll(RecyclerView recyclerView) {
            if (this.mCachedMaxScrollSpeed == -1) {
                this.mCachedMaxScrollSpeed = recyclerView.getResources().getDimensionPixelSize(C1247b.f6110d);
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

        public boolean canDropOver(RecyclerView recyclerView, RecyclerView.AbstractC0658d0 abstractC0658d0, RecyclerView.AbstractC0658d0 abstractC0658d02) {
            return true;
        }

        public RecyclerView.AbstractC0658d0 chooseDropTarget(RecyclerView.AbstractC0658d0 abstractC0658d0, List<RecyclerView.AbstractC0658d0> list, int i, int i2) {
            int bottom;
            int abs;
            int top;
            int abs2;
            int left;
            int abs3;
            int right;
            int abs4;
            int width = i + abstractC0658d0.itemView.getWidth();
            int height = i2 + abstractC0658d0.itemView.getHeight();
            int left2 = i - abstractC0658d0.itemView.getLeft();
            int top2 = i2 - abstractC0658d0.itemView.getTop();
            int size = list.size();
            RecyclerView.AbstractC0658d0 abstractC0658d02 = null;
            int i3 = -1;
            for (int i4 = 0; i4 < size; i4++) {
                RecyclerView.AbstractC0658d0 abstractC0658d03 = list.get(i4);
                if (left2 > 0 && (right = abstractC0658d03.itemView.getRight() - width) < 0 && abstractC0658d03.itemView.getRight() > abstractC0658d0.itemView.getRight() && (abs4 = Math.abs(right)) > i3) {
                    abstractC0658d02 = abstractC0658d03;
                    i3 = abs4;
                }
                if (left2 < 0 && (left = abstractC0658d03.itemView.getLeft() - i) > 0 && abstractC0658d03.itemView.getLeft() < abstractC0658d0.itemView.getLeft() && (abs3 = Math.abs(left)) > i3) {
                    abstractC0658d02 = abstractC0658d03;
                    i3 = abs3;
                }
                if (top2 < 0 && (top = abstractC0658d03.itemView.getTop() - i2) > 0 && abstractC0658d03.itemView.getTop() < abstractC0658d0.itemView.getTop() && (abs2 = Math.abs(top)) > i3) {
                    abstractC0658d02 = abstractC0658d03;
                    i3 = abs2;
                }
                if (top2 > 0 && (bottom = abstractC0658d03.itemView.getBottom() - height) < 0 && abstractC0658d03.itemView.getBottom() > abstractC0658d0.itemView.getBottom() && (abs = Math.abs(bottom)) > i3) {
                    abstractC0658d02 = abstractC0658d03;
                    i3 = abs;
                }
            }
            return abstractC0658d02;
        }

        public void clearView(RecyclerView recyclerView, RecyclerView.AbstractC0658d0 abstractC0658d0) {
            C0741j.f3827a.mo4513a(abstractC0658d0.itemView);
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

        final int getAbsoluteMovementFlags(RecyclerView recyclerView, RecyclerView.AbstractC0658d0 abstractC0658d0) {
            return convertToAbsoluteDirection(getMovementFlags(recyclerView, abstractC0658d0), C1132w.m6249B(recyclerView));
        }

        public long getAnimationDuration(RecyclerView recyclerView, int i, float f, float f2) {
            RecyclerView.AbstractC0668m itemAnimator = recyclerView.getItemAnimator();
            return itemAnimator == null ? i == 8 ? 200L : 250L : i == 8 ? itemAnimator.mo4170n() : itemAnimator.mo4171o();
        }

        public int getBoundingBoxMargin() {
            return 0;
        }

        public abstract float getMoveThreshold(RecyclerView.AbstractC0658d0 abstractC0658d0);

        public abstract int getMovementFlags(RecyclerView recyclerView, RecyclerView.AbstractC0658d0 abstractC0658d0);

        public float getSwipeEscapeVelocity(float f) {
            return f;
        }

        public abstract float getSwipeThreshold(RecyclerView.AbstractC0658d0 abstractC0658d0);

        public float getSwipeVelocityThreshold(float f) {
            return f;
        }

        boolean hasDragFlag(RecyclerView recyclerView, RecyclerView.AbstractC0658d0 abstractC0658d0) {
            return (getAbsoluteMovementFlags(recyclerView, abstractC0658d0) & 16711680) != 0;
        }

        boolean hasSwipeFlag(RecyclerView recyclerView, RecyclerView.AbstractC0658d0 abstractC0658d0) {
            return (getAbsoluteMovementFlags(recyclerView, abstractC0658d0) & 65280) != 0;
        }

        public int interpolateOutOfBoundsScroll(RecyclerView recyclerView, int i, int i2, int i3, long j) {
            float f = 1.0f;
            int signum = (int) (((int) Math.signum(i2)) * getMaxDragScroll(recyclerView) * sDragViewScrollCapInterpolator.getInterpolation(Math.min(1.0f, (Math.abs(i2) * 1.0f) / i)));
            if (j <= f28099xd2d1169c) {
                f = ((float) j) / 2000.0f;
            }
            int interpolation = (int) (signum * sDragScrollInterpolator.getInterpolation(f));
            return interpolation == 0 ? i2 > 0 ? 1 : -1 : interpolation;
        }

        public abstract boolean isItemViewSwipeEnabled();

        public abstract boolean isLongPressDragEnabled();

        public void onChildDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.AbstractC0658d0 abstractC0658d0, float f, float f2, int i, boolean z) {
            C0741j.f3827a.mo4516d(canvas, recyclerView, abstractC0658d0.itemView, f, f2, i, z);
        }

        public void onChildDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.AbstractC0658d0 abstractC0658d0, float f, float f2, int i, boolean z) {
            C0741j.f3827a.mo4515c(canvas, recyclerView, abstractC0658d0.itemView, f, f2, i, z);
        }

        void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.AbstractC0658d0 abstractC0658d0, List<C0738b> list, int i, float f, float f2) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                C0738b c0738b = list.get(i2);
                c0738b.mo4508b();
                int save = canvas.save();
                onChildDraw(canvas, recyclerView, c0738b.f3820e, c0738b.f3823h, c0738b.f3824i, c0738b.f3821f, false);
                canvas.restoreToCount(save);
            }
            if (abstractC0658d0 != null) {
                int save2 = canvas.save();
                onChildDraw(canvas, recyclerView, abstractC0658d0, f, f2, i, true);
                canvas.restoreToCount(save2);
            }
        }

        void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.AbstractC0658d0 abstractC0658d0, List<C0738b> list, int i, float f, float f2) {
            int size = list.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                C0738b c0738b = list.get(i2);
                int save = canvas.save();
                onChildDrawOver(canvas, recyclerView, c0738b.f3820e, c0738b.f3823h, c0738b.f3824i, c0738b.f3821f, false);
                canvas.restoreToCount(save);
            }
            if (abstractC0658d0 != null) {
                int save2 = canvas.save();
                onChildDrawOver(canvas, recyclerView, abstractC0658d0, f, f2, i, true);
                canvas.restoreToCount(save2);
            }
            for (int i3 = size - 1; i3 >= 0; i3--) {
                C0738b c0738b2 = list.get(i3);
                boolean z2 = c0738b2.f3825j;
                if (z2 && !c0738b2.f3822g) {
                    list.remove(i3);
                } else if (!z2) {
                    z = true;
                }
            }
            if (z) {
                recyclerView.invalidate();
            }
        }

        public abstract boolean onMove(RecyclerView recyclerView, RecyclerView.AbstractC0658d0 abstractC0658d0, RecyclerView.AbstractC0658d0 abstractC0658d02);

        public void onMoved(RecyclerView recyclerView, RecyclerView.AbstractC0658d0 abstractC0658d0, int i, RecyclerView.AbstractC0658d0 abstractC0658d02, int i2, int i3, int i4) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof AbstractC0739c) {
                ((AbstractC0739c) layoutManager).mo3709g(abstractC0658d0.itemView, abstractC0658d02.itemView, i3, i4);
                return;
            }
            if (layoutManager.mo3721v()) {
                if (layoutManager.mo3967b0(abstractC0658d02.itemView) <= recyclerView.getPaddingLeft()) {
                    recyclerView.mo3848l1(i2);
                }
                if (layoutManager.mo3970e0(abstractC0658d02.itemView) >= recyclerView.getWidth() - recyclerView.getPaddingRight()) {
                    recyclerView.mo3848l1(i2);
                }
            }
            if (!layoutManager.mo3722w()) {
                return;
            }
            if (layoutManager.mo3972f0(abstractC0658d02.itemView) <= recyclerView.getPaddingTop()) {
                recyclerView.mo3848l1(i2);
            }
            if (layoutManager.mo3964Z(abstractC0658d02.itemView) < recyclerView.getHeight() - recyclerView.getPaddingBottom()) {
                return;
            }
            recyclerView.mo3848l1(i2);
        }

        public void onSelectedChanged(RecyclerView.AbstractC0658d0 abstractC0658d0, int i) {
            if (abstractC0658d0 != null) {
                C0741j.f3827a.mo4514b(abstractC0658d0.itemView);
            }
        }

        public abstract void onSwiped(RecyclerView.AbstractC0658d0 abstractC0658d0, int i);
    }

    /* renamed from: androidx.recyclerview.widget.h$b */
    /* loaded from: classes.dex */
    static class C0738b implements Animator.AnimatorListener {

        /* renamed from: a */
        final float f3816a;

        /* renamed from: b */
        final float f3817b;

        /* renamed from: c */
        final float f3818c;

        /* renamed from: d */
        final float f3819d;

        /* renamed from: e */
        final RecyclerView.AbstractC0658d0 f3820e;

        /* renamed from: f */
        final int f3821f;

        /* renamed from: g */
        boolean f3822g;

        /* renamed from: h */
        float f3823h;

        /* renamed from: i */
        float f3824i;

        /* renamed from: j */
        boolean f3825j;

        /* renamed from: k */
        private float f3826k;

        /* renamed from: a */
        public void mo4507a(float f) {
            this.f3826k = f;
        }

        /* renamed from: b */
        public void mo4508b() {
            float f = this.f3816a;
            float f2 = this.f3818c;
            this.f3823h = f == f2 ? this.f3820e.itemView.getTranslationX() : f + (this.f3826k * (f2 - f));
            float f3 = this.f3817b;
            float f4 = this.f3819d;
            this.f3824i = f3 == f4 ? this.f3820e.itemView.getTranslationY() : f3 + (this.f3826k * (f4 - f3));
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            mo4507a(1.0f);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f3825j) {
                this.f3820e.setIsRecyclable(true);
            }
            this.f3825j = true;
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
    public interface AbstractC0739c {
        /* renamed from: g */
        void mo3709g(View view, View view2, int i, int i2);
    }
}
