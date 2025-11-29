package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.player.app.service.FileCacheServiceImpl;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Group$$search_like implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(RouterHub.SearchComponent.SEARCH_LIKE_SERVICE, RouteMeta.build(RouteType.PROVIDER, FileCacheServiceImpl.class, "/search_like/service/searchlikeservice", "search_like", null, -1, Integer.MIN_VALUE));
    }
}
