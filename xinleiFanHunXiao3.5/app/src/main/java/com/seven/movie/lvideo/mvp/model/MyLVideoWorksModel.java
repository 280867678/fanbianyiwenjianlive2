package com.seven.movie.lvideo.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.lvideo.mvp.contract.MyLVideoWorksContract;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes14.dex */
public class MyLVideoWorksModel extends HBaseModel implements MyLVideoWorksContract.Model {
    @Inject
    public MyLVideoWorksModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
