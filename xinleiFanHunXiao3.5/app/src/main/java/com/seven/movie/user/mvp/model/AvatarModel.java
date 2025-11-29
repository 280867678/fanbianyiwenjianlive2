package com.seven.movie.user.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.user.bean.Avatarp;
import com.seven.movie.user.mvp.contract.AvatarContract;
import com.seven.movie.user.mvp.model.api.Api;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes6.dex */
public class AvatarModel extends HBaseModel implements AvatarContract.Model {
    @Inject
    public AvatarModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.seven.movie.user.mvp.contract.AvatarContract.Model
    public Observable<BaseRep<List<Avatarp>>> queryUserAvatar() {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryUserAvatar(convertBaseReq());
    }

    @Override // com.seven.movie.user.mvp.contract.AvatarContract.Model
    public Observable<BaseRep> setUserAvatar(Object obj) {
        return obj instanceof String ? ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).uploadAvatar(convertBaseReq((String) obj)) : ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).setUserAvatar(convertBaseReq((Long) obj));
    }
}
