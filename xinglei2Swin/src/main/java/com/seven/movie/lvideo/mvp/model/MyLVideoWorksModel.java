package com.seven.movie.lvideo.mvp.model;

import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.lvideo.mvp.contract.MyLVideoWorksContract$Model;
import javax.inject.Inject;

@ActivityScope
public class MyLVideoWorksModel extends HBaseModel implements MyLVideoWorksContract$Model {
    @Inject
    public MyLVideoWorksModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
