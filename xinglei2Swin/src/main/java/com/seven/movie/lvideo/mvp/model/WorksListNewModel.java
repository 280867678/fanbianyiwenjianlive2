package com.seven.movie.lvideo.mvp.model;

import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.lvideo.mvp.contract.WorksListNewContract$Model;
import javax.inject.Inject;

@FragmentScope
public class WorksListNewModel extends HBaseModel implements WorksListNewContract$Model {
    @Inject
    public WorksListNewModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
