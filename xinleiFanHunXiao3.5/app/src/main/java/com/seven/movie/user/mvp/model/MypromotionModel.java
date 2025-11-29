package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.BaseModel;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.pay.bean.rep.Promotionp;
import com.seven.movie.user.mvp.contract.MypromotionContract;
import com.seven.movie.user.mvp.model.dao.UserDao;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes6.dex */
public class MypromotionModel extends BaseModel implements MypromotionContract.Model {
    @Inject
    Application mApplication;
    @Inject
    Gson mGson;
    UserDao mUserDao;

    @Inject
    public MypromotionModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
        this.mUserDao = new UserDao(iRepositoryManager);
    }

    @Override // com.jess.arms.mvp.BaseModel, com.jess.arms.mvp.IModel
    public void onDestroy() {
        super.onDestroy();
        this.mGson = null;
        this.mApplication = null;
    }

    @Override // com.seven.movie.user.mvp.contract.MypromotionContract.Model
    public Observable<BaseRep<List<Promotionp>>> getPromotionInfo(BasePageReq basePageReq) {
        return this.mUserDao.getPromotions(basePageReq);
    }
}
