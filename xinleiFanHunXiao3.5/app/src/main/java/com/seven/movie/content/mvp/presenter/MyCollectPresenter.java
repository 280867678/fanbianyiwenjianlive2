package com.seven.movie.content.mvp.presenter;

import android.os.Bundle;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.content.mvp.contract.MyCollectContract;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes11.dex */
public class MyCollectPresenter extends HLWBasePresenter<MyCollectContract.Model, MyCollectContract.View> {
    @Inject
    public MyCollectPresenter(MyCollectContract.Model model, MyCollectContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
    }
}
