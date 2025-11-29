package com.seven.movie.user.mvp.model.api.service;

import android.text.TextUtils;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.HModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.content.bean.HistoryRecordp;
import com.seven.movie.commonservice.p071im.service.RedBizService;
import com.seven.movie.commonservice.pay.bean.rep.AgentConfigp;
import com.seven.movie.commonservice.pay.service.PayModelService;
import com.seven.movie.commonservice.systemsetting.service.SystemSettingModelService;
import com.seven.movie.commonservice.user.bean.RedCountp;
import com.seven.movie.commonservice.user.bean.UserInfop;
import com.seven.movie.commonservice.user.listener.OnFindMyWalletListener;
import com.seven.movie.commonservice.user.listener.OnHistoryListener;
import com.seven.movie.commonservice.user.listener.OnInitNewPromotionListener;
import com.seven.movie.commonservice.user.listener.OnRefreshUserInfoListener;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.commonservice.user.service.UserNewService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.bean.FindMyWalletp;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import io.reactivex.ObservableTransformer;
import java.util.Map;
import org.simple.eventbus.EventBus;

@Route(name = "我的界面接口逻辑", path = RouterHub.UserComponent.USER_NEW_SERVICE)
/* loaded from: classes6.dex */
public class UserNewServiceImpl extends HModelService implements UserNewService {
    PayModelService mPayModelService;
    RedBizService mRedBizService;
    SystemSettingModelService mSystemSettingModelService;
    WalletModelService mWalletModelService;
    OnFindMyWalletListener myWalletListener;
    OnHistoryListener onHistoryListener;
    OnInitNewPromotionListener onInitPromotionListener;
    OnRefreshUserInfoListener onRefreshUserInfoListener;
    UserModelService userModelService;

    @Override // com.seven.movie.commonservice.common.HModelService, com.seven.movie.commonservice.common.ModelService
    public void initModelService(IRepositoryManager iRepositoryManager) {
        super.initModelService(iRepositoryManager);
        this.userModelService = (UserModelService) ARouterUtils.convertServiceForUri(RouterHub.USER_MODEL_SERVICE);
        this.mWalletModelService = (WalletModelService) ARouterUtils.convertServiceForUri(RouterHub.AgentComponent.AGRENT_MODEL_SERVICE);
        this.mSystemSettingModelService = (SystemSettingModelService) ARouterUtils.convertServiceForUri(RouterHub.SystemSettingComponent.SYSTEM_SETTING_MODEL_SERVICE);
        this.mPayModelService = (PayModelService) ARouterUtils.convertServiceForUri(RouterHub.PayComponent.PAY_MODEL_SERVICE);
        this.mRedBizService = (RedBizService) ARouterUtils.convertServiceForUri(RouterHub.ChatComponent.RED_BIZ_SERVICE);
        this.userModelService.initModelService(this.mRepositoryManager);
        this.mWalletModelService.initModelService(this.mRepositoryManager);
        this.mSystemSettingModelService.initModelService(this.mRepositoryManager);
    }

    @Override // com.seven.movie.commonservice.user.service.UserNewService
    public void initAllInfo(ObservableTransformer observableTransformer, OnInitNewPromotionListener onInitNewPromotionListener, OnRefreshUserInfoListener onRefreshUserInfoListener) {
        this.onInitPromotionListener = onInitNewPromotionListener;
        this.onRefreshUserInfoListener = onRefreshUserInfoListener;
        loginAndRegisterRefreshUserInfo(observableTransformer);
    }

    @Override // com.seven.movie.commonservice.user.service.UserNewService
    public void refreshRedPoint(ObservableTransformer observableTransformer) {
        fetchChatRedPoint();
    }

    @Override // com.seven.movie.commonservice.user.service.UserNewService
    public void refreshUserInfo(ObservableTransformer observableTransformer) {
        fetchUserInfo(observableTransformer, false);
    }

    @Override // com.seven.movie.commonservice.user.service.UserNewService
    public void refreshOnlyUserInfo(ObservableTransformer observableTransformer) {
        fetchUserInfo(observableTransformer, true);
    }

    @Override // com.seven.movie.commonservice.user.service.UserNewService
    public void refreshLocalUserInfo() {
        OnRefreshUserInfoListener onRefreshUserInfoListener = this.onRefreshUserInfoListener;
        if (onRefreshUserInfoListener != null) {
            onRefreshUserInfoListener.refreshLocalUserInfo();
        }
    }

    @Override // com.seven.movie.commonservice.user.service.UserNewService
    public void loginAndRegisterRefreshUserInfo(ObservableTransformer observableTransformer) {
        refreshLocalUserInfo();
        refreshMoneyAndRedPoint(observableTransformer);
        getAppPromotionConfig(observableTransformer);
    }

    @Override // com.seven.movie.commonservice.user.service.UserNewService
    public void refreshMoneyAndRedPoint(ObservableTransformer observableTransformer) {
        findWalletBalance(observableTransformer);
    }

    public void fetchUserInfo(final ObservableTransformer observableTransformer, final boolean z) {
        this.userModelService.getUserInfo(observableTransformer, new NetModelCallback<UserInfop>() { // from class: com.seven.movie.user.mvp.model.api.service.UserNewServiceImpl.1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(UserInfop userInfop) {
                if (!z) {
                    UserNewServiceImpl.this.findWalletBalance(observableTransformer);
                }
                UserNewServiceImpl.this.refreshLocalUserInfo();
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                UserNewServiceImpl.this.refreshLocalUserInfo();
            }
        });
    }

    public void fetchRedCount(ObservableTransformer observableTransformer) {
        if (!TextUtils.isEmpty(ChannelInfoMgr.getChannelInfo().getToadAgentDomain())) {
            this.userModelService.getRedCountInfo(observableTransformer, new NetModelCallback<RedCountp>() { // from class: com.seven.movie.user.mvp.model.api.service.UserNewServiceImpl.2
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

    public void getAppPromotionConfig(ObservableTransformer observableTransformer) {
        this.mPayModelService.getAppAgent(observableTransformer, new NetModelCallback<AgentConfigp>() { // from class: com.seven.movie.user.mvp.model.api.service.UserNewServiceImpl.3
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

            public void onSuccess(AgentConfigp agentConfigp) {
                OnInitNewPromotionListener onInitNewPromotionListener = UserNewServiceImpl.this.onInitPromotionListener;
                if (onInitNewPromotionListener != null) {
                    onInitNewPromotionListener.promotionConfig();
                }
            }
        });
    }

    public void fetchMessageRedPoint(ObservableTransformer observableTransformer) {
        this.userModelService.queryUserMessageHome(observableTransformer, new NetModelCallback<Map<String, Integer>>() { // from class: com.seven.movie.user.mvp.model.api.service.UserNewServiceImpl.4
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

    public void fetchChatRedPoint() {
        RedBizService redBizService = this.mRedBizService;
        if (redBizService != null) {
            redBizService.refreshChatRedPoint();
        }
    }

    @Override // com.seven.movie.commonservice.user.service.UserNewService
    public void queryAllHistory(ObservableTransformer observableTransformer) {
        this.userModelService.queryAllHistory(observableTransformer, new NetModelCallback<HistoryRecordp>() { // from class: com.seven.movie.user.mvp.model.api.service.UserNewServiceImpl.5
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

            public void onSuccess(HistoryRecordp historyRecordp) {
                OnHistoryListener onHistoryListener = UserNewServiceImpl.this.onHistoryListener;
                if (onHistoryListener != null) {
                    onHistoryListener.showHistoryDatas(historyRecordp.getHisList(), historyRecordp.getElseNum());
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.user.service.UserNewService
    public void findWalletBalance(ObservableTransformer observableTransformer) {
        this.mWalletModelService.findMyWallet(observableTransformer, new NetModelCallback<FindMyWalletp>() { // from class: com.seven.movie.user.mvp.model.api.service.UserNewServiceImpl.6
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

            public void onSuccess(FindMyWalletp findMyWalletp) {
                OnFindMyWalletListener onFindMyWalletListener = UserNewServiceImpl.this.myWalletListener;
                if (onFindMyWalletListener != null) {
                    onFindMyWalletListener.onFindMyWallet(findMyWalletp);
                }
                EventBus.getDefault().post(findMyWalletp, EventBusHub.REFRESH_WALLET_BALANCE);
            }
        });
    }

    @Override // com.seven.movie.commonservice.user.service.UserNewService
    public void reflushUserInfoFromKd(ObservableTransformer observableTransformer) {
        this.mWalletModelService.reflushUserInfoFromKd(observableTransformer, new NetModelCallback<Object>() { // from class: com.seven.movie.user.mvp.model.api.service.UserNewServiceImpl.7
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

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onSuccess(Object obj) {
            }
        });
    }

    @Override // com.seven.movie.commonservice.user.service.UserNewService
    public void setHistoryListener(OnHistoryListener onHistoryListener) {
        this.onHistoryListener = onHistoryListener;
    }

    @Override // com.seven.movie.commonservice.user.service.UserNewService
    public void setFindMyWalletListener(OnFindMyWalletListener onFindMyWalletListener) {
        this.myWalletListener = onFindMyWalletListener;
    }
}
