package com.seven.movie.agent.mvp.p063ui.fragment;

import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import cn.droidlover.xrichtext.XRichText;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.delayclick.AntiShake;
import com.common.use.util.StringUtils;
import com.jess.arms.base.BaseFragment;
import com.jess.arms.p047di.component.AppComponent;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.seven.movie.agent.C3715R;
import com.seven.movie.agent.mvp.adapter.UniversalPromotionNewAdapter;
import com.seven.movie.agent.mvp.contract.UniversalPromotionMainContract;
import com.seven.movie.agent.mvp.model.req.MultiTypeData;
import com.seven.movie.agent.mvp.presenter.UniversalPromotionMainPresenter;
import com.seven.movie.agent.mvp.view.GameQRDialog;
import com.seven.movie.agent.p062di.component.DaggerUniversalPromotionMainComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.common.utils.ChatUitls;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.widget.AnnouncementNewView;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.operation.bean.CUPromote;
import com.seven.movie.commonservice.wallet.bean.PromotionGamep;
import java.util.List;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@Route(path = RouterHub.AGENT_UNIVERSAL_PROMOTION_MAIN)
/* renamed from: com.seven.movie.agent.mvp.ui.fragment.UniversalPromotionMainFragment */
/* loaded from: classes.dex */
public class UniversalPromotionMainFragment extends HLWBaseFragment<UniversalPromotionMainPresenter> implements UniversalPromotionMainContract.View, UniversalPromotionNewAdapter.OnClickLisenter {
    @BindView(2131427629)
    ImageView ivMoneyTitle;
    @BindView(2131427669)
    ImageView ivWithdraw;
    @BindView(2131427415)
    AnnouncementNewView mAnvText;
    private GameQRDialog mGameQRDialog;
    private RecyclerView.LayoutManager mLayoutManager;
    @BindView(2131427702)
    LinearLayout mLlBottom;
    private UniversalPromotionNewAdapter mUniversalPromotionNewAdapter;
    @BindView(2131427730)
    LinearLayout nllNodata;
    @BindView(2131427815)
    NestedScrollView nsvScroll;
    @BindView(2131427873)
    RelativeLayout rlBack;
    @BindView(2131427914)
    RecyclerView rvGame;
    @BindView(2131427974)
    SmartRefreshLayout stRefresh;
    @BindView(2131428089)
    TextView tvDayMoney;
    @BindView(2131428205)
    XRichText tvTips;
    @BindView(2131428213)
    TextView tvTotalMoney;
    @BindView(2131428214)
    TextView tvTotalNum;
    private Handler mHandler = new Handler();
    Runnable mRunnable = new Runnable() { // from class: com.seven.movie.agent.mvp.ui.fragment.UniversalPromotionMainFragment.2
        @Override // java.lang.Runnable
        public void run() {
            ((HLWBaseFragment) UniversalPromotionMainFragment.this).contentLayout.setVisibility(0);
            ((UniversalPromotionMainPresenter) ((BaseFragment) UniversalPromotionMainFragment.this).mPresenter).init(UniversalPromotionMainFragment.this.getArguments());
        }
    };

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public int providerPageId() {
        return 7;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    public static UniversalPromotionMainFragment newInstance() {
        UniversalPromotionMainFragment universalPromotionMainFragment = new UniversalPromotionMainFragment();
        universalPromotionMainFragment.setArguments(new Bundle());
        return universalPromotionMainFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerUniversalPromotionMainComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C3715R.C3722layout.fragment_universal_promotion_main, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.contentLayout.setBackgroundColor(getResources().getColor(C3715R.C3718color.universal_promotion_bg));
        return onCreateView;
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        setAgentDoc();
        this.nsvScroll.setNestedScrollingEnabled(false);
        initRecyclerView();
        initBackBtnListener();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void onLeftTitleClick() {
        ((UniversalPromotionMainPresenter) this.mPresenter).onLeftOnClick();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.seven.movie.common.base.ImmersionOwner
    public void initImmersionBar() {
        super.initImmersionBar();
        this.mImmersionProxy.statusBarWhiteFont();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.seven.movie.common.base.ImmersionOwner
    public void onPageResume() {
        super.onPageResume();
        initImmersionBar();
    }

    public void initBackBtnListener() {
        this.rlBack.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.agent.mvp.ui.fragment.-$$Lambda$UniversalPromotionMainFragment$QQ-z29ZD4N47RtEq5j-0K446-xU
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UniversalPromotionMainFragment.this.lambda$initBackBtnListener$0$UniversalPromotionMainFragment(view);
            }
        });
    }

    public /* synthetic */ void lambda$initBackBtnListener$0$UniversalPromotionMainFragment(View view) {
        onLeftTitleClick();
    }

    public void initRecyclerView() {
        this.mLayoutManager = new LinearLayoutManager(getActivity()) { // from class: com.seven.movie.agent.mvp.ui.fragment.UniversalPromotionMainFragment.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollHorizontally() {
                return false;
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        };
        this.mUniversalPromotionNewAdapter = new UniversalPromotionNewAdapter(this);
        this.rvGame.setLayoutManager(this.mLayoutManager);
        this.rvGame.setAdapter(this.mUniversalPromotionNewAdapter);
    }

    @Override // com.seven.movie.agent.mvp.contract.UniversalPromotionMainContract.View
    public void setGameDatas(List<MultiTypeData> list) {
        if (list == null || list.size() == 0) {
            this.nllNodata.setVisibility(0);
            this.rvGame.setVisibility(8);
            return;
        }
        this.nllNodata.setVisibility(8);
        this.rvGame.setVisibility(0);
        this.mUniversalPromotionNewAdapter.setNewData(list);
    }

    @Override // com.seven.movie.agent.mvp.contract.UniversalPromotionMainContract.View
    public void setTotalMoney(String str) {
        this.tvTotalMoney.setText(str);
    }

    @Override // com.seven.movie.agent.mvp.contract.UniversalPromotionMainContract.View
    public void setDayMoney(String str) {
        this.tvDayMoney.setText(str);
    }

    @Override // com.seven.movie.agent.mvp.contract.UniversalPromotionMainContract.View
    public void setMarquee(List<String> list) {
        showMarqueeView(true);
        this.mAnvText.addContent(list);
    }

    @Override // com.seven.movie.agent.mvp.contract.UniversalPromotionMainContract.View
    public void showMarqueeView(boolean z) {
        this.mAnvText.setVisibility(z ? 0 : 8);
    }

    @Override // com.seven.movie.agent.mvp.contract.UniversalPromotionMainContract.View
    public void setAgentDoc() {
        String agentDoc = SessionManager.getDefault().getSessionBrand().getAgentDoc();
        if (!TextUtils.isEmpty(agentDoc)) {
            String replace = agentDoc.replace("<br />", "").replace("<p>", "").replace("</p>", "<br />");
            if (replace.endsWith("<br />")) {
                replace = replace.substring(0, replace.length() - 6);
            }
            this.tvTips.text(StringUtils.emptyString(replace));
        }
    }

    @Override // com.seven.movie.agent.mvp.contract.UniversalPromotionMainContract.View
    public void showBackBtn(boolean z) {
        this.rlBack.setVisibility(z ? 0 : 8);
    }

    @Override // com.seven.movie.agent.mvp.contract.UniversalPromotionMainContract.View
    public void onLeftOnclickEvent() {
        EventBus.getDefault().post("", EventBusHub.PLAYER_CONTAINER.BACK_ACTIVITY);
    }

    @Override // com.seven.movie.agent.mvp.contract.UniversalPromotionMainContract.View
    public void setTotalNum(int i) {
        TextView textView = this.tvTotalNum;
        textView.setText(i + "");
    }

    @OnClick({2131427669, 2131427668, 2131427603, 2131427648})
    public void onClick(View view) {
        int id = view.getId();
        if (!AntiShake.check(Integer.valueOf(id))) {
            if (id == C3715R.C3720id.iv_withdraw) {
                if (SessionManager.getDefault().isLogin()) {
                    StartActivityUtils.withDraw();
                } else {
                    StartActivityUtils.isLogin();
                }
                new CUPromote(3).record();
            } else if (id == C3715R.C3720id.iv_wechat) {
                if (((UniversalPromotionMainPresenter) this.mPresenter).getWeChatAccout() != null) {
                    ChatUitls.setWechat(((UniversalPromotionMainPresenter) this.mPresenter).getWeChatAccout().getCustomerAccount());
                } else {
                    showMessage("暂无客服，请稍后重试");
                }
                new CUPromote().recordCustom(2);
            } else if (id == C3715R.C3720id.iv_agent_service) {
                ((UniversalPromotionMainPresenter) this.mPresenter).setDedicatedService();
                new CUPromote().recordCustom(1);
            } else if (id == C3715R.C3720id.iv_pt) {
                if (((UniversalPromotionMainPresenter) this.mPresenter).getPtAccount() != null) {
                    ChatUitls.setPotato(((UniversalPromotionMainPresenter) this.mPresenter).getPtAccount().getCustomerAccount());
                } else {
                    showMessage("暂无客服，请稍后重试");
                }
                new CUPromote().recordCustom(3);
            }
        }
    }

    @Override // com.seven.movie.agent.mvp.adapter.UniversalPromotionNewAdapter.OnClickLisenter
    public void onShareUrl(PromotionGamep promotionGamep) {
        this.mGameQRDialog = new GameQRDialog(getActivity(), promotionGamep);
        this.mGameQRDialog.show();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z) {
            ((UniversalPromotionMainPresenter) this.mPresenter).requestPromotionGames(false);
        }
    }

    @Subscriber(tag = EventBusHub.MAIN.SCROLL_TOP_UPOROMOTION)
    public void scrollTop(int i) {
        NestedScrollView nestedScrollView = this.nsvScroll;
        if (nestedScrollView != null) {
            nestedScrollView.smoothScrollTo(0, 0);
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void killMyself() {
        getActivity().finish();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.mAnvText.release();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void showErrorView() {
        super.showErrorView();
        this.contentLayout.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void onLoadRetry() {
        super.onLoadRetry();
        showLoadingView();
        this.mHandler.postDelayed(this.mRunnable, 1000L);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        Runnable runnable;
        super.onDestroy();
        Handler handler = this.mHandler;
        if (handler != null && (runnable = this.mRunnable) != null) {
            handler.removeCallbacks(runnable);
        }
    }
}
