package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.seven.movie.comment.app.service.CommentModelServiceImpl;
import com.seven.movie.commonsdk.core.RouterHub;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Group$$comment implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(RouterHub.COMMENT_MODEL_SERVICE, RouteMeta.build(RouteType.PROVIDER, CommentModelServiceImpl.class, "/comment/commentmodelserviceimpl", "comment", null, -1, Integer.MIN_VALUE));
    }
}
