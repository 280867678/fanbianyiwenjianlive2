package com.gen.mh.webapp_extensions.rxpermission;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;

class RxPermissions$2 implements ObservableTransformer<T, Permission> {
    final /* synthetic */ RxPermissions this$0;
    final /* synthetic */ String[] val$permissions;

    RxPermissions$2(RxPermissions rxPermissions, String[] strArr) {
        this.this$0 = rxPermissions;
        this.val$permissions = strArr;
    }

    public ObservableSource<Permission> apply(Observable<T> observable) {
        return RxPermissions.access$000(this.this$0, observable, this.val$permissions);
    }
}
