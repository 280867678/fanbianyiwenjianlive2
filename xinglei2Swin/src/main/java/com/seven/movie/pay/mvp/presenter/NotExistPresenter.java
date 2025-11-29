package com.seven.movie.pay.mvp.presenter;

import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.pay.mvp.contract.NotExistContract.Model;
import com.seven.movie.pay.mvp.contract.NotExistContract.View;
import javax.inject.Inject;

@ActivityScope
public class NotExistPresenter extends HLWBasePresenter<Model, View> {
    @Inject
    public NotExistPresenter(Model model, View view) {
        super(model, view);
    }
}
