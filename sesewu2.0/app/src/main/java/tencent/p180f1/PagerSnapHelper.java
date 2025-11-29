package tencent.p180f1;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: tencent.f1.q */
/* loaded from: classes.dex */
public class PagerSnapHelper extends SnapHelper {
    private static final int MAX_SCROLL_ON_FLING_DURATION = 100;
    private AbstractC1819p mHorizontalHelper;
    private AbstractC1819p mVerticalHelper;

    /* compiled from: PagerSnapHelper.java */
    /* renamed from: tencent.f1.q$a */
    /* loaded from: classes.dex */
    public class C1820a extends LinearSmoothScroller {
        public C1820a(Context context) {
            super(context);
        }

        @Override // tencent.p180f1.LinearSmoothScroller
        public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }

        @Override // tencent.p180f1.LinearSmoothScroller
        public int calculateTimeForScrolling(int i) {
            return Math.min(100, super.calculateTimeForScrolling(i));
        }

        @Override // tencent.p180f1.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.AbstractC0186z
        public void onTargetFound(View view, RecyclerView.C0149a0 a0Var, RecyclerView.AbstractC0186z.C0187a aVar) {
            PagerSnapHelper qVar = PagerSnapHelper.this;
            int[] calculateDistanceToFinalSnap = qVar.calculateDistanceToFinalSnap(qVar.mRecyclerView.getLayoutManager(), view);
            int i = calculateDistanceToFinalSnap[0];
            int i2 = calculateDistanceToFinalSnap[1];
            int calculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i), Math.abs(i2)));
            if (calculateTimeForDeceleration > 0) {
                aVar.m12202b(i, i2, calculateTimeForDeceleration, this.mDecelerateInterpolator);
            }
        }
    }

    private int distanceToCenter(RecyclerView.AbstractC0169o oVar, View view, AbstractC1819p pVar) {
        return ((pVar.mo8787c(view) / 2) + pVar.mo8785e(view)) - ((pVar.mo8778l() / 2) + pVar.mo8779k());
    }

    private View findCenterView(RecyclerView.AbstractC0169o oVar, AbstractC1819p pVar) {
        int childCount = oVar.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        int l = (pVar.mo8778l() / 2) + pVar.mo8779k();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = oVar.getChildAt(i2);
            int abs = Math.abs(((pVar.mo8787c(childAt) / 2) + pVar.mo8785e(childAt)) - l);
            if (abs < i) {
                view = childAt;
                i = abs;
            }
        }
        return view;
    }

    private AbstractC1819p getHorizontalHelper(RecyclerView.AbstractC0169o oVar) {
        AbstractC1819p pVar = this.mHorizontalHelper;
        if (pVar == null || pVar.f8719a != oVar) {
            this.mHorizontalHelper = new OrientationHelper(oVar);
        }
        return this.mHorizontalHelper;
    }

    private AbstractC1819p getOrientationHelper(RecyclerView.AbstractC0169o oVar) {
        if (oVar.canScrollVertically()) {
            return getVerticalHelper(oVar);
        }
        if (oVar.canScrollHorizontally()) {
            return getHorizontalHelper(oVar);
        }
        return null;
    }

    private AbstractC1819p getVerticalHelper(RecyclerView.AbstractC0169o oVar) {
        AbstractC1819p pVar = this.mVerticalHelper;
        if (pVar == null || pVar.f8719a != oVar) {
            this.mVerticalHelper = new C1818o(oVar);
        }
        return this.mVerticalHelper;
    }

    private boolean isForwardFling(RecyclerView.AbstractC0169o oVar, int i, int i2) {
        return oVar.canScrollHorizontally() ? i > 0 : i2 > 0;
    }

    private boolean isReverseLayout(RecyclerView.AbstractC0169o oVar) {
        PointF computeScrollVectorForPosition;
        int itemCount = oVar.getItemCount();
        if (!(oVar instanceof RecyclerView.AbstractC0186z.AbstractC0188b) || (computeScrollVectorForPosition = ((RecyclerView.AbstractC0186z.AbstractC0188b) oVar).computeScrollVectorForPosition(itemCount - 1)) == null) {
            return false;
        }
        return computeScrollVectorForPosition.x < 0.0f || computeScrollVectorForPosition.y < 0.0f;
    }

    @Override // tencent.p180f1.SnapHelper
    public int[] calculateDistanceToFinalSnap(RecyclerView.AbstractC0169o oVar, View view) {
        int[] iArr = new int[2];
        if (oVar.canScrollHorizontally()) {
            iArr[0] = distanceToCenter(oVar, view, getHorizontalHelper(oVar));
        } else {
            iArr[0] = 0;
        }
        if (oVar.canScrollVertically()) {
            iArr[1] = distanceToCenter(oVar, view, getVerticalHelper(oVar));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // tencent.p180f1.SnapHelper
    public LinearSmoothScroller createSnapScroller(RecyclerView.AbstractC0169o oVar) {
        if (!(oVar instanceof RecyclerView.AbstractC0186z.AbstractC0188b)) {
            return null;
        }
        return new C1820a(this.mRecyclerView.getContext());
    }

    @Override // tencent.p180f1.SnapHelper
    public View findSnapView(RecyclerView.AbstractC0169o oVar) {
        if (oVar.canScrollVertically()) {
            return findCenterView(oVar, getVerticalHelper(oVar));
        }
        if (oVar.canScrollHorizontally()) {
            return findCenterView(oVar, getHorizontalHelper(oVar));
        }
        return null;
    }

    @Override // tencent.p180f1.SnapHelper
    public int findTargetSnapPosition(RecyclerView.AbstractC0169o oVar, int i, int i2) {
        AbstractC1819p orientationHelper;
        int itemCount = oVar.getItemCount();
        if (itemCount == 0 || (orientationHelper = getOrientationHelper(oVar)) == null) {
            return -1;
        }
        int i3 = Integer.MIN_VALUE;
        int i4 = Integer.MAX_VALUE;
        int childCount = oVar.getChildCount();
        View view = null;
        View view2 = null;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = oVar.getChildAt(i5);
            if (childAt != null) {
                int distanceToCenter = distanceToCenter(oVar, childAt, orientationHelper);
                if (distanceToCenter <= 0 && distanceToCenter > i3) {
                    view2 = childAt;
                    i3 = distanceToCenter;
                }
                if (distanceToCenter >= 0 && distanceToCenter < i4) {
                    view = childAt;
                    i4 = distanceToCenter;
                }
            }
        }
        boolean isForwardFling = isForwardFling(oVar, i, i2);
        if (isForwardFling && view != null) {
            return oVar.getPosition(view);
        }
        if (!(isForwardFling || view2 == null)) {
            return oVar.getPosition(view2);
        }
        if (isForwardFling) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int position = oVar.getPosition(view) + (isReverseLayout(oVar) == isForwardFling ? -1 : 1);
        if (position < 0 || position >= itemCount) {
            return -1;
        }
        return position;
    }
}
