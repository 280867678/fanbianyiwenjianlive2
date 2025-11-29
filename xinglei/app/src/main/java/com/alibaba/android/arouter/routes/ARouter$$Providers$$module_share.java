package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.share.mvp.model.api.service.ShareBizServiceImpl;
import com.seven.movie.share.mvp.model.api.service.ShareModelServiceImpl;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Providers$$module_share implements IProviderGroup {
    @Override // com.alibaba.android.arouter.facade.template.IProviderGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("com.seven.movie.commonservice.share.service.ShareBizService", RouteMeta.build(RouteType.PROVIDER, ShareBizServiceImpl.class, RouterHub.ShareComponent.BIZ, "share", null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.share.service.ShareModelService", RouteMeta.build(RouteType.PROVIDER, ShareModelServiceImpl.class, RouterHub.ShareComponent.MODEL, "share", null, -1, Integer.MIN_VALUE));
    }
}
