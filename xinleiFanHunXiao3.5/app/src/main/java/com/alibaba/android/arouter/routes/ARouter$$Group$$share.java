package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.share.mvp.model.api.service.ShareBizServiceImpl;
import com.seven.movie.share.mvp.model.api.service.ShareModelServiceImpl;
import com.seven.movie.share.mvp.p103ui.activity.NormalWebViewActivity;
import com.seven.movie.share.mvp.p103ui.activity.ShareWebViewActivity;
import com.seven.movie.share.mvp.p103ui.fragment.ShareWebviewFragment;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Group$$share implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(RouterHub.SHARE_NORMAL_ACTIVITY_WEB, RouteMeta.build(RouteType.ACTIVITY, NormalWebViewActivity.class, "/share/normalwebviewactivity", "share", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.SHARE_ACTIVITY_WEB, RouteMeta.build(RouteType.ACTIVITY, ShareWebViewActivity.class, "/share/sharewebviewactivity", "share", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.SHARE_FRAGMENT_WEB, RouteMeta.build(RouteType.FRAGMENT, ShareWebviewFragment.class, "/share/sharewebviewnewfragment", "share", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.ShareComponent.BIZ, RouteMeta.build(RouteType.PROVIDER, ShareBizServiceImpl.class, "/share/service/sharebizserviceimpl", "share", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.ShareComponent.MODEL, RouteMeta.build(RouteType.PROVIDER, ShareModelServiceImpl.class, "/share/service/sharemodelserviceimpl", "share", null, -1, Integer.MIN_VALUE));
    }
}
