package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.dialog.app.service.PopupWindowServiceImpl;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Providers$$module_dialog implements IProviderGroup {
    @Override // com.alibaba.android.arouter.facade.template.IProviderGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("com.seven.movie.commonservice.dialog.service.PopupWindowService", RouteMeta.build(RouteType.PROVIDER, PopupWindowServiceImpl.class, RouterHub.DialogComponent.POPUP_WINDOW_SERVICE, "dialog", null, -1, Integer.MIN_VALUE));
    }
}
