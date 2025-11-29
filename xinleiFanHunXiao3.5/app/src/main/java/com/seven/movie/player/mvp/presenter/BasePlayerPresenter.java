package com.seven.movie.player.mvp.presenter;

import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.player.mvp.contract.BasePlayerContract;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes3.dex */
public class BasePlayerPresenter extends HLWBasePresenter<BasePlayerContract.Model, BasePlayerContract.View> {
    @Inject
    public BasePlayerPresenter(BasePlayerContract.Model model, BasePlayerContract.View view) {
        super(model, view);
    }
}
