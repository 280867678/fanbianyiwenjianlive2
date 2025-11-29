package com.seven.movie.player.mvp.presenter;

import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.player.mvp.contract.BasePlayerContract.Model;
import com.seven.movie.player.mvp.contract.BasePlayerContract.View;
import javax.inject.Inject;

@FragmentScope
public class BasePlayerPresenter extends HLWBasePresenter<Model, View> {
    @Inject
    public BasePlayerPresenter(Model model, View view) {
        super(model, view);
    }
}
