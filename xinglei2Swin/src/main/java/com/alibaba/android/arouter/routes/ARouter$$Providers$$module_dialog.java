package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.dialog.app.service.PopupWindowServiceImpl;
import java.util.Map;

public class ARouter$$Providers$$module_dialog implements IProviderGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("com.seven.movie.commonservice.dialog.service.PopupWindowService", RouteMeta.build(RouteType.PROVIDER, PopupWindowServiceImpl.class, DialogComponent.POPUP_WINDOW_SERVICE, "dialog", null, -1, Integer.MIN_VALUE));
    }
}
