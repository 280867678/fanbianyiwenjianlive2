package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.p084im.app.service.IMBizServiceImpl;
import com.seven.movie.p084im.app.service.IMModelServiceImpl;
import com.seven.movie.p084im.app.service.RedBizServiceImpl;
import com.seven.movie.p084im.app.service.SocketServiceImpl;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Providers$$module_im implements IProviderGroup {
    @Override // com.alibaba.android.arouter.facade.template.IProviderGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("com.seven.movie.commonservice.im.service.IMBizService", RouteMeta.build(RouteType.PROVIDER, IMBizServiceImpl.class, RouterHub.ChatComponent.CHAT_BIZ_SERVICE, "chat", null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.im.service.IMModelService", RouteMeta.build(RouteType.PROVIDER, IMModelServiceImpl.class, RouterHub.ChatComponent.CHAT_MODEL_SERVICE, "chat", null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.im.service.RedBizService", RouteMeta.build(RouteType.PROVIDER, RedBizServiceImpl.class, RouterHub.ChatComponent.RED_BIZ_SERVICE, "chat", null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.im.service.SocketService", RouteMeta.build(RouteType.PROVIDER, SocketServiceImpl.class, RouterHub.ChatComponent.CHAT_SOCKET_SERVICE, "chat", null, -1, Integer.MIN_VALUE));
    }
}
