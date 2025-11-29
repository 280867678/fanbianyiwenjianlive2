package com.seven.movie.player.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.BaseModel;
import com.seven.movie.player.mvp.contract.LocalPlayerContract.Model;
import javax.inject.Inject;

@ActivityScope
public class LocalPlayerModel extends BaseModel implements Model {
    @Inject
    Application mApplication;
    @Inject
    Gson mGson;

    @Inject
    public LocalPlayerModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    public void onDestroy() {
        super.onDestroy();
        this.mGson = null;
        this.mApplication = null;
    }
}
