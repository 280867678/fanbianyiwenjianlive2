package com.seven.movie.user.mvp.model.api.service;

import android.text.TextUtils;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commondata.redpoint.BadgeManager;
import com.seven.movie.commonres.utils.PayTypeUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Singleton;
import com.seven.movie.commonservice.cache.entity.SessionSysConfig;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.HModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.pay.service.PayModelService;
import com.seven.movie.commonservice.systemsetting.service.SystemSettingModelService;
import com.seven.movie.commonservice.user.bean.PaymentTypep;
import com.seven.movie.commonservice.user.bean.RedCountp;
import com.seven.movie.commonservice.user.bean.UserInfop;
import com.seven.movie.commonservice.user.listener.OnInitConfigListener;
import com.seven.movie.commonservice.user.listener.OnInitPromotionListener;
import com.seven.movie.commonservice.user.listener.OnRefreshUserInfoListener;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.commonservice.user.service.UserService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.commonservice.wallet.bean.UserSettlementp;
import com.seven.movie.commonservice.wallet.bean.Walletp;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import com.seven.movie.pay.mvp.p097ui.adapter.SelectPayAdapter;
import io.reactivex.ObservableTransformer;
import java.util.Map;
import org.simple.eventbus.EventBus;

@Route(name = "我的界面接口逻辑", path = RouterHub.UserComponent.USER_SERVICE)
/* loaded from: classes6.dex */
public class UserServiceImpl extends HModelService implements UserService {
    PayModelService mPayModelService;
    SystemSettingModelService mSystemSettingModelService;
    WalletModelService mWalletModelService;
    OnInitConfigListener onInitConfigListener;
    OnInitPromotionListener onInitPromotionListener;
    OnRefreshUserInfoListener onRefreshUserInfoListener;
    UserModelService userModelService;
    private boolean isUserInfoComplete = false;
    private boolean isIncomeComplete = false;

    public void fetchPromotionParameter(ObservableTransformer observableTransformer) {
    }

    @Override // com.seven.movie.commonservice.user.service.UserService
    public void initPromotionInfo(ObservableTransformer observableTransformer) {
    }

    @Override // com.seven.movie.commonservice.common.HModelService, com.seven.movie.commonservice.common.ModelService
    public void initModelService(IRepositoryManager iRepositoryManager) {
        super.initModelService(iRepositoryManager);
        this.userModelService = (UserModelService) ARouterUtils.convertServiceForUri(RouterHub.USER_MODEL_SERVICE);
        this.mWalletModelService = (WalletModelService) ARouterUtils.convertServiceForUri(RouterHub.AgentComponent.AGRENT_MODEL_SERVICE);
        this.mSystemSettingModelService = (SystemSettingModelService) ARouterUtils.convertServiceForUri(RouterHub.SystemSettingComponent.SYSTEM_SETTING_MODEL_SERVICE);
        this.mPayModelService = (PayModelService) ARouterUtils.convertServiceForUri(RouterHub.PayComponent.PAY_MODEL_SERVICE);
        this.userModelService.initModelService(this.mRepositoryManager);
        this.mWalletModelService.initModelService(this.mRepositoryManager);
        this.mSystemSettingModelService.initModelService(this.mRepositoryManager);
        this.mPayModelService.initModelService(this.mRepositoryManager);
    }

    @Override // com.seven.movie.commonservice.user.service.UserService
    public void initAllInfo(ObservableTransformer observableTransformer, OnInitConfigListener onInitConfigListener, OnInitPromotionListener onInitPromotionListener, OnRefreshUserInfoListener onRefreshUserInfoListener) {
        this.onInitConfigListener = onInitConfigListener;
        this.onInitPromotionListener = onInitPromotionListener;
        this.onRefreshUserInfoListener = onRefreshUserInfoListener;
        refreshLocalUserInfo();
        refreshUserInfo(observableTransformer);
        initConfigInfo(observableTransformer);
        refreshRedPoint(observableTransformer);
    }

    @Override // com.seven.movie.commonservice.user.service.UserService
    public void refreshRedPoint(ObservableTransformer observableTransformer) {
        fetchRedCount(observableTransformer);
        fetchMessageRedPoint(observableTransformer);
    }

    @Override // com.seven.movie.commonservice.user.service.UserService
    public void initConfigInfo(ObservableTransformer observableTransformer) {
        fetchPaymentTypes(observableTransformer, "1");
        fetchPaymentTypes(observableTransformer, "2");
    }

    @Override // com.seven.movie.commonservice.user.service.UserService
    public void refreshUserInfo(ObservableTransformer observableTransformer) {
        fetchUserInfo(observableTransformer);
    }

    @Override // com.seven.movie.commonservice.user.service.UserService
    public void refreshLocalUserInfo() {
        OnRefreshUserInfoListener onRefreshUserInfoListener = this.onRefreshUserInfoListener;
        if (onRefreshUserInfoListener != null) {
            onRefreshUserInfoListener.refreshLocalUserInfo();
        }
    }

    @Override // com.seven.movie.commonservice.user.service.UserService
    public void loginAndRegisterRefreshUserInfo(ObservableTransformer observableTransformer) {
        this.isUserInfoComplete = true;
        if (this.isIncomeComplete) {
            refreshLocalUserInfo();
        }
        refreshRedPoint(observableTransformer);
        initPromotionInfo(observableTransformer);
    }

    @Override // com.seven.movie.commonservice.user.service.UserService
    public void refreshMoneyAndRedPoint(ObservableTransformer observableTransformer) {
        refreshRedPoint(observableTransformer);
        SessionSysConfig sessionSysConfig = SessionManager.getDefault().getSessionSysConfig();
        if (TextUtils.isEmpty(SessionManager.getDefault().getPromotionToken()) || TextUtils.isEmpty(sessionSysConfig.getPromotionPlatformUrl())) {
            fetchPromotionParameter(observableTransformer);
        } else {
            fetchPromotionWalletInfo(observableTransformer);
        }
    }

    @Override // com.seven.movie.commonservice.user.service.UserService
    public void refreshUserInfoAndRedPoint(ObservableTransformer observableTransformer) {
        refreshUserInfo(observableTransformer);
        refreshRedPoint(observableTransformer);
        initPromotionInfo(observableTransformer);
    }

    public void fetchUserInfo(final ObservableTransformer observableTransformer) {
        this.userModelService.getUserInfo(observableTransformer, new NetModelCallback<UserInfop>() { // from class: com.seven.movie.user.mvp.model.api.service.UserServiceImpl.1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(UserInfop userInfop) {
                UserServiceImpl.this.isUserInfoComplete = true;
                UserServiceImpl.this.initPromotionInfo(observableTransformer);
                if (UserServiceImpl.this.isIncomeComplete) {
                    UserServiceImpl.this.refreshLocalUserInfo();
                }
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                UserServiceImpl.this.isUserInfoComplete = true;
                if (UserServiceImpl.this.isIncomeComplete) {
                    UserServiceImpl.this.refreshLocalUserInfo();
                }
            }
        });
    }

    public void fetchPromotionWalletInfo(ObservableTransformer observableTransformer) {
        this.mWalletModelService.getWalletInfo(observableTransformer, new NetModelCallback<Walletp>() { // from class: com.seven.movie.user.mvp.model.api.service.UserServiceImpl.2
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

            public void onSuccess(Walletp walletp) {
                OnInitPromotionListener onInitPromotionListener = UserServiceImpl.this.onInitPromotionListener;
                if (onInitPromotionListener != null) {
                    onInitPromotionListener.setMoney(MoneyUtils.getRealMoney(walletp.getCurrentSettlement()), MoneyUtils.getRealMoney(walletp.getAllTotalSettlement()), MoneyUtils.getRealMoney(walletp.getBalance()), walletp.getPromotionNumber());
                }
            }
        });
    }

    public void fetchUserSettlement(ObservableTransformer observableTransformer) {
        this.mWalletModelService.queryUserSettlement(observableTransformer, new NetModelCallback<UserSettlementp>() { // from class: com.seven.movie.user.mvp.model.api.service.UserServiceImpl.3
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(UserSettlementp userSettlementp) {
                UserServiceImpl.this.isIncomeComplete = true;
                if (UserServiceImpl.this.isUserInfoComplete) {
                    UserServiceImpl.this.refreshLocalUserInfo();
                }
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                UserServiceImpl.this.isIncomeComplete = true;
                if (UserServiceImpl.this.isUserInfoComplete) {
                    UserServiceImpl.this.refreshLocalUserInfo();
                }
            }
        });
    }

    public void fetchPaymentTypes(ObservableTransformer observableTransformer, final String str) {
        this.mPayModelService.getPaymentTypes(observableTransformer, new NetModelCallback<PaymentTypep>() { // from class: com.seven.movie.user.mvp.model.api.service.UserServiceImpl.4
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str2) {
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str2, String str3) {
                NetModelCallback.CC.$default$onFail(this, str2, str3);
            }

            public void onSuccess(PaymentTypep paymentTypep) {
                boolean z;
                if (!(paymentTypep == null || paymentTypep.getPayTypes() == null || paymentTypep.getPayTypes().size() <= 0)) {
                    for (String str2 : paymentTypep.getPayTypes()) {
                        if (SelectPayAdapter.AGENT.equals(str2)) {
                            z = true;
                            break;
                        }
                    }
                }
                z = false;
                SessionSysConfig sessionSysConfig = SessionManager.getDefault().getSessionSysConfig();
                if (str.equals("1")) {
                    sessionSysConfig.setLiveOpen(z);
                } else {
                    sessionSysConfig.setGroupPayType(PayTypeUtils.isPay(paymentTypep.getPayTypes()));
                    ChannelInfoMgr.setAgentPayControl(z);
                }
                SessionManager.getDefault().setSessionSysConfig(sessionSysConfig);
                if (!SessionManager.getDefault().getSessionSysConfig().isLiveOpen() && !SessionManager.getDefault().getAgentPayControl()) {
                    OnInitConfigListener onInitConfigListener = UserServiceImpl.this.onInitConfigListener;
                    if (onInitConfigListener != null) {
                        onInitConfigListener.showOrderInfo(false);
                    }
                    ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(302);
                    EventBus.getDefault().post(true, EventBusHub.RED.BUY_VIP);
                } else if (UserServiceImpl.this.onInitConfigListener != null && ChannelInfoMgr.getPaySwitch()) {
                    UserServiceImpl.this.onInitConfigListener.showOrderInfo(true);
                }
            }
        }, str);
    }

    public void fetchRedCount(ObservableTransformer observableTransformer) {
        if (!TextUtils.isEmpty(ChannelInfoMgr.getChannelInfo().getToadAgentDomain())) {
            if (!SessionManager.getDefault().isLogin()) {
                ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(302);
                EventBus.getDefault().post(true, EventBusHub.RED.BUY_VIP);
                return;
            }
            this.userModelService.getRedCountInfo(observableTransformer, new NetModelCallback<RedCountp>() { // from class: com.seven.movie.user.mvp.model.api.service.UserServiceImpl.5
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

                public void onSuccess(RedCountp redCountp) {
                }
            });
        }
    }

    public void fetchMessageRedPoint(ObservableTransformer observableTransformer) {
        this.userModelService.queryUserMessageHome(observableTransformer, new NetModelCallback<Map<String, Integer>>() { // from class: com.seven.movie.user.mvp.model.api.service.UserServiceImpl.6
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

            public void onSuccess(Map<String, Integer> map) {
            }
        });
    }
}
