package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.seven.movie.commonres.utils.OpenInstallDataUtils;
import com.seven.movie.commonsdk.core.RouterHub.GameComponent;
import com.seven.movie.game.app.GameBizModelServiceImpl;
import com.seven.movie.game.app.GameModelServiceImpl;
import java.util.Map;

public class ARouter$$Providers$$module_game implements IProviderGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("com.seven.movie.commonservice.game.service.GameBizService", RouteMeta.build(RouteType.PROVIDER, GameBizModelServiceImpl.class, GameComponent.GAME_CENTER_BIZ_MODEL_SERVICE, OpenInstallDataUtils.GAME, null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.game.service.GameModelService", RouteMeta.build(RouteType.PROVIDER, GameModelServiceImpl.class, GameComponent.GAME_CENTER_MODEL_SERVICE, OpenInstallDataUtils.GAME, null, -1, Integer.MIN_VALUE));
    }
}
