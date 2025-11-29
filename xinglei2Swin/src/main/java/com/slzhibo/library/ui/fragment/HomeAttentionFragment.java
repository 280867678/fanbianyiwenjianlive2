package com.slzhibo.library.ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.event.AttentionEvent;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.ListDataUpdateEvent;
import com.slzhibo.library.model.event.LoginEvent;
import com.slzhibo.library.model.event.LogoutEvent;
import com.slzhibo.library.ui.activity.shelf.HJProductBuyDetailActivity;
import com.slzhibo.library.ui.activity.shelf.HJProductDynamicActivity;
import com.slzhibo.library.ui.adapter.HomeLiveAllAdapter;
import com.slzhibo.library.ui.adapter.RecommendAdapter;
import com.slzhibo.library.ui.presenter.HomeAttentionPresenter;
import com.slzhibo.library.ui.view.divider.RVDividerLiveAll;
import com.slzhibo.library.ui.view.divider.RVDividerRecommendGrid;
import com.slzhibo.library.ui.view.emptyview.AttentionEmptyView;
import com.slzhibo.library.ui.view.emptyview.RecyclerEmptyView;
import com.slzhibo.library.ui.view.headview.RecommendHeadView;
import com.slzhibo.library.ui.view.iview.IHomeAttentionView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.DBUtils;
import com.slzhibo.library.utils.LogEventUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener;
import java.util.ArrayList;
import java.util.List;

public class HomeAttentionFragment extends BaseFragment<HomeAttentionPresenter> implements IHomeAttentionView {
    private boolean isRouterFlag = false;
    private RVDividerLiveAll itemDecoration;
    private HomeLiveAllAdapter mAttentionAdapter;
    private AttentionEmptyView mAttentionEmptyView;
    private List<LiveEntity> mListData = new ArrayList();
    private RecommendAdapter mRecommendAdapter;
    private RecyclerView mRecyclerView;
    private RecyclerView mRecyclerViewRecommend;
    private SmartRefreshLayout mSmartRefreshLayout;

    static /* synthetic */ int lambda$onAttentionListSuccess$4(boolean z, int i, GridLayoutManager gridLayoutManager, int i2) {
        return (z && i2 == i) ? 2 : 1;
    }

    public boolean isEnablePageStayReport() {
        return true;
    }

    public void onAttentionSuccess() {
    }

    public void onResultError(int i) {
    }

    public static HomeAttentionFragment newInstance() {
        Bundle bundle = new Bundle();
        Fragment homeAttentionFragment = new HomeAttentionFragment();
        homeAttentionFragment.setArguments(bundle);
        return homeAttentionFragment;
    }

    public static HomeAttentionFragment newInstance(boolean z) {
        Bundle bundle = new Bundle();
        Fragment homeAttentionFragment = new HomeAttentionFragment();
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        homeAttentionFragment.setArguments(bundle);
        return homeAttentionFragment;
    }

    protected HomeAttentionPresenter createPresenter() {
        return new HomeAttentionPresenter(this.mContext, this);
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.isRouterFlag = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
    }

    public int getLayoutId() {
        return R.layout.fq_fragment_home_attention;
    }

    protected View injectStateView(View view) {
        return view.findViewById(R.id.fl_content_view);
    }

    public void initView(View view, @Nullable Bundle bundle) {
        this.mSmartRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.refreshLayout);
        this.mRecyclerView = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.mRecyclerViewRecommend = (RecyclerView) view.findViewById(R.id.recycler_view_recommend);
        initOpenAdapter();
        initRecommendAdapter();
        if (this.isRouterFlag != null) {
            sendRequest(true, true);
        }
    }

    private void initOpenAdapter() {
        this.mAttentionAdapter = new HomeLiveAllAdapter(this.mListData);
        this.itemDecoration = new RVDividerLiveAll(this.mContext, R.color.fq_colorWhite);
        this.mRecyclerView.setHasFixedSize(true);
        this.mRecyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        this.mRecyclerView.addItemDecoration(this.itemDecoration);
        this.mRecyclerView.setAdapter(this.mAttentionAdapter);
        this.mAttentionAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAttentionAdapter.setEmptyView(new RecyclerEmptyView(this.mContext));
    }

    private void initRecommendAdapter() {
        this.mAttentionEmptyView = new AttentionEmptyView(this.mContext);
        this.mRecyclerViewRecommend.setLayoutManager(new GridLayoutManager(this.mContext, 3));
        this.mRecyclerViewRecommend.addItemDecoration(new RVDividerRecommendGrid(this.mContext, R.color.fq_colorWhite));
        this.mRecommendAdapter = new RecommendAdapter(R.layout.fq_item_list_recommend);
        this.mRecyclerViewRecommend.setAdapter(this.mRecommendAdapter);
        this.mRecommendAdapter.bindToRecyclerView(this.mRecyclerViewRecommend);
        this.mRecommendAdapter.setEmptyView(this.mAttentionEmptyView);
        this.mRecommendAdapter.addHeaderView(new RecommendHeadView(this.mContext));
    }

    private void sendRequest(boolean z, boolean z2) {
        if (AppUtils.isConsumptionPermissionUser()) {
            ((HomeAttentionPresenter) this.mPresenter).getAttentionAnchorListList(this.mStateView, this.pageNum, z, z2, bindToLifecycle());
            return;
        }
        ((HomeAttentionPresenter) this.mPresenter).getRecommendAnchorList(this.mStateView, z);
    }

    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new -$$Lambda$HomeAttentionFragment$ODGuME8G-DjAXLCPnqvWpQL93VE());
        this.mSmartRefreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                HomeAttentionFragment.this.pageNum = HomeAttentionFragment.this.pageNum + 1;
                HomeAttentionFragment.this.sendRequest(false, false);
            }

            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                refreshLayout.resetNoMoreData();
                HomeAttentionFragment.this.pageNum = 1;
                HomeAttentionFragment.this.sendRequest(false, true);
                refreshLayout.finishRefresh();
            }
        });
        this.mAttentionAdapter.setOnItemClickListener(new -$$Lambda$HomeAttentionFragment$3iE8uzq98E-XW__HBeiOo3GsOeU());
        this.mAttentionAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getItem(i);
                if (liveEntity != null) {
                    baseQuickAdapter = liveEntity.bannerList;
                    view = view.getId();
                    if (view == R.id.tv_dynamic_more) {
                        HomeAttentionFragment.this.startActivity(HJProductDynamicActivity.class);
                    } else if (view == R.id.tv_dynamic_content) {
                        HomeAttentionFragment.this.toHJProductBuyDetailActivity(baseQuickAdapter, 0);
                    } else if (view == R.id.tv_dynamic_content_2) {
                        HomeAttentionFragment.this.toHJProductBuyDetailActivity(baseQuickAdapter, 1);
                    }
                }
            }
        });
        this.mRecommendAdapter.setOnItemChildClickListener(new -$$Lambda$HomeAttentionFragment$h55xQGwN7YN8EOgcyp67HnMg0_c());
        this.mRecommendAdapter.setOnItemClickListener(new -$$Lambda$HomeAttentionFragment$Mr483ilT9IaCh6YrLVQkEnfknAg());
    }

    public /* synthetic */ void lambda$initListener$0$HomeAttentionFragment() {
        this.pageNum = 1;
        sendRequest(true, true);
    }

    public /* synthetic */ void lambda$initListener$1$HomeAttentionFragment(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getItem(i);
        if (!(liveEntity == null || liveEntity.isToLiveRoomByItemType() == null)) {
            AppUtils.startSLLiveActivity(this.mContext, liveEntity, "2", getString(R.string.fq_attention_list));
        }
    }

    public /* synthetic */ void lambda$initListener$2$HomeAttentionFragment(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (view.getId() == R.id.tv_attention) {
            AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i);
            if (anchorEntity != null && AppUtils.isAttentionUser(this.mContext, anchorEntity.anchor_id) != 0) {
                boolean isSelected = view.isSelected() ^ 1;
                view.setSelected(isSelected);
                showToast(isSelected ? R.string.fq_text_attention_success : R.string.fq_text_attention_cancel_success);
                ((HomeAttentionPresenter) this.mPresenter).attentionAnchor(anchorEntity.anchor_id, isSelected);
                LogEventUtils.uploadFollow(anchorEntity.openId, anchorEntity.appId, getString(R.string.fq_home_attention), anchorEntity.expGrade, anchorEntity.nickname, getString(R.string.fq_attention_list), isSelected, anchorEntity.liveId);
                DBUtils.attentionAnchor(anchorEntity.anchor_id, isSelected);
            }
        }
    }

    public /* synthetic */ void lambda$initListener$3$HomeAttentionFragment(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i);
        if (anchorEntity != null) {
            AppUtils.startSLLiveActivity(this.mContext, AppUtils.formatLiveEntity(anchorEntity), "2", getString(R.string.fq_live_enter_source_attention_hot));
        }
    }

    public void onAttentionListSuccess(List<LiveEntity> list, boolean z, boolean z2, boolean z3, int i) {
        if (list != null) {
            if (list.size() != 0) {
                this.mRecyclerView.setVisibility(0);
                this.mRecyclerViewRecommend.setVisibility(4);
                this.mSmartRefreshLayout.setEnableLoadMore(true);
                if (z3) {
                    if (this.mRecyclerView.getItemDecorationCount() > 0) {
                        this.mRecyclerView.removeItemDecoration(this.itemDecoration);
                    }
                    this.itemDecoration.setHasBanner(z);
                    this.itemDecoration.setBannerSpanPosition(i);
                    this.mRecyclerView.addItemDecoration(this.itemDecoration);
                    this.mAttentionAdapter.setSpanSizeLookup(new -$$Lambda$HomeAttentionFragment$wEJtRCWiNW7F0UHEZ_EAkb0sXdk(z, i));
                    this.mAttentionAdapter.setNewData(list);
                } else {
                    this.mAttentionAdapter.addData(list);
                }
                AppUtils.updateRefreshLayoutFinishStatus(this.mSmartRefreshLayout, z2, z3);
                return;
            }
        }
        this.mRecyclerView.setVisibility(4);
        this.mRecyclerViewRecommend.setVisibility(0);
        ((HomeAttentionPresenter) this.mPresenter).getRecommendAnchorList(this.mStateView, false);
    }

    public void onAttentionListFail(boolean z) {
        if (!z) {
            this.mSmartRefreshLayout.finishLoadMore();
        }
        ((HomeAttentionPresenter) this.mPresenter).getRecommendAnchorList(this.mStateView, false);
    }

    public void onRecommendListSuccess(List<AnchorEntity> list) {
        this.mRecyclerView.setVisibility(4);
        int i = 0;
        this.mRecyclerViewRecommend.setVisibility(0);
        this.mSmartRefreshLayout.setEnableLoadMore(false);
        if (list != null) {
            if (list.size() > 0) {
                i = 1;
            }
            this.mAttentionEmptyView.hideRecommendTextView(i ^ true);
            this.mRecommendAdapter.setNewData(list);
        }
    }

    public void onRecommendListFail() {
        this.mRecyclerView.setVisibility(4);
        this.mRecyclerViewRecommend.setVisibility(0);
    }

    public void onEventMainThread(BaseEvent baseEvent) {
        if (baseEvent instanceof ListDataUpdateEvent) {
            if (((ListDataUpdateEvent) baseEvent).isAutoRefresh != null) {
                if (getUserVisibleHint() != null) {
                    sendRequest(true, true);
                }
                return;
            }
            sendRequest(true, true);
        } else if (baseEvent instanceof AttentionEvent) {
            this.pageNum = 1;
            ((HomeAttentionPresenter) this.mPresenter).getAttentionAnchorListList(this.mStateView, this.pageNum, true, true, bindToLifecycle());
        } else if (baseEvent instanceof LoginEvent) {
            this.pageNum = 1;
            ((HomeAttentionPresenter) this.mPresenter).getAttentionAnchorListList(this.mStateView, this.pageNum, true, true, bindToLifecycle());
        } else {
            if ((baseEvent instanceof LogoutEvent) != null) {
                this.mRecyclerView.setVisibility(4);
                this.mRecyclerViewRecommend.setVisibility(0);
                this.mSmartRefreshLayout.setEnableLoadMore(false);
                this.pageNum = 1;
                ((HomeAttentionPresenter) this.mPresenter).getRecommendAnchorList(this.mStateView, true);
            }
        }
    }

    public String getPageStayTimerType() {
        return getString(R.string.fq_attention_list);
    }

    private void toHJProductBuyDetailActivity(List<BannerEntity> list, int i) {
        if (list == null) {
            return;
        }
        if (!list.isEmpty()) {
            list = i == 0 ? ((BannerEntity) list.get(0)).id : (i != 1 || list.size() < 2) ? "" : ((BannerEntity) list.get(1)).id;
            if (TextUtils.isEmpty(list) == 0) {
                i = new Intent(this.mContext, HJProductBuyDetailActivity.class);
                i.putExtra(ConstantUtils.RESULT_ID, list);
                startActivity(i);
            }
        }
    }
}
