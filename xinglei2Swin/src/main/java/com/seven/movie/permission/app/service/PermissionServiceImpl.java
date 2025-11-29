package com.seven.movie.permission.app.service;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.permission.PermissionCheckService;
import org.jetbrains.annotations.Nullable;

@Route(name = "权限检测", path = "/permission/service/PermissionCheckServiceImpl")
public class PermissionServiceImpl extends HBizService implements PermissionCheckService {
    private AccountPermission accountPermission = new AccountPermissionImpl();
    private UserPermission userPermission = new UserPermissionImpl();

    public boolean checkPermission(@Nullable Context context, int i) {
        return i != 1 ? null : this.userPermission.checkLogin();
    }
}
