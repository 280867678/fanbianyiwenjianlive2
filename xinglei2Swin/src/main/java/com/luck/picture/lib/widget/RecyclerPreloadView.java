package com.luck.picture.lib.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import com.luck.picture.lib.listener.OnRecyclerViewPreloadMoreListener;

public class RecyclerPreloadView extends RecyclerView {
    private static final int BOTTOM_DEFAULT = 1;
    public static final int BOTTOM_PRELOAD = 2;
    private static final String TAG = RecyclerPreloadView.class.getSimpleName();
    public boolean isEnabledLoadMore = false;
    public boolean isInTheBottom = false;
    private int mFirstVisiblePosition;
    private int mLastVisiblePosition;
    private OnRecyclerViewPreloadMoreListener onRecyclerViewPreloadListener;
    private int reachBottomRow = 1;

    public RecyclerPreloadView(@NonNull Context context) {
        super(context);
    }

    public RecyclerPreloadView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public RecyclerPreloadView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public void setReachBottomRow(int i) {
        if (i < 1) {
            i = 1;
        }
        this.reachBottomRow = i;
    }

    public void setEnabledLoadMore(boolean z) {
        this.isEnabledLoadMore = z;
    }

    public boolean isEnabledLoadMore() {
        return this.isEnabledLoadMore;
    }

    public void onScrollStateChanged(int i) {
        super.onScrollStateChanged(i);
        if (i == 0 || i == 1) {
            i = getLayoutManager();
            if (i instanceof GridLayoutManager) {
                GridLayoutManager gridLayoutManager = (GridLayoutManager) i;
                this.mFirstVisiblePosition = gridLayoutManager.findFirstVisibleItemPosition();
                this.mLastVisiblePosition = gridLayoutManager.findLastVisibleItemPosition();
            }
        }
    }

    public int getFirstVisiblePosition() {
        return this.mFirstVisiblePosition;
    }

    public int getLastVisiblePosition() {
        return this.mLastVisiblePosition;
    }

    public void onScrolled(int i, int i2) {
        super.onScrolled(i, i2);
        if (this.onRecyclerViewPreloadListener != 0 && this.isEnabledLoadMore != 0) {
            i = getLayoutManager();
            if (i != 0) {
                Adapter adapter = getAdapter();
                if (adapter != null) {
                    if (i instanceof GridLayoutManager) {
                        GridLayoutManager gridLayoutManager = (GridLayoutManager) i;
                        if (gridLayoutManager.findLastVisibleItemPosition() / gridLayoutManager.getSpanCount() >= (adapter.getItemCount() / gridLayoutManager.getSpanCount()) - this.reachBottomRow) {
                            i = 1;
                            if (i == 0) {
                                this.isInTheBottom = false;
                                return;
                            } else if (this.isInTheBottom == 0) {
                                this.onRecyclerViewPreloadListener.onRecyclerViewPreloadMore();
                                if (i2 > 0) {
                                    this.isInTheBottom = true;
                                    return;
                                }
                                return;
                            } else if (i2 == 0) {
                                this.isInTheBottom = false;
                                return;
                            } else {
                                return;
                            }
                        }
                    }
                    i = 0;
                    if (i == 0) {
                        this.isInTheBottom = false;
                        return;
                    } else if (this.isInTheBottom == 0) {
                        this.onRecyclerViewPreloadListener.onRecyclerViewPreloadMore();
                        if (i2 > 0) {
                            this.isInTheBottom = true;
                            return;
                        }
                        return;
                    } else if (i2 == 0) {
                        this.isInTheBottom = false;
                        return;
                    } else {
                        return;
                    }
                }
                throw new RuntimeException("Adapter is null,Please check it!");
            }
            throw new RuntimeException("LayoutManager is null,Please check it!");
        }
    }

    public void setOnRecyclerViewPreloadListener(OnRecyclerViewPreloadMoreListener onRecyclerViewPreloadMoreListener) {
        this.onRecyclerViewPreloadListener = onRecyclerViewPreloadMoreListener;
    }
}
