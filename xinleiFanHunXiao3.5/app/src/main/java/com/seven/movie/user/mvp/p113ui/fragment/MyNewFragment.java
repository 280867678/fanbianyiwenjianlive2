package com.seven.movie.user.mvp.p113ui.fragment;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.widget.NestedScrollView;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.ToastUtils;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.integration.AppManager;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.jess.arms.utils.PermissionUtil;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.common.live.StartupLive;
import com.seven.movie.common.utils.ChatUitls;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.entity.MyListBean;
import com.seven.movie.commonres.utils.PullHeadViewHelper;
import com.seven.movie.commonres.utils.data.PromotionConfigHelper;
import com.seven.movie.commonres.widget.HeadView;
import com.seven.movie.commonres.widget.PersonalNewView;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.cache.SystemConfigMrg;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.lvideo.bean.UpUserStat;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.pay.bean.rep.AgentConfigp;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.contract.MyNewContract;
import com.seven.movie.user.mvp.presenter.MyRebuildNewPresenter;
import com.seven.movie.user.p112di.component.DaggerMyNewComponent;
import com.seven.movie.user.widget.MyAdBanner;
import com.seven.movie.user.widget.MyPromotionView;
import com.seven.movie.user.widget.UseSettingView;
import com.seven.movie.user.widget.VideoInfoView;
import com.seven.movie.user.widget.WalletNewView;
import java.util.List;
import org.simple.eventbus.Subscriber;

@Route(path = RouterHub.USER_MY_FRAGMENT)
/* renamed from: com.seven.movie.user.mvp.ui.fragment.MyNewFragment */
/* loaded from: classes.dex */
public class MyNewFragment extends HLWBaseFragment<MyRebuildNewPresenter> implements MyNewContract.View, PersonalNewView.OnPersonItemListener, HeadView.OnHeadOnClickListener, WalletNewView.OnRechargeListener {
    HeadView headview;
    @BindView(2131427748)
    ImageView itvUserMessage;
    @BindView(2131427847)
    ImageView ivRedPoint;
    @BindView(2131427851)
    ImageView ivScan;
    @BindView(2131427881)
    ImageView ivUserChat;
    MyAdBanner mMyAdBanner;
    @BindView(2131428121)
    MyPromotionView mPromotion;
    UseSettingView mUseSettingView;
    NestedScrollView nsvScroll;
    PersonalNewView pvGame;
    PersonalNewView pvPersonal;
    LinearLayout rlHead;
    @BindView(2131428299)
    RelativeLayout rlSet;
    @BindView(2131428304)
    RelativeLayout rlTitle;
    @BindView(2131428421)
    SmartRefreshLayout stRefresh;
    @BindView(2131428563)
    TextView tvChatRedPoint;
    @BindView(2131428789)
    TextView tvTitle;
    @BindView(2131428898)
    View vLine;
    View view;
    VideoInfoView vivInfo;
    WalletNewView wvPromotion;
    private boolean isFirst = true;
    private Handler mHandler = new Handler();

    public void initScrollShare() {
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    @Override // com.seven.movie.user.mvp.model.IMyView
    public void setDialogMoney(String str) {
    }

    @Override // com.seven.movie.user.mvp.contract.MyNewContract.View
    public void showLine(boolean z) {
    }

    public static MyNewFragment newInstance() {
        MyNewFragment myNewFragment = new MyNewFragment();
        myNewFragment.setArguments(new Bundle());
        return myNewFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerMyNewComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C5753R.C5760layout.fragment_my_new, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        initId();
        onClick();
        scrollListener();
        initRefresh();
        initScrollShare();
    }

    public void initId() {
        this.headview = (HeadView) findViewById(C5753R.C5758id.headview);
        this.wvPromotion = (WalletNewView) findViewById(C5753R.C5758id.wv_promotion);
        this.rlHead = (LinearLayout) findViewById(C5753R.C5758id.rl_head);
        this.vivInfo = (VideoInfoView) findViewById(C5753R.C5758id.viv_info);
        this.pvPersonal = (PersonalNewView) findViewById(C5753R.C5758id.pv_personal);
        this.nsvScroll = (NestedScrollView) findViewById(C5753R.C5758id.nsv_scroll);
        this.pvGame = (PersonalNewView) findViewById(C5753R.C5758id.pv_game);
        this.mUseSettingView = (UseSettingView) findViewById(C5753R.C5758id.usv_set);
        this.mMyAdBanner = (MyAdBanner) findViewById(C5753R.C5758id.my_ad_banner);
        this.nsvScroll.setNestedScrollingEnabled(false);
        this.headview.setOnHeadOnClickListener(this);
        this.wvPromotion.setOnRechargeListener(this);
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
        if (SystemConfigMrg.INSTANCE.isUserDataInit()) {
            if (this.isFirst) {
                this.isFirst = false;
                return;
            }
            ((MyRebuildNewPresenter) this.mPresenter).refreshGameListLiveData();
            ((MyRebuildNewPresenter) this.mPresenter).refreshRed();
            if (((MyRebuildNewPresenter) this.mPresenter).getUserLoginRegister()) {
                ((MyRebuildNewPresenter) this.mPresenter).setUserLoginRegister(false);
            }
        }
    }

    public /* synthetic */ void lambda$scrollListener$0$MyNewFragment(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
        ((MyRebuildNewPresenter) this.mPresenter).scroll(nestedScrollView);
    }

    public void scrollListener() {
        this.nsvScroll.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: com.seven.movie.user.mvp.ui.fragment.-$$Lambda$MyNewFragment$S8u4FXvl8x3jfMsihTeAiaovjEs
            @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
            public final void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
                MyNewFragment.this.lambda$scrollListener$0$MyNewFragment(nestedScrollView, i, i2, i3, i4);
            }
        });
    }

    public void initRefresh() {
        new PullHeadViewHelper().initPullHeadView(this.stRefresh, getActivity(), C5753R.mipmap.my_bg_on);
    }

    @Override // com.seven.movie.user.mvp.model.IMyView
    public void showTouristLoginHead(SessionUser sessionUser) {
        this.headview.setTouristStatus(sessionUser.getViewElse(), sessionUser.isViewNoLimit());
    }

    @Override // com.seven.movie.user.mvp.model.IMyView
    public void showTouristVIPLoginHead(SessionUser sessionUser) {
        this.headview.setTouristVIPStatus(sessionUser.getHandleVipExpireTime());
    }

    @Override // com.seven.movie.user.mvp.model.IMyView
    public void showTouristSVIPLoginHead(SessionUser sessionUser) {
        this.headview.setTouristSVIPStatus(sessionUser.getHandleVipExpireTime());
    }

    @Override // com.seven.movie.user.mvp.model.IMyView
    public void showTouristSSVIPLoginHead(SessionUser sessionUser) {
        this.headview.setTouristSSVIPStatus(sessionUser.getHandleVipExpireTime());
    }

    @Override // com.seven.movie.user.mvp.model.IMyView
    public void showNomalLoginHead(SessionUser sessionUser) {
        this.headview.setNormalUserStatus(sessionUser.getNickName(), sessionUser.getViewElse(), sessionUser.isViewNoLimit());
    }

    @Override // com.seven.movie.user.mvp.model.IMyView
    public void showVipLoginHead(SessionUser sessionUser) {
        this.headview.setVipStatus(sessionUser.getNickName(), sessionUser.getHandleVipExpireTime());
    }

    @Override // com.seven.movie.user.mvp.model.IMyView
    public void showSVipLoginHead(SessionUser sessionUser) {
        this.headview.setSVipStatus(sessionUser.getNickName(), sessionUser.getHandleVipExpireTime());
    }

    @Override // com.seven.movie.user.mvp.model.IMyView
    public void showSSVipLoginHead(SessionUser sessionUser) {
        this.headview.setSSVipStatus(sessionUser.getNickName(), sessionUser.getHandleVipExpireTime());
    }

    @Override // com.seven.movie.user.mvp.model.IMyView
    public void showPromotionHead(SessionUser sessionUser) {
        this.headview.setPromotionStatus(sessionUser.getNickName());
    }

    @Override // com.seven.movie.user.mvp.model.IMyView
    public void showShutPromotionHead(SessionUser sessionUser) {
        this.headview.setShutPromotionStatus(sessionUser.getNickName());
    }

    @Override // com.seven.movie.user.mvp.model.IMyView
    public void checkVideo(SessionUser sessionUser) {
        this.mUseSettingView.setUserInfo(sessionUser);
    }

    @Override // com.seven.movie.user.mvp.model.IMyView
    public void setMoney(double d) {
        this.wvPromotion.setBalance(d);
    }

    @Override // com.seven.movie.user.mvp.model.IMyView
    public void showAdView(boolean z) {
        this.mMyAdBanner.setVisibility(z ? 0 : 8);
    }

    @Override // com.seven.movie.user.mvp.model.IMyView
    public void showMessageRed(boolean z) {
        this.ivRedPoint.setVisibility(z ? 0 : 8);
    }

    @Override // com.seven.movie.user.mvp.model.IMyView
    public void showLauncherPasswordRed(boolean z) {
        this.mUseSettingView.showSetRed(z);
    }

    @Override // com.seven.movie.user.mvp.model.IMyView
    public void setAdData(List<PBootADs> list) {
        this.mMyAdBanner.initBanner(list);
    }

    @Override // com.seven.movie.commonres.widget.PersonalNewView.OnPersonItemListener
    public void onDriver() {
        ChatUitls.setShowDialog(SessionManager.getDefault().getSessionUser().getCreatePotatoUrl());
    }

    @Override // com.seven.movie.commonres.widget.PersonalNewView.OnPersonItemListener
    public void onLive() {
        if (StartActivityUtils.isLogin()) {
            try {
                if (StartupLive.INSTANCE.isStartupLive()) {
                    Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.Live.MY_LIVE);
                } else {
                    ToastUtils.showShort("正在努力启动直播中...");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.seven.movie.commonres.widget.PersonalNewView.OnPersonItemListener
    public void onLouFeng() {
        ((MyRebuildNewPresenter) this.mPresenter).payPwLoufeng();
    }

    @Override // com.seven.movie.commonres.widget.PersonalNewView.OnPersonItemListener
    public void onMakeMoney() {
        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.USER_MAKE_MONEY);
    }

    @Override // com.seven.movie.commonres.widget.PersonalNewView.OnPersonItemListener
    public void onIdentifyCard() {
        ((MyRebuildNewPresenter) this.mPresenter).showIdentifyCardDialog();
    }

    @Override // com.seven.movie.commonres.widget.PersonalNewView.OnPersonItemListener
    public void onGame() {
        StartActivityUtils.gameCenter();
    }

    @Override // com.seven.movie.commonres.widget.PersonalNewView.OnPersonItemListener
    public void onPromotion() {
        StartActivityUtils.universalPromotion();
    }

    @Override // com.seven.movie.commonres.widget.PersonalNewView.OnPersonItemListener
    public void onProxy() {
        StartActivityUtils.wallet();
    }

    public void onClick() {
        this.itvUserMessage.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.user.mvp.ui.fragment.MyNewFragment.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                StartActivityUtils.message();
            }
        });
        this.ivUserChat.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.user.mvp.ui.fragment.MyNewFragment.2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                StartActivityUtils.startChatList();
            }
        });
        this.ivScan.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.user.mvp.ui.fragment.MyNewFragment.3
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.USER_SCAN_LOGIN, new Bundle(), PermissionUtil.CAMERA);
            }
        });
        this.mUseSettingView.setOnIdentifyClick(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.fragment.-$$Lambda$MyNewFragment$d1j1kkd_JUqvmHkvCuItvMpdqmE
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyNewFragment.this.lambda$onClick$1$MyNewFragment(view);
            }
        });
        this.mPromotion.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.user.mvp.ui.fragment.MyNewFragment.4
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                StartActivityUtils.startAgentMakeMoney();
            }
        });
    }

    public /* synthetic */ void lambda$onClick$1$MyNewFragment(View view) {
        ((MyRebuildNewPresenter) this.mPresenter).showIdentifyCardDialog();
    }

    @Override // com.seven.movie.commonres.widget.HeadView.OnHeadOnClickListener
    public void onHeadClickListener() {
        StartActivityUtils.avatar();
    }

    @Override // com.seven.movie.commonres.widget.HeadView.OnHeadOnClickListener
    public void onLoginClickListener() {
        StartActivityUtils.login();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // com.seven.movie.user.mvp.contract.MyNewContract.View
    public void setHeadBackgroundColor(int i) {
        this.rlSet.setBackgroundColor(ContextCompat.getColor(getActivity(), i));
    }

    @Override // com.seven.movie.user.mvp.contract.MyNewContract.View
    public void setHeadAlpha(float f) {
        this.rlSet.setAlpha(f);
    }

    @Override // com.seven.movie.user.mvp.contract.MyNewContract.View
    public void setData(List<MyListBean> list) {
        this.pvPersonal.setData(list);
        this.pvPersonal.setListener(this);
    }

    @Override // com.seven.movie.user.mvp.contract.MyNewContract.View
    public void setStatusBar() {
        ImmersionBar.with(AppManager.getAppManager().getTopActivity()).statusBarDarkFont(false, 0.2f).init();
    }

    @Override // com.seven.movie.user.mvp.contract.MyNewContract.View
    public void setAvatarUrl(SessionUser sessionUser) {
        this.headview.setHeadUrl(sessionUser);
        this.vivInfo.setUserInfo(sessionUser);
        this.wvPromotion.initSharePromotion(sessionUser);
    }

    @Override // com.seven.movie.user.mvp.contract.MyNewContract.View
    public void showTitle(boolean z) {
        if (this.tvTitle.getVisibility() != 0 || !z) {
            int i = 8;
            if (this.tvTitle.getVisibility() != 8 || z) {
                setHeadBackgroundColor(z ? C5753R.C5756color.black : C5753R.C5756color.transparent);
                TextView textView = this.tvTitle;
                if (z) {
                    i = 0;
                }
                textView.setVisibility(i);
            }
        }
    }

    @Override // com.seven.movie.user.mvp.contract.MyNewContract.View
    public void showPersonalView(boolean z) {
        this.pvPersonal.setVisibility(z ? 0 : 8);
    }

    @Override // com.seven.movie.user.mvp.contract.MyNewContract.View
    public void showGameView(boolean z) {
        this.pvGame.setVisibility(z ? 0 : 8);
    }

    @Override // com.seven.movie.user.mvp.contract.MyNewContract.View
    public void showYellowStateSettingView(boolean z) {
        this.mUseSettingView.showYellowState(z);
        this.vivInfo.showYellowState(z);
        this.rlHead.setLayoutParams(new LinearLayout.LayoutParams(-1, (int) DeviceUtils.dpToPixel(getActivity(), z ? 208.0f : 166.0f)));
    }

    @Override // com.seven.movie.user.mvp.contract.MyNewContract.View
    public void showYellowStateBg(int i) {
        this.rlHead.setBackgroundResource(i);
    }

    @Override // com.seven.movie.user.mvp.contract.MyNewContract.View
    public void showPromotionIncome() {
        SessionManager.getDefault().getSessionUser();
        AgentConfigp promotionConfig = PromotionConfigHelper.INSTANCE.getPromotionConfig();
        if (promotionConfig.getOpenAgent()) {
            this.mPromotion.setVisibility(0);
        } else {
            this.mPromotion.setVisibility(8);
        }
        this.mPromotion.setValue(promotionConfig.getMaxRate());
    }

    @Override // com.seven.movie.user.mvp.contract.MyNewContract.View
    public UseSettingView getSettingView() {
        return this.mUseSettingView;
    }

    @Override // com.seven.movie.user.mvp.contract.MyNewContract.View
    public NestedScrollView getNestedScrollView() {
        return this.nsvScroll;
    }

    @Override // com.seven.movie.user.mvp.contract.MyNewContract.View
    public ImageView getMessageView() {
        return this.ivUserChat;
    }

    @Override // com.seven.movie.user.mvp.contract.MyNewContract.View
    public void showChatRed(int i) {
        this.tvChatRedPoint.setVisibility(i == 0 ? 8 : 0);
        if (i > 0 && i <= 99) {
            TextView textView = this.tvChatRedPoint;
            textView.setText(i + "");
        } else if (i > 99) {
            this.tvChatRedPoint.setText("99+");
        }
    }

    @Override // com.seven.movie.user.mvp.contract.MyNewContract.View
    public void showFeedBackRed(int i) {
        this.mUseSettingView.setTvFeedBackRedPoint(i);
    }

    @Override // com.seven.movie.user.mvp.contract.MyNewContract.View
    public void setGameData(List<MyListBean> list) {
        this.pvGame.setTvTitle("推荐功能");
        this.pvGame.setData(list);
        this.pvGame.setListener(this);
    }

    @Override // com.seven.movie.user.mvp.contract.MyNewContract.View
    public void setUpUserInfo(UpUserStat upUserStat) {
        this.vivInfo.setVideoInfo(upUserStat);
    }

    @Override // com.seven.movie.commonres.widget.PersonalNewView.OnPersonItemListener
    public void onCache() {
        StartActivityUtils.cache();
    }

    @Override // com.seven.movie.commonres.widget.PersonalNewView.OnPersonItemListener
    public void onRecordHistory() {
        StartActivityUtils.historyRecord();
    }

    @Override // com.seven.movie.commonres.widget.PersonalNewView.OnPersonItemListener
    public void onLike() {
        StartActivityUtils.collect();
    }

    @Override // com.seven.movie.commonres.widget.PersonalNewView.OnPersonItemListener
    public void onBuy() {
        StartActivityUtils.myBuyVideo();
    }

    @Override // com.seven.movie.commonres.widget.PersonalNewView.OnPersonItemListener
    public void onWorks() {
        StartActivityUtils.uploadList(1, 0);
    }

    @Override // com.seven.movie.commonres.widget.PersonalNewView.OnPersonItemListener
    public void onApplyMovie() {
        StartActivityUtils.startMyApplyMovie();
    }

    @Override // com.seven.movie.commonres.widget.PersonalNewView.OnPersonItemListener
    public void onCreator() {
        StartActivityUtils.creator();
    }

    @Subscriber(tag = EventBusHub.MAIN.SCROLL_TOP_MY)
    public void scrollTop(int i) {
        NestedScrollView nestedScrollView = this.nsvScroll;
        if (nestedScrollView != null) {
            nestedScrollView.smoothScrollTo(0, 0);
        }
    }

    @Subscriber(tag = EventBusHub.REFRESH_USERINFO_UI)
    public void refreshUserInfoUi(String str) {
        ((MyRebuildNewPresenter) this.mPresenter).refreshLocalUserInfo();
    }

    @Override // com.seven.movie.user.widget.WalletNewView.OnRechargeListener
    public void onWallet() {
        StartActivityUtils.promotionWalletBuy();
    }

    @Override // com.seven.movie.user.widget.WalletNewView.OnRechargeListener
    public void onWithdraw() {
        StartActivityUtils.withDraw();
    }

    @Override // com.seven.movie.user.widget.WalletNewView.OnRechargeListener
    public void onVip() {
        StartActivityUtils.promotionVIPBuy();
    }

    @Override // com.seven.movie.user.widget.WalletNewView.OnRechargeListener
    public void onQuota() {
        StartActivityUtils.quotaConversion();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void showErrorView() {
        super.showErrorView();
        this.stRefresh.setVisibility(8);
        this.rlTitle.setVisibility(8);
    }

    @Override // com.seven.movie.user.mvp.contract.MyNewContract.View
    public void showData() {
        this.stRefresh.setVisibility(0);
        this.rlTitle.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void onLoadRetry() {
        super.onLoadRetry();
        showLoadingView();
        ((MyRebuildNewPresenter) this.mPresenter).getUserInfo(getArguments());
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }
}
