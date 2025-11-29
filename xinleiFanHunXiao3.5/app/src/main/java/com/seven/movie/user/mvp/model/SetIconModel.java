package com.seven.movie.user.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.user.mvp.contract.SetIconContract;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes6.dex */
public class SetIconModel extends HBaseModel implements SetIconContract.Model {
    @Inject
    public SetIconModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
