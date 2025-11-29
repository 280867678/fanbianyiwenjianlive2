package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.hotfix.pack.axmleditor.editor.XEditor;
import com.seven.movie.permission.app.service.PermissionServiceImpl;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Providers$$module_permission implements IProviderGroup {
    @Override // com.alibaba.android.arouter.facade.template.IProviderGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("com.seven.movie.commonservice.permission.PermissionCheckService", RouteMeta.build(RouteType.PROVIDER, PermissionServiceImpl.class, RouterHub.PermissionComponent.PERMISSION_CHECK, XEditor.NODE_PREMISSION, null, -1, Integer.MIN_VALUE));
    }
}
