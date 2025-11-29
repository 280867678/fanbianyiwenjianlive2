package com.seven.movie.lvideo.mvp.model;

import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.lvideo.mvp.contract.TitleLVideoContract$Model;
import javax.inject.Inject;

@FragmentScope
public class TitleLVideoModel extends HBaseModel implements TitleLVideoContract$Model {
    @Inject
    public TitleLVideoModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
