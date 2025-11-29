package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.operation.app.service.OperationBizServiceImpl;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Providers$$module_app_operation implements IProviderGroup {
    @Override // com.alibaba.android.arouter.facade.template.IProviderGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("com.seven.movie.commonservice.operation.service.OperationBizService", RouteMeta.build(RouteType.PROVIDER, OperationBizServiceImpl.class, RouterHub.OperationComponent.OPERATION_BIZ_SERVICE, "operation", null, -1, Integer.MIN_VALUE));
    }
}
