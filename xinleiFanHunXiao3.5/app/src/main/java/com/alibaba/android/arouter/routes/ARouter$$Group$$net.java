package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.alipay.sdk.app.statistic.C1000c;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.net.app.service.NetBizServiceImpl;
import com.seven.movie.net.app.service.NetModelServiceImpl;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Group$$net implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(RouterHub.NetComponent.NET_BIZ_SERVICE, RouteMeta.build(RouteType.PROVIDER, NetBizServiceImpl.class, "/net/service/netbizservice", C1000c.f354a, null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.NetComponent.NET_MODEL_SERVICE, RouteMeta.build(RouteType.PROVIDER, NetModelServiceImpl.class, "/net/service/netmodelservice", C1000c.f354a, null, -1, Integer.MIN_VALUE));
    }
}
