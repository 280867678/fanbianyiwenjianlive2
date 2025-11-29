package com.gen.mh.webapp_extensions.rxpermission;

import io.reactivex.Observable;
import io.reactivex.functions.Function;

class RxPermissions$4 implements Function<Object, Observable<Permission>> {
    final /* synthetic */ RxPermissions this$0;
    final /* synthetic */ String[] val$permissions;

    RxPermissions$4(RxPermissions rxPermissions, String[] strArr) {
        this.this$0 = rxPermissions;
        this.val$permissions = strArr;
    }

    public Observable<Permission> apply(Object obj) throws Exception {
        return RxPermissions.access$100(this.this$0, this.val$permissions);
    }
}
