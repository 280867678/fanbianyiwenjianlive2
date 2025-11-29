package com.seven.movie.live.mvp.presenter;

import android.content.Intent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.live.mvp.contract.ChargeSuccessOrderContract;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes13.dex */
public class ChargeSuccessOrderPresenter extends HLWBasePresenter<ChargeSuccessOrderContract.Model, ChargeSuccessOrderContract.View> {
    @Inject
    public ChargeSuccessOrderPresenter(ChargeSuccessOrderContract.Model model, ChargeSuccessOrderContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        super.init(intent);
    }
}
