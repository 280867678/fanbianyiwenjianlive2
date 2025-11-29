package com.seven.movie.agent.mvp.presenter;

import android.os.Bundle;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.agent.mvp.contract.UniversalPromotionMainContract;
import com.seven.movie.agent.mvp.model.req.MultiTypeData;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.user.bean.WalletBalancep;
import com.seven.movie.commonservice.user.service.DedicatedServiceBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.commonservice.wallet.bean.Customerp;
import com.seven.movie.commonservice.wallet.bean.GameMarqueep;
import com.seven.movie.commonservice.wallet.bean.PromotionGamep;
import com.seven.movie.commonservice.wallet.listener.OnChatListener;
import com.seven.movie.commonservice.wallet.listener.OnPromotionGamesListener;
import com.seven.movie.commonservice.wallet.listener.OnWalletInfoListener;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import com.seven.movie.commonservice.wallet.service.WalletService;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@FragmentScope
/* loaded from: classes.dex */
public class UniversalPromotionMainPresenter extends HLWBasePresenter<UniversalPromotionMainContract.Model, UniversalPromotionMainContract.View> implements OnChatListener, OnPromotionGamesListener, OnWalletInfoListener {
    public static final int POTATO = 2;
    public static final int WECHAT = 1;
    private boolean isActivity;
    private LinkedList<MultiTypeData> mMultiTypeDatas;
    private List<Customerp> ptAccounts;
    private boolean show;
    private List<Customerp> wechatAccounts;
    WalletService mWalletService = (WalletService) ARouterUtils.convertServiceForUri(RouterHub.AgentComponent.AGRENT_SERVICE);
    WalletModelService mWalletModelService = (WalletModelService) ARouterUtils.convertServiceForUri(RouterHub.AgentComponent.AGRENT_MODEL_SERVICE);
    DedicatedServiceBizService mDedicatedServiceBizService = (DedicatedServiceBizService) ARouterUtils.convertServiceForUri(RouterHub.USER_SDEDICATED_SERVICE_MODEL_SERVICEIMPL);

    @Override // com.seven.movie.commonservice.wallet.listener.OnChatListener
    public void onError() {
    }

    @Inject
    public UniversalPromotionMainPresenter(UniversalPromotionMainContract.Model model, UniversalPromotionMainContract.View view) {
        super(model, view);
        this.mWalletService.initListener(this);
        this.mWalletService.setOnWalletListener(this);
        this.mWalletService.setOnChatListener(this);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
        this.isActivity = bundle.getBoolean(ApiConstant.IS_ACTIVITY);
        ((UniversalPromotionMainContract.View) this.mRootView).showBackBtn(this.isActivity);
        this.mWalletModelService.initModelService(this.mRepositoryManager);
        this.mWalletService.initModelService(this.mRepositoryManager);
        if (!SessionManager.getDefault().isSystemStartup()) {
            ((UniversalPromotionMainContract.View) this.mRootView).showErrorView();
            return;
        }
        WalletService walletService = this.mWalletService;
        if (!(walletService == null || this.mRepositoryManager == null)) {
            walletService.getWalletInfo(composeNoLoading());
            requestPromotionGames(true);
            getCusetomerData();
        }
        if (this.mWalletModelService != null && this.mRepositoryManager != null) {
            getMarqueeExchange();
        }
    }

    @Override // com.seven.movie.commonservice.wallet.listener.OnChatListener
    public void getChatDatas(List<Customerp> list) {
        this.wechatAccounts = new ArrayList();
        this.ptAccounts = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getCustomerType() == 1) {
                this.wechatAccounts.add(list.get(i));
            } else if (list.get(i).getCustomerType() == 2) {
                this.ptAccounts.add(list.get(i));
            }
        }
    }

    public Customerp getWeChatAccout() {
        List<Customerp> list = this.wechatAccounts;
        if (list == null || list.size() <= 0) {
            return null;
        }
        List<Customerp> list2 = this.wechatAccounts;
        double random = Math.random();
        double size = this.wechatAccounts.size();
        Double.isNaN(size);
        return list2.get((int) (random * size));
    }

    public Customerp getPtAccount() {
        List<Customerp> list = this.ptAccounts;
        if (list == null || list.size() <= 0) {
            return null;
        }
        return this.ptAccounts.get(((int) Math.random()) * this.ptAccounts.size());
    }

    @Override // com.seven.movie.commonservice.wallet.listener.OnPromotionGamesListener
    public void getPromotionGames(List<PromotionGamep> list) {
        ((UniversalPromotionMainContract.View) this.mRootView).setGameDatas(getHandleGameDatas(list));
    }

    @Override // com.seven.movie.commonservice.wallet.listener.OnWalletInfoListener
    public void getWalletInfo(WalletBalancep walletBalancep) {
        ((UniversalPromotionMainContract.View) this.mRootView).setTotalMoney(MoneyUtils.getRealMoney(walletBalancep.getSettlement()));
        ((UniversalPromotionMainContract.View) this.mRootView).setDayMoney(MoneyUtils.getRealMoney(walletBalancep.getYesterdaySettlement()));
        ((UniversalPromotionMainContract.View) this.mRootView).setTotalNum(walletBalancep.getAgentNumber());
    }

    public List<MultiTypeData> getHandleGameDatas(List<PromotionGamep> list) {
        this.mMultiTypeDatas = new LinkedList<>();
        for (int i = 0; i < list.size(); i++) {
            addChatData(list.get(i));
        }
        return this.mMultiTypeDatas;
    }

    public void addChatData(PromotionGamep promotionGamep) {
        MultiTypeData multiTypeData = new MultiTypeData();
        multiTypeData.setData(promotionGamep);
        multiTypeData.setPosterType(1);
        this.mMultiTypeDatas.add(multiTypeData);
    }

    public void addNoChatData() {
        MultiTypeData multiTypeData = new MultiTypeData();
        multiTypeData.setPosterType(2);
        this.mMultiTypeDatas.add(multiTypeData);
    }

    public void setDedicatedService() {
        this.mDedicatedServiceBizService.normalService(3);
    }

    public void getMarqueeExchange() {
        WalletModelService walletModelService = this.mWalletModelService;
        if (walletModelService != null) {
            walletModelService.getMarqueeExchange(composeNoLoading(), new NetModelCallback<List<GameMarqueep>>() { // from class: com.seven.movie.agent.mvp.presenter.UniversalPromotionMainPresenter.1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(String str) {
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(List<GameMarqueep> list) {
                    if (list == null || list.size() <= 0) {
                        ((UniversalPromotionMainContract.View) ((BasePresenter) UniversalPromotionMainPresenter.this).mRootView).showMarqueeView(false);
                        return;
                    }
                    ((UniversalPromotionMainContract.View) ((BasePresenter) UniversalPromotionMainPresenter.this).mRootView).showMarqueeView(true);
                    ((UniversalPromotionMainContract.View) ((BasePresenter) UniversalPromotionMainPresenter.this).mRootView).setMarquee(UniversalPromotionMainPresenter.this.handleData(list));
                }
            });
        }
    }

    public List<String> handleData(List<GameMarqueep> list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(list.get(i).getMarqueeData());
        }
        return arrayList;
    }

    public void getCusetomerData() {
        this.mWalletService.getCusetomerData(composeNoLoading());
    }

    @Subscriber(tag = EventBusHub.REFRESH_USERINFO)
    public void refreshUserInfo(int i) {
        if (i == 3 || i == 4 || i == 2) {
            this.mWalletService.getWalletInfo(composeNoLoading());
            requestPromotionGames(false);
        }
    }

    @Subscriber(tag = EventBusHub.AGENT_DOC)
    public void setAgentDoc(boolean z) {
        ((UniversalPromotionMainContract.View) this.mRootView).setAgentDoc();
    }

    public void requestPromotionGames(boolean z) {
        this.mWalletService.getPromotionGames(z ? composeHasLoading(this.mRootView) : composeNoLoading());
    }

    public void onLeftOnClick() {
        if (this.isActivity) {
            ((UniversalPromotionMainContract.View) this.mRootView).killMyself();
        } else {
            ((UniversalPromotionMainContract.View) this.mRootView).onLeftOnclickEvent();
        }
    }
}
