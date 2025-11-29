package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.alipay.sdk.app.statistic.c;
import com.seven.movie.commonsdk.core.RouterHub.NetComponent;
import com.seven.movie.net.app.service.NetBizServiceImpl;
import com.seven.movie.net.app.service.NetModelServiceImpl;
import java.util.Map;

public class ARouter$$Group$$net implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(NetComponent.NET_BIZ_SERVICE, RouteMeta.build(RouteType.PROVIDER, NetBizServiceImpl.class, "/net/service/netbizservice", c.a, null, -1, Integer.MIN_VALUE));
        map.put(NetComponent.NET_MODEL_SERVICE, RouteMeta.build(RouteType.PROVIDER, NetModelServiceImpl.class, "/net/service/netmodelservice", c.a, null, -1, Integer.MIN_VALUE));
    }
}
