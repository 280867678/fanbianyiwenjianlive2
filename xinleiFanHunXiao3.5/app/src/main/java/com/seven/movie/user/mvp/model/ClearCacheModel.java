package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.BaseModel;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.commonres.entity.Loginp;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.user.bean.UserInfop;
import com.seven.movie.user.mvp.contract.ClearCacheContract;
import com.seven.movie.user.mvp.model.dao.UserDao;
import io.reactivex.Observable;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes6.dex */
public class ClearCacheModel extends BaseModel implements ClearCacheContract.Model {
    @Inject
    Application mApplication;
    @Inject
    Gson mGson;
    UserDao mUserDao;

    @Inject
    public ClearCacheModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
        this.mUserDao = new UserDao(iRepositoryManager);
    }

    @Override // com.jess.arms.mvp.BaseModel, com.jess.arms.mvp.IModel
    public void onDestroy() {
        super.onDestroy();
        this.mGson = null;
        this.mApplication = null;
    }

    @Override // com.seven.movie.user.mvp.contract.ClearCacheContract.Model
    public Observable<BaseRep<Loginp>> getLogout() {
        return this.mUserDao.getLogout();
    }

    @Override // com.seven.movie.user.mvp.contract.ClearCacheContract.Model
    public Observable<BaseRep<UserInfop>> getUserInfo() {
        return this.mUserDao.getUserInfo();
    }
}
