package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.BaseModel;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.user.mvp.contract.SystemMessageContract;
import com.seven.movie.user.mvp.model.dao.UserDao;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes6.dex */
public class SystemMessageModel extends BaseModel implements SystemMessageContract.Model {
    @Inject
    Application mApplication;
    @Inject
    Gson mGson;
    UserDao mUserDao;

    @Inject
    public SystemMessageModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
        this.mUserDao = new UserDao(iRepositoryManager);
    }

    @Override // com.jess.arms.mvp.BaseModel, com.jess.arms.mvp.IModel
    public void onDestroy() {
        super.onDestroy();
        this.mGson = null;
        this.mApplication = null;
    }
}
