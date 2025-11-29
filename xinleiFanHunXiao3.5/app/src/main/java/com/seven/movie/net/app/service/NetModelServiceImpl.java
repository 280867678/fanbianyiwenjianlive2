package com.seven.movie.net.app.service;

import android.text.TextUtils;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.StringUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.mgr.PageMgr;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonres.utils.OpenInstallDataUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Singleton;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.api.ClientIdentity;
import com.seven.movie.commonservice.cache.entity.SessionToken;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.HModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.dialog.service.NormalListener;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.net.bean.CaptchaCodep;
import com.seven.movie.commonservice.net.domain.CheckDomainUtils;
import com.seven.movie.commonservice.net.service.NetModelService;
import com.seven.movie.commonservice.net.transfer.ServiceTransfer;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.net.global.CheckStartupManager;
import com.seven.movie.net.mvp.model.api.Api;
import com.seven.movie.net.mvp.model.entity.PDomain;
import com.seven.movie.net.mvp.model.entity.PStartup;
import com.seven.movie.net.mvp.model.entity.Startup;
import com.seven.movie.net.mvp.p095ui.dialog.PatternLockDialog;
import io.reactivex.ObservableTransformer;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.simple.eventbus.EventBus;
import timber.log.Timber;

@Route(name = "网络接口服务", path = RouterHub.NetComponent.NET_MODEL_SERVICE)
/* loaded from: classes14.dex */
public class NetModelServiceImpl extends HModelService implements NetModelService {
    @Override // com.seven.movie.commonservice.net.service.NetModelService
    public void startup(String str, ObservableTransformer observableTransformer, NetModelCallback<Boolean> netModelCallback) {
        startup(str, false, observableTransformer, netModelCallback);
    }

    @Override // com.seven.movie.commonservice.net.service.NetModelService
    public void startup(ObservableTransformer observableTransformer, NetModelCallback<Boolean> netModelCallback) {
        startup("", observableTransformer, netModelCallback);
    }

    @Override // com.seven.movie.commonservice.net.service.NetModelService
    public void startup(boolean z, ObservableTransformer observableTransformer, NetModelCallback<Boolean> netModelCallback) {
        startup("", z, observableTransformer, netModelCallback);
    }

    public void startup(String str, final boolean z, ObservableTransformer observableTransformer, final NetModelCallback<Boolean> netModelCallback) {
        Startup startup = new Startup();
        if (!TextUtils.isEmpty(str)) {
            startup.setCaptchaCode(str);
        }
        String invitationNewCode = OpenInstallDataUtils.getInvitationNewCode(SessionManager.getDefault().getOpenInstallData());
        if (StringUtils.isNotEmpty(invitationNewCode)) {
            startup.setInvitation(invitationNewCode);
        }
        ((Api) getApi(Api.class)).startup(convertBaseReq(startup)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<PStartup>() { // from class: com.seven.movie.net.app.service.NetModelServiceImpl.1
            public void onSuccessHandler(final PStartup pStartup) {
                SessionManager.getDefault().setId(pStartup.getId());
                SessionManager.getDefault().setSessionToken(pStartup.convertSessionToken());
                SessionManager.getDefault().setInvitationCode(pStartup.getInvitationCode());
                ServiceTransfer.getInstance().setChannel(pStartup.getPackageId());
                ServiceTransfer.getInstance().setPackageCode(pStartup.getPackageCode());
                if (pStartup.isTobeVerified()) {
                    ((PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE)).verificationView(AppManager.getAppManager().getTopActivity(), new NormalListener() { // from class: com.seven.movie.net.app.service.NetModelServiceImpl.1.1
                        @Override // com.seven.movie.commonservice.dialog.service.NormalListener
                        public void onClick() {
                            if (z) {
                                EventBus.getDefault().post(1, EventBusHub.SYS_MSG.ACCOUNT_CHANGE_TOKEN_ISNOT_USE);
                                ((PageMgr) Singleton.getSingleton(PageMgr.class)).clearSecondPage();
                            }
                            NetModelCallback netModelCallback2 = netModelCallback;
                            if (netModelCallback2 != null) {
                                netModelCallback2.onSuccess(Boolean.valueOf(pStartup.isTobeVerified()));
                            }
                        }
                    });
                    return;
                }
                if (z) {
                    EventBus.getDefault().post(1, EventBusHub.SYS_MSG.ACCOUNT_CHANGE_TOKEN_ISNOT_USE);
                    ((PageMgr) Singleton.getSingleton(PageMgr.class)).clearSecondPage();
                }
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(Boolean.valueOf(pStartup.isTobeVerified()));
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str2) {
                super.onErrorHandlerCode(str2);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str2);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str2) {
                super.onErrorHandlerMsg(str2);
            }
        });
    }

    @Override // com.seven.movie.commonservice.net.service.NetModelService
    public void retryToken(final ObservableTransformer observableTransformer, final NetModelCallback<Boolean> netModelCallback) {
        final String refreshToken = SessionManager.getDefault().getSessionToken().getRefreshToken();
        if (StringUtils.isEmpty(refreshToken)) {
            CheckStartupManager.getInstance().requestStartup(new NetModelCallback<Boolean>() { // from class: com.seven.movie.net.app.service.NetModelServiceImpl.2
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(Boolean bool) {
                    SessionToken sessionToken = new SessionToken();
                    sessionToken.setRefreshToken(refreshToken);
                    BaseReq<SessionToken> baseReq = new BaseReq<>();
                    baseReq.setData(sessionToken);
                    ((Api) NetModelServiceImpl.this.getApi(Api.class)).fetchToken(baseReq).compose(observableTransformer).subscribe(new ResultHandleSubscriber<SessionToken>() { // from class: com.seven.movie.net.app.service.NetModelServiceImpl.2.1
                        public void onSuccessHandler(SessionToken sessionToken2) {
                            SessionManager.getDefault().setSessionToken(sessionToken2);
                            NetModelCallback netModelCallback2 = netModelCallback;
                            if (netModelCallback2 != null) {
                                netModelCallback2.onSuccess(true);
                            }
                        }

                        @Override // com.seven.movie.common.net.ResultHandleSubscriber
                        public void onErrorHandlerCode(String str) {
                            super.onErrorHandlerCode(str);
                            NetModelCallback netModelCallback2 = netModelCallback;
                            if (netModelCallback2 != null) {
                                netModelCallback2.onFail(str);
                            }
                        }
                    });
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(String str) {
                    NetModelCallback netModelCallback2 = netModelCallback;
                    if (netModelCallback2 != null) {
                        netModelCallback2.onFail(str);
                    }
                }
            });
            return;
        }
        SessionToken sessionToken = new SessionToken();
        sessionToken.setRefreshToken(refreshToken);
        BaseReq<SessionToken> baseReq = new BaseReq<>();
        baseReq.setData(sessionToken);
        ((Api) getApi(Api.class)).fetchToken(baseReq).compose(observableTransformer).subscribe(new ResultHandleSubscriber<SessionToken>() { // from class: com.seven.movie.net.app.service.NetModelServiceImpl.3
            public void onSuccessHandler(SessionToken sessionToken2) {
                SessionManager.getDefault().setSessionToken(sessionToken2);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(true);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.net.service.NetModelService
    public void retryToken(ObservableTransformer observableTransformer, final boolean z, final NetModelCallback<Boolean> netModelCallback) {
        SessionToken sessionToken = new SessionToken();
        sessionToken.setRefreshToken(SessionManager.getDefault().getSessionToken().getRefreshToken());
        BaseReq<SessionToken> baseReq = new BaseReq<>();
        baseReq.setData(sessionToken);
        ((Api) getApi(Api.class)).fetchToken(baseReq).compose(observableTransformer).subscribe(new ResultHandleSubscriber<SessionToken>() { // from class: com.seven.movie.net.app.service.NetModelServiceImpl.4
            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str) {
            }

            public void onSuccessHandler(SessionToken sessionToken2) {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(true);
                }
                if (z) {
                    Timber.tag("RefreshToken").mo18i("fetchToken new token not save!", new Object[0]);
                    return;
                }
                Timber.tag("RefreshToken").mo18i("fetchToken new token save!", new Object[0]);
                SessionManager.getDefault().setSessionToken(sessionToken2);
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.net.service.NetModelService
    public void queryApiAddr(ObservableTransformer observableTransformer, final NetModelCallback netModelCallback) {
        ((Api) getApi(Api.class)).queryDomain(ClientIdentity.getDefault().getTerminal(), "0", ClientIdentity.getDefault().getChannel() != null ? ClientIdentity.getDefault().getChannel() : "0").compose(observableTransformer).subscribe(new ResultHandleSubscriber<List<PDomain>>() { // from class: com.seven.movie.net.app.service.NetModelServiceImpl.5
            public void onSuccessHandler(List<PDomain> list) {
                int i = 0;
                while (true) {
                    if (i >= list.size()) {
                        break;
                    }
                    PDomain pDomain = list.get(i);
                    if ("app_api_addr".equals(pDomain.getKey())) {
                        CheckDomainUtils.replaceApi(pDomain.getUrlList());
                        break;
                    }
                    i++;
                }
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess("");
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
            }
        });
    }

    @Override // com.seven.movie.commonservice.net.service.NetModelService
    public void showPatternLock(boolean z, final NetModelCallback netModelCallback) {
        PatternLockDialog patternLockDialog = new PatternLockDialog(AppManager.getAppManager().getTopActivity(), z ? PatternLockDialog.LOCK_TYPE_LOCKING : PatternLockDialog.LOCK_TYPE_SETTING);
        patternLockDialog.setCloseListener(new PatternLockDialog.PatternLockCloseListener() { // from class: com.seven.movie.net.app.service.NetModelServiceImpl.6
            @Override // com.seven.movie.net.mvp.p095ui.dialog.PatternLockDialog.PatternLockCloseListener
            public void onCLose() {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(null);
                }
            }
        });
        patternLockDialog.show();
    }

    @Override // com.seven.movie.commonservice.net.service.NetModelService
    public void getCaptchaCode(ObservableTransformer observableTransformer, final NetModelCallback<CaptchaCodep> netModelCallback) {
        ((Api) getApi(Api.class)).getCaptchaCode(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<CaptchaCodep>() { // from class: com.seven.movie.net.app.service.NetModelServiceImpl.7
            public void onSuccessHandler(CaptchaCodep captchaCodep) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(captchaCodep);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }
}
