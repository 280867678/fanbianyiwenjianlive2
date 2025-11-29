package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.seven.movie.cachemovie.app.service.CacheServiceImpl;
import com.seven.movie.cachemovie.mvp.p065ui.activity.MyCacheActivity;
import com.seven.movie.commonsdk.core.RouterHub;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Group$$cache implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(RouterHub.CacheComponent.CACHE_MY_CACHE, RouteMeta.build(RouteType.ACTIVITY, MyCacheActivity.class, "/cache/mycacheactivity", "cache", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.CacheComponent.CACHE_SERVICE, RouteMeta.build(RouteType.PROVIDER, CacheServiceImpl.class, "/cache/service/cacheservice", "cache", null, -1, Integer.MIN_VALUE));
    }
}
