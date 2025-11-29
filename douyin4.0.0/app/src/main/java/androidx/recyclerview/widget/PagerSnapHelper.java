package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.z */
/* loaded from: classes.dex */
public class PagerSnapHelper extends SnapHelper {
    private static final int MAX_SCROLL_ON_FLING_DURATION = 100;
    @Nullable
    private OrientationHelper mHorizontalHelper;
    @Nullable
    private OrientationHelper mVerticalHelper;

    @Override // androidx.recyclerview.widget.SnapHelper
    @Nullable
    public int[] calculateDistanceToFinalSnap(@NonNull RecyclerView.AbstractC0938f fVar, @NonNull View view) {
        int[] iArr = new int[2];
        if (fVar.canScrollHorizontally()) {
            iArr[0] = distanceToCenter(view, getHorizontalHelper(fVar));
        } else {
            iArr[0] = 0;
        }
        if (fVar.canScrollVertically()) {
            iArr[1] = distanceToCenter(view, getVerticalHelper(fVar));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    @Nullable
    public View findSnapView(RecyclerView.AbstractC0938f fVar) {
        if (fVar.canScrollVertically()) {
            return findCenterView(fVar, getVerticalHelper(fVar));
        }
        if (fVar.canScrollHorizontally()) {
            return findCenterView(fVar, getHorizontalHelper(fVar));
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public int findTargetSnapPosition(RecyclerView.AbstractC0938f fVar, int i, int i2) {
        OrientationHelper orientationHelper;
        int itemCount = fVar.getItemCount();
        if (itemCount == 0 || (orientationHelper = getOrientationHelper(fVar)) == null) {
            return -1;
        }
        int childCount = fVar.getChildCount();
        View view = null;
        View view2 = null;
        int i3 = Integer.MIN_VALUE;
        int i4 = Integer.MAX_VALUE;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = fVar.getChildAt(i5);
            if (childAt != null) {
                int distanceToCenter = distanceToCenter(childAt, orientationHelper);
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
        boolean isForwardFling = isForwardFling(fVar, i, i2);
        if (isForwardFling && view != null) {
            return fVar.getPosition(view);
        }
        if (!(isForwardFling || view2 == null)) {
            return fVar.getPosition(view2);
        }
        if (!isForwardFling) {
            view2 = view;
        }
        if (view2 == null) {
            return -1;
        }
        int position = fVar.getPosition(view2) + (isReverseLayout(fVar) == isForwardFling ? -1 : 1);
        if (position < 0 || position >= itemCount) {
            return -1;
        }
        return position;
    }

    private boolean isForwardFling(RecyclerView.AbstractC0938f fVar, int i, int i2) {
        return fVar.canScrollHorizontally() ? i > 0 : i2 > 0;
    }

    private boolean isReverseLayout(RecyclerView.AbstractC0938f fVar) {
        PointF computeScrollVectorForPosition;
        int itemCount = fVar.getItemCount();
        if (!(fVar instanceof RecyclerView.AbstractC0953p.AbstractC0955b) || (computeScrollVectorForPosition = ((RecyclerView.AbstractC0953p.AbstractC0955b) fVar).computeScrollVectorForPosition(itemCount - 1)) == null) {
            return false;
        }
        return computeScrollVectorForPosition.x < 0.0f || computeScrollVectorForPosition.y < 0.0f;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    @Nullable
    protected RecyclerView.AbstractC0953p createScroller(@NonNull RecyclerView.AbstractC0938f fVar) {
        if (!(fVar instanceof RecyclerView.AbstractC0953p.AbstractC0955b)) {
            return null;
        }
        return new LinearSmoothScroller(this.mRecyclerView.getContext()) { // from class: androidx.recyclerview.widget.z.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.AbstractC0953p
            public void onTargetFound(View view, RecyclerView.C0956q qVar, RecyclerView.AbstractC0953p.C0954a aVar) {
                PagerSnapHelper zVar = PagerSnapHelper.this;
                int[] calculateDistanceToFinalSnap = zVar.calculateDistanceToFinalSnap(zVar.mRecyclerView.getLayoutManager(), view);
                int i = calculateDistanceToFinalSnap[0];
                int i2 = calculateDistanceToFinalSnap[1];
                int calculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i), Math.abs(i2)));
                if (calculateTimeForDeceleration > 0) {
                    aVar.m36652a(i, i2, calculateTimeForDeceleration, this.mDecelerateInterpolator);
                }
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            protected float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                return 100.0f / displayMetrics.densityDpi;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public int calculateTimeForScrolling(int i) {
                return Math.min(100, super.calculateTimeForScrolling(i));
            }
        };
    }

    private int distanceToCenter(@NonNull View view, OrientationHelper yVar) {
        return (yVar.mo36013a(view) + (yVar.mo36006e(view) / 2)) - (yVar.mo36009d() + (yVar.mo36003g() / 2));
    }

    @Nullable
    private View findCenterView(RecyclerView.AbstractC0938f fVar, OrientationHelper yVar) {
        int childCount = fVar.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        int d = yVar.mo36009d() + (yVar.mo36003g() / 2);
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = fVar.getChildAt(i2);
            int abs = Math.abs((yVar.mo36013a(childAt) + (yVar.mo36006e(childAt) / 2)) - d);
            if (abs < i) {
                view = childAt;
                i = abs;
            }
        }
        return view;
    }

    @Nullable
    private OrientationHelper getOrientationHelper(RecyclerView.AbstractC0938f fVar) {
        if (fVar.canScrollVertically()) {
            return getVerticalHelper(fVar);
        }
        if (fVar.canScrollHorizontally()) {
            return getHorizontalHelper(fVar);
        }
        return null;
    }

    @NonNull
    private OrientationHelper getVerticalHelper(@NonNull RecyclerView.AbstractC0938f fVar) {
        OrientationHelper yVar = this.mVerticalHelper;
        if (yVar == null || yVar.f8094a != fVar) {
            this.mVerticalHelper = OrientationHelper.m36016b(fVar);
        }
        return this.mVerticalHelper;
    }

    @NonNull
    private OrientationHelper getHorizontalHelper(@NonNull RecyclerView.AbstractC0938f fVar) {
        OrientationHelper yVar = this.mHorizontalHelper;
        if (yVar == null || yVar.f8094a != fVar) {
            this.mHorizontalHelper = OrientationHelper.m36019a(fVar);
        }
        return this.mHorizontalHelper;
    }
}
