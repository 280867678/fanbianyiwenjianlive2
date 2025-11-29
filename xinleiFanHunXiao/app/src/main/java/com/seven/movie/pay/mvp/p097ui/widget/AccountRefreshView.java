package com.seven.movie.pay.mvp.p097ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.listener.OnRefreshListener;
import com.seven.movie.commonres.loading.LoadingView;
import com.seven.movie.commonres.recyclerview.HLWFooter;
import com.seven.movie.commonres.recyclerview.PullRefreshView;
import com.seven.movie.pay.C5080R;

/* renamed from: com.seven.movie.pay.mvp.ui.widget.AccountRefreshView */
/* loaded from: classes2.dex */
public class AccountRefreshView extends LinearLayout {
    private ImageView imgEmpty;
    private RecyclerView listview;
    private LoadingView lvLoading;
    private RecyclerView.Adapter mAdapter;
    private FrameLayout mFlHeadView;
    private HLWFooter mHLWFooter;
    private RecyclerView.LayoutManager mLayoutManager;
    private OnAccountRefreshListener onRefreshListener;
    private PullRefreshView pullRefreshView;
    private SmartRefreshLayout refresh;
    private RelativeLayout rlEmpty;
    private RelativeLayout rlLoading;
    private TextView tvBtnEmpty;
    private TextView tvEmpty;

    /* renamed from: com.seven.movie.pay.mvp.ui.widget.AccountRefreshView$OnAccountRefreshListener */
    /* loaded from: classes2.dex */
    public interface OnAccountRefreshListener {
        void onLoadMore(RefreshLayout refreshLayout);

        void onRefresh(RefreshLayout refreshLayout);

        void onReloadRefresh();
    }

    public AccountRefreshView(Context context) {
        this(context, null);
    }

    public AccountRefreshView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AccountRefreshView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }

    public void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(C5080R.C5087layout.account_refresh, (ViewGroup) null, false);
        inflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        addView(inflate);
        this.refresh = (SmartRefreshLayout) inflate.findViewById(C5080R.C5085id.refresh);
        this.listview = (RecyclerView) inflate.findViewById(C5080R.C5085id.listview);
        this.mFlHeadView = (FrameLayout) inflate.findViewById(C5080R.C5085id.fl_layout);
        this.rlEmpty = (RelativeLayout) inflate.findViewById(C5080R.C5085id.rl_empty);
        this.rlLoading = (RelativeLayout) inflate.findViewById(C5080R.C5085id.rl_loading);
        this.tvBtnEmpty = (TextView) inflate.findViewById(C5080R.C5085id.tv_btn_empty);
        this.tvEmpty = (TextView) inflate.findViewById(C5080R.C5085id.tv_empty);
        this.lvLoading = (LoadingView) inflate.findViewById(C5080R.C5085id.lv_loading);
        this.imgEmpty = (ImageView) inflate.findViewById(C5080R.C5085id.img_empty);
        initHeadRefresh();
        initFootRefresh();
        initRefresh();
    }

    public void initRecyclerView() {
        this.listview.setLayoutManager(this.mLayoutManager);
        this.listview.setHasFixedSize(true);
        this.listview.setAdapter(this.mAdapter);
    }

    public void setAdapter(RecyclerView.Adapter adapter) {
        this.mAdapter = adapter;
        if (this.mLayoutManager != null) {
            initRecyclerView();
        }
    }

    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        this.mLayoutManager = layoutManager;
        if (this.mAdapter != null) {
            initRecyclerView();
        }
    }

    public void addFlHeadView(View view) {
        this.mFlHeadView.setVisibility(0);
        this.mFlHeadView.addView(view);
    }

    public void setScrollToTop() {
        this.listview.scrollToPosition(0);
    }

    public void initRefresh() {
        this.refresh.setOnRefreshListener(new OnRefreshListener() { // from class: com.seven.movie.pay.mvp.ui.widget.AccountRefreshView.1
            @Override // com.scwang.smartrefresh.layout.listener.OnRefreshListener
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                if (AccountRefreshView.this.onRefreshListener != null) {
                    AccountRefreshView.this.onRefreshListener.onRefresh(refreshLayout);
                }
            }
        });
        this.refresh.setOnLoadMoreListener(new OnLoadMoreListener() { // from class: com.seven.movie.pay.mvp.ui.widget.AccountRefreshView.2
            @Override // com.scwang.smartrefresh.layout.listener.OnLoadMoreListener
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                if (AccountRefreshView.this.onRefreshListener != null) {
                    AccountRefreshView.this.onRefreshListener.onLoadMore(refreshLayout);
                }
            }
        });
        this.refresh.setEnableRefresh(false);
    }

    public void setOnRefreshListener(OnAccountRefreshListener onAccountRefreshListener) {
        this.onRefreshListener = onAccountRefreshListener;
    }

    public void finishRefresh() {
        this.refresh.finishRefresh();
    }

    public void resetNoMoreData() {
        this.refresh.resetNoMoreData();
    }

    public void finishLoadMoreWithNoMoreData() {
        this.refresh.finishLoadMoreWithNoMoreData();
    }

    public void finishLoadMore() {
        this.refresh.finishLoadMore();
    }

    public void initHeadRefresh() {
        this.pullRefreshView = new PullRefreshView(getContext());
        this.refresh.setRefreshHeader(this.pullRefreshView);
        this.refresh.setHeaderHeight(85.0f);
    }

    public void initFootRefresh() {
        this.mHLWFooter = new HLWFooter(getContext());
        this.refresh.setRefreshFooter(this.mHLWFooter);
    }

    public RecyclerView getListview() {
        return this.listview;
    }

    public void showData() {
        this.rlEmpty.setVisibility(8);
        this.rlLoading.setVisibility(8);
        this.listview.setVisibility(0);
        this.lvLoading.releaseLoading();
    }

    public void showLoading() {
        this.rlEmpty.setVisibility(8);
        this.rlLoading.setVisibility(0);
        this.listview.setVisibility(8);
        this.lvLoading.startLoading();
    }

    public void showEmpty() {
        this.rlEmpty.setVisibility(0);
        this.rlLoading.setVisibility(8);
        this.listview.setVisibility(8);
        this.lvLoading.releaseLoading();
        this.tvEmpty.setText("暂无数据");
        this.imgEmpty.setImageResource(C5080R.mipmap.empty_data);
        this.tvBtnEmpty.setVisibility(8);
        finishRefresh();
        finishLoadMoreWithNoMoreData();
    }

    public void showError() {
        this.rlEmpty.setVisibility(0);
        this.rlLoading.setVisibility(8);
        this.listview.setVisibility(8);
        this.lvLoading.releaseLoading();
        this.tvEmpty.setText("网络异常");
        this.imgEmpty.setImageResource(C5080R.mipmap.empty_net);
        this.tvBtnEmpty.setVisibility(0);
        finishRefresh();
        finishLoadMoreWithNoMoreData();
        this.tvBtnEmpty.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.widget.AccountRefreshView.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AccountRefreshView.this.onRefreshListener.onReloadRefresh();
            }
        });
    }
}
