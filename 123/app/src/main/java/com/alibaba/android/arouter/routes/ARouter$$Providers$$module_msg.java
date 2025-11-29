package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.msg.app.service.MessageBizServiceImpl;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Providers$$module_msg implements IProviderGroup {
    @Override // com.alibaba.android.arouter.facade.template.IProviderGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("com.seven.movie.commonservice.message.service.MessageBizService", RouteMeta.build(RouteType.PROVIDER, MessageBizServiceImpl.class, RouterHub.RedPointComponent.RED_POINT_BIZ_SERVICE, "red", null, -1, Integer.MIN_VALUE));
    }
}
