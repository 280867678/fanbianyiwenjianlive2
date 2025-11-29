package com.seven.movie.agent.mvp.ui.fragment;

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
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import butterknife.BindView;
import butterknife.OnClick;
import cn.droidlover.xrichtext.XRichText;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.delayclick.AntiShake;
import com.common.use.util.StringUtils;
import com.jess.arms.di.component.AppComponent;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.seven.movie.agent.R;
import com.seven.movie.agent.di.component.DaggerUniversalPromotionMainComponent;
import com.seven.movie.agent.mvp.adapter.UniversalPromotionNewAdapter;
import com.seven.movie.agent.mvp.adapter.UniversalPromotionNewAdapter$OnClickLisenter;
import com.seven.movie.agent.mvp.contract.UniversalPromotionMainContract$View;
import com.seven.movie.agent.mvp.model.req.MultiTypeData;
import com.seven.movie.agent.mvp.presenter.UniversalPromotionMainPresenter;
import com.seven.movie.agent.mvp.view.GameQRDialog;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.common.utils.ChatUitls;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.widget.AnnouncementNewView;
import com.seven.movie.commonsdk.core.EventBusHub.PLAYER_CONTAINER;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.operation.bean.CUPromote;
import com.seven.movie.commonservice.wallet.bean.PromotionGamep;
import java.util.List;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@Route(path = "/agent/UniversalPromotionMainFragment")
public class UniversalPromotionMainFragment extends HLWBaseFragment<UniversalPromotionMainPresenter> implements UniversalPromotionMainContract$View, UniversalPromotionNewAdapter$OnClickLisenter {
    @BindView(2131427628)
    ImageView ivMoneyTitle;
    @BindView(2131427665)
    ImageView ivWithdraw;
    @BindView(2131427415)
    AnnouncementNewView mAnvText;
    private GameQRDialog mGameQRDialog;
    private Handler mHandler = new Handler();
    private LayoutManager mLayoutManager;
    @BindView(2131427698)
    LinearLayout mLlBottom;
    Runnable mRunnable = new UniversalPromotionMainFragment$2(this);
    private UniversalPromotionNewAdapter mUniversalPromotionNewAdapter;
    @BindView(2131427726)
    LinearLayout nllNodata;
    @BindView(2131427811)
    NestedScrollView nsvScroll;
    @BindView(2131427869)
    RelativeLayout rlBack;
    @BindView(2131427909)
    RecyclerView rvGame;
    @BindView(2131427969)
    SmartRefreshLayout stRefresh;
    @BindView(2131428084)
    TextView tvDayMoney;
    @BindView(2131428200)
    XRichText tvTips;
    @BindView(2131428208)
    TextView tvTotalMoney;
    @BindView(2131428209)
    TextView tvTotalNum;

    protected int providerPageId() {
        return 7;
    }

    public void setData(@Nullable Object obj) {
    }

    public static UniversalPromotionMainFragment newInstance() {
        Fragment universalPromotionMainFragment = new UniversalPromotionMainFragment();
        universalPromotionMainFragment.setArguments(new Bundle());
        return universalPromotionMainFragment;
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerUniversalPromotionMainComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_universal_promotion_main, viewGroup, false);
    }

    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        layoutInflater = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.contentLayout.setBackgroundColor(getResources().getColor(R.color.universal_promotion_bg));
        return layoutInflater;
    }

    public void initWidget() {
        super.initWidget();
        setAgentDoc();
        this.nsvScroll.setNestedScrollingEnabled(false);
        initRecyclerView();
        initBackBtnListener();
    }

    protected void onLeftTitleClick() {
        ((UniversalPromotionMainPresenter) this.mPresenter).onLeftOnClick();
    }

    public void initImmersionBar() {
        super.initImmersionBar();
        this.mImmersionProxy.statusBarWhiteFont();
    }

    public void onPageResume() {
        super.onPageResume();
        initImmersionBar();
    }

    public void initBackBtnListener() {
        this.rlBack.setOnClickListener(new -$$Lambda$UniversalPromotionMainFragment$QQ-z29ZD4N47RtEq5j-0K446-xU(this));
    }

    public /* synthetic */ void lambda$initBackBtnListener$0$UniversalPromotionMainFragment(View view) {
        onLeftTitleClick();
    }

    public void initRecyclerView() {
        this.mLayoutManager = new UniversalPromotionMainFragment$1(this, getActivity());
        this.mUniversalPromotionNewAdapter = new UniversalPromotionNewAdapter(this);
        this.rvGame.setLayoutManager(this.mLayoutManager);
        this.rvGame.setAdapter(this.mUniversalPromotionNewAdapter);
    }

    public void setGameDatas(List<MultiTypeData> list) {
        if (list != null) {
            if (list.size() != 0) {
                this.nllNodata.setVisibility(8);
                this.rvGame.setVisibility(0);
                this.mUniversalPromotionNewAdapter.setNewData(list);
                return;
            }
        }
        this.nllNodata.setVisibility(0);
        this.rvGame.setVisibility(8);
    }

    public void setTotalMoney(String str) {
        this.tvTotalMoney.setText(str);
    }

    public void setDayMoney(String str) {
        this.tvDayMoney.setText(str);
    }

    public void setMarquee(List<String> list) {
        showMarqueeView(true);
        this.mAnvText.addContent(list);
    }

    public void showMarqueeView(boolean z) {
        this.mAnvText.setVisibility(z ? false : true);
    }

    public void setAgentDoc() {
        Object agentDoc = SessionManager.getDefault().getSessionBrand().getAgentDoc();
        if (!TextUtils.isEmpty(agentDoc)) {
            CharSequence charSequence = "";
            Object obj = "<br />";
            String replace = agentDoc.replace(obj, charSequence).replace("<p>", charSequence).replace("</p>", obj);
            if (replace.endsWith(obj)) {
                replace = replace.substring(0, replace.length() - 6);
            }
            this.tvTips.text(StringUtils.emptyString(replace));
        }
    }

    public void showBackBtn(boolean z) {
        this.rlBack.setVisibility(z ? false : true);
    }

    public void onLeftOnclickEvent() {
        EventBus.getDefault().post("", PLAYER_CONTAINER.BACK_ACTIVITY);
    }

    public void setTotalNum(int i) {
        TextView textView = this.tvTotalNum;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(i);
        stringBuilder.append("");
        textView.setText(stringBuilder.toString());
    }

    @OnClick({2131427665, 2131427664, 2131427603, 2131427645})
    public void onClick(View view) {
        view = view.getId();
        if (!AntiShake.check(Integer.valueOf(view))) {
            if (view == R.id.iv_withdraw) {
                if (SessionManager.getDefault().isLogin() != null) {
                    StartActivityUtils.withDraw();
                } else {
                    StartActivityUtils.isLogin();
                }
                new CUPromote(3).record();
            } else {
                String str = "暂无客服，请稍后重试";
                if (view == R.id.iv_wechat) {
                    if (((UniversalPromotionMainPresenter) this.mPresenter).getWeChatAccout() != null) {
                        ChatUitls.setWechat(((UniversalPromotionMainPresenter) this.mPresenter).getWeChatAccout().getCustomerAccount());
                    } else {
                        showMessage(str);
                    }
                    new CUPromote().recordCustom(2);
                } else if (view == R.id.iv_agent_service) {
                    ((UniversalPromotionMainPresenter) this.mPresenter).setDedicatedService();
                    new CUPromote().recordCustom(1);
                } else if (view == R.id.iv_pt) {
                    if (((UniversalPromotionMainPresenter) this.mPresenter).getPtAccount() != null) {
                        ChatUitls.setPotato(((UniversalPromotionMainPresenter) this.mPresenter).getPtAccount().getCustomerAccount());
                    } else {
                        showMessage(str);
                    }
                    new CUPromote().recordCustom(3);
                }
            }
        }
    }

    public void onShareUrl(PromotionGamep promotionGamep) {
        this.mGameQRDialog = new GameQRDialog(getActivity(), promotionGamep);
        this.mGameQRDialog.show();
    }

    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z) {
            ((UniversalPromotionMainPresenter) this.mPresenter).requestPromotionGames(false);
        }
    }

    @Subscriber(tag = "scroll_top_uporomotion")
    public void scrollTop(int i) {
        i = this.nsvScroll;
        if (i != 0) {
            i.smoothScrollTo(0, 0);
        }
    }

    public void killMyself() {
        getActivity().finish();
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.mAnvText.release();
    }

    public void showErrorView() {
        super.showErrorView();
        this.contentLayout.setVisibility(8);
    }

    protected void onLoadRetry() {
        super.onLoadRetry();
        showLoadingView();
        this.mHandler.postDelayed(this.mRunnable, 1000);
    }

    public void onDestroy() {
        super.onDestroy();
        Handler handler = this.mHandler;
        if (handler != null) {
            Runnable runnable = this.mRunnable;
            if (runnable != null) {
                handler.removeCallbacks(runnable);
            }
        }
    }
}
