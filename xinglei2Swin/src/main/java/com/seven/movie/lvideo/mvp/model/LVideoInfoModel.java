package com.seven.movie.lvideo.mvp.model;

import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.lvideo.mvp.contract.LVideoInfoContract$Model;
import javax.inject.Inject;

@FragmentScope
public class LVideoInfoModel extends HBaseModel implements LVideoInfoContract$Model {
    @Inject
    public LVideoInfoModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
