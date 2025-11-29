package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.lvideo.mvp.contract.LVideoInfoContract;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes14.dex */
public class LVideoInfoPresenter extends HLWBasePresenter<LVideoInfoContract.Model, LVideoInfoContract.View> {
    @Inject
    public LVideoInfoPresenter(LVideoInfoContract.Model model, LVideoInfoContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
    }
}
