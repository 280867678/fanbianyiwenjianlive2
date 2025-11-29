package com.seven.movie.user.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.user.mvp.contract.RedemptionMyCodeContract;
import com.seven.movie.user.mvp.model.dao.UserDao;
import com.seven.movie.user.mvp.model.entity.rep.RedemptionMyCodep;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes6.dex */
public class RedemptionMyCodeModel extends HBaseModel implements RedemptionMyCodeContract.Model {
    UserDao mUserDao;

    @Inject
    public RedemptionMyCodeModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
        this.mUserDao = new UserDao(iRepositoryManager);
    }

    @Override // com.seven.movie.user.mvp.contract.RedemptionMyCodeContract.Model
    public Observable<BaseRep<List<RedemptionMyCodep>>> queryUserAgentCodes(BasePageReq basePageReq) {
        return this.mUserDao.queryUserAgentCodes(basePageReq);
    }
}
