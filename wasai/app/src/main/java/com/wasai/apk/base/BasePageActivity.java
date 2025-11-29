package com.wasai.apk.base;

import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import butterknife.BindView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p396e.OnRefreshListener;
import com.wasai.apk.R;
import com.wasai.apk.p432g.PageRequester;
import com.wasai.apk.p432g.RefreshHandler;
import com.wasai.apk.p432g.RefreshPageListener;
import com.wasai.apk.view.recycle.AbsRecycleAdapter;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class BasePageActivity<T> extends BaseActivity {
    protected RecyclerView.AbstractC0647a adapter;
    @BindView
    protected TextView emptyTv;
    @BindView
    protected RecyclerView mContentRv;
    @BindView
    protected SmartRefreshLayout mRefreshLayout;
    protected PageRequester requester;

    public abstract RecyclerView.AbstractC0647a createAdapter();

    public abstract PageRequester createRequester();

    public abstract String getApi();

    protected String getEmptyText() {
        return "";
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_base_page);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity
    public void onContentAdded() {
        initRequester();
        initRecycler();
        TextView textView = this.emptyTv;
        if (textView != null) {
            textView.setText(getEmptyText());
            this.emptyTv.setVisibility(8);
        }
    }

    protected void initRequester() {
        this.requester = createRequester();
        this.requester.m4016b(getApi());
        this.requester.m4024a(new RefreshPageListener(this.mRefreshLayout));
    }

    protected void initRecycler() {
        RefreshHandler gVar = new RefreshHandler(this.requester);
        this.mRefreshLayout.m6564a((OnRefreshListener) gVar);
        this.mRefreshLayout.m6565a((OnLoadMoreListener) gVar);
        this.mContentRv.getItemAnimator().m22758a(0L);
        this.mContentRv.setLayoutManager(getLayoutManager());
        this.adapter = createAdapter();
        this.mContentRv.setAdapter(this.adapter);
        this.adapter.registerAdapterDataObserver(new RecyclerView.AbstractC0649c() { // from class: com.wasai.apk.base.BasePageActivity.1
            @Override // android.support.p036v7.widget.RecyclerView.AbstractC0649c
            /* renamed from: a */
            public void mo4156a() {
                if (BasePageActivity.this.emptyTv != null) {
                    BasePageActivity.this.emptyTv.setVisibility(BasePageActivity.this.adapter.getItemCount() > 0 ? 8 : 0);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void handleList(List<T> list, boolean z) {
        RecyclerView.AbstractC0647a aVar = this.adapter;
        if (aVar instanceof AbsRecycleAdapter) {
            ((AbsRecycleAdapter) aVar).m3499a(list, z);
        }
    }

    public AbsRecycleAdapter getAbsAdapter() {
        return (AbsRecycleAdapter) this.adapter;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void refresh() {
        this.requester.m4030a();
    }

    protected RecyclerView.AbstractC0658i getLayoutManager() {
        return new LinearLayoutManager(this);
    }
}
