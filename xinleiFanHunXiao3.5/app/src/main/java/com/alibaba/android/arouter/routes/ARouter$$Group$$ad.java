package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.p060ad.app.service.ADBizServiceImpl;
import com.seven.movie.p060ad.app.service.ADModelServiceImpl;
import com.seven.movie.p060ad.app.service.MarqueeServiceImpl;
import com.seven.movie.p060ad.app.service.NoticeBizServiceImpl;
import com.seven.movie.p060ad.app.service.NoticeMessageBizServiceImpl;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Group$$ad implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(RouterHub.ADComponent.FETCH_AD_MODEL_SERVICE, RouteMeta.build(RouteType.PROVIDER, ADModelServiceImpl.class, "/ad/service/admodelservice", "ad", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.ADComponent.FETCH_AD_SERVICE, RouteMeta.build(RouteType.PROVIDER, ADBizServiceImpl.class, "/ad/service/adservice", "ad", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.ADComponent.FETCH_MARQUEE_SERVICE, RouteMeta.build(RouteType.PROVIDER, MarqueeServiceImpl.class, "/ad/service/marqueeserviceimpl", "ad", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.ADComponent.FETCH_NOTICE_SERVICE, RouteMeta.build(RouteType.PROVIDER, NoticeBizServiceImpl.class, "/ad/service/noticebizservice", "ad", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.ADComponent.FETCH_NOTICE_MESSAGE_SERVICE, RouteMeta.build(RouteType.PROVIDER, NoticeMessageBizServiceImpl.class, "/ad/service/noticemessagebizservice", "ad", null, -1, Integer.MIN_VALUE));
    }
}
