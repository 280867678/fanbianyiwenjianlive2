package com.slzhibo.library.p095ui.activity.mylive;

import android.os.Bundle;
import android.support.p005v7.widget.DefaultItemAnimator;
import android.support.p005v7.widget.LinearLayoutManager;
import android.support.p005v7.widget.RecyclerView;
import android.view.View;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.p094db.WatchRecordEntity;
import com.slzhibo.library.p095ui.adapter.WatchRecordAdapter;
import com.slzhibo.library.p095ui.presenter.WatchRecordPresenter;
import com.slzhibo.library.p095ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.p095ui.view.divider.RVDividerLinear;
import com.slzhibo.library.p095ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.p095ui.view.iview.IWatchRecordView;
import com.slzhibo.library.p095ui.view.widget.StateView;
import com.slzhibo.library.p095ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.DBUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.List;
import p114io.reactivex.Observable;
import p114io.reactivex.Observer;
import p114io.reactivex.android.schedulers.AndroidSchedulers;
import p114io.reactivex.disposables.Disposable;
import p114io.reactivex.functions.Function;
import p114io.reactivex.schedulers.Schedulers;

/* renamed from: com.slzhibo.library.ui.activity.mylive.WatchRecordActivity */
public class WatchRecordActivity extends BaseActivity<WatchRecordPresenter> implements IWatchRecordView {
    private WatchRecordAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public WatchRecordPresenter createPresenter() {
        return new WatchRecordPresenter(this.mContext, this);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public int getLayoutId() {
        return R$layout.fq_activity_watch_record;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public View injectStateView() {
        return findViewById(R$id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        setActivityRightTitle(R$string.fq_my_live_watch_record, R$string.fq_text_history_clear, new View.OnClickListener() {
            /* class com.slzhibo.library.p095ui.activity.mylive.WatchRecordActivity.View$OnClickListenerC30741 */

            public void onClick(View view) {
                if (WatchRecordActivity.this.mAdapter == null || WatchRecordActivity.this.mAdapter.getData().size() != 0) {
                    SureCancelDialog.newInstance(WatchRecordActivity.this.getString(R$string.fq_sure_clear_all_record), new View.OnClickListener() {
                        /* class com.slzhibo.library.p095ui.activity.mylive.WatchRecordActivity.View$OnClickListenerC30741.View$OnClickListenerC30751 */

                        public void onClick(View view) {
                            DBUtils.deleteAll(WatchRecordEntity.class);
                            WatchRecordActivity.this.mAdapter.clearAll();
                        }
                    }).show(WatchRecordActivity.this.getSupportFragmentManager());
                }
            }
        });
        this.mSmartRefreshLayout = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        this.mRecyclerView = (RecyclerView) findViewById(R$id.recycler_view);
        this.mSmartRefreshLayout.setEnableRefresh(false);
        this.mSmartRefreshLayout.setEnableLoadMore(false);
        initAdapter();
        loadLocalData();
    }

    private void initAdapter() {
        ((DefaultItemAnimator) this.mRecyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mRecyclerView.addItemDecoration(new RVDividerLinear(this.mContext, R$color.fq_view_divider_color));
        this.mAdapter = new WatchRecordAdapter(R$layout.fq_item_list_watch_record);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 39));
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initListener() {
        super.initListener();
        this.mStateView.setOnRetryClickListener(new StateView.OnRetryClickListener() {
            /* class com.slzhibo.library.p095ui.activity.mylive.WatchRecordActivity.C30762 */

            @Override // com.slzhibo.library.p095ui.view.widget.StateView.OnRetryClickListener
            public void onRetryClick() {
                WatchRecordActivity watchRecordActivity = WatchRecordActivity.this;
                watchRecordActivity.pageNum = 1;
                watchRecordActivity.loadLocalData();
            }
        });
        this.mAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() {
            /* class com.slzhibo.library.p095ui.activity.mylive.WatchRecordActivity.C30773 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, final int i) {
                final LiveEntity formatLiveEntity = WatchRecordActivity.this.formatLiveEntity((WatchRecordEntity) baseQuickAdapter.getItem(i));
                if (view.getId() == R$id.rl_content) {
                    if (formatLiveEntity != null) {
                        AppUtils.startSLLiveActivity(((BaseActivity) WatchRecordActivity.this).mContext, formatLiveEntity, "2", WatchRecordActivity.this.getString(R$string.fq_live_enter_source_watch_history));
                    }
                } else if (view.getId() == R$id.tv_delete) {
                    SureCancelDialog.newInstance(WatchRecordActivity.this.getString(R$string.fq_sure_del_all_record), new View.OnClickListener() {
                        /* class com.slzhibo.library.p095ui.activity.mylive.WatchRecordActivity.C30773.View$OnClickListenerC30781 */

                        public void onClick(View view) {
                            DBUtils.deleteAllWithCondition(WatchRecordEntity.class, "liveId = ?", formatLiveEntity.liveId);
                            WatchRecordActivity.this.mAdapter.remove(i);
                        }
                    }).show(WatchRecordActivity.this.getSupportFragmentManager());
                }
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void loadLocalData() {
        Observable.just(true).map(new Function<Boolean, List<WatchRecordEntity>>(this) {
            /* class com.slzhibo.library.p095ui.activity.mylive.WatchRecordActivity.C30805 */

            public List<WatchRecordEntity> apply(Boolean bool) {
                return DBUtils.findAllWithWhereOrder(WatchRecordEntity.class, "liveTime desc", "userId = ?", UserInfoManager.getInstance().getUserId());
            }
        }).subscribeOn(Schedulers.m3306io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new Observer<List<WatchRecordEntity>>() {
            /* class com.slzhibo.library.p095ui.activity.mylive.WatchRecordActivity.C30794 */

            @Override // p114io.reactivex.Observer
            public void onSubscribe(Disposable disposable) {
                if (((BaseActivity) WatchRecordActivity.this).mStateView != null) {
                    ((BaseActivity) WatchRecordActivity.this).mStateView.showLoading();
                }
            }

            public void onNext(List<WatchRecordEntity> list) {
                WatchRecordActivity.this.mAdapter.setNewData(list);
            }

            @Override // p114io.reactivex.Observer
            public void onError(Throwable th) {
                if (((BaseActivity) WatchRecordActivity.this).mStateView != null) {
                    ((BaseActivity) WatchRecordActivity.this).mStateView.showRetry();
                }
            }

            @Override // p114io.reactivex.Observer
            public void onComplete() {
                if (((BaseActivity) WatchRecordActivity.this).mStateView != null) {
                    ((BaseActivity) WatchRecordActivity.this).mStateView.showContent();
                }
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private LiveEntity formatLiveEntity(WatchRecordEntity watchRecordEntity) {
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
