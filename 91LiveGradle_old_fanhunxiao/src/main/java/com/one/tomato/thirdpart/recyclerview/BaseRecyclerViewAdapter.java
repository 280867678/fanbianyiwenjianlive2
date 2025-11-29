package com.one.tomato.thirdpart.recyclerview;

import android.content.Context;
import android.support.p005v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.loadmore.LoadMoreView;
import com.one.tomato.widget.EmptyViewLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.totfq.liverr.R;
import java.util.List;

public abstract class BaseRecyclerViewAdapter<T> extends BaseQuickAdapter<T, BaseViewHolder> {
    private Context context;
    protected View emptyView;
    protected EmptyViewLayout emptyViewLayout;
    private LoadMoreView mLoadMoreView = new RecyclerViewLoadMoreView();
    private RecyclerView recyclerView;

    /* access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(BaseViewHolder baseViewHolder, T t) {
    }

    public void onEmptyRefresh(int i) {
    }

    public void onLoadMore() {
    }

    public void onRecyclerItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }

    public void onRecyclerItemChildLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }

    public void onRecyclerItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }

    public void onRecyclerItemLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }

    public BaseRecyclerViewAdapter(Context context2, int i, RecyclerView recyclerView2) {
        super(i);
        this.context = context2;
        this.recyclerView = recyclerView2;
        init();
    }

    public BaseRecyclerViewAdapter(Context context2, int i, List<T> list, RecyclerView recyclerView2) {
        super(i, list);
        this.context = context2;
        this.recyclerView = recyclerView2;
        init();
    }

    private void init() {
        openLoadAnimation(1);
        setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            /* class com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter.C25031 */

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                BaseRecyclerViewAdapter.this.onRecyclerItemClick(baseQuickAdapter, view, i);
            }
        });
        setOnItemLongClickListener(new BaseQuickAdapter.OnItemLongClickListener() {
            /* class com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter.C25042 */

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemLongClickListener
            public boolean onItemLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                BaseRecyclerViewAdapter.this.onRecyclerItemLongClick(baseQuickAdapter, view, i);
                return true;
            }
        });
        setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() {
            /* class com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter.C25053 */

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                BaseRecyclerViewAdapter.this.onRecyclerItemChildClick(baseQuickAdapter, view, i);
            }
        });
        setOnItemChildLongClickListener(new BaseQuickAdapter.OnItemChildLongClickListener() {
            /* class com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter.C25064 */

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildLongClickListener
            public boolean onItemChildLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                BaseRecyclerViewAdapter.this.onRecyclerItemChildLongClick(baseQuickAdapter, view, i);
                return true;
            }
        });
        setOnLoadMoreListener(new BaseQuickAdapter.RequestLoadMoreListener() {
            /* class com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter.C25075 */

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.RequestLoadMoreListener
            public void onLoadMoreRequested() {
                BaseRecyclerViewAdapter.this.onLoadMore();
            }
        }, this.recyclerView);
        setEnableLoadMore(true);
        this.emptyView = LayoutInflater.from(this.context).inflate(R.layout.recyclerview_empty_layout, (ViewGroup) this.recyclerView.getParent(), false);
        this.emptyViewLayout = (EmptyViewLayout) this.emptyView.findViewById(R.id.list_empty);
        this.emptyViewLayout.setButtonClickListener(new EmptyViewLayout.ButtonClickListener() {
            /* class com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter.C25086 */

            @Override // com.one.tomato.widget.EmptyViewLayout.ButtonClickListener
            public void buttonClickListener(View view, int i) {
                BaseRecyclerViewAdapter.this.onEmptyRefresh(i);
            }
        });
        setLoadMoreView(this.mLoadMoreView);
    }

    public void setEmptyViewState(int i, RefreshLayout refreshLayout) {
        this.emptyViewLayout.setState(i);
        setEmptyView(this.emptyView);
        this.mData.clear();
        notifyDataSetChanged();
        if (refreshLayout != null) {
            refreshLayout.setEnableLoadMore(false);
        }
    }

    public EmptyViewLayout getEmptyViewLayout() {
        return this.emptyViewLayout;
    }
}
