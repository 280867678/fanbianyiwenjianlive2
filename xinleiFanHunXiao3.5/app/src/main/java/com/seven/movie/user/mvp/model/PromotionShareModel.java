package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.mvp.model.api.Api;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.user.bean.UserInfop;
import com.seven.movie.commonservice.wallet.bean.Sharep;
import com.seven.movie.user.mvp.contract.PromotionShareContract;
import com.seven.movie.user.mvp.model.dao.UserDao;
import com.seven.movie.user.mvp.model.entity.rep.EveryDayTaskp;
import com.seven.movie.user.mvp.model.entity.rep.FunctionInfoTaskp;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes6.dex */
public class PromotionShareModel extends HBaseModel implements PromotionShareContract.Model {
    @Inject
    Application mApplication;
    @Inject
    Gson mGson;
    UserDao mUserDao;

    @Inject
    public PromotionShareModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
        this.mUserDao = new UserDao(iRepositoryManager);
    }

    @Override // com.seven.movie.common.model.HBaseModel, com.jess.arms.mvp.BaseModel, com.jess.arms.mvp.IModel
    public void onDestroy() {
        super.onDestroy();
        this.mGson = null;
        this.mApplication = null;
    }

    @Override // com.seven.movie.user.mvp.contract.PromotionShareContract.Model
    public Observable<BaseRep<FunctionInfoTaskp>> getFunctionInfo() {
        return this.mUserDao.getFunctionInfo();
    }

    @Override // com.seven.movie.user.mvp.contract.PromotionShareContract.Model
    public Observable<BaseRep<List<EveryDayTaskp>>> getEveryDayTaskInfo() {
        return this.mUserDao.getEveryDayTaskInfo();
    }

    @Override // com.seven.movie.user.mvp.contract.PromotionShareContract.Model
    public Observable<BaseRep<Sharep>> queryShareAddr(String str) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryShareAddr(convertBaseReq(str));
    }

    @Override // com.seven.movie.user.mvp.contract.PromotionShareContract.Model
    public Observable<BaseRep<UserInfop>> getUserInfo() {
        return this.mUserDao.getUserInfo();
    }
}
