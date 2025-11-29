package com.seven.movie.user.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.mvp.model.api.Api;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.user.bean.UserInfop;
import com.seven.movie.commonservice.wallet.bean.Sharep;
import com.seven.movie.user.mvp.contract.PromotionVipContract;
import com.seven.movie.user.mvp.model.dao.UserDao;
import io.reactivex.Observable;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes6.dex */
public class PromotionVipModel extends HBaseModel implements PromotionVipContract.Model {
    UserDao mUserDao;

    @Inject
    public PromotionVipModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
        this.mUserDao = new UserDao(iRepositoryManager);
    }

    @Override // com.seven.movie.user.mvp.contract.PromotionVipContract.Model
    public Observable<BaseRep<Sharep>> queryShareAddr(String str) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryShareAddr(convertBaseReq(str));
    }

    @Override // com.seven.movie.user.mvp.contract.PromotionVipContract.Model
    public Observable<BaseRep<UserInfop>> getUserInfo() {
        return this.mUserDao.getUserInfo();
    }
}
