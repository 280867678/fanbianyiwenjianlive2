package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.seven.movie.commonsdk.core.RouterHub.SVideoComponent;
import com.seven.movie.commonservice.api.ApiConstant.SEARCH_RESULT;
import com.seven.movie.svideo.app.service.SubscribeUserServiceImpl;
import com.seven.movie.svideo.app.service.SvOprateServiceImpl;
import java.util.Map;

public class ARouter$$Providers$$module_svideo implements IProviderGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("com.seven.movie.commonservice.svideo.service.SubscribeUsersService", RouteMeta.build(RouteType.PROVIDER, SubscribeUserServiceImpl.class, SVideoComponent.SUBSCRIBE_USER_SERVICE, SEARCH_RESULT.SVIDEO, null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.svideo.service.SvOprateService", RouteMeta.build(RouteType.PROVIDER, SvOprateServiceImpl.class, SVideoComponent.SVIDEO_OPRATE_SERVICE, SEARCH_RESULT.SVIDEO, null, -1, Integer.MIN_VALUE));
    }
}
