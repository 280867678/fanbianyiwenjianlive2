package com.seven.movie.search.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.search.mvp.contract.SearchFilterContract;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes3.dex */
public class SearchFilterModel extends HBaseModel implements SearchFilterContract.Model {
    @Inject
    public SearchFilterModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
