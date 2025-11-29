package com.seven.movie.agent.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.agent.mvp.contract.PaymentDetailContract;
import com.seven.movie.common.model.HBaseModel;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes9.dex */
public class PaymentDetailModel extends HBaseModel implements PaymentDetailContract.Model {
    @Inject
    public PaymentDetailModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
