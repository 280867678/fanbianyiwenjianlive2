package com.seven.movie.smallweb.mvp.presenter;

import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.smallweb.mvp.contract.SmallWebContract.Model;
import com.seven.movie.smallweb.mvp.contract.SmallWebContract.View;
import javax.inject.Inject;

@ActivityScope
public class SmallWebPresenter extends HLWBasePresenter<Model, View> {
    @Inject
    public SmallWebPresenter(Model model, View view) {
        super(model, view);
    }
}
