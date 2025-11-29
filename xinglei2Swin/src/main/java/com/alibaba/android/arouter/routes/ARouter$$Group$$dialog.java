package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.dialog.app.service.PopupWindowServiceImpl;
import java.util.Map;

public class ARouter$$Group$$dialog implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(DialogComponent.POPUP_WINDOW_SERVICE, RouteMeta.build(RouteType.PROVIDER, PopupWindowServiceImpl.class, "/dialog/service/popupwindowservice", "dialog", null, -1, Integer.MIN_VALUE));
    }
}
