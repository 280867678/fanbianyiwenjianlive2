package com.seven.movie.lvideo.mvp.model;

import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.lvideo.mvp.contract.LVideoContract$Model;
import javax.inject.Inject;

@FragmentScope
public class LVideoModel extends HBaseModel implements LVideoContract$Model {
    @Inject
    public LVideoModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
