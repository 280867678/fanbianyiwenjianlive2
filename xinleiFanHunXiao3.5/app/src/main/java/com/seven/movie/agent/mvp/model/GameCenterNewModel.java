package com.seven.movie.agent.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.agent.mvp.contract.GameCenterNewContract;
import com.seven.movie.common.model.HBaseModel;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes9.dex */
public class GameCenterNewModel extends HBaseModel implements GameCenterNewContract.Model {
    @Inject
    public GameCenterNewModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
