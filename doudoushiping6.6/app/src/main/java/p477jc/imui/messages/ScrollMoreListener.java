package p477jc.imui.messages;

import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.support.p022v7.widget.StaggeredGridLayoutManager;

/* renamed from: jc.imui.messages.ScrollMoreListener */
/* loaded from: classes.dex */
public class ScrollMoreListener extends RecyclerView.OnScrollListener {
    private MsgListAdapter mAdapter;
    private RecyclerView.LayoutManager mLayoutManager;
    private int mCurrentPage = 0;
    private int mPreviousTotalItemCount = 0;
    private boolean mLoading = false;
    private boolean mScrolled = false;
    private boolean mDisable = false;

    @Deprecated
    /* renamed from: jc.imui.messages.ScrollMoreListener$OnLoadMoreListener */
    /* loaded from: classes.dex */
    interface OnLoadMoreListener {
        void onLoadMore(int i, int i2);
    }

    public ScrollMoreListener(LinearLayoutManager linearLayoutManager, MsgListAdapter msgListAdapter) {
        this.mLayoutManager = linearLayoutManager;
        this.mAdapter = msgListAdapter;
    }

    private int getLastVisibleItem(int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            if (i2 == 0) {
                i = iArr[i2];
            } else if (iArr[i2] > i) {
                i = iArr[i2];
            }
        }
        return i;
    }

    @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
    public void onScrolled(RecyclerView recyclerView, int i, int i2) {
        int i3;
        if (i2 != 0) {
            this.mScrolled = true;
        }
        if (this.mAdapter != null) {
            int itemCount = this.mLayoutManager.getItemCount();
            RecyclerView.LayoutManager layoutManager = this.mLayoutManager;
            if (layoutManager instanceof StaggeredGridLayoutManager) {
                i3 = getLastVisibleItem(((StaggeredGridLayoutManager) layoutManager).findLastVisibleItemPositions(null));
            } else if (layoutManager instanceof LinearLayoutManager) {
                i3 = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
            } else {
                i3 = layoutManager instanceof GridLayoutManager ? ((GridLayoutManager) layoutManager).findLastVisibleItemPosition() : 0;
            }
            if (!this.mDisable) {
                if (itemCount < this.mPreviousTotalItemCount) {
                    this.mCurrentPage = 0;
                    this.mPreviousTotalItemCount = itemCount;
                    if (itemCount == 0) {
                        this.mLoading = true;
                    }
                }
                if (this.mLoading && itemCount > this.mPreviousTotalItemCount) {
                    this.mLoading = false;
                    this.mPreviousTotalItemCount = itemCount;
                }
                if (!this.mLoading && i3 + 5 > itemCount) {
                    this.mCurrentPage++;
                    this.mAdapter.onLoadMore(this.mCurrentPage, itemCount);
                    this.mLoading = true;
                }
            }
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
    public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        if (i == 0) {
            if (this.mAdapter.getScrolling() && this.mScrolled) {
                this.mAdapter.setScrolling(false);
                this.mAdapter.notifyDataSetChanged();
            }
            this.mScrolled = false;
        }
        super.onScrollStateChanged(recyclerView, i);
    }

    public void forbidScrollToRefresh(boolean z) {
        this.mDisable = z;
    }
}
