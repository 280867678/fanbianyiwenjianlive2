package com.seven.movie.net.app.service;

import android.app.Dialog;
import android.text.TextUtils;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.StringUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.mgr.PageMgr;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonres.utils.FileUtil;
import com.seven.movie.commonres.utils.OpenInstallDataUtils;
import com.seven.movie.commonsdk.core.EventBusHub.SYS_MSG;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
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
import com.seven.movie.net.mvp.model.api.Api;
import com.seven.movie.net.mvp.model.entity.PDomain;
import com.seven.movie.net.mvp.model.entity.PStartup;
import com.seven.movie.net.mvp.model.entity.Startup;
import com.seven.movie.net.mvp.ui.dialog.PatternLockDialog;
import com.seven.movie.net.mvp.ui.dialog.PatternLockDialog.PatternLockCloseListener;
import io.reactivex.ObservableTransformer;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.simple.eventbus.EventBus;
import timber.log.Timber;

@Route(name = "网络接口服务", path = "/net/service/NetModelService")
public class NetModelServiceImpl extends HModelService implements NetModelService {
    public void startup(String str, ObservableTransformer observableTransformer, NetModelCallback<Boolean> netModelCallback) {
        startup(str, false, observableTransformer, netModelCallback);
    }

    public void startup(ObservableTransformer observableTransformer, NetModelCallback<Boolean> netModelCallback) {
        startup("", observableTransformer, (NetModelCallback) netModelCallback);
    }

    public void startup(boolean z, ObservableTransformer observableTransformer, NetModelCallback<Boolean> netModelCallback) {
        startup("", z, observableTransformer, netModelCallback);
    }

    public void startup(String str, final boolean z, ObservableTransformer observableTransformer, final NetModelCallback<Boolean> netModelCallback) {
        Startup startup = new Startup();
        if (!TextUtils.isEmpty(str)) {
            startup.setCaptchaCode(str);
        }
        str = OpenInstallDataUtils.getInvitationNewCode(SessionManager.getDefault().getOpenInstallData());
        if (StringUtils.isNotEmpty(str)) {
            startup.setInvitation(str);
        }
        ((Api) getApi(Api.class)).startup(convertBaseReq(startup)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<PStartup>() {
            public void onSuccessHandler(final PStartup pStartup) {
                SessionManager.getDefault().setId(pStartup.getId());
                SessionManager.getDefault().setSessionToken(pStartup.convertSessionToken());
                SessionManager.getDefault().setInvitationCode(pStartup.getInvitationCode());
                ServiceTransfer.getInstance().setChannel(pStartup.getPackageId());
                ServiceTransfer.getInstance().setPackageCode(pStartup.getPackageCode());
                if (pStartup.isTobeVerified()) {
                    ((PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE)).verificationView(AppManager.getAppManager().getTopActivity(), new NormalListener() {
                        public void onClick() {
                            if (z) {
                                EventBus.getDefault().post(Integer.valueOf(1), SYS_MSG.ACCOUNT_CHANGE_TOKEN_ISNOT_USE);
                                ((PageMgr) Singleton.getSingleton(PageMgr.class)).clearSecondPage();
                            }
                            NetModelCallback netModelCallback = netModelCallback;
                            if (netModelCallback != null) {
                                netModelCallback.onSuccess(Boolean.valueOf(pStartup.isTobeVerified()));
                            }
                        }
                    });
                    return;
                }
                if (z) {
                    EventBus.getDefault().post(Integer.valueOf(1), SYS_MSG.ACCOUNT_CHANGE_TOKEN_ISNOT_USE);
                    ((PageMgr) Singleton.getSingleton(PageMgr.class)).clearSecondPage();
                }
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(Boolean.valueOf(pStartup.isTobeVerified()));
                }
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }

            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
            }
        });
    }

    public void retryToken(ObservableTransformer observableTransformer, final NetModelCallback<Boolean> netModelCallback) {
        SessionToken sessionToken = new SessionToken();
        sessionToken.setRefreshToken(SessionManager.getDefault().getSessionToken().getRefreshToken());
        BaseReq baseReq = new BaseReq();
        baseReq.setData(sessionToken);
        ((Api) getApi(Api.class)).fetchToken(baseReq).compose(observableTransformer).subscribe(new ResultHandleSubscriber<SessionToken>() {
            public void onSuccessHandler(SessionToken sessionToken) {
                SessionManager.getDefault().setSessionToken(sessionToken);
                sessionToken = netModelCallback;
                if (sessionToken != null) {
                    sessionToken.onSuccess(Boolean.valueOf(true));
                }
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void retryToken(ObservableTransformer observableTransformer, final boolean z, final NetModelCallback<Boolean> netModelCallback) {
        SessionToken sessionToken = new SessionToken();
        sessionToken.setRefreshToken(SessionManager.getDefault().getSessionToken().getRefreshToken());
        BaseReq baseReq = new BaseReq();
        baseReq.setData(sessionToken);
        ((Api) getApi(Api.class)).fetchToken(baseReq).compose(observableTransformer).subscribe(new ResultHandleSubscriber<SessionToken>() {
            public void onErrorHandlerMsg(@NotNull String str) {
            }

            public void onSuccessHandler(SessionToken sessionToken) {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(Boolean.valueOf(true));
                }
                String str = "RefreshToken";
                if (z) {
                    Timber.tag(str).i("fetchToken new token not save!", new Object[0]);
                    return;
                }
                Timber.tag(str).i("fetchToken new token save!", new Object[0]);
                SessionManager.getDefault().setSessionToken(sessionToken);
            }

            public void onErrorHandlerCode(String str) {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void queryApiAddr(ObservableTransformer observableTransformer, final NetModelCallback netModelCallback) {
        String str = "0";
        ((Api) getApi(Api.class)).queryDomain(ClientIdentity.getDefault().getTerminal(), str, ClientIdentity.getDefault().getChannel() != null ? ClientIdentity.getDefault().getChannel() : str).compose(observableTransformer).subscribe(new ResultHandleSubscriber<List<PDomain>>() {
            public void onSuccessHandler(List<PDomain> list) {
                for (int i = 0; i < list.size(); i++) {
                    PDomain pDomain = (PDomain) list.get(i);
                    if ("app_api_addr".equals(pDomain.getKey())) {
                        CheckDomainUtils.replaceApi(pDomain.getUrlList());
                        break;
                    }
                }
                list = netModelCallback;
                if (list != null) {
                    list.onSuccess("");
                }
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }

            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("loadDomain  onErrorHandlerMsg =");
                stringBuilder.append(str);
                stringBuilder.append(" \n\n");
                FileUtil.textToRequestFile(stringBuilder.toString());
            }
        });
    }

    public void showPatternLock(boolean z, final NetModelCallback netModelCallback) {
        Dialog patternLockDialog = new PatternLockDialog(AppManager.getAppManager().getTopActivity(), z ? PatternLockDialog.LOCK_TYPE_LOCKING : PatternLockDialog.LOCK_TYPE_SETTING);
        patternLockDialog.setCloseListener(new PatternLockCloseListener() {
            public void onCLose() {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(null);
                }
            }
        });
        patternLockDialog.show();
    }

    public void getCaptchaCode(ObservableTransformer observableTransformer, final NetModelCallback<CaptchaCodep> netModelCallback) {
        ((Api) getApi(Api.class)).getCaptchaCode(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<CaptchaCodep>() {
            public void onSuccessHandler(CaptchaCodep captchaCodep) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(captchaCodep);
                }
            }

            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }
}
