package com.slzhibo.library.ui.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.OnScrollListener;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.MLCityEntity;
import com.slzhibo.library.ui.adapter.HomeLiveAllAdapter;
import com.slzhibo.library.ui.interfaces.impl.SimpleMLCommonCallback;
import com.slzhibo.library.ui.presenter.MLHomeNearbyPresenter;
import com.slzhibo.library.ui.view.dialog.MLLocationDialog;
import com.slzhibo.library.ui.view.divider.RVDividerLiveAll;
import com.slzhibo.library.ui.view.emptyview.RecyclerEmptyView;
import com.slzhibo.library.ui.view.iview.IMLHomeNearbyView;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow$OnDismissListener;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.RxViewUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.PlayManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;

public class MLHomeNearbyFragment extends BaseFragment<MLHomeNearbyPresenter> implements IMLHomeNearbyView {
    private RVDividerLiveAll itemDecoration;
    private View llLocationBg;
    private MLLocationDialog locationDialog;
    private HomeLiveAllAdapter mAdapter;
    private List<LiveEntity> mListData = new ArrayList();
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;
    private PlayManager playManager;
    private TextView tvLocation;
    private String virtualCityNumber = "";

    private void onDestroyPlay() {
    }

    public boolean isAutoRefreshDataEnable() {
        return true;
    }

    public boolean isEnablePageStayReport() {
        return true;
    }

    public boolean isLazyLoad() {
        return true;
    }

    public void onResultError(int i) {
    }

    public static MLHomeNearbyFragment newInstance() {
        Bundle bundle = new Bundle();
        Fragment mLHomeNearbyFragment = new MLHomeNearbyFragment();
        mLHomeNearbyFragment.setArguments(bundle);
        return mLHomeNearbyFragment;
    }

    protected MLHomeNearbyPresenter createPresenter() {
        return new MLHomeNearbyPresenter(this.mContext, this);
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
    }

    public int getLayoutId() {
        return R.layout.fq_ml_fragment_nearby;
    }

    protected View injectStateView(View view) {
        return view.findViewById(R.id.fl_content_view);
    }

    public void initView(View view, @Nullable Bundle bundle) {
        this.llLocationBg = view.findViewById(R.id.ll_location_bg);
        this.tvLocation = (TextView) view.findViewById(R.id.tv_location);
        this.mSmartRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.refreshLayout);
        this.mRecyclerView = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.playManager = new PlayManager(this.mContext);
        initAdapter();
        initLocationDialog();
    }

    public void onLazyLoad() {
        sendRequest(true);
    }

    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            resumePlay();
        } else {
            pausePlay();
        }
    }

    public void onResume() {
        super.onResume();
        if (getUserVisibleHint()) {
            resumePlay();
        }
    }

    public void onPause() {
        super.onPause();
        pausePlay();
    }

    public void onDestroy() {
        super.onDestroy();
        onDestroyPlay();
    }

    private void initAdapter() {
        this.itemDecoration = new RVDividerLiveAll(this.mContext, R.color.fq_colorWhite);
        this.mAdapter = new HomeLiveAllAdapter(this.mListData);
        this.mRecyclerView.setHasFixedSize(true);
        this.mRecyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        this.mRecyclerView.addItemDecoration(this.itemDecoration);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerEmptyView(this.mContext));
        this.playManager.initRecyclerViewPlayManager(this.mRecyclerView);
    }

    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new -$$Lambda$MLHomeNearbyFragment$FCf2CGkTm1qf64t37vAr6qQx2U4());
        this.mSmartRefreshLayout.setOnRefreshListener(new -$$Lambda$MLHomeNearbyFragment$BF_rCjvXIUyUQE3xnVsZnbCi-eQ());
        this.mAdapter.setOnItemClickListener(new -$$Lambda$MLHomeNearbyFragment$L7gtiB14GlMm4L8muLyv6jRW0rU());
        this.mAdapter.setOnItemLongClickListener(new -$$Lambda$MLHomeNearbyFragment$kLfWxRqrvQf099hS8pv7FLw94S8());
        this.mRecyclerView.addOnScrollListener(new OnScrollListener() {
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
            }

            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                if (i == 0) {
                    recyclerView.postDelayed(new -$$Lambda$MLHomeNearbyFragment$1$sGghbAh8c-B2a-o7yGhEWZSqM0E(), 300);
                }
                if (MLHomeNearbyFragment.this.isAutoPreLoadingMore(recyclerView) != null) {
                    MLHomeNearbyFragment.this.isLoadingMore = 1;
                    MLHomeNearbyFragment.this.pageNum = MLHomeNearbyFragment.this.pageNum + 1;
                    ((MLHomeNearbyPresenter) MLHomeNearbyFragment.this.mPresenter).getLiveList(MLHomeNearbyFragment.this.virtualCityNumber, MLHomeNearbyFragment.this.mStateView, MLHomeNearbyFragment.this.pageNum, false, false, MLHomeNearbyFragment.this.bindToLifecycle());
                }
            }

            public /* synthetic */ void lambda$onScrollStateChanged$0$MLHomeNearbyFragment$1() {
                if (MLHomeNearbyFragment.this.playManager != null) {
                    MLHomeNearbyFragment.this.playManager.onScrolled();
                    MLHomeNearbyFragment.this.playManager.onScrollStateChanged();
                }
            }
        });
        RxViewUtils.getInstance().throttleFirst(this.tvLocation, 500, new -$$Lambda$MLHomeNearbyFragment$SRUG7r_aeq8d25YfWwVu0DqQZr4());
    }

    public /* synthetic */ void lambda$initListener$0$MLHomeNearbyFragment() {
        sendRequest(true);
    }

    public /* synthetic */ void lambda$initListener$1$MLHomeNearbyFragment(RefreshLayout refreshLayout) {
        refreshLayout.resetNoMoreData();
        sendRequest(false);
        refreshLayout.finishRefresh();
    }

    public /* synthetic */ void lambda$initListener$2$MLHomeNearbyFragment(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getItem(i);
        if (liveEntity != null) {
            if (liveEntity.isAd != null) {
                AppUtils.onLiveListClickAdEvent(this.mContext, liveEntity);
                return;
            }
            if (liveEntity.isToLiveRoomByItemType() != null) {
                AppUtils.startSLLiveActivityByHomeList(this.mContext, liveEntity, getString(R.string.fq_hot_list));
            }
        }
    }

    public /* synthetic */ boolean lambda$initListener$3$MLHomeNearbyFragment(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getItem(i);
        if (!(liveEntity == null || liveEntity.isCoverPreview() == null)) {
            view = this.playManager;
            if (view != null) {
                view.playVideoByPosition(i + baseQuickAdapter.getHeaderLayoutCount());
            }
        }
        return true;
    }

    public /* synthetic */ void lambda$initListener$4$MLHomeNearbyFragment(Object obj) {
        obj = this.locationDialog;
        if (obj != null) {
            obj.showPopupWindow(this.llLocationBg);
            setLocationDrawableRight(R.drawable.fq_ic_ml_home_pull_up_w);
        }
    }

    private void sendRequest(boolean z) {
        this.pageNum = 1;
        ((MLHomeNearbyPresenter) this.mPresenter).getLiveListFirst(this.virtualCityNumber, this.mStateView, this.pageNum, z, true, bindToLifecycle());
    }

    public void onDataListSuccess(List<LiveEntity> list, boolean z, boolean z2, boolean z3) {
        stopPlay();
        if (z3) {
            this.llLocationBg.setVisibility(0);
            if (this.mRecyclerView.getItemDecorationCount() > 0) {
                this.mRecyclerView.removeItemDecoration(this.itemDecoration);
            }
            this.itemDecoration.setHasBanner(z);
            RVDividerLiveAll rVDividerLiveAll = this.itemDecoration;
            ((MLHomeNearbyPresenter) this.mPresenter).getClass();
            rVDividerLiveAll.setBannerSpanPosition(4);
            this.mRecyclerView.addItemDecoration(this.itemDecoration);
            this.mAdapter.setSpanSizeLookup(new -$$Lambda$MLHomeNearbyFragment$Zt25h0UK3DTP8e8kbBd8zmjtIYA(this, z));
            this.mAdapter.setNewData(list);
            this.mRecyclerView.postDelayed(new -$$Lambda$MLHomeNearbyFragment$BuloQIAPAjEV66ajPkpnPxQ0BXE(), 800);
        } else {
            this.isLoadingMore = false;
            Observable.just(AppUtils.removeDuplicateList(this.mAdapter.getData(), list)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<List<LiveEntity>>(this.mContext, false) {
                public void accept(List<LiveEntity> list) {
                    MLHomeNearbyFragment.this.mAdapter.addData(list);
                }
            });
        }
        this.isNoMoreData = z2;
        AppUtils.updateRefreshLayoutFinishStatus(this.mSmartRefreshLayout, z2, z3);
    }

    public /* synthetic */ int lambda$onDataListSuccess$5$MLHomeNearbyFragment(boolean z, GridLayoutManager gridLayoutManager, int i) {
        if (z) {
            ((MLHomeNearbyPresenter) this.mPresenter).getClass();
            if (i == true) {
                return true;
            }
        }
        return true;
    }

    public /* synthetic */ void lambda$onDataListSuccess$6$MLHomeNearbyFragment() {
        resumePlay();
    }

    public void onDataListFail(boolean z) {
        if (!z) {
            this.isLoadingMore = false;
            this.mSmartRefreshLayout.finishLoadMore();
        }
    }

    public void onAutoRefreshData() {
        super.onAutoRefreshData();
        sendRequest(false);
    }

    public String getPageStayTimerType() {
        return getString(R.string.fq_hot_list);
    }

    private void stopPlay() {
        PlayManager playManager = this.playManager;
        if (playManager != null) {
            playManager.stopPlayByRecyclerMode();
        }
    }

    private void resumePlay() {
        PlayManager playManager = this.playManager;
        if (playManager != null) {
            playManager.onRecyclerViewResume();
        }
    }

    private void pausePlay() {
        PlayManager playManager = this.playManager;
        if (playManager != null) {
            playManager.onRecyclerViewPause();
        }
    }

    private void initLocationDialog() {
        this.locationDialog = new MLLocationDialog(this.mContext);
        this.locationDialog.setLocationCallback(new SimpleMLCommonCallback() {
            public void onCityItemClick(int i, MLCityEntity mLCityEntity) {
                i = mLCityEntity.getId();
                Object name = mLCityEntity.getName();
                MLHomeNearbyFragment.this.tvLocation.setText(name);
                MLHomeNearbyFragment.this.virtualCityNumber = i;
                SysConfigInfoManager.getInstance().setHomeNearbyDefaultCity(mLCityEntity);
                if (TextUtils.equals(i, "0") != 0) {
                    MLHomeNearbyFragment.this.mAdapter.setVirtualCityName(null);
                } else {
                    MLHomeNearbyFragment.this.mAdapter.setVirtualCityName(name);
                }
                MLHomeNearbyFragment.this.sendRequest(null);
            }
        });
        this.locationDialog.setOnDismissListener(new BasePopupWindow$OnDismissListener() {
            public void onDismiss() {
                MLHomeNearbyFragment.this.setLocationDrawableRight(R.drawable.fq_ic_ml_home_pull_down_w);
            }
        });
        MLCityEntity defaultCityEntity = this.locationDialog.getDefaultCityEntity();
        this.virtualCityNumber = SysConfigInfoManager.getInstance().getHomeNearbyDefaultCityCode();
        CharSequence homeNearbyDefaultCityName = SysConfigInfoManager.getInstance().getHomeNearbyDefaultCityName();
        if (TextUtils.isEmpty(homeNearbyDefaultCityName)) {
            homeNearbyDefaultCityName = defaultCityEntity.getName();
        }
        if (TextUtils.isEmpty(this.virtualCityNumber)) {
            this.virtualCityNumber = defaultCityEntity.getId();
        }
        if (TextUtils.equals(this.virtualCityNumber, "0")) {
            this.mAdapter.setVirtualCityName(null);
        } else {
            this.mAdapter.setVirtualCityName(homeNearbyDefaultCityName);
        }
        this.tvLocation.setText(homeNearbyDefaultCityName);
    }

    private void setLocationDrawableRight(@DrawableRes int i) {
        this.tvLocation.setCompoundDrawablesWithIntrinsicBounds(null, null, ContextCompat.getDrawable(this.mContext, i), null);
    }
}
