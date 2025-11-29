package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.seven.movie.ad.app.service.ADBizServiceImpl;
import com.seven.movie.ad.app.service.ADModelServiceImpl;
import com.seven.movie.ad.app.service.MarqueeServiceImpl;
import com.seven.movie.commonsdk.core.RouterHub.ADComponent;
import java.util.Map;

public class ARouter$$Providers$$module_ad implements IProviderGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("com.seven.movie.commonservice.ad.service.ADModelService", RouteMeta.build(RouteType.PROVIDER, ADModelServiceImpl.class, ADComponent.FETCH_AD_MODEL_SERVICE, "ad", null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.ad.service.ADBizService", RouteMeta.build(RouteType.PROVIDER, ADBizServiceImpl.class, ADComponent.FETCH_AD_SERVICE, "ad", null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.ad.service.MarqueeService", RouteMeta.build(RouteType.PROVIDER, MarqueeServiceImpl.class, ADComponent.FETCH_MARQUEE_SERVICE, "ad", null, -1, Integer.MIN_VALUE));
    }
}
