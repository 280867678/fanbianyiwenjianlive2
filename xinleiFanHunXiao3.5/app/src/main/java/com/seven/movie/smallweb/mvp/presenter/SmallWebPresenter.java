package com.seven.movie.smallweb.mvp.presenter;

import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.smallweb.mvp.contract.SmallWebContract;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes4.dex */
public class SmallWebPresenter extends HLWBasePresenter<SmallWebContract.Model, SmallWebContract.View> {
    @Inject
    public SmallWebPresenter(SmallWebContract.Model model, SmallWebContract.View view) {
        super(model, view);
    }
}
