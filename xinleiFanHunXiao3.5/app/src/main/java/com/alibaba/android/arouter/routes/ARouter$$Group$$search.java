package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.search.app.service.SearchServiceImpl;
import com.seven.movie.search.mvp.p101ui.activity.ApplyMovieSearchActivity;
import com.seven.movie.search.mvp.p101ui.activity.SearchCommitQActivity;
import com.seven.movie.search.mvp.p101ui.activity.SearchMcnResultActivity;
import com.seven.movie.search.mvp.p101ui.fragment.SearchFilterFragment;
import com.seven.movie.search.mvp.p101ui.fragment.SearchNewFragment;
import com.seven.movie.search.mvp.p101ui.fragment.SearchResultNewFragment;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Group$$search implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(RouterHub.SEARCH_APPLY_MOVIE_ACTIVITY, RouteMeta.build(RouteType.ACTIVITY, ApplyMovieSearchActivity.class, "/search/applymoviesearchactivity", ConstantUtils.ROUTER_TYPE_SEARCH, null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.SEARCH_COMMIT_ACTIVITY, RouteMeta.build(RouteType.ACTIVITY, SearchCommitQActivity.class, "/search/searchcommitqactivity", ConstantUtils.ROUTER_TYPE_SEARCH, null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.SEARCH_FILTER, RouteMeta.build(RouteType.FRAGMENT, SearchFilterFragment.class, "/search/searchfilterfragment", ConstantUtils.ROUTER_TYPE_SEARCH, null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.SEARCH_MCN_RESULT_ACTIVITY, RouteMeta.build(RouteType.ACTIVITY, SearchMcnResultActivity.class, "/search/searchmcnresultactivity", ConstantUtils.ROUTER_TYPE_SEARCH, null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.SEARCH_SEARCH, RouteMeta.build(RouteType.FRAGMENT, SearchNewFragment.class, "/search/searchnewfragment", ConstantUtils.ROUTER_TYPE_SEARCH, null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.SEARCH_RESULT, RouteMeta.build(RouteType.FRAGMENT, SearchResultNewFragment.class, "/search/searchresultnewfragment", ConstantUtils.ROUTER_TYPE_SEARCH, null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.SEARCH_SERVICE, RouteMeta.build(RouteType.PROVIDER, SearchServiceImpl.class, "/search/searchserviceimpl", ConstantUtils.ROUTER_TYPE_SEARCH, null, -1, Integer.MIN_VALUE));
    }
}
