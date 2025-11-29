package com.seven.movie.lvideo.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.lvideo.mvp.contract.LVideoSingleVideoContract;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes14.dex */
public class LVideoSingleVideoModel extends HBaseModel implements LVideoSingleVideoContract.Model {
    @Inject
    public LVideoSingleVideoModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
