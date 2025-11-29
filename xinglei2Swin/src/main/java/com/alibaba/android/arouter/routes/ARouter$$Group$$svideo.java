package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.core.RouterHub.SVideoComponent;
import com.seven.movie.commonsdk.core.RouterHub.SearchComponent;
import com.seven.movie.commonservice.api.ApiConstant.SEARCH_RESULT;
import com.seven.movie.svideo.app.service.SubscribeUserServiceImpl;
import com.seven.movie.svideo.app.service.SvOprateServiceImpl;
import com.seven.movie.svideo.mvp.ui.fragment.SVideoCollectFragment;
import com.seven.movie.svideo.mvp.ui.fragment.SVideoSearchFilterFragment;
import com.seven.movie.svideo.mvp.ui.fragment.SVideoSearchResultFragment;
import com.seven.movie.svideo.mvp.ui.fragment.SearchResultLongVideoFilterFragment;
import com.seven.movie.svideo.mvp.ui.fragment.SearchResultLongVideoFragment;
import java.util.Map;

public class ARouter$$Group$$svideo implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(RouterHub.SVIDEO_COLLECT_FRAGMENT, RouteMeta.build(RouteType.FRAGMENT, SVideoCollectFragment.class, "/svideo/svideocollectfragment", SEARCH_RESULT.SVIDEO, null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.SVIDEO_SEARCH_FILTER_FRAGMENT, RouteMeta.build(RouteType.FRAGMENT, SVideoSearchFilterFragment.class, "/svideo/svideosearchfilterfragment", SEARCH_RESULT.SVIDEO, null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.SVIDEO_SEARCH_RESULT_FRAGMENT, RouteMeta.build(RouteType.FRAGMENT, SVideoSearchResultFragment.class, "/svideo/svideosearchresultfragment", SEARCH_RESULT.SVIDEO, null, -1, Integer.MIN_VALUE));
        map.put("/svideo/SearchResultLongVideoFilterFragment", RouteMeta.build(RouteType.FRAGMENT, SearchResultLongVideoFilterFragment.class, "/svideo/searchresultlongvideofilterfragment", SEARCH_RESULT.SVIDEO, null, -1, Integer.MIN_VALUE));
        map.put(SearchComponent.SEARCH_RESULT_LV, RouteMeta.build(RouteType.FRAGMENT, SearchResultLongVideoFragment.class, "/svideo/searchresultlongvideofragment", SEARCH_RESULT.SVIDEO, null, -1, Integer.MIN_VALUE));
        map.put(SVideoComponent.SUBSCRIBE_USER_SERVICE, RouteMeta.build(RouteType.PROVIDER, SubscribeUserServiceImpl.class, "/svideo/service/subscribeuserserviceimpl", SEARCH_RESULT.SVIDEO, null, -1, Integer.MIN_VALUE));
        map.put(SVideoComponent.SVIDEO_OPRATE_SERVICE, RouteMeta.build(RouteType.PROVIDER, SvOprateServiceImpl.class, "/svideo/service/svoprateserviceimpl", SEARCH_RESULT.SVIDEO, null, -1, Integer.MIN_VALUE));
    }
}
