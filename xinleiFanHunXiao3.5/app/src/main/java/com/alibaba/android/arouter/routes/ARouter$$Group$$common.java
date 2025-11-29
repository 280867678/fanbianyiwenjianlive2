package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.share.mvp.p103ui.activity.PayHelperActivity;
import com.seven.movie.share.mvp.p103ui.fragment.NormalWebFragment;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Group$$common implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(RouterHub.COMMON_WEB, RouteMeta.build(RouteType.FRAGMENT, NormalWebFragment.class, "/common/normalwebfragment", "common", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.SHARE_PAY_HELPER, RouteMeta.build(RouteType.ACTIVITY, PayHelperActivity.class, "/common/payhelperactivity", "common", null, -1, Integer.MIN_VALUE));
    }
}
