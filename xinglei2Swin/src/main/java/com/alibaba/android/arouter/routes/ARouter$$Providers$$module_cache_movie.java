package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.seven.movie.cachemovie.app.service.CacheServiceImpl;
import com.seven.movie.commonsdk.core.RouterHub.CacheComponent;
import java.util.Map;

public class ARouter$$Providers$$module_cache_movie implements IProviderGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("com.seven.movie.commonservice.cache.service.CacheService", RouteMeta.build(RouteType.PROVIDER, CacheServiceImpl.class, CacheComponent.CACHE_SERVICE, "cache", null, -1, Integer.MIN_VALUE));
    }
}
