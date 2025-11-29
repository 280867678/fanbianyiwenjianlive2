package com.one.tomato.thirdpart.recyclerview;

import android.os.Bundle;
import android.support.p005v7.widget.RecyclerView;
import android.support.p005v7.widget.SimpleItemAnimator;
import com.one.tomato.base.BaseActivity;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;
import com.totfq.liverr.R;

public abstract class BaseRecyclerViewActivity extends BaseActivity {
    protected int pageNo = 1;
    protected int pageSize = 10;
    protected RecyclerView recyclerView;
    protected SmartRefreshLayout refreshLayout;

    /* access modifiers changed from: protected */
    public void loadMore() {
    }

    /* access modifiers changed from: protected */
    public void refresh() {
    }

    /* access modifiers changed from: protected */
    @Override // android.support.p002v4.app.ComponentActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, com.one.tomato.base.BaseActivity, android.support.p005v7.app.AppCompatActivity, android.support.p002v4.app.FragmentActivity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initRefreshLayout();
        initRecyclerView();
    }

    /* access modifiers changed from: protected */
    public void initRefreshLayout() {
        this.refreshLayout = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        SmartRefreshLayout smartRefreshLayout = this.refreshLayout;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.setEnableRefresh(true);
            this.refreshLayout.setEnableLoadMore(false);
            this.refreshLayout.setEnableAutoLoadMore(false);
            this.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
                /* class com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewActivity.C25001 */

                @Override // com.scwang.smartrefresh.layout.listener.OnLoadMoreListener
                public void onLoadMore(RefreshLayout refreshLayout) {
                    refreshLayout.getLayout().postDelayed(new Runnable(this) {
                        /* class com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewActivity.C25001.RunnableC25011 */

                        public void run() {
                        }
                    }, 500);
                }

                @Override // com.scwang.smartrefresh.layout.listener.OnRefreshListener
                public void onRefresh(RefreshLayout refreshLayout) {
                    refreshLayout.getLayout().postDelayed(new Runnable() {
                        /* class com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewActivity.C25001.RunnableC25022 */

                        public void run() {
                            BaseRecyclerViewActivity.this.refresh();
                        }
                    }, 500);
                }
            });
        }
    }

    /* access modifiers changed from: protected */
    public void initRecyclerView() {
        this.recyclerView = (RecyclerView) findViewById(R.id.recyclerView);
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setHasFixedSize(true);
            ((SimpleItemAnimator) this.recyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
            configLinearLayoutVerticalManager(this.recyclerView);
        }
    }

    /* access modifiers changed from: protected */
    public final void configLinearLayoutVerticalManager(RecyclerView recyclerView2) {
        recyclerView2.setLayoutManager(new BaseLinearLayoutManager(this, 1, false));
    }

    /* access modifiers changed from: protected */
    public final void configLinearLayoutHorizontalManager(RecyclerView recyclerView2) {
        recyclerView2.setLayoutManager(new BaseLinearLayoutManager(this, 0, false));
    }

    /* access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, com.one.tomato.base.BaseActivity, android.support.p005v7.app.AppCompatActivity, android.support.p002v4.app.FragmentActivity
    public void onDestroy() {
        super.onDestroy();
    }
}
