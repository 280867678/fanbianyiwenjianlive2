package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.alipay.sdk.app.statistic.c;
import com.seven.movie.commonsdk.core.RouterHub.NetComponent;
import com.seven.movie.net.app.service.NetBizServiceImpl;
import com.seven.movie.net.app.service.NetModelServiceImpl;
import java.util.Map;

public class ARouter$$Providers$$module_net implements IProviderGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("com.seven.movie.commonservice.net.service.NetBizService", RouteMeta.build(RouteType.PROVIDER, NetBizServiceImpl.class, NetComponent.NET_BIZ_SERVICE, c.a, null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.net.service.NetModelService", RouteMeta.build(RouteType.PROVIDER, NetModelServiceImpl.class, NetComponent.NET_MODEL_SERVICE, c.a, null, -1, Integer.MIN_VALUE));
    }
}
