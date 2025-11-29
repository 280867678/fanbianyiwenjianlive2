package com.seven.movie.content.mvp.presenter;

import android.os.Bundle;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.content.mvp.contract.MyCollectContract$Model;
import com.seven.movie.content.mvp.contract.MyCollectContract$View;
import javax.inject.Inject;

@FragmentScope
public class MyCollectPresenter extends HLWBasePresenter<MyCollectContract$Model, MyCollectContract$View> {
    @Inject
    public MyCollectPresenter(MyCollectContract$Model myCollectContract$Model, MyCollectContract$View myCollectContract$View) {
        super(myCollectContract$Model, myCollectContract$View);
    }

    public void init(Bundle bundle) {
        super.init(bundle);
    }
}
