package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.seven.movie.commonsdk.core.RouterHub.CommunityComponent;
import com.seven.movie.community.app.service.CommunityBizServiceImpl;
import com.seven.movie.community.app.service.CommunityModelServiceImpl;
import java.util.Map;

public class ARouter$$Providers$$module_community implements IProviderGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("com.seven.movie.commonservice.community.service.CommunityBizService", RouteMeta.build(RouteType.PROVIDER, CommunityBizServiceImpl.class, CommunityComponent.COMMUNITY_BIZ_SERVICE, "community", null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.community.service.CommunityModelService", RouteMeta.build(RouteType.PROVIDER, CommunityModelServiceImpl.class, CommunityComponent.COMMUNITY_MODEL_SERVICE, "community", null, -1, Integer.MIN_VALUE));
    }
}
