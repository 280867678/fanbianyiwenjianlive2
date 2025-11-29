package com.seven.movie.user.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.user.mvp.contract.RedemptionRecordContract;
import com.seven.movie.user.mvp.model.dao.UserDao;
import com.seven.movie.user.mvp.model.entity.rep.RedemptionCodep;
import com.seven.movie.user.mvp.model.entity.req.RedemptionCodeListq;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes6.dex */
public class RedemptionRecordModel extends HBaseModel implements RedemptionRecordContract.Model {
    UserDao mUserDao;

    @Inject
    public RedemptionRecordModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
        this.mUserDao = new UserDao(iRepositoryManager);
    }

    @Override // com.seven.movie.user.mvp.contract.RedemptionRecordContract.Model
    public Observable<BaseRep<List<RedemptionCodep>>> getRedemptionListInfo(BasePageReq<RedemptionCodeListq> basePageReq) {
        return this.mUserDao.getRedemptionListInfo(basePageReq);
    }
}
