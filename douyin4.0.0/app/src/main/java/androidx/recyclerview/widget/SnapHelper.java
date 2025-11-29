package androidx.recyclerview.widget;

import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.ad */
/* loaded from: classes.dex */
public abstract class SnapHelper extends RecyclerView.AbstractC0944h {
    static final float MILLISECONDS_PER_INCH = 100.0f;
    private Scroller mGravityScroller;
    RecyclerView mRecyclerView;
    private final RecyclerView.AbstractC0946j mScrollListener = new RecyclerView.AbstractC0946j() { // from class: androidx.recyclerview.widget.ad.1

        /* renamed from: a */
        boolean f7643a = false;

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0946j
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            if (i == 0 && this.f7643a) {
                this.f7643a = false;
                SnapHelper.this.snapToTargetExistingView();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0946j
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            if (i != 0 || i2 != 0) {
                this.f7643a = true;
            }
        }
    };

    @Nullable
    public abstract int[] calculateDistanceToFinalSnap(@NonNull RecyclerView.AbstractC0938f fVar, @NonNull View view);

    @Nullable
    public abstract View findSnapView(RecyclerView.AbstractC0938f fVar);

    public abstract int findTargetSnapPosition(RecyclerView.AbstractC0938f fVar, int i, int i2);

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0944h
    public boolean onFling(int i, int i2) {
        RecyclerView.AbstractC0938f layoutManager = this.mRecyclerView.getLayoutManager();
        if (layoutManager == null || this.mRecyclerView.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.mRecyclerView.getMinFlingVelocity();
        return (Math.abs(i2) > minFlingVelocity || Math.abs(i) > minFlingVelocity) && snapFromFling(layoutManager, i, i2);
    }

    public void attachToRecyclerView(@Nullable RecyclerView recyclerView) throws IllegalStateException {
        RecyclerView recyclerView2 = this.mRecyclerView;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                destroyCallbacks();
            }
            this.mRecyclerView = recyclerView;
            if (this.mRecyclerView != null) {
                setupCallbacks();
                this.mGravityScroller = new Scroller(this.mRecyclerView.getContext(), new DecelerateInterpolator());
                snapToTargetExistingView();
            }
        }
    }

    private void setupCallbacks() throws IllegalStateException {
        if (this.mRecyclerView.getOnFlingListener() == null) {
            this.mRecyclerView.addOnScrollListener(this.mScrollListener);
            this.mRecyclerView.setOnFlingListener(this);
            return;
        }
        throw new IllegalStateException("An instance of OnFlingListener already set.");
    }

    private void destroyCallbacks() {
        this.mRecyclerView.removeOnScrollListener(this.mScrollListener);
        this.mRecyclerView.setOnFlingListener(null);
    }

    public int[] calculateScrollDistance(int i, int i2) {
        this.mGravityScroller.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return new int[]{this.mGravityScroller.getFinalX(), this.mGravityScroller.getFinalY()};
    }

    private boolean snapFromFling(@NonNull RecyclerView.AbstractC0938f fVar, int i, int i2) {
        RecyclerView.AbstractC0953p createScroller;
        int findTargetSnapPosition;
        if (!(fVar instanceof RecyclerView.AbstractC0953p.AbstractC0955b) || (createScroller = createScroller(fVar)) == null || (findTargetSnapPosition = findTargetSnapPosition(fVar, i, i2)) == -1) {
            return false;
        }
        createScroller.setTargetPosition(findTargetSnapPosition);
        fVar.startSmoothScroll(createScroller);
        return true;
    }

    void snapToTargetExistingView() {
        RecyclerView.AbstractC0938f layoutManager;
        View findSnapView;
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null && (findSnapView = findSnapView(layoutManager)) != null) {
            int[] calculateDistanceToFinalSnap = calculateDistanceToFinalSnap(layoutManager, findSnapView);
            if (calculateDistanceToFinalSnap[0] != 0 || calculateDistanceToFinalSnap[1] != 0) {
                this.mRecyclerView.smoothScrollBy(calculateDistanceToFinalSnap[0], calculateDistanceToFinalSnap[1]);
            }
        }
    }

    @Nullable
    protected RecyclerView.AbstractC0953p createScroller(@NonNull RecyclerView.AbstractC0938f fVar) {
        return createSnapScroller(fVar);
    }

    @Nullable
    @Deprecated
    protected LinearSmoothScroller createSnapScroller(@NonNull RecyclerView.AbstractC0938f fVar) {
        if (!(fVar instanceof RecyclerView.AbstractC0953p.AbstractC0955b)) {
            return null;
        }
        return new LinearSmoothScroller(this.mRecyclerView.getContext()) { // from class: androidx.recyclerview.widget.ad.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.AbstractC0953p
            public void onTargetFound(View view, RecyclerView.C0956q qVar, RecyclerView.AbstractC0953p.C0954a aVar) {
                if (SnapHelper.this.mRecyclerView != null) {
                    SnapHelper adVar = SnapHelper.this;
                    int[] calculateDistanceToFinalSnap = adVar.calculateDistanceToFinalSnap(adVar.mRecyclerView.getLayoutManager(), view);
                    int i = calculateDistanceToFinalSnap[0];
                    int i2 = calculateDistanceToFinalSnap[1];
                    int calculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i), Math.abs(i2)));
                    if (calculateTimeForDeceleration > 0) {
                        aVar.m36652a(i, i2, calculateTimeForDeceleration, this.mDecelerateInterpolator);
                    }
                }
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            protected float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                return SnapHelper.MILLISECONDS_PER_INCH / displayMetrics.densityDpi;
            }
        };
    }
}
