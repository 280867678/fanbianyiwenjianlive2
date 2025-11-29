package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.seven.movie.commonsdk.core.RouterHub.RedPointComponent;
import com.seven.movie.msg.app.service.MessageBizServiceImpl;
import java.util.Map;

public class ARouter$$Group$$red implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(RedPointComponent.RED_POINT_BIZ_SERVICE, RouteMeta.build(RouteType.PROVIDER, MessageBizServiceImpl.class, "/red/service/messagebizserviceimpl", "red", null, -1, Integer.MIN_VALUE));
    }
}
