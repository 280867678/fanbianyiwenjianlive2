package com.seven.movie.user.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.user.mvp.contract.MyNewContract;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes6.dex */
public class MyNewModel extends HBaseModel implements MyNewContract.Model {
    @Inject
    public MyNewModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
