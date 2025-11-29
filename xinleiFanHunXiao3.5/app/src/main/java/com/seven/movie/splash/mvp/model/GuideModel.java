package com.seven.movie.splash.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.BaseModel;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.splash.mvp.contract.GuideContract;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes4.dex */
public class GuideModel extends BaseModel implements GuideContract.Model {
    @Inject
    Application mApplication;
    @Inject
    Gson mGson;

    @Inject
    public GuideModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.jess.arms.mvp.BaseModel, com.jess.arms.mvp.IModel
    public void onDestroy() {
        super.onDestroy();
        this.mGson = null;
        this.mApplication = null;
    }
}
