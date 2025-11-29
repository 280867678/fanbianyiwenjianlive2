package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.hotfix.pack.axmleditor.editor.XEditor;
import com.seven.movie.permission.app.service.PermissionServiceImpl;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Group$$permission implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(RouterHub.PermissionComponent.PERMISSION_CHECK, RouteMeta.build(RouteType.PROVIDER, PermissionServiceImpl.class, "/permission/service/permissioncheckserviceimpl", XEditor.NODE_PREMISSION, null, -1, Integer.MIN_VALUE));
    }
}
