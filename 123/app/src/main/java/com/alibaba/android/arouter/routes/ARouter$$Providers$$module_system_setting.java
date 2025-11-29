package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.sysstting.app.service.SystemSettingModelServiceImpl;
import com.seven.movie.sysstting.mvp.model.api.service.SystemSettingServiceImpl;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Providers$$module_system_setting implements IProviderGroup {
    @Override // com.alibaba.android.arouter.facade.template.IProviderGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("com.seven.movie.commonservice.systemsetting.service.SystemSettingModelService", RouteMeta.build(RouteType.PROVIDER, SystemSettingModelServiceImpl.class, RouterHub.SystemSettingComponent.SYSTEM_SETTING_MODEL_SERVICE, "system_setting", null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.systemsetting.service.SystemSettingService", RouteMeta.build(RouteType.PROVIDER, SystemSettingServiceImpl.class, RouterHub.SystemSettingComponent.SYSTEM_SETTING_SERVICE, "system_setting", null, -1, Integer.MIN_VALUE));
    }
}
