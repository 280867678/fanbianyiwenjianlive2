package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.p084im.app.service.IMBizServiceImpl;
import com.seven.movie.p084im.app.service.IMModelLfServiceImpl;
import com.seven.movie.p084im.app.service.IMModelServiceImpl;
import com.seven.movie.p084im.app.service.RedBizServiceImpl;
import com.seven.movie.p084im.app.service.SocketServiceImpl;
import com.seven.movie.p084im.mvp.p087ui.activity.ChatActivity;
import com.seven.movie.p084im.mvp.p087ui.activity.ChatMainActivity;
import com.seven.movie.p084im.mvp.p087ui.activity.OrderChatActivity;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Group$$chat implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(RouterHub.ChatComponent.CHAT_SESSION_ACTIVITY, RouteMeta.build(RouteType.ACTIVITY, ChatActivity.class, "/chat/chatactivity", "chat", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.ChatComponent.CHAT_LIST_ACTIVITY, RouteMeta.build(RouteType.ACTIVITY, ChatMainActivity.class, "/chat/chatmainactivity", "chat", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.ChatComponent.CHAT_ORDER_SESSION_ACTIVITY, RouteMeta.build(RouteType.ACTIVITY, OrderChatActivity.class, "/chat/orderchatactivity", "chat", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.ChatComponent.CHAT_BIZ_SERVICE, RouteMeta.build(RouteType.PROVIDER, IMBizServiceImpl.class, "/chat/service/imbizserviceimpl", "chat", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.ChatComponent.CHAT_MODEL_LF_SERVICE, RouteMeta.build(RouteType.PROVIDER, IMModelLfServiceImpl.class, "/chat/service/immodellfserviceimpl", "chat", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.ChatComponent.CHAT_MODEL_SERVICE, RouteMeta.build(RouteType.PROVIDER, IMModelServiceImpl.class, "/chat/service/immodelserviceimpl", "chat", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.ChatComponent.RED_BIZ_SERVICE, RouteMeta.build(RouteType.PROVIDER, RedBizServiceImpl.class, "/chat/service/redbizservelimpl", "chat", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.ChatComponent.CHAT_SOCKET_SERVICE, RouteMeta.build(RouteType.PROVIDER, SocketServiceImpl.class, "/chat/service/socketserviceimpl", "chat", null, -1, Integer.MIN_VALUE));
    }
}
