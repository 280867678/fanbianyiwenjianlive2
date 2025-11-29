package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.user.app.service.AvatarModelServiceImpl;
import com.seven.movie.user.app.service.DedicatedServiceModelServiceImpl;
import com.seven.movie.user.app.service.FeedBackServiceModelServiceImpl;
import com.seven.movie.user.app.service.ScanModelServiceImpl;
import com.seven.movie.user.app.service.UserModelServiceImpl;
import com.seven.movie.user.mvp.model.api.service.UserNewServiceImpl;
import com.seven.movie.user.mvp.model.api.service.UserServiceImpl;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Providers$$module_user implements IProviderGroup {
    @Override // com.alibaba.android.arouter.facade.template.IProviderGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("com.seven.movie.commonservice.user.service.AvatarServiceBizService", RouteMeta.build(RouteType.PROVIDER, AvatarModelServiceImpl.class, RouterHub.USER_AVATAR_SERVICE_MODEL_SERVICEIMPL, "user", null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.user.service.DedicatedServiceBizService", RouteMeta.build(RouteType.PROVIDER, DedicatedServiceModelServiceImpl.class, RouterHub.USER_SDEDICATED_SERVICE_MODEL_SERVICEIMPL, "user", null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.user.service.FeedBackServiceBizService", RouteMeta.build(RouteType.PROVIDER, FeedBackServiceModelServiceImpl.class, RouterHub.USER_FEEDBACK_SERVICE_MODEL_SERVICEIMPL, "user", null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.user.service.ScanBizService", RouteMeta.build(RouteType.PROVIDER, ScanModelServiceImpl.class, RouterHub.USER_SCAN_MODEL_SERVICEIMPL, "user", null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.user.service.UserModelService", RouteMeta.build(RouteType.PROVIDER, UserModelServiceImpl.class, RouterHub.USER_MODEL_SERVICE, "user", null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.user.service.UserNewService", RouteMeta.build(RouteType.PROVIDER, UserNewServiceImpl.class, RouterHub.UserComponent.USER_NEW_SERVICE, "user", null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.user.service.UserService", RouteMeta.build(RouteType.PROVIDER, UserServiceImpl.class, RouterHub.UserComponent.USER_SERVICE, "user", null, -1, Integer.MIN_VALUE));
    }
}
