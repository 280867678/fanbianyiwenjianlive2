package com.seven.movie.sysstting.app.service;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.GsonUtils;
import com.common.use.util.StringUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.component.service.LogService;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonsdk.BuildConfig;
import com.seven.movie.commonsdk.RunEnv;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.cache.SystemConfigMrg;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.HModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.systemsetting.bean.ApkUpgrade;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.commonservice.systemsetting.bean.Domain;
import com.seven.movie.commonservice.systemsetting.bean.NavBean;
import com.seven.movie.commonservice.systemsetting.bean.ResourceDomain;
import com.seven.movie.commonservice.systemsetting.service.SystemSettingModelService;
import com.seven.movie.sysstting.mvp.model.api.Api;
import com.seven.movie.sysstting.mvp.model.entity.RequestApkRes;
import io.reactivex.ObservableTransformer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.simple.eventbus.EventBus;

@Route(name = "系统配置信息", path = RouterHub.SystemSettingComponent.SYSTEM_SETTING_MODEL_SERVICE)
/* loaded from: classes5.dex */
public class SystemSettingModelServiceImpl extends HModelService implements SystemSettingModelService {
    private static final String DATA_KEY_SYSTEM_SETTING_DOMAIN = "data_key_system_setting_domain";

    @Override // com.seven.movie.commonservice.systemsetting.service.SystemSettingModelService
    public void getChannelInfo(ObservableTransformer observableTransformer, final NetModelCallback<ChannelInfop> netModelCallback) {
        ((Api) getApi(Api.class)).getChannelInfo(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<ChannelInfop>() { // from class: com.seven.movie.sysstting.app.service.SystemSettingModelServiceImpl.1
            public void onSuccessHandler(ChannelInfop channelInfop) throws Exception {
                ChannelInfoMgr.getInstance().cacheChannelInfo(channelInfop);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(channelInfop);
                }
                if (channelInfop != null) {
                    SystemSettingModelServiceImpl.this.openLocalLogServer(channelInfop.isOpenDebug());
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

    /* JADX INFO: Access modifiers changed from: private */
    public void openLocalLogServer(boolean z) {
        if (z) {
            RunEnv.getInstance().openLog();
            if (!isServiceRunning(AppManager.getAppManager().getTopActivity(), LogService.class.getName())) {
                AppManager.getAppManager().getCurrentActivity().startService(new Intent(AppManager.getAppManager().getTopActivity(), LogService.class));
            }
        }
    }

    public boolean isServiceRunning(Context context, String str) {
        if (!"".equals(str) && str != null) {
            ArrayList arrayList = (ArrayList) ((ActivityManager) context.getSystemService("activity")).getRunningServices(30);
            for (int i = 0; i < arrayList.size(); i++) {
                if (((ActivityManager.RunningServiceInfo) arrayList.get(i)).service.getClassName().toString().equals(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.seven.movie.commonservice.systemsetting.service.SystemSettingModelService
    public void getBrandInfo(ObservableTransformer observableTransformer, final NetModelCallback<SessionBrand> netModelCallback) {
        ((Api) getApi(Api.class)).getBrandInfo(new BaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<SessionBrand>() { // from class: com.seven.movie.sysstting.app.service.SystemSettingModelServiceImpl.2
            public void onSuccessHandler(SessionBrand sessionBrand) throws Exception {
                SessionManager.getDefault().setSessionBrand(sessionBrand);
                EventBus.getDefault().post(true, EventBusHub.AGENT_DOC);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(sessionBrand);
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

    @Override // com.seven.movie.commonservice.systemsetting.service.SystemSettingModelService
    public void queryUninstallPackageName(ObservableTransformer observableTransformer, final NetModelCallback<List<String>> netModelCallback) {
        ((Api) getApi(Api.class)).queryUninstallPackageName(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<List<String>>() { // from class: com.seven.movie.sysstting.app.service.SystemSettingModelServiceImpl.3
            public void onSuccessHandler(List<String> list) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(list);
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

    @Override // com.seven.movie.commonservice.systemsetting.service.SystemSettingModelService
    public void querySourceDomain(ObservableTransformer observableTransformer, final NetModelCallback<Map<String, Domain>> netModelCallback) {
        ((Api) getApi(Api.class)).querySourceDomain(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Map<String, Domain>>() { // from class: com.seven.movie.sysstting.app.service.SystemSettingModelServiceImpl.4
            public void onSuccessHandler(Map<String, Domain> map) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(map);
                }
                if (map != null) {
                    ResourceDomain resourceDomain = new ResourceDomain();
                    resourceDomain.setDomainMap(map);
                    SessionManager.getDefault().setResourceDomain(resourceDomain);
                    SessionManager.getDefault().putCommonCache(SystemSettingModelServiceImpl.DATA_KEY_SYSTEM_SETTING_DOMAIN, GsonUtils.toJson(resourceDomain));
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
                String commonCache = SessionManager.getDefault().getCommonCache(SystemSettingModelServiceImpl.DATA_KEY_SYSTEM_SETTING_DOMAIN);
                if (StringUtils.isNotEmpty(commonCache)) {
                    SessionManager.getDefault().setResourceDomain((ResourceDomain) GsonUtils.fromJson(commonCache, (Class<Object>) ResourceDomain.class));
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.systemsetting.service.SystemSettingModelService
    public void queryBottom(ObservableTransformer observableTransformer, final NetModelCallback<List<NavBean>> netModelCallback) {
        ((Api) getApi(Api.class)).queryBottom(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<List<NavBean>>() { // from class: com.seven.movie.sysstting.app.service.SystemSettingModelServiceImpl.5
            public void onSuccessHandler(List<NavBean> list) throws Exception {
                ChannelInfoMgr.getInstance().getPageNavigation().setNavBeans(list);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(list);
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

    @Override // com.seven.movie.commonservice.systemsetting.service.SystemSettingModelService
    public void queryApkRes(ObservableTransformer observableTransformer, final NetModelCallback<ApkUpgrade> netModelCallback) {
        RequestApkRes requestApkRes = new RequestApkRes();
        requestApkRes.setSoVersion(BuildConfig.INSTALL_EXTENAL_VERSION);
        ((Api) getApi(Api.class)).queryApkRes(convertBaseReq(requestApkRes)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<ApkUpgrade>() { // from class: com.seven.movie.sysstting.app.service.SystemSettingModelServiceImpl.6
            public void onSuccessHandler(ApkUpgrade apkUpgrade) throws Exception {
                SystemConfigMrg.INSTANCE.setApkUpgrade(apkUpgrade);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(apkUpgrade);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                SystemConfigMrg.INSTANCE.setApkUpgrade(null);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }
}
