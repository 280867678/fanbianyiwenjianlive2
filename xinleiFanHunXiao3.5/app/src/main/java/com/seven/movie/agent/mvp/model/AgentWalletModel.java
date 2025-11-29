package com.seven.movie.agent.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.agent.mvp.contract.AgentWalletContract;
import com.seven.movie.agent.mvp.model.api.Api;
import com.seven.movie.agent.mvp.model.rep.PromotionRecordp;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes9.dex */
public class AgentWalletModel extends HBaseModel implements AgentWalletContract.Model {
    @Inject
    public AgentWalletModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.seven.movie.agent.mvp.contract.AgentWalletContract.Model
    public Observable<BaseRep<List<PromotionRecordp>>> getRecordInfo(BasePageReq basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getRecordInfo(basePageReq);
    }
}
