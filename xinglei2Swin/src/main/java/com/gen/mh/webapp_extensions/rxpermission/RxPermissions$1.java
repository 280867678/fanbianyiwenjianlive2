package com.gen.mh.webapp_extensions.rxpermission;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.functions.Function;
import java.util.List;

class RxPermissions$1 implements ObservableTransformer<T, Boolean> {
    final /* synthetic */ RxPermissions this$0;
    final /* synthetic */ String[] val$permissions;

    RxPermissions$1(RxPermissions rxPermissions, String[] strArr) {
        this.this$0 = rxPermissions;
        this.val$permissions = strArr;
    }

    public ObservableSource<Boolean> apply(Observable<T> observable) {
        return RxPermissions.access$000(this.this$0, observable, this.val$permissions).buffer(this.val$permissions.length).flatMap(new Function<List<Permission>, ObservableSource<Boolean>>() {
            public ObservableSource<Boolean> apply(List<Permission> list) throws Exception {
                if (list.isEmpty()) {
                    return Observable.empty();
                }
                for (Permission permission : list) {
                    if (!permission.granted) {
                        return Observable.just(Boolean.valueOf(null));
                    }
                }
                return Observable.just(Boolean.valueOf(true));
            }
        });
    }
}
