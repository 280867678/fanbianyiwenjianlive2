package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.player.app.service.PlayerBizServiceImpl;
import com.seven.movie.player.app.service.PlayerModelServiceImpl;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Providers$$module_player implements IProviderGroup {
    @Override // com.alibaba.android.arouter.facade.template.IProviderGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("com.seven.movie.commonservice.ad.service.PlayerBizService", RouteMeta.build(RouteType.PROVIDER, PlayerBizServiceImpl.class, RouterHub.PlayerComponent.PLAYER_BIZ_SERVICE, "player", null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.ad.service.PlayerModelService", RouteMeta.build(RouteType.PROVIDER, PlayerModelServiceImpl.class, RouterHub.PlayerComponent.PLAYER_SERVICE, "player", null, -1, Integer.MIN_VALUE));
    }
}
