package com.seven.movie.actress.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.BaseModel;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.actress.mvp.contract.ActressInfoNewContract;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes8.dex */
public class ActressInfoNewModel extends BaseModel implements ActressInfoNewContract.Model {
    @Inject
    Application mApplication;
    @Inject
    Gson mGson;

    @Inject
    public ActressInfoNewModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.jess.arms.mvp.BaseModel, com.jess.arms.mvp.IModel
    public void onDestroy() {
        super.onDestroy();
        this.mGson = null;
        this.mApplication = null;
    }
}
