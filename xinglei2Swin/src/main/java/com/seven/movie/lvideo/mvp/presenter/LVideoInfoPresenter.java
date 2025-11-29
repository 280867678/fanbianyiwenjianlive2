package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.lvideo.mvp.contract.LVideoInfoContract$Model;
import com.seven.movie.lvideo.mvp.contract.LVideoInfoContract$View;
import javax.inject.Inject;

@FragmentScope
public class LVideoInfoPresenter extends HLWBasePresenter<LVideoInfoContract$Model, LVideoInfoContract$View> {
    @Inject
    public LVideoInfoPresenter(LVideoInfoContract$Model lVideoInfoContract$Model, LVideoInfoContract$View lVideoInfoContract$View) {
        super(lVideoInfoContract$Model, lVideoInfoContract$View);
    }

    public void init(Bundle bundle) {
        super.init(bundle);
    }
}
