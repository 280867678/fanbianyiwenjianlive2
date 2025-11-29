package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.seven.movie.comment.app.service.CommentModelServiceImpl;
import com.seven.movie.commonsdk.core.RouterHub;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Providers$$module_comment implements IProviderGroup {
    @Override // com.alibaba.android.arouter.facade.template.IProviderGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("com.seven.movie.commonservice.comment.service.CommentModelService", RouteMeta.build(RouteType.PROVIDER, CommentModelServiceImpl.class, RouterHub.COMMENT_MODEL_SERVICE, "comment", null, -1, Integer.MIN_VALUE));
    }
}
