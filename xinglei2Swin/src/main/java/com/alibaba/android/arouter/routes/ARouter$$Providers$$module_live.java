package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.seven.movie.commonsdk.core.RouterHub.LiveComponent;
import com.seven.movie.live.app.service.LiveBizServiceImpl;
import com.seven.movie.live.app.service.LiveModelServiceImpl;
import java.util.Map;

public class ARouter$$Providers$$module_live implements IProviderGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("com.seven.movie.commonservice.live.service.LiveBizService", RouteMeta.build(RouteType.PROVIDER, LiveBizServiceImpl.class, LiveComponent.LIVE_BIZ_SERVICE, "live", null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.live.service.LiveModelService", RouteMeta.build(RouteType.PROVIDER, LiveModelServiceImpl.class, LiveComponent.LIVE_MODEL_SERVICE, "live", null, -1, Integer.MIN_VALUE));
    }
}
