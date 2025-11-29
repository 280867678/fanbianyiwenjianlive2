package com.seven.movie.user.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.user.mvp.contract.HistoryContract;
import com.seven.movie.user.mvp.model.dao.UserDao;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes6.dex */
public class HistoryModel extends HBaseModel implements HistoryContract.Model {
    UserDao mUserDao;

    @Inject
    public HistoryModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
        this.mUserDao = new UserDao(iRepositoryManager);
    }

    @Override // com.seven.movie.user.mvp.contract.HistoryContract.Model
    public Observable<BaseRep<List<PVideoPage>>> getHistoryInfo(BasePageReq<Integer> basePageReq) {
        return this.mUserDao.getHistoryInfo(basePageReq);
    }

    @Override // com.seven.movie.user.mvp.contract.HistoryContract.Model
    public Observable<BaseRep> deleteHistoryInfo(String str) {
        return this.mUserDao.deleteHistoryInfo(str);
    }
}
