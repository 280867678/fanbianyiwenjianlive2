package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.seven.movie.commonsdk.core.RouterHub.SearchComponent;
import com.seven.movie.player.app.service.FileCacheServiceImpl;
import java.util.Map;

public class ARouter$$Group$$search_like implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(SearchComponent.SEARCH_LIKE_SERVICE, RouteMeta.build(RouteType.PROVIDER, FileCacheServiceImpl.class, "/search_like/service/searchlikeservice", "search_like", null, -1, Integer.MIN_VALUE));
    }
}
