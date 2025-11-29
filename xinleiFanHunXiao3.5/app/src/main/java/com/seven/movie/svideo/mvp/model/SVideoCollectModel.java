package com.seven.movie.svideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.BaseModel;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.svideo.mvp.contract.SVideoCollectContract;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes4.dex */
public class SVideoCollectModel extends BaseModel implements SVideoCollectContract.Model {
    @Inject
    Application mApplication;
    @Inject
    Gson mGson;

    @Inject
    public SVideoCollectModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.jess.arms.mvp.BaseModel, com.jess.arms.mvp.IModel
    public void onDestroy() {
        super.onDestroy();
        this.mGson = null;
        this.mApplication = null;
    }
}
