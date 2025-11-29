package com.seven.movie.home.mvp.model;

import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.home.mvp.contract.VideoInfoContract$Model;
import javax.inject.Inject;

@FragmentScope
public class VideoInfoModel extends HBaseModel implements VideoInfoContract$Model {
    @Inject
    public VideoInfoModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
