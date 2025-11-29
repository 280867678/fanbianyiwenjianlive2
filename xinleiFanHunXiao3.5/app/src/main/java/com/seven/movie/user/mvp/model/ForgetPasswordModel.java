package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.BaseModel;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.user.bean.SendCodeq;
import com.seven.movie.user.mvp.contract.ForgetPasswordContract;
import com.seven.movie.user.mvp.model.dao.UserDao;
import com.seven.movie.user.mvp.model.entity.req.PasswordForgetq;
import io.reactivex.Observable;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes6.dex */
public class ForgetPasswordModel extends BaseModel implements ForgetPasswordContract.Model {
    @Inject
    Application mApplication;
    @Inject
    Gson mGson;
    UserDao mUserDao;

    @Inject
    public ForgetPasswordModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
        this.mUserDao = new UserDao(iRepositoryManager);
    }

    @Override // com.jess.arms.mvp.BaseModel, com.jess.arms.mvp.IModel
    public void onDestroy() {
        super.onDestroy();
        this.mGson = null;
        this.mApplication = null;
    }

    @Override // com.seven.movie.user.mvp.contract.ForgetPasswordContract.Model
    public Observable<BaseRep> passwordForget(PasswordForgetq passwordForgetq) {
        return this.mUserDao.passwordForget(passwordForgetq);
    }

    @Override // com.seven.movie.user.mvp.contract.ForgetPasswordContract.Model
    public Observable<BaseRep> getSendCode(SendCodeq sendCodeq) {
        return this.mUserDao.getSendCode(sendCodeq);
    }
}
