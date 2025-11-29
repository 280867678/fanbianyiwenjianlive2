package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.p060ad.app.service.ADBizServiceImpl;
import com.seven.movie.p060ad.app.service.ADModelServiceImpl;
import com.seven.movie.p060ad.app.service.MarqueeServiceImpl;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Providers$$module_ad implements IProviderGroup {
    @Override // com.alibaba.android.arouter.facade.template.IProviderGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("com.seven.movie.commonservice.ad.service.ADModelService", RouteMeta.build(RouteType.PROVIDER, ADModelServiceImpl.class, RouterHub.ADComponent.FETCH_AD_MODEL_SERVICE, "ad", null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.ad.service.ADBizService", RouteMeta.build(RouteType.PROVIDER, ADBizServiceImpl.class, RouterHub.ADComponent.FETCH_AD_SERVICE, "ad", null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.ad.service.MarqueeService", RouteMeta.build(RouteType.PROVIDER, MarqueeServiceImpl.class, RouterHub.ADComponent.FETCH_MARQUEE_SERVICE, "ad", null, -1, Integer.MIN_VALUE));
    }
}
