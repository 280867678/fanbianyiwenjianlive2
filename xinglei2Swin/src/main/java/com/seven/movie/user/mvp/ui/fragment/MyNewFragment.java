package com.seven.movie.user.mvp.ui.fragment;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.DeviceUtils;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.common.utils.ChatUitls;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.entity.MyListBean;
import com.seven.movie.commonres.utils.PullHeadViewHelper;
import com.seven.movie.commonres.utils.data.PromotionConfigHelper;
import com.seven.movie.commonres.widget.HeadView;
import com.seven.movie.commonres.widget.HeadView$OnHeadOnClickListener;
import com.seven.movie.commonres.widget.PersonalNewView;
import com.seven.movie.commonres.widget.PersonalNewView$OnPersonItemListener;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.core.RouterHub.Live;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.cache.SystemConfigMrg;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.lvideo.bean.UpUserStat;
import com.seven.movie.commonservice.pay.bean.rep.AgentConfigp;
import com.seven.movie.user.R;
import com.seven.movie.user.di.component.DaggerMyNewComponent;
import com.seven.movie.user.mvp.contract.MyNewContract$View;
import com.seven.movie.user.mvp.presenter.MyRebuildNewPresenter;
import com.seven.movie.user.widget.MyAdBanner;
import com.seven.movie.user.widget.MyPromotionView;
import com.seven.movie.user.widget.UseSettingView;
import com.seven.movie.user.widget.VideoInfoView;
import com.seven.movie.user.widget.WalletNewView;
import com.seven.movie.user.widget.WalletNewView$OnRechargeListener;
import java.util.List;
import org.simple.eventbus.Subscriber;

@Route(path = "/user/MyNewFragment")
public class MyNewFragment extends HLWBaseFragment<MyRebuildNewPresenter> implements MyNewContract$View, PersonalNewView$OnPersonItemListener, HeadView$OnHeadOnClickListener, WalletNewView$OnRechargeListener {
    HeadView headview;
    private boolean isFirst = true;
    @BindView(2131427748)
    ImageView itvUserMessage;
    @BindView(2131427844)
    ImageView ivRedPoint;
    @BindView(2131427848)
    ImageView ivScan;
    @BindView(2131427877)
    ImageView ivUserChat;
    private Handler mHandler = new Handler();
    MyAdBanner mMyAdBanner;
    @BindView(2131428117)
    MyPromotionView mPromotion;
    UseSettingView mUseSettingView;
    NestedScrollView nsvScroll;
    PersonalNewView pvGame;
    PersonalNewView pvPersonal;
    LinearLayout rlHead;
    @BindView(2131428295)
    RelativeLayout rlSet;
    @BindView(2131428300)
    RelativeLayout rlTitle;
    @BindView(2131428416)
    SmartRefreshLayout stRefresh;
    @BindView(2131428558)
    TextView tvChatRedPoint;
    @BindView(2131428783)
    TextView tvTitle;
    @BindView(2131428891)
    View vLine;
    View view;
    VideoInfoView vivInfo;
    WalletNewView wvPromotion;

    public void initScrollShare() {
    }

    public void setData(@Nullable Object obj) {
    }

    public void setDialogMoney(String str) {
    }

    public void showLine(boolean z) {
    }

    public static MyNewFragment newInstance() {
        Fragment myNewFragment = new MyNewFragment();
        myNewFragment.setArguments(new Bundle());
        return myNewFragment;
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerMyNewComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_my_new, viewGroup, false);
    }

    public void initWidget() {
        super.initWidget();
        initId();
        onClick();
        scrollListener();
        initRefresh();
        initScrollShare();
    }

    public void initId() {
        this.headview = (HeadView) findViewById(R.id.headview);
        this.wvPromotion = (WalletNewView) findViewById(R.id.wv_promotion);
        this.rlHead = (LinearLayout) findViewById(R.id.rl_head);
        this.vivInfo = (VideoInfoView) findViewById(R.id.viv_info);
        this.pvPersonal = (PersonalNewView) findViewById(R.id.pv_personal);
        this.nsvScroll = (NestedScrollView) findViewById(R.id.nsv_scroll);
        this.pvGame = (PersonalNewView) findViewById(R.id.pv_game);
        this.mUseSettingView = (UseSettingView) findViewById(R.id.usv_set);
        this.mMyAdBanner = (MyAdBanner) findViewById(R.id.my_ad_banner);
        this.nsvScroll.setNestedScrollingEnabled(false);
        this.headview.setOnHeadOnClickListener(this);
        this.wvPromotion.setOnRechargeListener(this);
    }

    public void initImmersionBar() {
        super.initImmersionBar();
        this.mImmersionProxy.statusBarWhiteFont();
    }

    public void onPageResume() {
        super.onPageResume();
        initImmersionBar();
        if (!SystemConfigMrg.INSTANCE.isUserDataInit()) {
            return;
        }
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

    public /* synthetic */ void lambda$scrollListener$0$MyNewFragment(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
        ((MyRebuildNewPresenter) this.mPresenter).scroll(nestedScrollView);
    }

    public void scrollListener() {
        this.nsvScroll.setOnScrollChangeListener(new -$$Lambda$MyNewFragment$S8u4FXvl8x3jfMsihTeAiaovjEs(this));
    }

    public void initRefresh() {
        new PullHeadViewHelper().initPullHeadView(this.stRefresh, getActivity(), R.mipmap.my_bg_on);
    }

    public void showTouristLoginHead(SessionUser sessionUser) {
        this.headview.setTouristStatus(sessionUser.getViewElse(), sessionUser.isViewNoLimit());
    }

    public void showTouristVIPLoginHead(SessionUser sessionUser) {
        this.headview.setTouristVIPStatus(sessionUser.getHandleVipExpireTime());
    }

    public void showTouristSVIPLoginHead(SessionUser sessionUser) {
        this.headview.setTouristSVIPStatus(sessionUser.getHandleVipExpireTime());
    }

    public void showTouristSSVIPLoginHead(SessionUser sessionUser) {
        this.headview.setTouristSSVIPStatus(sessionUser.getHandleVipExpireTime());
    }

    public void showNomalLoginHead(SessionUser sessionUser) {
        this.headview.setNormalUserStatus(sessionUser.getNickName(), sessionUser.getViewElse(), sessionUser.isViewNoLimit());
    }

    public void showVipLoginHead(SessionUser sessionUser) {
        this.headview.setVipStatus(sessionUser.getNickName(), sessionUser.getHandleVipExpireTime());
    }

    public void showSVipLoginHead(SessionUser sessionUser) {
        this.headview.setSVipStatus(sessionUser.getNickName(), sessionUser.getHandleVipExpireTime());
    }

    public void showSSVipLoginHead(SessionUser sessionUser) {
        this.headview.setSSVipStatus(sessionUser.getNickName(), sessionUser.getHandleVipExpireTime());
    }

    public void showPromotionHead(SessionUser sessionUser) {
        this.headview.setPromotionStatus(sessionUser.getNickName());
    }

    public void showShutPromotionHead(SessionUser sessionUser) {
        this.headview.setShutPromotionStatus(sessionUser.getNickName());
    }

    public void checkVideo(SessionUser sessionUser) {
        this.mUseSettingView.setUserInfo(sessionUser);
    }

    public void setMoney(double d) {
        this.wvPromotion.setBalance(d);
    }

    public void showAdView(boolean z) {
        this.mMyAdBanner.setVisibility(z ? false : true);
    }

    public void showMessageRed(boolean z) {
        this.ivRedPoint.setVisibility(z ? false : true);
    }

    public void showLauncherPasswordRed(boolean z) {
        this.mUseSettingView.showSetRed(z);
    }

    public void setAdData(List<PBootADs> list) {
        this.mMyAdBanner.initBanner(list);
    }

    public void onDriver() {
        ChatUitls.setShowDialog(SessionManager.getDefault().getSessionUser().getCreatePotatoUrl());
    }

    public void onLive() {
        if (StartActivityUtils.isLogin()) {
            try {
                Utils.navigation(AppManager.getAppManager().getTopActivity(), Live.MY_LIVE);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void onLouFeng() {
        ((MyRebuildNewPresenter) this.mPresenter).startActivityLouFeng();
    }

    public void onMakeMoney() {
        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.USER_MAKE_MONEY);
    }

    public void onIdentifyCard() {
        ((MyRebuildNewPresenter) this.mPresenter).showIdentifyCardDialog();
    }

    public void onGame() {
        StartActivityUtils.gameCenter();
    }

    public void onPromotion() {
        StartActivityUtils.universalPromotion();
    }

    public void onProxy() {
        StartActivityUtils.wallet();
    }

    public void onClick() {
        this.itvUserMessage.setOnClickListener(new MyNewFragment$1(this));
        this.ivUserChat.setOnClickListener(new MyNewFragment$2(this));
        this.ivScan.setOnClickListener(new MyNewFragment$3(this));
        this.mUseSettingView.setOnIdentifyClick(new -$$Lambda$MyNewFragment$d1j1kkd_JUqvmHkvCuItvMpdqmE(this));
        this.mPromotion.setOnClickListener(new MyNewFragment$4(this));
    }

    public /* synthetic */ void lambda$onClick$1$MyNewFragment(View view) {
        ((MyRebuildNewPresenter) this.mPresenter).showIdentifyCardDialog();
    }

    public void onHeadClickListener() {
        StartActivityUtils.avatar();
    }

    public void onLoginClickListener() {
        StartActivityUtils.login();
    }

    public void onResume() {
        super.onResume();
    }

    public void setHeadBackgroundColor(int i) {
        this.rlSet.setBackgroundColor(ContextCompat.getColor(getActivity(), i));
    }

    public void setHeadAlpha(float f) {
        this.rlSet.setAlpha(f);
    }

    public void setData(List<MyListBean> list) {
        this.pvPersonal.setData(list);
        this.pvPersonal.setListener(this);
    }

    public void setStatusBar() {
        ImmersionBar.with(AppManager.getAppManager().getTopActivity()).statusBarDarkFont(false, 0.2f).init();
    }

    public void setAvatarUrl(SessionUser sessionUser) {
        this.headview.setHeadUrl(sessionUser);
        this.vivInfo.setUserInfo(sessionUser);
        this.wvPromotion.initSharePromotion(sessionUser);
    }

    public void showTitle(boolean z) {
        if (!(this.tvTitle.getVisibility() == 0 && z)) {
            int i = 8;
            if (this.tvTitle.getVisibility() != 8 || z) {
                setHeadBackgroundColor(z ? R.color.black : R.color.transparent);
                TextView textView = this.tvTitle;
                if (z) {
                    i = 0;
                }
                textView.setVisibility(i);
            }
        }
    }

    public void showPersonalView(boolean z) {
        this.pvPersonal.setVisibility(z ? false : true);
    }

    public void showGameView(boolean z) {
        this.pvGame.setVisibility(z ? false : true);
    }

    public void showYellowStateSettingView(boolean z) {
        this.mUseSettingView.showYellowState(z);
        this.vivInfo.showYellowState(z);
        this.rlHead.setLayoutParams(new LayoutParams(-1, (int) DeviceUtils.dpToPixel(getActivity(), z ? true : true)));
    }

    public void showYellowStateBg(int i) {
        this.rlHead.setBackgroundResource(i);
    }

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

    public UseSettingView getSettingView() {
        return this.mUseSettingView;
    }

    public NestedScrollView getNestedScrollView() {
        return this.nsvScroll;
    }

    public ImageView getMessageView() {
        return this.ivUserChat;
    }

    public void showChatRed(int i) {
        this.tvChatRedPoint.setVisibility(i == 0 ? 8 : 0);
        if (i > 0 && i <= 99) {
            TextView textView = this.tvChatRedPoint;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(i);
            stringBuilder.append("");
            textView.setText(stringBuilder.toString());
        } else if (i > 99) {
            this.tvChatRedPoint.setText("99+");
        }
    }

    public void showFeedBackRed(int i) {
        this.mUseSettingView.setTvFeedBackRedPoint(i);
    }

    public void setGameData(List<MyListBean> list) {
        this.pvGame.setTvTitle("推荐功能");
        this.pvGame.setData(list);
        this.pvGame.setListener(this);
    }

    public void setUpUserInfo(UpUserStat upUserStat) {
        this.vivInfo.setVideoInfo(upUserStat);
    }

    public void onCache() {
        StartActivityUtils.cache();
    }

    public void onRecordHistory() {
        StartActivityUtils.historyRecord();
    }

    public void onLike() {
        StartActivityUtils.collect();
    }

    public void onBuy() {
        StartActivityUtils.myBuyVideo();
    }

    public void onWorks() {
        StartActivityUtils.uploadList(1, 0);
    }

    public void onApplyMovie() {
        StartActivityUtils.startMyApplyMovie();
    }

    public void onCreator() {
        StartActivityUtils.creator();
    }

    @Subscriber(tag = "scroll_top_my")
    public void scrollTop(int i) {
        i = this.nsvScroll;
        if (i != 0) {
            i.smoothScrollTo(0, 0);
        }
    }

    @Subscriber(tag = "refresh_userInfo_ui")
    public void refreshUserInfoUi(String str) {
        ((MyRebuildNewPresenter) this.mPresenter).refreshLocalUserInfo();
    }

    public void onWallet() {
        StartActivityUtils.promotionWalletBuy();
    }

    public void onWithdraw() {
        StartActivityUtils.withDraw();
    }

    public void onVip() {
        StartActivityUtils.promotionVIPBuy();
    }

    public void onQuota() {
        StartActivityUtils.quotaConversion();
    }

    public void showErrorView() {
        super.showErrorView();
        this.stRefresh.setVisibility(8);
        this.rlTitle.setVisibility(8);
    }

    public void showData() {
        this.stRefresh.setVisibility(0);
        this.rlTitle.setVisibility(0);
    }

    protected void onLoadRetry() {
        super.onLoadRetry();
        showLoadingView();
        ((MyRebuildNewPresenter) this.mPresenter).getUserInfo(getArguments());
    }

    public void onDestroy() {
        super.onDestroy();
    }
}
