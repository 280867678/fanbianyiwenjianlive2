package com.seven.movie.search.mvp.model;

import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.search.mvp.contract.SearchFilterContract.Model;
import javax.inject.Inject;

@FragmentScope
public class SearchFilterModel extends HBaseModel implements Model {
    @Inject
    public SearchFilterModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
