package com.seven.movie.commonres.recyclerview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.ColorUtils;
import com.jess.arms.utils.ArmsUtils;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;
import com.seven.movie.commonres.C4053R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes10.dex */
public class PullToRefreshRecyclerView extends FrameLayout {
    public static final int ERROR_LOAD_FIRST = 11;
    public static final int ERROR_LOAD_MORE = 13;
    public static final int ERROR_LOAD_REFRESH = 12;
    public static final int FIRST_LOAD_NO_DATA = 20;
    public static final int LOAD_MORE_STATUS_FINISH = 3;
    public static final int LOAD_MORE_STATUS_FINISH_NO_LOADMORE = 5;
    public static final int LOAD_MORE_STATUS_FINISH_NO_NETWORK = 6;
    public static final int LOAD_MORE_STATUS_HAS_NO_DATA = 7;
    public static final int LOAD_MORE_STATUS_JUST = 9;
    public static final int LOAD_MORE_WITH_NO_MORE_DATA = 30;
    public static final int PULL_AND_MORE_BOTH_WITHOUT_DATA = 10;
    public static final int PULL_STATUS_FINISH = 1;
    public static final int PULL_STATUS_FINISH_NO_LOADMORE = 2;
    public static final int PULL_STATUS_JUST = 8;
    private BaseQuickAdapter mBaseQuickAdapter;
    private RecyclerView.LayoutManager mLayoutManager;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;
    private int resLayoutId;
    private HLWFooter viewFooter;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface PullToRefreshStatus {
    }

    public PullToRefreshRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.resLayoutId = 0;
        this.resLayoutId = context.obtainStyledAttributes(attributeSet, C4053R.styleable.PullToRefreshView).getResourceId(C4053R.styleable.PullToRefreshView_resId, 0);
        initView(context);
    }

    private void initView(Context context) {
        LayoutInflater.from(context).inflate(getResLayoutId(), (ViewGroup) this, true);
        this.mSmartRefreshLayout = (SmartRefreshLayout) findViewById(C4053R.C4058id.srl_refresh);
        this.mRecyclerView = (RecyclerView) findViewById(C4053R.C4058id.recycler_view);
        this.viewFooter = (HLWFooter) findViewById(C4053R.C4058id.view_footer);
        this.mSmartRefreshLayout.setEnableRefresh(false);
        this.mSmartRefreshLayout.setEnableLoadMore(false);
    }

    public int getResLayoutId() {
        int i = this.resLayoutId;
        return i == 0 ? C4053R.C4060layout.view_pull_refresh_recyclerview : i;
    }

    public void setResLayoutId(int i) {
        this.resLayoutId = i;
    }

    public void doRefresh(int i) {
        if (i == 1) {
            this.mSmartRefreshLayout.finishRefresh();
            this.mSmartRefreshLayout.resetNoMoreData();
            this.mSmartRefreshLayout.setEnableRefresh(true);
            this.mSmartRefreshLayout.setEnableLoadMore(true);
        } else if (i == 2) {
            this.mSmartRefreshLayout.finishRefresh();
            this.mSmartRefreshLayout.setEnableRefresh(true);
            this.mSmartRefreshLayout.setEnableLoadMore(true);
            this.mSmartRefreshLayout.finishLoadMoreWithNoMoreData();
        } else if (i == 3) {
            this.mSmartRefreshLayout.finishLoadMore();
            this.mSmartRefreshLayout.setEnableRefresh(true);
            this.mSmartRefreshLayout.setEnableLoadMore(true);
        } else if (i != 20) {
            switch (i) {
                case 5:
                    this.mSmartRefreshLayout.setEnableRefresh(true);
                    this.mSmartRefreshLayout.setEnableLoadMore(true);
                    this.mSmartRefreshLayout.finishLoadMoreWithNoMoreData();
                    return;
                case 6:
                    this.mSmartRefreshLayout.finishRefresh();
                    this.mSmartRefreshLayout.finishLoadMore();
                    this.mSmartRefreshLayout.setEnableRefresh(false);
                    this.mSmartRefreshLayout.setEnableLoadMore(false);
                    return;
                case 7:
                    this.mSmartRefreshLayout.setEnableRefresh(true);
                    this.mSmartRefreshLayout.setEnableLoadMore(true);
                    this.mSmartRefreshLayout.finishLoadMoreWithNoMoreData();
                    return;
                case 8:
                    this.mSmartRefreshLayout.finishRefresh();
                    this.mSmartRefreshLayout.setEnableRefresh(true);
                    this.mSmartRefreshLayout.setEnableLoadMore(false);
                    return;
                case 9:
                    this.mSmartRefreshLayout.setEnableRefresh(false);
                    this.mSmartRefreshLayout.setEnableLoadMore(true);
                    return;
                case 10:
                    this.mSmartRefreshLayout.finishRefresh();
                    this.mSmartRefreshLayout.finishLoadMore();
                    this.mSmartRefreshLayout.setEnableRefresh(false);
                    this.mSmartRefreshLayout.setEnableLoadMore(false);
                    return;
                case 11:
                    this.mSmartRefreshLayout.finishRefresh();
                    this.mSmartRefreshLayout.finishLoadMore();
                    this.mSmartRefreshLayout.setEnableRefresh(false);
                    this.mSmartRefreshLayout.setEnableLoadMore(false);
                    return;
                case 12:
                    this.mSmartRefreshLayout.finishRefresh();
                    this.mSmartRefreshLayout.setEnableRefresh(true);
                    this.mSmartRefreshLayout.setEnableLoadMore(true);
                    return;
                case 13:
                    this.mSmartRefreshLayout.finishLoadMore();
                    this.mSmartRefreshLayout.setEnableRefresh(true);
                    this.mSmartRefreshLayout.setEnableLoadMore(true);
                    return;
                default:
                    return;
            }
        } else {
            this.mSmartRefreshLayout.setEnableRefresh(true);
            this.mSmartRefreshLayout.setEnableLoadMore(false);
        }
    }

    public void configRecyclerView(@NotNull RecyclerView.LayoutManager layoutManager) {
        this.mLayoutManager = layoutManager;
        this.mRecyclerView.setLayoutManager(this.mLayoutManager);
        this.mRecyclerView.setHasFixedSize(true);
    }

    public void setDPPaddingRL(int i) {
        if (this.mRecyclerView != null) {
            int dip2px = ArmsUtils.dip2px(getContext(), i);
            this.mRecyclerView.setPadding(dip2px, 0, dip2px, 0);
        }
    }

    public void refreshTheme(@ColorRes int i, @ColorRes int i2) {
        this.mSmartRefreshLayout.setBackgroundColor(ColorUtils.getColor(i));
        this.mRecyclerView.setBackgroundColor(ColorUtils.getColor(i2));
        this.mSmartRefreshLayout.getRefreshFooter().getView().setBackgroundColor(ColorUtils.getColor(i2));
    }

    public void clipPaddingTop(int i) {
        this.mRecyclerView.setClipToPadding(false);
        this.mRecyclerView.setPadding(0, ArmsUtils.dip2px(getContext(), i), 0, 0);
    }

    public void clipPaddingBottom(int i) {
        this.mRecyclerView.setClipToPadding(false);
        this.mRecyclerView.setPadding(0, 0, 0, ArmsUtils.dip2px(getContext(), i));
    }

    public void addItemDecoration(RecyclerView.ItemDecoration itemDecoration) {
        this.mRecyclerView.addItemDecoration(itemDecoration);
    }

    public void setAdapter(@NotNull BaseQuickAdapter baseQuickAdapter) {
        this.mBaseQuickAdapter = baseQuickAdapter;
        baseQuickAdapter.bindToRecyclerView(this.mRecyclerView);
    }

    public RecyclerView.ViewHolder findViewHolderForAdapterPosition(int i) {
        return this.mRecyclerView.findViewHolderForAdapterPosition(i);
    }

    public void scrollToPosition(int i) {
        this.mRecyclerView.scrollToPosition(i);
    }

    public void smoothScrollToPosition(int i) {
        if (i < this.mRecyclerView.getAdapter().getItemCount() - 1) {
            this.mRecyclerView.smoothScrollToPosition(i);
        }
    }

    public void removeItem(int i) {
        this.mBaseQuickAdapter.getData().remove(i);
        this.mBaseQuickAdapter.notifyItemRemoved(i);
    }

    public void setOnRefreshLoadMoreListener(@NotNull OnRefreshLoadMoreListener onRefreshLoadMoreListener) {
        this.mSmartRefreshLayout.setOnRefreshLoadMoreListener(onRefreshLoadMoreListener);
    }

    public void setViewFooterBG(int i) {
        this.viewFooter.setFooterBG(i);
    }

    public void noPullAndLoadMore() {
        doRefresh(7);
    }

    public void justPull() {
        doRefresh(8);
    }

    public void justLoadMore() {
        doRefresh(9);
    }

    public void addOnScrollListener(RecyclerView.OnScrollListener onScrollListener) {
        if (onScrollListener != null) {
            this.mRecyclerView.addOnScrollListener(onScrollListener);
        }
    }

    public RecyclerView getRecyclerView() {
        return this.mRecyclerView;
    }

    public BaseQuickAdapter getAdapter() {
        return this.mBaseQuickAdapter;
    }
}
