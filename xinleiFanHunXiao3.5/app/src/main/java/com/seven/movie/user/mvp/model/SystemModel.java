package com.seven.movie.user.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.user.mvp.contract.SystemContract;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes6.dex */
public class SystemModel extends HBaseModel implements SystemContract.Model {
    @Inject
    public SystemModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
