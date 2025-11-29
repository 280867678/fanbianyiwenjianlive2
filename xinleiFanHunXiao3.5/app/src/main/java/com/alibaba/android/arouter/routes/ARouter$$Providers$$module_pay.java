package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.pay.app.service.PayModelServiceImpl;
import com.seven.movie.pay.app.service.PayPwServiceImpI;
import com.seven.movie.pay.app.service.PayServiceImpl;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Providers$$module_pay implements IProviderGroup {
    @Override // com.alibaba.android.arouter.facade.template.IProviderGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("com.seven.movie.commonservice.pay.service.PayModelService", RouteMeta.build(RouteType.PROVIDER, PayModelServiceImpl.class, RouterHub.PayComponent.PAY_MODEL_SERVICE, "pay", null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.pay.service.PayPwService", RouteMeta.build(RouteType.PROVIDER, PayPwServiceImpI.class, RouterHub.MODULE_PAY.PAY_PW_SERVICE, "pay", null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.pay.service.PayService", RouteMeta.build(RouteType.PROVIDER, PayServiceImpl.class, RouterHub.MODULE_PAY.PAY_SERVICE, "pay", null, -1, Integer.MIN_VALUE));
    }
}
