package com.seven.movie.content.mvp.model;

import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.content.mvp.contract.VideoCollectContract$Model;
import javax.inject.Inject;

@FragmentScope
public class VideoCollectModel extends HBaseModel implements VideoCollectContract$Model {
    @Inject
    public VideoCollectModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
