package com.gen.mh.webapp_extensions.rxpermission;

import io.reactivex.functions.Function;

class Permission$2 implements Function<Permission, String> {
    final /* synthetic */ Permission this$0;

    Permission$2(Permission permission) {
        this.this$0 = permission;
    }

    public String apply(Permission permission) throws Exception {
        return permission.name;
    }
}
