package com.gen.mh.webapp_extensions.rxpermission;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.functions.Function;
import java.util.List;

class RxPermissions$3 implements ObservableTransformer<T, Permission> {
    final /* synthetic */ RxPermissions this$0;
    final /* synthetic */ String[] val$permissions;

    RxPermissions$3(RxPermissions rxPermissions, String[] strArr) {
        this.this$0 = rxPermissions;
        this.val$permissions = strArr;
    }

    public ObservableSource<Permission> apply(Observable<T> observable) {
        return RxPermissions.access$000(this.this$0, observable, this.val$permissions).buffer(this.val$permissions.length).flatMap(new Function<List<Permission>, ObservableSource<Permission>>() {
            public ObservableSource<Permission> apply(List<Permission> list) throws Exception {
                if (list.isEmpty()) {
                    return Observable.empty();
                }
                return Observable.just(new Permission(list));
            }
        });
    }
}
