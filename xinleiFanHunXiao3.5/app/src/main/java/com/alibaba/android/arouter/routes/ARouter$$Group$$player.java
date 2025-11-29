package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.player.app.service.PlayerBizServiceImpl;
import com.seven.movie.player.app.service.PlayerModelServiceImpl;
import com.seven.movie.player.mvp.p099ui.activity.DetailPlayerActivity;
import com.seven.movie.player.mvp.p099ui.activity.LocalPlayerActivity;
import com.seven.movie.player.mvp.p099ui.activity.LongVideoDetailPlayerActivity;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Group$$player implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(RouterHub.PlayerComponent.PLAYER_DETAIL_ACTIVITY, RouteMeta.build(RouteType.ACTIVITY, DetailPlayerActivity.class, "/player/detailplayeractivity", "player", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.APP_LOCAL_PLAYER, RouteMeta.build(RouteType.ACTIVITY, LocalPlayerActivity.class, "/player/localplayeractivity", "player", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.APP_LONG_VIDEO_REVIEW_DETAIL, RouteMeta.build(RouteType.ACTIVITY, LongVideoDetailPlayerActivity.class, "/player/longvideodetailplayeractivity", "player", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.PlayerComponent.PLAYER_BIZ_SERVICE, RouteMeta.build(RouteType.PROVIDER, PlayerBizServiceImpl.class, "/player/service/playerbizservice", "player", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.PlayerComponent.PLAYER_SERVICE, RouteMeta.build(RouteType.PROVIDER, PlayerModelServiceImpl.class, "/player/service/playerservice", "player", null, -1, Integer.MIN_VALUE));
    }
}
