package com.seven.movie.actress.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.BaseModel;
import com.seven.movie.actress.mvp.contract.ActressInfoNewContract$Model;
import javax.inject.Inject;

@FragmentScope
public class ActressInfoNewModel extends BaseModel implements ActressInfoNewContract$Model {
    @Inject
    Application mApplication;
    @Inject
    Gson mGson;

    @Inject
    public ActressInfoNewModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    public void onDestroy() {
        super.onDestroy();
        this.mGson = null;
        this.mApplication = null;
    }
}
