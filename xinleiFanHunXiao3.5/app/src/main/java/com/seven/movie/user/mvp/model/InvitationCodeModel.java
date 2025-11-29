package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.BaseModel;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.commonres.entity.Loginp;
import com.seven.movie.commonres.entity.ResgisterShowq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.user.bean.UserInfop;
import com.seven.movie.user.mvp.contract.InvitationCodeContract;
import com.seven.movie.user.mvp.model.api.Api;
import com.seven.movie.user.mvp.model.dao.UserDao;
import com.seven.movie.user.mvp.model.entity.req.Registerq;
import io.reactivex.Observable;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes6.dex */
public class InvitationCodeModel extends BaseModel implements InvitationCodeContract.Model {
    @Inject
    Application mApplication;
    @Inject
    Gson mGson;
    private UserDao mUserDao;

    @Inject
    public InvitationCodeModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
        this.mUserDao = new UserDao(iRepositoryManager);
    }

    @Override // com.jess.arms.mvp.BaseModel, com.jess.arms.mvp.IModel
    public void onDestroy() {
        super.onDestroy();
        this.mGson = null;
        this.mApplication = null;
    }

    @Override // com.seven.movie.user.mvp.contract.InvitationCodeContract.Model
    public Observable<BaseRep<ResgisterShowq>> getBindInfo(String str) {
        BaseReq<String> baseReq = new BaseReq<>();
        baseReq.setData(str);
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getBindInfo(baseReq);
    }

    @Override // com.seven.movie.user.mvp.contract.InvitationCodeContract.Model
    public Observable<BaseRep<Loginp>> registerPhone(Registerq registerq) {
        return this.mUserDao.registerPhone(registerq);
    }

    @Override // com.seven.movie.user.mvp.contract.InvitationCodeContract.Model
    public Observable<BaseRep<UserInfop>> getUserInfo() {
        return this.mUserDao.getUserInfo();
    }
}
