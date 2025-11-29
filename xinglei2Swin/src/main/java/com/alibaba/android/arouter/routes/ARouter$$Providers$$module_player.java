package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.seven.movie.commonsdk.core.RouterHub.PlayerComponent;
import com.seven.movie.player.app.service.PlayerBizServiceImpl;
import com.seven.movie.player.app.service.PlayerModelServiceImpl;
import java.util.Map;

public class ARouter$$Providers$$module_player implements IProviderGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("com.seven.movie.commonservice.ad.service.PlayerBizService", RouteMeta.build(RouteType.PROVIDER, PlayerBizServiceImpl.class, PlayerComponent.PLAYER_BIZ_SERVICE, "player", null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.ad.service.PlayerModelService", RouteMeta.build(RouteType.PROVIDER, PlayerModelServiceImpl.class, PlayerComponent.PLAYER_SERVICE, "player", null, -1, Integer.MIN_VALUE));
    }
}
