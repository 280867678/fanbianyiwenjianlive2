package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.BaseModel;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.user.bean.Feedbackq;
import com.seven.movie.user.mvp.contract.FeedBackDetailContract;
import com.seven.movie.user.mvp.model.dao.UserDao;
import io.reactivex.Observable;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes6.dex */
public class FeedBackDetailModel extends BaseModel implements FeedBackDetailContract.Model {
    @Inject
    Application mApplication;
    @Inject
    Gson mGson;
    UserDao mUserDao;

    @Inject
    public FeedBackDetailModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
        this.mUserDao = new UserDao(iRepositoryManager);
    }

    @Override // com.jess.arms.mvp.BaseModel, com.jess.arms.mvp.IModel
    public void onDestroy() {
        super.onDestroy();
        this.mGson = null;
        this.mApplication = null;
    }

    @Override // com.seven.movie.user.mvp.contract.FeedBackDetailContract.Model
    public Observable<BaseRep<Boolean>> submitFeedBack(Feedbackq feedbackq) {
        return this.mUserDao.submitFeedback(feedbackq);
    }
}
