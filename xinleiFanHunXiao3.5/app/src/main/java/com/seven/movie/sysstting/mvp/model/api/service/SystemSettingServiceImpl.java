package com.seven.movie.sysstting.mvp.model.api.service;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.TimeUtils;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commondata.redpoint.BadgeManager;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Singleton;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.HModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.p069ad.service.ADBizService;
import com.seven.movie.commonservice.systemsetting.service.SystemSettingModelService;
import com.seven.movie.commonservice.systemsetting.service.SystemSettingService;
import com.seven.movie.commonservice.user.bean.RedCountp;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import io.reactivex.ObservableTransformer;
import java.util.List;
import java.util.Map;
import org.simple.eventbus.EventBus;

@Route(name = "配置信息", path = RouterHub.SystemSettingComponent.SYSTEM_SETTING_SERVICE)
/* loaded from: classes5.dex */
public class SystemSettingServiceImpl extends HModelService implements SystemSettingService {
    ADBizService mADBizService;
    SystemSettingModelService mSystemSettingModelService;
    UserModelService userModelService;
    private boolean isUpdateSuccess = true;
    private boolean isNotice = true;
    private boolean isUserDetail = false;

    @Override // com.seven.movie.commonservice.common.HModelService, com.seven.movie.commonservice.common.ModelService
    public void initModelService(IRepositoryManager iRepositoryManager) {
        super.initModelService(iRepositoryManager);
        this.userModelService = (UserModelService) ARouterUtils.convertServiceForUri(RouterHub.USER_MODEL_SERVICE);
        this.mSystemSettingModelService = (SystemSettingModelService) ARouterUtils.convertServiceForUri(RouterHub.SystemSettingComponent.SYSTEM_SETTING_MODEL_SERVICE);
        this.mADBizService = (ADBizService) ARouterUtils.convertServiceForUri(RouterHub.ADComponent.FETCH_AD_SERVICE);
        this.userModelService.initModelService(this.mRepositoryManager);
        this.mSystemSettingModelService.initModelService(this.mRepositoryManager);
    }

    @Override // com.seven.movie.commonservice.systemsetting.service.SystemSettingService
    public void initSystemSettingInfo(ObservableTransformer observableTransformer) {
        fetchBrandInfo(observableTransformer);
    }

    public void fetchBrandInfo(ObservableTransformer observableTransformer) {
        refreshRedPoint(observableTransformer);
    }

    public void fetchMessageInfo(ObservableTransformer observableTransformer) {
        this.userModelService.getMsgRedDot(observableTransformer, new NetModelCallback<Map<String, Integer>>() { // from class: com.seven.movie.sysstting.mvp.model.api.service.SystemSettingServiceImpl.1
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

    public void fetchRedCountp(ObservableTransformer observableTransformer) {
        this.userModelService.getRedCountInfo(observableTransformer, new NetModelCallback<RedCountp>() { // from class: com.seven.movie.sysstting.mvp.model.api.service.SystemSettingServiceImpl.2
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

    public void showFindRedPoint() {
        if (!ChannelInfoMgr.isUniversalPromotionSwitch()) {
            List<PBootADs> fetchADByKey = this.mADBizService.fetchADByKey(ADBizService.AD_TYPE_KEY_DISCOVERY_COLUMN);
            if (fetchADByKey != null && fetchADByKey.size() > 0) {
                ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addCategory(102);
            }
            if (TimeUtils.isToday(SessionManager.getDefault().getAdLastTime()) || ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(102).getCount() == 0) {
                ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(102);
                EventBus.getDefault().post(true, EventBusHub.RED.FIND);
                return;
            }
            EventBus.getDefault().post(true, EventBusHub.RED.FIND);
        }
    }

    public void refreshRedPoint(ObservableTransformer observableTransformer) {
        fetchMessageInfo(observableTransformer);
        fetchRedCountp(observableTransformer);
        showFindRedPoint();
    }
}
