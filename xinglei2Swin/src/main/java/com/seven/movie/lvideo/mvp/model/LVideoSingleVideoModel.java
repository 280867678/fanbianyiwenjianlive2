package com.seven.movie.lvideo.mvp.model;

import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.lvideo.mvp.contract.LVideoSingleVideoContract$Model;
import javax.inject.Inject;

@FragmentScope
public class LVideoSingleVideoModel extends HBaseModel implements LVideoSingleVideoContract$Model {
    @Inject
    public LVideoSingleVideoModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
