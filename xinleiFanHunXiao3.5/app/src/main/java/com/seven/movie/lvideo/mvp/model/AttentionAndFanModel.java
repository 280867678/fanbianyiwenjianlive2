package com.seven.movie.lvideo.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.lvideo.bean.UpUserStat;
import com.seven.movie.lvideo.mvp.contract.AttentionAndFanContract;
import com.seven.movie.lvideo.mvp.model.api.Api;
import io.reactivex.Observable;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes14.dex */
public class AttentionAndFanModel extends HBaseModel implements AttentionAndFanContract.Model {
    @Inject
    public AttentionAndFanModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.AttentionAndFanContract.Model
    public Observable<BaseRep<UpUserStat>> queryUpUserStat(int i) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).upUserStat(convertBaseReq(Integer.valueOf(i)));
    }
}
