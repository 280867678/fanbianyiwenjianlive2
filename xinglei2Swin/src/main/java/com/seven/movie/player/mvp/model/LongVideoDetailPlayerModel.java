package com.seven.movie.player.mvp.model;

import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.player.mvp.contract.LongVideoDetailPlayerContract.Model;
import javax.inject.Inject;

@ActivityScope
public class LongVideoDetailPlayerModel extends HBaseModel implements Model {
    @Inject
    public LongVideoDetailPlayerModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
