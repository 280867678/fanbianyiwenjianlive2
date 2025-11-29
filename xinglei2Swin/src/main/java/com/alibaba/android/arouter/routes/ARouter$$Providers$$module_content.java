package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.facebook.common.util.UriUtil;
import com.seven.movie.commonsdk.core.RouterHub.ContentComponent;
import com.seven.movie.content.app.service.ContentModelServiceImpl;
import java.util.Map;

public class ARouter$$Providers$$module_content implements IProviderGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("com.seven.movie.commonservice.content.service.ContentModelService", RouteMeta.build(RouteType.PROVIDER, ContentModelServiceImpl.class, ContentComponent.CONTENT_SERVICE, UriUtil.LOCAL_CONTENT_SCHEME, null, -1, Integer.MIN_VALUE));
    }
}
