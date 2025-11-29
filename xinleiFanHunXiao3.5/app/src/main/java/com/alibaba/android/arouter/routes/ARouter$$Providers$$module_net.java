package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.alipay.sdk.app.statistic.C1000c;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.net.app.service.NetBizServiceImpl;
import com.seven.movie.net.app.service.NetModelServiceImpl;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Providers$$module_net implements IProviderGroup {
    @Override // com.alibaba.android.arouter.facade.template.IProviderGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("com.seven.movie.commonservice.net.service.NetBizService", RouteMeta.build(RouteType.PROVIDER, NetBizServiceImpl.class, RouterHub.NetComponent.NET_BIZ_SERVICE, C1000c.f354a, null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.net.service.NetModelService", RouteMeta.build(RouteType.PROVIDER, NetModelServiceImpl.class, RouterHub.NetComponent.NET_MODEL_SERVICE, C1000c.f354a, null, -1, Integer.MIN_VALUE));
    }
}
