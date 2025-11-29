package com.seven.movie.permission.app.service;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.permission.PermissionCheckService;
import org.jetbrains.annotations.Nullable;

@Route(name = "权限检测", path = RouterHub.PermissionComponent.PERMISSION_CHECK)
/* loaded from: classes2.dex */
public class PermissionServiceImpl extends HBizService implements PermissionCheckService {
    private UserPermission userPermission = new UserPermissionImpl();
    private AccountPermission accountPermission = new AccountPermissionImpl();

    @Override // com.seven.movie.commonservice.permission.PermissionCheckService
    public boolean checkPermission(@Nullable Context context, int i) {
        if (i != 1) {
            return false;
        }
        return this.userPermission.checkLogin();
    }
}
