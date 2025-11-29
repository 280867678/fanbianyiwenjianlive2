package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.smallweb.mvp.p105ui.activity.SmallWebActivity;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Group$$smallweb implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(RouterHub.SMALL_WEB_ACTIVITY, RouteMeta.build(RouteType.ACTIVITY, SmallWebActivity.class, "/smallweb/smallwebactivity", "smallweb", null, -1, Integer.MIN_VALUE));
    }
}
