package com.slzhibo.library.ui.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.SJProductEntity;
import com.slzhibo.library.model.SJRankShopEntity;
import com.slzhibo.library.ui.adapter.SJRankingShopAdapter;
import com.slzhibo.library.ui.presenter.SJRankingFragmentPresenter;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.headview.SJRankingShopHeadView;
import com.slzhibo.library.ui.view.iview.ISJRankingFragmentView;
import com.slzhibo.library.ui.view.iview.ISJRankingFragmentView.-CC;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.List;

public class SJRankingShopFragment extends BaseFragment<SJRankingFragmentPresenter> implements ISJRankingFragmentView {
    private SJRankingShopAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;
    private SJRankingShopHeadView sjRankingHeadView;
    private TextView tvBottomTips;

    public boolean isLazyLoad() {
        return true;
    }

    public void onDataListFail(boolean z) {
    }

    public /* synthetic */ void onRankProductDataListSuccess(List<SJProductEntity> list, boolean z) {
        -CC.$default$onRankProductDataListSuccess(this, list, z);
    }

    public void onResultError(int i) {
    }

    public static SJRankingShopFragment newInstance(String str, boolean z) {
        Bundle bundle = new Bundle();
        Fragment sJRankingShopFragment = new SJRankingShopFragment();
        bundle.putString(ConstantUtils.RESULT_ITEM, str);
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        sJRankingShopFragment.setArguments(bundle);
        return sJRankingShopFragment;
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
    }

    protected SJRankingFragmentPresenter createPresenter() {
        return new SJRankingFragmentPresenter(this.mContext, this);
    }

    public int getLayoutId() {
        return R.layout.fq_fragment_sj_ranking;
    }

    protected View injectStateView(View view) {
        return view.findViewById(R.id.fl_content_view);
    }

    public void initView(View view, @Nullable Bundle bundle) {
        this.mRecyclerView = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.mSmartRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.refreshLayout);
        this.tvBottomTips = (TextView) view.findViewById(R.id.tv_bottom_tips);
        initAdapter();
        this.tvBottomTips.setText(R.string.fq_sj_rank_bottom_tips_2);
    }

    public void onLazyLoad() {
        sendRequest(true);
    }

    private void sendRequest(boolean z) {
        ((SJRankingFragmentPresenter) this.mPresenter).getRankShopList(this.mStateView, z, true);
    }

    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new -$$Lambda$SJRankingShopFragment$MjtebsoN5uUeAfwALT-YoLi9tjg());
        this.mSmartRefreshLayout.setOnRefreshListener(new -$$Lambda$SJRankingShopFragment$lbuEa9ojHZjyxttljV3sDAVDYHQ());
        this.mAdapter.setOnItemClickListener(new -$$Lambda$SJRankingShopFragment$s2G6Nf2r4E3X-Nalz6u2yHHFcOc());
    }

    public /* synthetic */ void lambda$initListener$0$SJRankingShopFragment() {
        sendRequest(true);
    }

    public /* synthetic */ void lambda$initListener$1$SJRankingShopFragment(RefreshLayout refreshLayout) {
        sendRequest(null);
        this.mSmartRefreshLayout.finishRefresh();
    }

    public /* synthetic */ void lambda$initListener$2$SJRankingShopFragment(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        SJRankShopEntity sJRankShopEntity = (SJRankShopEntity) baseQuickAdapter.getData().get(i);
        if (sJRankShopEntity == null) {
            return;
        }
        if (TextUtils.isEmpty(sJRankShopEntity.liveId) == null) {
            view = new LiveEntity();
            view.liveId = sJRankShopEntity.liveId;
            baseQuickAdapter = this.mContext;
            AppUtils.startSLLiveActivity(baseQuickAdapter, view, "2", baseQuickAdapter.getString(R.string.fq_sj_rank_tag));
        }
    }

    private void initAdapter() {
        ((DefaultItemAnimator) this.mRecyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.sjRankingHeadView = new SJRankingShopHeadView(this.mContext);
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mAdapter = new SJRankingShopAdapter(R.layout.fq_sl_item_rank_list);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 42));
        this.mAdapter.addHeaderView(this.sjRankingHeadView);
    }

    public void onRankShopDataListSuccess(List<SJRankShopEntity> list, boolean z) {
        if (list == null) {
            this.sjRankingHeadView.showEmptyDataView();
            return;
        }
        this.sjRankingHeadView.setRankData(list);
        if (list.size() <= true) {
            this.mAdapter.setNewData(getEmptyAnchorList());
        } else {
            this.mAdapter.setNewData(list.subList(3, list.size()));
        }
    }

    private List<SJRankShopEntity> getEmptyAnchorList() {
        List<SJRankShopEntity> arrayList = new ArrayList();
        SJRankShopEntity sJRankShopEntity = new SJRankShopEntity();
        sJRankShopEntity.liveId = null;
        arrayList.add(sJRankShopEntity);
        return arrayList;
    }
}
