package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.limit.cache.p342ui.page.dialogAct.NoNetworkDialogActivity;
import com.limit.cache.p342ui.page.dialogAct.NoticeDialogActivity;
import com.limit.cache.p342ui.page.login.LoginKmActivity;
import com.limit.cache.p342ui.page.main.UserMangerActivity;
import com.limit.cache.p342ui.page.mine.LocalVideoPlayActivity;
import com.limit.cache.p342ui.page.shortVideo.ShortVideoFragment;
import com.limit.cache.p342ui.page.vip.RechargeActivity;
import com.limit.cache.p342ui.page.vip.RechargeHistoryActivity;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Group$$app implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.ACTIVITY;
        map.put("/app/LocalVideoPlayActivity", RouteMeta.build(routeType, LocalVideoPlayActivity.class, "/app/localvideoplayactivity", "app", null, -1, Integer.MIN_VALUE));
        map.put("/app/LoginKmActivity", RouteMeta.build(routeType, LoginKmActivity.class, "/app/loginkmactivity", "app", null, -1, Integer.MIN_VALUE));
        map.put("/app/NoNetworkDialogActivity", RouteMeta.build(routeType, NoNetworkDialogActivity.class, "/app/nonetworkdialogactivity", "app", null, -1, Integer.MIN_VALUE));
        map.put("/app/NoticeDialogActivity", RouteMeta.build(routeType, NoticeDialogActivity.class, "/app/noticedialogactivity", "app", null, -1, Integer.MIN_VALUE));
        map.put("/app/RechargeActivity", RouteMeta.build(routeType, RechargeActivity.class, "/app/rechargeactivity", "app", null, -1, Integer.MIN_VALUE));
        map.put("/app/RechargeHistoryActivity", RouteMeta.build(routeType, RechargeHistoryActivity.class, "/app/rechargehistoryactivity", "app", null, -1, Integer.MIN_VALUE));
        map.put("/app/ShortVideoFragment", RouteMeta.build(RouteType.FRAGMENT, ShortVideoFragment.class, "/app/shortvideofragment", "app", null, -1, Integer.MIN_VALUE));
        map.put("/app/UserMangerActivity", RouteMeta.build(routeType, UserMangerActivity.class, "/app/usermangeractivity", "app", null, -1, Integer.MIN_VALUE));
    }
}
