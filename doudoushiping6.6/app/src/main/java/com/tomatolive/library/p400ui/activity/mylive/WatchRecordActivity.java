package com.tomatolive.library.p400ui.activity.mylive;

import android.os.Bundle;
import android.support.p022v7.widget.DefaultItemAnimator;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.base.BaseActivity;
import com.tomatolive.library.model.LiveEntity;
import com.tomatolive.library.model.p399db.WatchRecordEntity;
import com.tomatolive.library.p400ui.adapter.WatchRecordAdapter;
import com.tomatolive.library.p400ui.presenter.WatchRecordPresenter;
import com.tomatolive.library.p400ui.view.dialog.confirm.SureCancelDialog;
import com.tomatolive.library.p400ui.view.divider.RVDividerLinear;
import com.tomatolive.library.p400ui.view.emptyview.RecyclerIncomeEmptyView;
import com.tomatolive.library.p400ui.view.iview.IWatchRecordView;
import com.tomatolive.library.p400ui.view.widget.StateView;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.DBUtils;
import com.tomatolive.library.utils.UserInfoManager;
import io.reactivex.AbstractC17741af;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p471f.C17800b;
import java.util.List;

/* renamed from: com.tomatolive.library.ui.activity.mylive.WatchRecordActivity */
/* loaded from: classes5.dex */
public class WatchRecordActivity extends BaseActivity<WatchRecordPresenter> implements IWatchRecordView {
    private WatchRecordAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;

    @Override // com.tomatolive.library.p400ui.view.iview.IWatchRecordView
    public void onDataListFail() {
    }

    @Override // com.tomatolive.library.p400ui.view.iview.IWatchRecordView
    public void onDataListSuccess(List<LiveEntity> list, boolean z, boolean z2) {
    }

    @Override // com.tomatolive.library.base.BaseView
    public void onResultError(int i) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tomatolive.library.base.BaseActivity
    public WatchRecordPresenter createPresenter() {
        return new WatchRecordPresenter(this.mContext, this);
    }

    @Override // com.tomatolive.library.base.BaseActivity
    protected int getLayoutId() {
        return C14375R.C14379layout.fq_activity_watch_record;
    }

    @Override // com.tomatolive.library.base.BaseActivity
    protected View injectStateView() {
        return findViewById(C14375R.C14378id.fl_content_view);
    }

    @Override // com.tomatolive.library.base.BaseActivity
    public void initView(Bundle bundle) {
        setActivityRightTitle(C14375R.string.fq_my_live_watch_record, C14375R.string.fq_text_history_clear, new View.OnClickListener() { // from class: com.tomatolive.library.ui.activity.mylive.WatchRecordActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (WatchRecordActivity.this.mAdapter == null || WatchRecordActivity.this.mAdapter.getData().size() != 0) {
                    SureCancelDialog.newInstance(WatchRecordActivity.this.getString(C14375R.string.fq_sure_clear_all_record), new View.OnClickListener() { // from class: com.tomatolive.library.ui.activity.mylive.WatchRecordActivity.1.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                            DBUtils.deleteAll(WatchRecordEntity.class);
                            WatchRecordActivity.this.mAdapter.clearAll();
                        }
                    }).show(WatchRecordActivity.this.getSupportFragmentManager());
                }
            }
        });
        this.mSmartRefreshLayout = (SmartRefreshLayout) findViewById(C14375R.C14378id.refreshLayout);
        this.mRecyclerView = (RecyclerView) findViewById(C14375R.C14378id.recycler_view);
        this.mSmartRefreshLayout.mo33364c(false);
        this.mSmartRefreshLayout.mo33368b(false);
        initAdapter();
        loadLocalData();
    }

    private void initAdapter() {
        ((DefaultItemAnimator) this.mRecyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mRecyclerView.addItemDecoration(new RVDividerLinear(this.mContext, C14375R.color.fq_view_divider_color));
        this.mAdapter = new WatchRecordAdapter(C14375R.C14379layout.fq_item_list_watch_record);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 39));
    }

    @Override // com.tomatolive.library.base.BaseActivity
    public void initListener() {
        super.initListener();
        this.mStateView.setOnRetryClickListener(new StateView.OnRetryClickListener() { // from class: com.tomatolive.library.ui.activity.mylive.WatchRecordActivity.2
            @Override // com.tomatolive.library.p400ui.view.widget.StateView.OnRetryClickListener
            public void onRetryClick() {
                WatchRecordActivity watchRecordActivity = WatchRecordActivity.this;
                watchRecordActivity.pageNum = 1;
                watchRecordActivity.loadLocalData();
            }
        });
        this.mAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.tomatolive.library.ui.activity.mylive.WatchRecordActivity.3
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, final int i) {
                final LiveEntity formatLiveEntity = WatchRecordActivity.this.formatLiveEntity((WatchRecordEntity) baseQuickAdapter.getItem(i));
                if (view.getId() == C14375R.C14378id.rl_content) {
                    if (formatLiveEntity != null) {
                        AppUtils.startTomatoLiveActivity(WatchRecordActivity.this.mContext, formatLiveEntity, "2", WatchRecordActivity.this.getString(C14375R.string.fq_live_enter_source_watch_history));
                    }
                } else if (view.getId() == C14375R.C14378id.tv_delete) {
                    SureCancelDialog.newInstance(WatchRecordActivity.this.getString(C14375R.string.fq_sure_del_all_record), new View.OnClickListener() { // from class: com.tomatolive.library.ui.activity.mylive.WatchRecordActivity.3.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                            DBUtils.deleteAllWithCondition(WatchRecordEntity.class, "liveId = ?", formatLiveEntity.liveId);
                            WatchRecordActivity.this.mAdapter.remove(i);
                        }
                    }).show(WatchRecordActivity.this.getSupportFragmentManager());
                }
            }
        });
    }

    @Override // com.tomatolive.library.p400ui.view.iview.IWatchRecordView
    public void onDeleteSuccess(int i) {
        if (i > -1) {
            this.mAdapter.remove(i);
        }
    }

    @Override // com.tomatolive.library.p400ui.view.iview.IWatchRecordView
    public void onDeleteAllSuccess() {
        this.mAdapter.clearAll();
        this.mSmartRefreshLayout.mo33355f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadLocalData() {
        AbstractC18590z.m15369a(true).m15073u(new AbstractC17774h<Boolean, List<WatchRecordEntity>>() { // from class: com.tomatolive.library.ui.activity.mylive.WatchRecordActivity.5
            public List<WatchRecordEntity> apply(Boolean bool) {
                return DBUtils.findAllWithWhereOrder(WatchRecordEntity.class, "liveTime desc", "userId = ?", UserInfoManager.getInstance().getUserId());
            }
        }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15426a((AbstractC17741af) bindToLifecycle()).subscribe(new AbstractC17742ag<List<WatchRecordEntity>>() { // from class: com.tomatolive.library.ui.activity.mylive.WatchRecordActivity.4
            @Override // io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                if (WatchRecordActivity.this.mStateView != null) {
                    WatchRecordActivity.this.mStateView.showLoading();
                }
            }

            public void onNext(List<WatchRecordEntity> list) {
                WatchRecordActivity.this.mAdapter.setNewData(list);
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
                if (WatchRecordActivity.this.mStateView != null) {
                    WatchRecordActivity.this.mStateView.showRetry();
                }
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onComplete() {
                if (WatchRecordActivity.this.mStateView != null) {
                    WatchRecordActivity.this.mStateView.showContent();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public LiveEntity formatLiveEntity(WatchRecordEntity watchRecordEntity) {
        LiveEntity liveEntity = new LiveEntity();
        if (watchRecordEntity == null) {
            return liveEntity;
        }
        liveEntity.liveId = watchRecordEntity.liveId;
        liveEntity.liveCoverUrl = watchRecordEntity.coverUrl;
        liveEntity.tag = watchRecordEntity.label;
        liveEntity.topic = watchRecordEntity.title;
        liveEntity.nickname = watchRecordEntity.anchorNickname;
        return liveEntity;
    }
}
