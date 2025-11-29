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
import com.slzhibo.library.ui.adapter.SJRankingAdapter;
import com.slzhibo.library.ui.presenter.SJRankingFragmentPresenter;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.headview.SJRankingHeadView;
import com.slzhibo.library.ui.view.iview.ISJRankingFragmentView;
import com.slzhibo.library.ui.view.iview.ISJRankingFragmentView.-CC;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener;
import java.util.ArrayList;
import java.util.List;

public class SJRankingFragment extends BaseFragment<SJRankingFragmentPresenter> implements ISJRankingFragmentView {
    private SJRankingAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;
    private String rankingName;
    private SJRankingHeadView sjRankingHeadView;
    private TextView tvBottomTips;

    public boolean isLazyLoad() {
        return true;
    }

    public void onDataListFail(boolean z) {
    }

    public /* synthetic */ void onRankShopDataListSuccess(List<SJRankShopEntity> list, boolean z) {
        -CC.$default$onRankShopDataListSuccess(this, list, z);
    }

    public void onResultError(int i) {
    }

    public static SJRankingFragment newInstance(String str, boolean z) {
        Bundle bundle = new Bundle();
        Fragment sJRankingFragment = new SJRankingFragment();
        bundle.putString(ConstantUtils.RESULT_ITEM, str);
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        sJRankingFragment.setArguments(bundle);
        return sJRankingFragment;
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.rankingName = bundle.getString(ConstantUtils.RESULT_ITEM);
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
        if (TextUtils.equals(SJRankingTabFragment.RANK_PRODUCT, this.rankingName) != null) {
            this.tvBottomTips.setText(R.string.fq_sj_rank_bottom_tips_1);
        } else {
            this.tvBottomTips.setText(R.string.fq_sj_rank_bottom_tips_3);
        }
    }

    public void onLazyLoad() {
        sendRequest(true);
    }

    private void sendRequest(boolean z) {
        if (TextUtils.equals(SJRankingTabFragment.RANK_PRODUCT, this.rankingName)) {
            ((SJRankingFragmentPresenter) this.mPresenter).getRankProductList(this.mStateView, z, true);
        } else {
            ((SJRankingFragmentPresenter) this.mPresenter).getRankNewProductList(this.mStateView, z, true);
        }
    }

    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new -$$Lambda$SJRankingFragment$-T3rk0THEMyx2hm3JTLX5XQ_0js());
        this.mSmartRefreshLayout.setOnRefreshListener(new -$$Lambda$SJRankingFragment$iAPWQACJY0LCKS4-EcmW9s2tSoU());
        this.mAdapter.setOnItemClickListener(new OnItemClickListener() {
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                SJProductEntity sJProductEntity = (SJProductEntity) baseQuickAdapter.getData().get(i);
                if (sJProductEntity == null) {
                    return;
                }
                if (TextUtils.isEmpty(sJProductEntity.liveId) == null) {
                    view = new LiveEntity();
                    view.liveId = sJProductEntity.liveId;
                    AppUtils.startSLLiveActivity(SJRankingFragment.this.mContext, view, "2", SJRankingFragment.this.mContext.getString(R.string.fq_sj_rank_tag));
                }
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$SJRankingFragment() {
        sendRequest(true);
    }

    public /* synthetic */ void lambda$initListener$1$SJRankingFragment(RefreshLayout refreshLayout) {
        sendRequest(null);
        this.mSmartRefreshLayout.finishRefresh();
    }

    private void initAdapter() {
        ((DefaultItemAnimator) this.mRecyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.sjRankingHeadView = new SJRankingHeadView(this.mContext);
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mAdapter = new SJRankingAdapter(R.layout.fq_sl_item_rank_list);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 42));
        this.mAdapter.addHeaderView(this.sjRankingHeadView);
    }

    public void onRankProductDataListSuccess(List<SJProductEntity> list, boolean z) {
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

    private List<SJProductEntity> getEmptyAnchorList() {
        List<SJProductEntity> arrayList = new ArrayList();
        SJProductEntity sJProductEntity = new SJProductEntity();
        sJProductEntity.liveId = null;
        arrayList.add(sJProductEntity);
        return arrayList;
    }
}
