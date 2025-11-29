package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.imgsearch.mvp.p089ui.fragment.ImgSearchResultFragment;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Group$$img implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(RouterHub.SearchComponent.IMG_SEARCH_RESULT_FRAGMENT, RouteMeta.build(RouteType.FRAGMENT, ImgSearchResultFragment.class, "/img/search/imgsearchresultfragment", "img", null, -1, Integer.MIN_VALUE));
    }
}
