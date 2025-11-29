package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.svideo.app.service.SubscribeUserServiceImpl;
import com.seven.movie.svideo.app.service.SvOprateServiceImpl;
import com.seven.movie.svideo.mvp.p109ui.fragment.SVideoCollectFragment;
import com.seven.movie.svideo.mvp.p109ui.fragment.SVideoSearchFilterFragment;
import com.seven.movie.svideo.mvp.p109ui.fragment.SVideoSearchResultFragment;
import com.seven.movie.svideo.mvp.p109ui.fragment.SearchResultLongVideoFilterFragment;
import com.seven.movie.svideo.mvp.p109ui.fragment.SearchResultLongVideoFragment;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Group$$svideo implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(RouterHub.SVIDEO_COLLECT_FRAGMENT, RouteMeta.build(RouteType.FRAGMENT, SVideoCollectFragment.class, "/svideo/svideocollectfragment", ApiConstant.SEARCH_RESULT.SVIDEO, null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.SVIDEO_SEARCH_FILTER_FRAGMENT, RouteMeta.build(RouteType.FRAGMENT, SVideoSearchFilterFragment.class, "/svideo/svideosearchfilterfragment", ApiConstant.SEARCH_RESULT.SVIDEO, null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.SVIDEO_SEARCH_RESULT_FRAGMENT, RouteMeta.build(RouteType.FRAGMENT, SVideoSearchResultFragment.class, "/svideo/svideosearchresultfragment", ApiConstant.SEARCH_RESULT.SVIDEO, null, -1, Integer.MIN_VALUE));
        map.put("/svideo/SearchResultLongVideoFilterFragment", RouteMeta.build(RouteType.FRAGMENT, SearchResultLongVideoFilterFragment.class, "/svideo/searchresultlongvideofilterfragment", ApiConstant.SEARCH_RESULT.SVIDEO, null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.SearchComponent.SEARCH_RESULT_LV, RouteMeta.build(RouteType.FRAGMENT, SearchResultLongVideoFragment.class, "/svideo/searchresultlongvideofragment", ApiConstant.SEARCH_RESULT.SVIDEO, null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.SVideoComponent.SUBSCRIBE_USER_SERVICE, RouteMeta.build(RouteType.PROVIDER, SubscribeUserServiceImpl.class, "/svideo/service/subscribeuserserviceimpl", ApiConstant.SEARCH_RESULT.SVIDEO, null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.SVideoComponent.SVIDEO_OPRATE_SERVICE, RouteMeta.build(RouteType.PROVIDER, SvOprateServiceImpl.class, "/svideo/service/svoprateserviceimpl", ApiConstant.SEARCH_RESULT.SVIDEO, null, -1, Integer.MIN_VALUE));
    }
}
