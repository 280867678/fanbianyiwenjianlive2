package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.seven.movie.agent.app.service.AgentModelServiceImpl;
import com.seven.movie.agent.app.service.AgentServiceImpl;
import com.seven.movie.commonsdk.core.RouterHub;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Providers$$module_agent implements IProviderGroup {
    @Override // com.alibaba.android.arouter.facade.template.IProviderGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("com.seven.movie.commonservice.wallet.service.WalletModelService", RouteMeta.build(RouteType.PROVIDER, AgentModelServiceImpl.class, RouterHub.AgentComponent.AGRENT_MODEL_SERVICE, "agent", null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.wallet.service.WalletService", RouteMeta.build(RouteType.PROVIDER, AgentServiceImpl.class, RouterHub.AgentComponent.AGRENT_SERVICE, "agent", null, -1, Integer.MIN_VALUE));
    }
}
