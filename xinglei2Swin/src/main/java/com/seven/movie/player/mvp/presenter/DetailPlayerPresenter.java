package com.seven.movie.player.mvp.presenter;

import android.content.Intent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.player.mvp.contract.DetailPlayerContract.Model;
import com.seven.movie.player.mvp.contract.DetailPlayerContract.View;
import javax.inject.Inject;

@ActivityScope
public class DetailPlayerPresenter extends HLWBasePresenter<Model, View> {
    @Inject
    public DetailPlayerPresenter(Model model, View view) {
        super(model, view);
    }

    protected void initParameter(Intent intent) {
        super.initParameter(intent);
    }
}
