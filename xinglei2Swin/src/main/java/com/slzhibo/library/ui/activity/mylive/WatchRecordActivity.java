package com.slzhibo.library.ui.activity.mylive;

import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.BaseUserEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.db.WatchRecordEntity;
import com.slzhibo.library.ui.adapter.WatchRecordAdapter;
import com.slzhibo.library.ui.presenter.WatchRecordPresenter;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.iview.IWatchRecordView;
import com.slzhibo.library.ui.view.widget.StateView.OnRetryClickListener;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.DBUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.List;

public class WatchRecordActivity extends BaseActivity<WatchRecordPresenter> implements IWatchRecordView {
    private WatchRecordAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;

    public void onDataListFail() {
    }

    public void onDataListSuccess(List<LiveEntity> list, boolean z, boolean z2) {
    }

    public void onResultError(int i) {
    }

    protected WatchRecordPresenter createPresenter() {
        return new WatchRecordPresenter(this.mContext, this);
    }

    protected int getLayoutId() {
        return R.layout.fq_activity_watch_record;
    }

    protected View injectStateView() {
        return findViewById(R.id.fl_content_view);
    }

    public void initView(Bundle bundle) {
        setActivityRightTitle(R.string.fq_my_live_watch_record, R.string.fq_text_history_clear, new OnClickListener() {
            public void onClick(View view) {
                if (WatchRecordActivity.this.mAdapter == null || WatchRecordActivity.this.mAdapter.getData().size() != null) {
                    SureCancelDialog.newInstance(WatchRecordActivity.this.getString(R.string.fq_sure_clear_all_record), new OnClickListener() {
                        public void onClick(View view) {
                            DBUtils.deleteAll(WatchRecordEntity.class);
                            WatchRecordActivity.this.mAdapter.clearAll();
                        }
                    }).show(WatchRecordActivity.this.getSupportFragmentManager());
                }
            }
        });
        this.mSmartRefreshLayout = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        this.mRecyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        this.mSmartRefreshLayout.setEnableRefresh(false);
        this.mSmartRefreshLayout.setEnableLoadMore(false);
        initAdapter();
        loadLocalData();
    }

    private void initAdapter() {
        ((DefaultItemAnimator) this.mRecyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mRecyclerView.addItemDecoration(new RVDividerLinear(this.mContext, R.color.fq_view_divider_color));
        this.mAdapter = new WatchRecordAdapter(R.layout.fq_item_list_watch_record);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 39));
    }

    public void initListener() {
        super.initListener();
        this.mStateView.setOnRetryClickListener(new OnRetryClickListener() {
            public void onRetryClick() {
                BaseActivity baseActivity = WatchRecordActivity.this;
                baseActivity.pageNum = 1;
                baseActivity.loadLocalData();
            }
        });
        this.mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, final int i) {
                baseQuickAdapter = WatchRecordActivity.this.formatLiveEntity((WatchRecordEntity) baseQuickAdapter.getItem(i));
                if (view.getId() != R.id.rl_content) {
                    if (view.getId() == R.id.tv_delete) {
                        SureCancelDialog.newInstance(WatchRecordActivity.this.getString(R.string.fq_sure_del_all_record), new OnClickListener() {
                            public void onClick(View view) {
                                DBUtils.deleteAllWithCondition(WatchRecordEntity.class, new String[]{"liveId = ?", baseQuickAdapter.liveId});
                                WatchRecordActivity.this.mAdapter.remove(i);
                            }
                        }).show(WatchRecordActivity.this.getSupportFragmentManager());
                    }
                } else if (baseQuickAdapter != null) {
                    AppUtils.startSLLiveActivity(WatchRecordActivity.this.mContext, baseQuickAdapter, "2", WatchRecordActivity.this.getString(R.string.fq_live_enter_source_watch_history));
                }
            }
        });
    }

    public void onDeleteSuccess(int i) {
        if (i > -1) {
            this.mAdapter.remove(i);
        }
    }

    public void onDeleteAllSuccess() {
        this.mAdapter.clearAll();
        this.mSmartRefreshLayout.finishLoadMoreWithNoMoreData();
    }

    private void loadLocalData() {
        Observable.just(Boolean.valueOf(true)).map(new Function<Boolean, List<WatchRecordEntity>>() {
            public List<WatchRecordEntity> apply(Boolean bool) {
                return DBUtils.findAllWithWhereOrder(WatchRecordEntity.class, "liveTime desc", new String[]{"userId = ?", UserInfoManager.getInstance().getUserId()});
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new Observer<List<WatchRecordEntity>>() {
            public void onSubscribe(Disposable disposable) {
                if (WatchRecordActivity.this.mStateView != null) {
                    WatchRecordActivity.this.mStateView.showLoading();
                }
            }

            public void onNext(List<WatchRecordEntity> list) {
                WatchRecordActivity.this.mAdapter.setNewData(list);
            }

            public void onError(Throwable th) {
                if (WatchRecordActivity.this.mStateView != null) {
                    WatchRecordActivity.this.mStateView.showRetry();
                }
            }

            public void onComplete() {
                if (WatchRecordActivity.this.mStateView != null) {
                    WatchRecordActivity.this.mStateView.showContent();
                }
            }
        });
    }

    private LiveEntity formatLiveEntity(WatchRecordEntity watchRecordEntity) {
        BaseUserEntity liveEntity = new LiveEntity();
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
