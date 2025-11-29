package com.seven.movie.mvp.model;

import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.mvp.contract.MainContract$Model;
import javax.inject.Inject;

@ActivityScope
public class MainModel extends HBaseModel implements MainContract$Model {
    @Inject
    public MainModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
