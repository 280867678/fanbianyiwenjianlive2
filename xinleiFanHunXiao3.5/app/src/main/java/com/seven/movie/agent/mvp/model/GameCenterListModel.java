package com.seven.movie.agent.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.agent.mvp.contract.GameCenterListContract;
import com.seven.movie.common.model.HBaseModel;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes9.dex */
public class GameCenterListModel extends HBaseModel implements GameCenterListContract.Model {
    @Inject
    public GameCenterListModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
