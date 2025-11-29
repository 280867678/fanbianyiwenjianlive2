package com.seven.movie.pay.mvp.presenter;

import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.pay.mvp.contract.NotExistContract;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes2.dex */
public class NotExistPresenter extends HLWBasePresenter<NotExistContract.Model, NotExistContract.View> {
    @Inject
    public NotExistPresenter(NotExistContract.Model model, NotExistContract.View view) {
        super(model, view);
    }
}
