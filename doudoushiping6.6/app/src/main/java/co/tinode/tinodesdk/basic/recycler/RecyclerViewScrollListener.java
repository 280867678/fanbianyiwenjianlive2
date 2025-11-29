package co.tinode.tinodesdk.basic.recycler;

import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.support.p022v7.widget.StaggeredGridLayoutManager;
import android.view.View;

/* loaded from: classes2.dex */
public class RecyclerViewScrollListener extends RecyclerView.OnScrollListener {

    /* renamed from: dy */
    private int f3948dy;
    private int[] lastPositions;
    private int lastVisibleItemPosition;
    private LAYOUT_MANAGER_TYPE layoutManagerType;
    private OnLoadListener onLoadListener;
    private OnPositionTopDistanceListener onPositionTopDistanceListener;
    private OnScrollDistanceListener onScrollDistanceListener;
    private OnScrollStateChangedListener onScrollStateChangedListener;
    private int targetPosition;
    private boolean isLoadingMore = false;
    private int totalDy = 0;

    /* loaded from: classes2.dex */
    private enum LAYOUT_MANAGER_TYPE {
        LINEAR,
        GRID,
        STAGGERED_GRID
    }

    /* loaded from: classes2.dex */
    public interface OnLoadListener {
        void onLoad();
    }

    /* loaded from: classes2.dex */
    public interface OnPositionTopDistanceListener {
        void onPositionTopDistance(int i);
    }

    /* loaded from: classes2.dex */
    public interface OnScrollDistanceListener {
        void onScrollDistance(int i);
    }

    /* loaded from: classes2.dex */
    public interface OnScrollStateChangedListener {
        void onScrollStateChanged(int i);
    }

    @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
    public void onScrolled(RecyclerView recyclerView, int i, int i2) {
        View findViewByPosition;
        super.onScrolled(recyclerView, i, i2);
        this.f3948dy = i2;
        this.totalDy += i2;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (this.layoutManagerType == null) {
            if (layoutManager instanceof GridLayoutManager) {
                this.layoutManagerType = LAYOUT_MANAGER_TYPE.GRID;
            } else if (layoutManager instanceof LinearLayoutManager) {
                this.layoutManagerType = LAYOUT_MANAGER_TYPE.LINEAR;
            } else if (layoutManager instanceof StaggeredGridLayoutManager) {
                this.layoutManagerType = LAYOUT_MANAGER_TYPE.STAGGERED_GRID;
            } else {
                throw new RuntimeException("Unsupported LayoutManager used. Valid ones are LinearLayoutManager, GridLayoutManager and StaggeredGridLayoutManager");
            }
        }
        int i3 = C19911.f3949x7879811b[this.layoutManagerType.ordinal()];
        if (i3 == 1) {
            this.lastVisibleItemPosition = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
        } else if (i3 == 2) {
            this.lastVisibleItemPosition = ((GridLayoutManager) layoutManager).findLastVisibleItemPosition();
        } else if (i3 == 3) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            if (this.lastPositions == null) {
                this.lastPositions = new int[staggeredGridLayoutManager.getSpanCount()];
            }
            staggeredGridLayoutManager.findLastVisibleItemPositions(this.lastPositions);
            this.lastVisibleItemPosition = findMax(this.lastPositions);
        }
        OnScrollDistanceListener onScrollDistanceListener = this.onScrollDistanceListener;
        if (onScrollDistanceListener != null) {
            onScrollDistanceListener.onScrollDistance(this.totalDy);
        }
        int i4 = this.targetPosition;
        if (i4 >= 0 && i4 < layoutManager.getChildCount() && this.onPositionTopDistanceListener != null && (findViewByPosition = layoutManager.findViewByPosition(this.targetPosition)) != null) {
            this.onPositionTopDistanceListener.onPositionTopDistance(findViewByPosition.getTop());
        }
    }

    /* renamed from: co.tinode.tinodesdk.basic.recycler.RecyclerViewScrollListener$1 */
    /* loaded from: classes2.dex */
    static /* synthetic */ class C19911 {

        /* renamed from: $SwitchMap$co$tinode$tinodesdk$basic$recycler$RecyclerViewScrollListener$LAYOUT_MANAGER_TYPE */
        static final /* synthetic */ int[] f3949x7879811b = new int[LAYOUT_MANAGER_TYPE.values().length];

        static {
            try {
                f3949x7879811b[LAYOUT_MANAGER_TYPE.LINEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3949x7879811b[LAYOUT_MANAGER_TYPE.GRID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3949x7879811b[LAYOUT_MANAGER_TYPE.STAGGERED_GRID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
    public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        OnLoadListener onLoadListener;
        super.onScrollStateChanged(recyclerView, i);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        int childCount = layoutManager.getChildCount();
        int itemCount = layoutManager.getItemCount();
        if (this.f3948dy > 0 && childCount > 0 && i == 0 && this.lastVisibleItemPosition >= itemCount - 1 && !this.isLoadingMore && (onLoadListener = this.onLoadListener) != null) {
            onLoadListener.onLoad();
            this.isLoadingMore = true;
        }
        OnScrollStateChangedListener onScrollStateChangedListener = this.onScrollStateChangedListener;
        if (onScrollStateChangedListener != null) {
            onScrollStateChangedListener.onScrollStateChanged(i);
        }
    }

    private int findMax(int[] iArr) {
        int i = iArr[0];
        for (int i2 : iArr) {
            if (i2 > i) {
                i = i2;
            }
        }
        return i;
    }

    public boolean isLoadingMore() {
        return this.isLoadingMore;
    }

    public void setLoadingMore(boolean z) {
        this.isLoadingMore = z;
    }

    public void setOnLoadListener(OnLoadListener onLoadListener) {
        this.onLoadListener = onLoadListener;
    }

    public void setOnScrollDistanceListener(OnScrollDistanceListener onScrollDistanceListener) {
        this.onScrollDistanceListener = onScrollDistanceListener;
    }

    public void setOnScrollStateChangedListener(OnScrollStateChangedListener onScrollStateChangedListener) {
        this.onScrollStateChangedListener = onScrollStateChangedListener;
    }

    public void setOnPositionTopDistanceListener(OnPositionTopDistanceListener onPositionTopDistanceListener, int i) {
        this.onPositionTopDistanceListener = onPositionTopDistanceListener;
        this.targetPosition = i;
    }
}
