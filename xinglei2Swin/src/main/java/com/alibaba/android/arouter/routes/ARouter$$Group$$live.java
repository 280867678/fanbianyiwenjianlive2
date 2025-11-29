package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.seven.movie.commonsdk.core.RouterHub.Live;
import com.seven.movie.commonsdk.core.RouterHub.LiveComponent;
import com.seven.movie.live.app.service.LiveBizServiceImpl;
import com.seven.movie.live.app.service.LiveModelServiceImpl;
import com.seven.movie.live.mvp.ui.activity.MyLiveInfoActivity;
import com.seven.movie.live.mvp.ui.fragment.HLiveHomeFragment;
import java.util.Map;

public class ARouter$$Group$$live implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(Live.HOME, RouteMeta.build(RouteType.FRAGMENT, HLiveHomeFragment.class, "/live/hlivehomefragment", "live", null, -1, Integer.MIN_VALUE));
        map.put(Live.MY_LIVE, RouteMeta.build(RouteType.ACTIVITY, MyLiveInfoActivity.class, "/live/myliveinfoactivity", "live", null, -1, Integer.MIN_VALUE));
        map.put(LiveComponent.LIVE_BIZ_SERVICE, RouteMeta.build(RouteType.PROVIDER, LiveBizServiceImpl.class, "/live/service/livebizserviceimpl", "live", null, -1, Integer.MIN_VALUE));
        map.put(LiveComponent.LIVE_MODEL_SERVICE, RouteMeta.build(RouteType.PROVIDER, LiveModelServiceImpl.class, "/live/service/livemodelserviceimpl", "live", null, -1, Integer.MIN_VALUE));
    }
}
