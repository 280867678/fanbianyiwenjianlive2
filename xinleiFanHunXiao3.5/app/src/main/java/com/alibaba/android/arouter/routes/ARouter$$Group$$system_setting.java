package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.sysstting.app.service.SystemSettingModelServiceImpl;
import com.seven.movie.sysstting.mvp.model.api.service.SystemSettingServiceImpl;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Group$$system_setting implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(RouterHub.SystemSettingComponent.SYSTEM_SETTING_MODEL_SERVICE, RouteMeta.build(RouteType.PROVIDER, SystemSettingModelServiceImpl.class, "/system_setting/service/systemsettingmodelserviceimpl", "system_setting", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.SystemSettingComponent.SYSTEM_SETTING_SERVICE, RouteMeta.build(RouteType.PROVIDER, SystemSettingServiceImpl.class, "/system_setting/service/systemsettingserviceimpl", "system_setting", null, -1, Integer.MIN_VALUE));
    }
}
