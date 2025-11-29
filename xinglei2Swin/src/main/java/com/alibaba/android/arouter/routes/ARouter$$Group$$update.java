package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.seven.movie.commonsdk.core.RouterHub.UpdateComponent;
import com.seven.movie.update.app.service.UpdateServiceImpl;
import com.seven.movie.update.app.service.UpgradeServiceImpl;
import java.util.Map;

public class ARouter$$Group$$update implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(UpdateComponent.UPDATE_SERVICE, RouteMeta.build(RouteType.PROVIDER, UpdateServiceImpl.class, "/update/service/updateservice", "update", null, -1, Integer.MIN_VALUE));
        map.put(UpdateComponent.UPGRADE_SERVICE, RouteMeta.build(RouteType.PROVIDER, UpgradeServiceImpl.class, "/update/service/upgradeservice", "update", null, -1, Integer.MIN_VALUE));
    }
}
