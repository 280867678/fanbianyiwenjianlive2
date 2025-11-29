package com.slzhibo.library.p115ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.SJProductEntity;
import com.slzhibo.library.model.SJRankShopEntity;
import com.slzhibo.library.p115ui.adapter.SJRankingShopAdapter;
import com.slzhibo.library.p115ui.presenter.SJRankingFragmentPresenter;
import com.slzhibo.library.p115ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.p115ui.view.headview.SJRankingShopHeadView;
import com.slzhibo.library.p115ui.view.iview.ISJRankingFragmentView;
import com.slzhibo.library.p115ui.view.widget.StateView;
import com.slzhibo.library.p115ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p115ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p115ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.fragment.SJRankingShopFragment */
/* loaded from: classes6.dex */
public class SJRankingShopFragment extends BaseFragment<SJRankingFragmentPresenter> implements ISJRankingFragmentView {
    private SJRankingShopAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;
    private SJRankingShopHeadView sjRankingHeadView;
    private TextView tvBottomTips;

    @Override // com.slzhibo.library.base.BaseFragment
    public boolean isLazyLoad() {
        return true;
    }

    @Override // com.slzhibo.library.p115ui.view.iview.ISJRankingFragmentView
    public void onDataListFail(boolean z) {
    }

    @Override // com.slzhibo.library.p115ui.view.iview.ISJRankingFragmentView
    public /* synthetic */ void onRankProductDataListSuccess(List<SJProductEntity> list, boolean z) {
        ISJRankingFragmentView.CC.$default$onRankProductDataListSuccess(this, list, z);
    }

    @Override // com.slzhibo.library.base.BaseView
    public void onResultError(int i) {
    }

    public static SJRankingShopFragment newInstance(String str, boolean z) {
        Bundle bundle = new Bundle();
        SJRankingShopFragment sJRankingShopFragment = new SJRankingShopFragment();
        bundle.putString(ConstantUtils.RESULT_ITEM, str);
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        sJRankingShopFragment.setArguments(bundle);
        return sJRankingShopFragment;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseFragment
    public SJRankingFragmentPresenter createPresenter() {
        return new SJRankingFragmentPresenter(this.mContext, this);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return C6134R.C6141layout.fq_fragment_sj_ranking;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    protected View injectStateView(View view) {
        return view.findViewById(C6134R.C6139id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.mRecyclerView = (RecyclerView) view.findViewById(C6134R.C6139id.recycler_view);
        this.mSmartRefreshLayout = (SmartRefreshLayout) view.findViewById(C6134R.C6139id.refreshLayout);
        this.tvBottomTips = (TextView) view.findViewById(C6134R.C6139id.tv_bottom_tips);
        initAdapter();
        this.tvBottomTips.setText(C6134R.string.fq_sj_rank_bottom_tips_2);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onLazyLoad() {
        sendRequest(true);
    }

    private void sendRequest(boolean z) {
        ((SJRankingFragmentPresenter) this.mPresenter).getRankShopList(this.mStateView, z, true);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new StateView.OnRetryClickListener() { // from class: com.slzhibo.library.ui.fragment.-$$Lambda$SJRankingShopFragment$MjtebsoN5uUeAfwALT-YoLi9tjg
            @Override // com.slzhibo.library.p115ui.view.widget.StateView.OnRetryClickListener
            public final void onRetryClick() {
                SJRankingShopFragment.this.lambda$initListener$0$SJRankingShopFragment();
            }
        });
        this.mSmartRefreshLayout.setOnRefreshListener(new OnRefreshListener() { // from class: com.slzhibo.library.ui.fragment.-$$Lambda$SJRankingShopFragment$lbuEa9ojHZjyxttljV3sDAVDYHQ
            @Override // com.slzhibo.library.p115ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                SJRankingShopFragment.this.lambda$initListener$1$SJRankingShopFragment(refreshLayout);
            }
        });
        this.mAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.slzhibo.library.ui.fragment.-$$Lambda$SJRankingShopFragment$s2G6Nf2r4E3X-Nalz6u2yHHFcOc
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                SJRankingShopFragment.this.lambda$initListener$2$SJRankingShopFragment(baseQuickAdapter, view2, i);
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$SJRankingShopFragment() {
        sendRequest(true);
    }

    public /* synthetic */ void lambda$initListener$1$SJRankingShopFragment(RefreshLayout refreshLayout) {
        sendRequest(false);
        this.mSmartRefreshLayout.finishRefresh();
    }

    public /* synthetic */ void lambda$initListener$2$SJRankingShopFragment(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        SJRankShopEntity sJRankShopEntity = (SJRankShopEntity) baseQuickAdapter.getData().get(i);
        if (sJRankShopEntity != null && !TextUtils.isEmpty(sJRankShopEntity.liveId)) {
            LiveEntity liveEntity = new LiveEntity();
            liveEntity.liveId = sJRankShopEntity.liveId;
            Context context = this.mContext;
            AppUtils.startSLLiveActivity(context, liveEntity, "2", context.getString(C6134R.string.fq_sj_rank_tag));
        }
    }

    private void initAdapter() {
        ((DefaultItemAnimator) this.mRecyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.sjRankingHeadView = new SJRankingShopHeadView(this.mContext);
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mAdapter = new SJRankingShopAdapter(C6134R.C6141layout.fq_sl_item_rank_list);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 42));
        this.mAdapter.addHeaderView(this.sjRankingHeadView);
    }

    @Override // com.slzhibo.library.p115ui.view.iview.ISJRankingFragmentView
    public void onRankShopDataListSuccess(List<SJRankShopEntity> list, boolean z) {
        if (list == null) {
            this.sjRankingHeadView.showEmptyDataView();
            return;
        }
        this.sjRankingHeadView.setRankData(list);
        if (list.size() <= 3) {
            this.mAdapter.setNewData(getEmptyAnchorList());
        } else {
            this.mAdapter.setNewData(list.subList(3, list.size()));
        }
    }

    private List<SJRankShopEntity> getEmptyAnchorList() {
        ArrayList arrayList = new ArrayList();
        SJRankShopEntity sJRankShopEntity = new SJRankShopEntity();
        sJRankShopEntity.liveId = null;
        arrayList.add(sJRankShopEntity);
        return arrayList;
    }
}
