package com.slzhibo.library.ui.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.BaseUserEntity;
import com.slzhibo.library.model.event.AttentionEvent;
import com.slzhibo.library.ui.adapter.RankingAdapter;
import com.slzhibo.library.ui.interfaces.impl.SimpleUserCardCallback;
import com.slzhibo.library.ui.presenter.RankingFragmentPresenter;
import com.slzhibo.library.ui.view.dialog.RankingAllDialog;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.headview.RankingHeadView;
import com.slzhibo.library.ui.view.iview.IRankingFragmentView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.DBUtils;
import com.slzhibo.library.utils.LogEventUtils;
import com.slzhibo.library.utils.ShowUserCardManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.EventBus;

public class RankingFragment extends BaseFragment<RankingFragmentPresenter> implements IRankingFragmentView {
    private boolean isShowAllRanking;
    private RankingAdapter mAdapter;
    private RankingHeadView mHeadView;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;
    private String rankingName;
    private int rankingType;
    private RelativeLayout rlBottomTopBg;
    private ShowUserCardManager showUserCardManager;
    private TextView tvBottomAllTop;

    public boolean isLazyLoad() {
        return true;
    }

    public void onDataListFail(boolean z) {
    }

    public void onResultError(int i) {
    }

    public static RankingFragment newInstance(int i, String str, boolean z) {
        Bundle bundle = new Bundle();
        Fragment rankingFragment = new RankingFragment();
        bundle.putInt(ConstantUtils.RESULT_ID, i);
        bundle.putString(ConstantUtils.RESULT_ITEM, str);
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        rankingFragment.setArguments(bundle);
        return rankingFragment;
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.rankingType = bundle.getInt(ConstantUtils.RESULT_ID, 4);
        this.rankingName = bundle.getString(ConstantUtils.RESULT_ITEM);
        this.isShowAllRanking = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
    }

    protected RankingFragmentPresenter createPresenter() {
        return new RankingFragmentPresenter(this.mContext, this);
    }

    public int getLayoutId() {
        return R.layout.fq_fragment_ranking;
    }

    protected View injectStateView(View view) {
        return view.findViewById(R.id.fl_content_view);
    }

    public void initView(View view, @Nullable Bundle bundle) {
        this.mRecyclerView = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.mSmartRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.refreshLayout);
        this.rlBottomTopBg = (RelativeLayout) view.findViewById(R.id.rl_bottom_top_bg);
        this.tvBottomAllTop = (TextView) view.findViewById(R.id.tv_bottom_top);
        this.tvBottomAllTop.getPaint().setFlags(8);
        this.tvBottomAllTop.getPaint().setAntiAlias(true);
        initAdapter();
        this.rlBottomTopBg.setVisibility(this.isShowAllRanking != null ? null : 4);
    }

    public void onLazyLoad() {
        sendRequest(true);
    }

    private void sendRequest(boolean z) {
        if (this.rankingType == 4) {
            ((RankingFragmentPresenter) this.mPresenter).getCharmTopList(this.mStateView, this.rankingName, z, true);
        } else {
            ((RankingFragmentPresenter) this.mPresenter).getStrengthTopList(this.mStateView, this.rankingName, z, true);
        }
    }

    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new -$$Lambda$RankingFragment$NGK9SeOSyHiOF6jy9XdpFkIjNDc());
        this.mSmartRefreshLayout.setOnRefreshListener(new -$$Lambda$RankingFragment$-OSxv-7zKlvAMPyk4x3LOgOc90o());
        this.mAdapter.setOnItemChildClickListener(new -$$Lambda$RankingFragment$643FEfrXBMZIzedvrOcO3oQFnlc());
        this.mAdapter.setOnItemClickListener(new -$$Lambda$RankingFragment$Z6ctSjNkkNvwvCOtxLXiHFRhU2s());
        this.mHeadView.setOnUserCardCallback(new SimpleUserCardCallback() {
            public void onAnchorItemClickListener(AnchorEntity anchorEntity) {
                if (anchorEntity != null) {
                    if (RankingFragment.this.rankingType == 5) {
                        RankingFragment.this.showUserCard(anchorEntity);
                    } else {
                        RankingFragment.this.toLiveActivity(anchorEntity);
                    }
                }
            }

            public void onAttentionAnchorListener(View view, AnchorEntity anchorEntity) {
                if (AppUtils.isAttentionUser(RankingFragment.this.mContext, anchorEntity.userId) && RankingFragment.this.rankingType != 5) {
                    RankingFragment.this.attentionAnchor(anchorEntity, view);
                }
            }
        });
        this.tvBottomAllTop.setOnClickListener(new -$$Lambda$RankingFragment$kW5VEA9o5Aq210afE6IioXVNO6M());
    }

    public /* synthetic */ void lambda$initListener$0$RankingFragment() {
        sendRequest(true);
    }

    public /* synthetic */ void lambda$initListener$1$RankingFragment(RefreshLayout refreshLayout) {
        sendRequest(null);
        this.mSmartRefreshLayout.finishRefresh();
    }

    public /* synthetic */ void lambda$initListener$2$RankingFragment(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (view.getId() == R.id.tv_attention) {
            AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i);
            if (anchorEntity == null) {
                return;
            }
            if (AppUtils.isAttentionUser(this.mContext, anchorEntity.userId) != 0) {
                attentionAnchor(anchorEntity, view);
            }
        }
    }

    public /* synthetic */ void lambda$initListener$3$RankingFragment(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i);
        if (this.rankingType == 5) {
            showUserCard(anchorEntity);
            return;
        }
        if (anchorEntity != null) {
            if (TextUtils.isEmpty(anchorEntity.nickname) == null) {
                toLiveActivity(anchorEntity);
            }
        }
    }

    public /* synthetic */ void lambda$initListener$4$RankingFragment(View view) {
        RankingAllDialog.newInstance(this.rankingType, new SimpleUserCardCallback() {
            public void onAnchorItemClickListener(AnchorEntity anchorEntity) {
                if (anchorEntity != null) {
                    if (RankingFragment.this.rankingType == 5) {
                        RankingFragment.this.showUserCard(anchorEntity);
                    } else {
                        RankingFragment.this.toLiveActivity(anchorEntity);
                    }
                }
            }

            public void onAttentionAnchorListener(View view, AnchorEntity anchorEntity) {
                if (AppUtils.isAttentionUser(RankingFragment.this.mContext, anchorEntity.userId) && RankingFragment.this.rankingType != 5) {
                    RankingFragment.this.attentionAnchor(anchorEntity, view);
                }
            }
        }).show(getChildFragmentManager());
    }

    private void initAdapter() {
        ((DefaultItemAnimator) this.mRecyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mHeadView = new RankingHeadView(this.mContext);
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mAdapter = new RankingAdapter(R.layout.fq_item_list_live_top_new, this.rankingType);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.addHeaderView(this.mHeadView);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 42));
    }

    public void onDataListSuccess(List<AnchorEntity> list, boolean z) {
        if (list != null) {
            this.mHeadView.initData(list, this.rankingType);
            if (list.size()) {
                this.mAdapter.setNewData(getEmptyAnchorList());
                return;
            }
            if (list.size() >= true) {
                this.mAdapter.setNewData(list.subList(1, list.size()));
            }
        }
    }

    public void onAttentionSuccess() {
        EventBus.getDefault().postSticky(new AttentionEvent());
    }

    private void attentionAnchor(AnchorEntity anchorEntity, View view) {
        boolean isAttentionAnchor = AppUtils.isAttentionAnchor(anchorEntity.userId) ^ 1;
        showToast(isAttentionAnchor ? R.string.fq_text_attention_success : R.string.fq_text_attention_cancel_success);
        view.setSelected(isAttentionAnchor);
        DBUtils.attentionAnchor(anchorEntity.userId, isAttentionAnchor);
        ((RankingFragmentPresenter) this.mPresenter).attentionAnchor(anchorEntity.userId, isAttentionAnchor);
        LogEventUtils.uploadFollow(anchorEntity.openId, anchorEntity.appId, getString(R.string.fq_home_hot), anchorEntity.expGrade, anchorEntity.nickname, getString(R.string.fq_live_enter_source_ranking), isAttentionAnchor, anchorEntity.liveId);
    }

    private void showUserCard(AnchorEntity anchorEntity) {
        if (this.showUserCardManager == null) {
            this.showUserCardManager = new ShowUserCardManager(this.mContext, getChildFragmentManager());
        }
        this.showUserCardManager.showUserCard(anchorEntity);
    }

    private void toLiveActivity(AnchorEntity anchorEntity) {
        AppUtils.startSLLiveActivity(this.mContext, AppUtils.formatLiveEntity(anchorEntity), "2", getString(R.string.fq_live_enter_source_ranking));
    }

    private List<AnchorEntity> getEmptyAnchorList() {
        List<AnchorEntity> arrayList = new ArrayList();
        BaseUserEntity anchorEntity = new AnchorEntity();
        anchorEntity.nickname = null;
        arrayList.add(anchorEntity);
        return arrayList;
    }
}
