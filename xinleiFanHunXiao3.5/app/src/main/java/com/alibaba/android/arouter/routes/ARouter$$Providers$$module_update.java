package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.update.app.service.UpdateServiceImpl;
import com.seven.movie.update.app.service.UpgradeServiceImpl;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Providers$$module_update implements IProviderGroup {
    @Override // com.alibaba.android.arouter.facade.template.IProviderGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("com.seven.movie.commonservice.update.service.UpdateService", RouteMeta.build(RouteType.PROVIDER, UpdateServiceImpl.class, RouterHub.UpdateComponent.UPDATE_SERVICE, "update", null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.update.service.UpgradeService", RouteMeta.build(RouteType.PROVIDER, UpgradeServiceImpl.class, RouterHub.UpdateComponent.UPGRADE_SERVICE, "update", null, -1, Integer.MIN_VALUE));
    }
}
