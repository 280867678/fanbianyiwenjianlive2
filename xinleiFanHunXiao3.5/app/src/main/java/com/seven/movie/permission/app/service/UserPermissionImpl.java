package com.seven.movie.permission.app.service;

import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.widget.dialog.LoginDialog;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m104d2 = {"Lcom/seven/movie/permission/app/service/UserPermissionImpl;", "Lcom/seven/movie/permission/app/service/UserPermission;", "()V", "checkLogin", "", "module_permission_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class UserPermissionImpl implements UserPermission {
    @Override // com.seven.movie.permission.app.service.UserPermission
    public boolean checkLogin() {
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = sessionManager.getSessionUser();
        Boolean valueOf = sessionUser != null ? Boolean.valueOf(sessionUser.isLogin()) : null;
        Intrinsics.checkNotNull(valueOf);
        if (valueOf.booleanValue()) {
            return true;
        }
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        LoginDialog loginDialog = new LoginDialog(appManager.getTopActivity());
        loginDialog.setText("使用此功能，请先登录");
        loginDialog.setRightOnClickListener(UserPermissionImpl$checkLogin$1.INSTANCE);
        loginDialog.show();
        return false;
    }
}
