package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.facebook.common.util.UriUtil;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.content.app.service.ContentModelServiceImpl;
import com.seven.movie.content.mvp.p075ui.fragment.MyCollectFragment;
import com.seven.movie.content.mvp.p075ui.fragment.VideoCollectFragment;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Group$$content implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(RouterHub.ContentComponent.CONTENT_SERVICE, RouteMeta.build(RouteType.PROVIDER, ContentModelServiceImpl.class, "/content/contentmodelservice", UriUtil.LOCAL_CONTENT_SCHEME, null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.ContentComponent.CONTENT_COLLECT, RouteMeta.build(RouteType.FRAGMENT, MyCollectFragment.class, "/content/mycollectfragment", UriUtil.LOCAL_CONTENT_SCHEME, null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.ContentComponent.CONTENT_VIDEO_COLLECT, RouteMeta.build(RouteType.FRAGMENT, VideoCollectFragment.class, "/content/videocollectfragment", UriUtil.LOCAL_CONTENT_SCHEME, null, -1, Integer.MIN_VALUE));
    }
}
