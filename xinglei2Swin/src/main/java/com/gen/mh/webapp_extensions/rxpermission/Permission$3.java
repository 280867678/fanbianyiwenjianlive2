package com.gen.mh.webapp_extensions.rxpermission;

import io.reactivex.functions.Predicate;

class Permission$3 implements Predicate<Permission> {
    final /* synthetic */ Permission this$0;

    Permission$3(Permission permission) {
        this.this$0 = permission;
    }

    public boolean test(Permission permission) throws Exception {
        return permission.granted;
    }
}
