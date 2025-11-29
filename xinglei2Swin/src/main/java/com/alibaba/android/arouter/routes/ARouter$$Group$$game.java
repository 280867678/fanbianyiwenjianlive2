package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.seven.movie.commonres.utils.OpenInstallDataUtils;
import com.seven.movie.commonsdk.core.RouterHub.GameComponent;
import com.seven.movie.game.app.GameBizModelServiceImpl;
import com.seven.movie.game.app.GameModelServiceImpl;
import com.seven.movie.game.mvp.ui.activity.GameCenterHorizontalActivity;
import com.seven.movie.game.mvp.ui.activity.SearchGameActivity;
import java.util.Map;

public class ARouter$$Group$$game implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(GameComponent.GAME_CENTER_HORIZONTAL, RouteMeta.build(RouteType.ACTIVITY, GameCenterHorizontalActivity.class, "/game/gamecenterhorizontalactivity", OpenInstallDataUtils.GAME, null, -1, Integer.MIN_VALUE));
        map.put(GameComponent.GAME_CENTER_SEARCH, RouteMeta.build(RouteType.ACTIVITY, SearchGameActivity.class, "/game/searchgameactivity", OpenInstallDataUtils.GAME, null, -1, Integer.MIN_VALUE));
        map.put(GameComponent.GAME_CENTER_BIZ_MODEL_SERVICE, RouteMeta.build(RouteType.PROVIDER, GameBizModelServiceImpl.class, "/game/service/gamebizmodelserviceimpl", OpenInstallDataUtils.GAME, null, -1, Integer.MIN_VALUE));
        map.put(GameComponent.GAME_CENTER_MODEL_SERVICE, RouteMeta.build(RouteType.PROVIDER, GameModelServiceImpl.class, "/game/service/gamemodelserviceimpl", OpenInstallDataUtils.GAME, null, -1, Integer.MIN_VALUE));
    }
}
