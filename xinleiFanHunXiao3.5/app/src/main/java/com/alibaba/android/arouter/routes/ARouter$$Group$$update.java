package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.update.app.service.UpdateServiceImpl;
import com.seven.movie.update.app.service.UpgradeServiceImpl;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Group$$update implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(RouterHub.UpdateComponent.UPDATE_SERVICE, RouteMeta.build(RouteType.PROVIDER, UpdateServiceImpl.class, "/update/service/updateservice", "update", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.UpdateComponent.UPGRADE_SERVICE, RouteMeta.build(RouteType.PROVIDER, UpgradeServiceImpl.class, "/update/service/upgradeservice", "update", null, -1, Integer.MIN_VALUE));
    }
}
