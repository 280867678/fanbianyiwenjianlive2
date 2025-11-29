package com.seven.movie.actress.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.BaseModel;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.actress.mvp.contract.ActressListContract;
import com.seven.movie.actress.mvp.model.api.Api;
import com.seven.movie.commonservice.actress.bean.PActress;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.player.mvp.model.entity.req.AvQueryBean;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes8.dex */
public class ActressListModel extends BaseModel implements ActressListContract.Model {
    @Inject
    public ActressListModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.seven.movie.actress.mvp.contract.ActressListContract.Model
    public Observable<BaseRep<List<PActress>>> queryFemaleByParams(BasePageReq<AvQueryBean> basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryFemaleByParams(basePageReq);
    }
}
