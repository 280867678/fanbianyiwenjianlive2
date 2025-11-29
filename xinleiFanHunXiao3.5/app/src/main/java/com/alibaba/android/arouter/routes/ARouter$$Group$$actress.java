package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.seven.movie.actress.mvp.p059ui.activity.ActressDetailActivity;
import com.seven.movie.actress.mvp.p059ui.fragment.ActressClassifyFragment;
import com.seven.movie.actress.mvp.p059ui.fragment.ActressCollectFragment;
import com.seven.movie.actress.mvp.p059ui.fragment.ActressInfoAllAvNewFragment;
import com.seven.movie.actress.mvp.p059ui.fragment.ActressInfoFragment;
import com.seven.movie.actress.mvp.p059ui.fragment.ActressInfoNewFragment;
import com.seven.movie.actress.mvp.p059ui.fragment.MostPlayFragment;
import com.seven.movie.commonsdk.core.RouterHub;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Group$$actress implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(RouterHub.ACTRESS_CLASSIFY_FRAGMENT, RouteMeta.build(RouteType.FRAGMENT, ActressClassifyFragment.class, "/actress/actressclassifyfragment", "actress", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.ACTRESS_CLASSIFY_NEW_FRAGMENT, RouteMeta.build(RouteType.FRAGMENT, ActressInfoNewFragment.class, "/actress/actressclassifynewfragment", "actress", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.ACTRESS_COLLECT_FRAGMENT, RouteMeta.build(RouteType.FRAGMENT, ActressCollectFragment.class, "/actress/actresscollectfragment", "actress", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.ACTRESS_CLASSIFY_DETAIL_ACTIVITY, RouteMeta.build(RouteType.ACTIVITY, ActressDetailActivity.class, "/actress/actressdetailactivity", "actress", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.ACTRESS_CLASSIFY_ALL_DETAIL_ACTIVITY, RouteMeta.build(RouteType.FRAGMENT, ActressInfoAllAvNewFragment.class, "/actress/actressinfoallavnewfragment", "actress", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.ACTRESS_ACTRESS_INFO, RouteMeta.build(RouteType.FRAGMENT, ActressInfoFragment.class, "/actress/actressinfofragment", "actress", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.ACTRESS_MOST_PLAY, RouteMeta.build(RouteType.FRAGMENT, MostPlayFragment.class, "/actress/mostplayfragment", "actress", null, -1, Integer.MIN_VALUE));
    }
}
