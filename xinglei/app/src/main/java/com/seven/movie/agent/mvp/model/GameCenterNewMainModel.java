package com.seven.movie.agent.mvp.model;

import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.agent.mvp.contract.GameCenterNewMainContract;
import com.seven.movie.common.model.HBaseModel;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes9.dex */
public class GameCenterNewMainModel extends HBaseModel implements GameCenterNewMainContract.Model {
    @Inject
    public GameCenterNewMainModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
