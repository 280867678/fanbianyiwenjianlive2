package com.seven.movie.agent.mvp.presenter;

import android.os.Bundle;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.agent.mvp.contract.UniversalPromotionMainContract$Model;
import com.seven.movie.agent.mvp.contract.UniversalPromotionMainContract$View;
import com.seven.movie.agent.mvp.model.req.MultiTypeData;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.core.RouterHub.AgentComponent;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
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
public class UniversalPromotionMainPresenter extends HLWBasePresenter<UniversalPromotionMainContract$Model, UniversalPromotionMainContract$View> implements OnChatListener, OnPromotionGamesListener, OnWalletInfoListener {
    public static final int POTATO = 2;
    public static final int WECHAT = 1;
    private boolean isActivity;
    DedicatedServiceBizService mDedicatedServiceBizService = ((DedicatedServiceBizService) ARouterUtils.convertServiceForUri(RouterHub.USER_SDEDICATED_SERVICE_MODEL_SERVICEIMPL));
    private LinkedList<MultiTypeData> mMultiTypeDatas;
    WalletModelService mWalletModelService = ((WalletModelService) ARouterUtils.convertServiceForUri(AgentComponent.AGRENT_MODEL_SERVICE));
    WalletService mWalletService = ((WalletService) ARouterUtils.convertServiceForUri(AgentComponent.AGRENT_SERVICE));
    private List<Customerp> ptAccounts;
    private boolean show;
    private List<Customerp> wechatAccounts;

    public void onError() {
    }

    @Inject
    public UniversalPromotionMainPresenter(UniversalPromotionMainContract$Model universalPromotionMainContract$Model, UniversalPromotionMainContract$View universalPromotionMainContract$View) {
        super(universalPromotionMainContract$Model, universalPromotionMainContract$View);
        this.mWalletService.initListener(this);
        this.mWalletService.setOnWalletListener(this);
        this.mWalletService.setOnChatListener(this);
    }

    public void init(Bundle bundle) {
        super.init(bundle);
        this.isActivity = bundle.getBoolean(ApiConstant.IS_ACTIVITY);
        ((UniversalPromotionMainContract$View) this.mRootView).showBackBtn(this.isActivity);
        this.mWalletModelService.initModelService(this.mRepositoryManager);
        this.mWalletService.initModelService(this.mRepositoryManager);
        if (SessionManager.getDefault().isSystemStartup() == null) {
            ((UniversalPromotionMainContract$View) this.mRootView).showErrorView();
            return;
        }
        bundle = this.mWalletService;
        if (!(bundle == null || this.mRepositoryManager == null)) {
            bundle.getWalletInfo(composeNoLoading());
            requestPromotionGames(true);
            getCusetomerData();
        }
        if (!(this.mWalletModelService == null || this.mRepositoryManager == null)) {
            getMarqueeExchange();
        }
    }

    public void getChatDatas(List<Customerp> list) {
        this.wechatAccounts = new ArrayList();
        this.ptAccounts = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            if (((Customerp) list.get(i)).getCustomerType() == 1) {
                this.wechatAccounts.add(list.get(i));
            } else if (((Customerp) list.get(i)).getCustomerType() == 2) {
                this.ptAccounts.add(list.get(i));
            }
        }
    }

    public Customerp getWeChatAccout() {
        List list = this.wechatAccounts;
        if (list == null || list.size() <= 0) {
            return null;
        }
        list = this.wechatAccounts;
        double random = Math.random();
        double size = (double) this.wechatAccounts.size();
        Double.isNaN(size);
        return (Customerp) list.get((int) (random * size));
    }

    public Customerp getPtAccount() {
        List list = this.ptAccounts;
        return (list == null || list.size() <= 0) ? null : (Customerp) this.ptAccounts.get(((int) Math.random()) * this.ptAccounts.size());
    }

    public void getPromotionGames(List<PromotionGamep> list) {
        ((UniversalPromotionMainContract$View) this.mRootView).setGameDatas(getHandleGameDatas(list));
    }

    public void getWalletInfo(WalletBalancep walletBalancep) {
        ((UniversalPromotionMainContract$View) this.mRootView).setTotalMoney(MoneyUtils.getRealMoney(walletBalancep.getSettlement()));
        ((UniversalPromotionMainContract$View) this.mRootView).setDayMoney(MoneyUtils.getRealMoney(walletBalancep.getYesterdaySettlement()));
        ((UniversalPromotionMainContract$View) this.mRootView).setTotalNum(walletBalancep.getAgentNumber());
    }

    public List<MultiTypeData> getHandleGameDatas(List<PromotionGamep> list) {
        this.mMultiTypeDatas = new LinkedList();
        for (int i = 0; i < list.size(); i++) {
            addChatData((PromotionGamep) list.get(i));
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
            walletModelService.getMarqueeExchange(composeNoLoading(), new UniversalPromotionMainPresenter$1(this));
        }
    }

    public List<String> handleData(List<GameMarqueep> list) {
        List<String> arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(((GameMarqueep) list.get(i)).getMarqueeData());
        }
        return arrayList;
    }

    public void getCusetomerData() {
        this.mWalletService.getCusetomerData(composeNoLoading());
    }

    @Subscriber(tag = "refresh_userInfo")
    public void refreshUserInfo(int i) {
        if (i == 3 || i == 4 || i == 2) {
            this.mWalletService.getWalletInfo(composeNoLoading());
            requestPromotionGames(0);
        }
    }

    @Subscriber(tag = "agent_doc")
    public void setAgentDoc(boolean z) {
        ((UniversalPromotionMainContract$View) this.mRootView).setAgentDoc();
    }

    public void requestPromotionGames(boolean z) {
        this.mWalletService.getPromotionGames(z ? composeHasLoading(this.mRootView) : composeNoLoading());
    }

    public void onLeftOnClick() {
        if (this.isActivity) {
            ((UniversalPromotionMainContract$View) this.mRootView).killMyself();
        } else {
            ((UniversalPromotionMainContract$View) this.mRootView).onLeftOnclickEvent();
        }
    }
}
