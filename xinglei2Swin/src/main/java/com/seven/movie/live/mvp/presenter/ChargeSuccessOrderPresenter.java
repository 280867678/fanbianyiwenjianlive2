package com.seven.movie.live.mvp.presenter;

import android.content.Intent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.live.mvp.contract.ChargeSuccessOrderContract.Model;
import com.seven.movie.live.mvp.contract.ChargeSuccessOrderContract.View;
import javax.inject.Inject;

@ActivityScope
public class ChargeSuccessOrderPresenter extends HLWBasePresenter<Model, View> {
    @Inject
    public ChargeSuccessOrderPresenter(Model model, View view) {
        super(model, view);
    }

    public void init(Intent intent) {
        super.init(intent);
    }
}
