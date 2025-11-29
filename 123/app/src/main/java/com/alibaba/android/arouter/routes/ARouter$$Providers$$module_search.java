package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.search.app.service.SearchServiceImpl;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Providers$$module_search implements IProviderGroup {
    @Override // com.alibaba.android.arouter.facade.template.IProviderGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("com.seven.movie.commonservice.search.service.SearchService", RouteMeta.build(RouteType.PROVIDER, SearchServiceImpl.class, RouterHub.SEARCH_SERVICE, ConstantUtils.ROUTER_TYPE_SEARCH, null, -1, Integer.MIN_VALUE));
    }
}
