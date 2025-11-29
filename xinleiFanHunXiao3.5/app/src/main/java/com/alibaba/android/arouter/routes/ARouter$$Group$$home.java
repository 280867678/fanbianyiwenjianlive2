package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.home.mvp.p080ui.fragment.ColumnFlowFragment;
import com.seven.movie.home.mvp.p080ui.fragment.ColumnFragment;
import com.seven.movie.home.mvp.p080ui.fragment.ColumnUpFragment;
import com.seven.movie.home.mvp.p080ui.fragment.GroupMoreFlowFragment;
import com.seven.movie.home.mvp.p080ui.fragment.HomeFragment;
import com.seven.movie.home.mvp.p080ui.fragment.NewerHomeFragment;
import com.seven.movie.home.mvp.p080ui.fragment.PersonalChannelFragment;
import com.seven.movie.home.mvp.p080ui.fragment.VideoInfoFragment;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Group$$home implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(RouterHub.HomeComponent.HOME_GROUP_COLUMN_FLOW_FRAGMENT, RouteMeta.build(RouteType.FRAGMENT, ColumnFlowFragment.class, "/home/columnflowfragment", "home", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.HomeComponent.HOME_GROUP_COLUMN_FRAGMENT, RouteMeta.build(RouteType.FRAGMENT, ColumnFragment.class, "/home/columnfragment", "home", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.HomeComponent.HOME_GROUP_COLUMN_UP_FRAGMENT, RouteMeta.build(RouteType.FRAGMENT, ColumnUpFragment.class, "/home/columnupfragment", "home", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.HomeComponent.HOME_GROUP_MOREFLOW_FRAGMENT, RouteMeta.build(RouteType.FRAGMENT, GroupMoreFlowFragment.class, "/home/groupmoreflowfragment", "home", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.HomeComponent.HOME_FRAGMENT, RouteMeta.build(RouteType.FRAGMENT, HomeFragment.class, "/home/homefragment", "home", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.HomeComponent.NEWER_HOME_FRAGMENT, RouteMeta.build(RouteType.FRAGMENT, NewerHomeFragment.class, "/home/newerhomefragment", "home", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.HomeComponent.HOME_GROUP_CHANNEL_FRAGMENT, RouteMeta.build(RouteType.FRAGMENT, PersonalChannelFragment.class, "/home/personalchannelfragment", "home", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.HomeComponent.ACTRESS_VIDEO_INFO_FRAGMENT, RouteMeta.build(RouteType.FRAGMENT, VideoInfoFragment.class, "/home/videoinfofragment", "home", null, -1, Integer.MIN_VALUE));
    }
}
