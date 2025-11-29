package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.live.app.service.LiveBizServiceImpl;
import com.seven.movie.live.app.service.LiveModelServiceImpl;
import com.seven.movie.live.mvp.p091ui.activity.MyLiveInfoActivity;
import com.seven.movie.live.mvp.p091ui.fragment.HLiveHomeFragment;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Group$$live implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(RouterHub.Live.HOME, RouteMeta.build(RouteType.FRAGMENT, HLiveHomeFragment.class, "/live/hlivehomefragment", "live", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.Live.MY_LIVE, RouteMeta.build(RouteType.ACTIVITY, MyLiveInfoActivity.class, "/live/myliveinfoactivity", "live", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.LiveComponent.LIVE_BIZ_SERVICE, RouteMeta.build(RouteType.PROVIDER, LiveBizServiceImpl.class, "/live/service/livebizserviceimpl", "live", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.LiveComponent.LIVE_MODEL_SERVICE, RouteMeta.build(RouteType.PROVIDER, LiveModelServiceImpl.class, "/live/service/livemodelserviceimpl", "live", null, -1, Integer.MIN_VALUE));
    }
}
