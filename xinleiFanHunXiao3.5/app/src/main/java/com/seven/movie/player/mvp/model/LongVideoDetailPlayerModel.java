package com.seven.movie.player.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.player.mvp.contract.LongVideoDetailPlayerContract;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes3.dex */
public class LongVideoDetailPlayerModel extends HBaseModel implements LongVideoDetailPlayerContract.Model {
    @Inject
    public LongVideoDetailPlayerModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
