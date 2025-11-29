package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.hotfix.app.service.HotfixBizServiceImpl;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Group$$hotfix implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(RouterHub.HotfixComponent.BIZ_SERVICE, RouteMeta.build(RouteType.PROVIDER, HotfixBizServiceImpl.class, "/hotfix/service/hotfixbizserviceimpl", "hotfix", null, -1, Integer.MIN_VALUE));
    }
}
