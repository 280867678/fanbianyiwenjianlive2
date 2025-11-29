package com.seven.movie.search.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.search.mvp.contract.SearchNewContract;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes3.dex */
public class SearchNewModel extends HBaseModel implements SearchNewContract.Model {
    @Inject
    public SearchNewModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
