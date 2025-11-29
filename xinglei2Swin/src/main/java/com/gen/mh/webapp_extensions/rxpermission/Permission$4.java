package com.gen.mh.webapp_extensions.rxpermission;

import io.reactivex.functions.Predicate;

class Permission$4 implements Predicate<Permission> {
    final /* synthetic */ Permission this$0;

    Permission$4(Permission permission) {
        this.this$0 = permission;
    }

    public boolean test(Permission permission) throws Exception {
        return permission.shouldShowRequestPermissionRationale;
    }
}
