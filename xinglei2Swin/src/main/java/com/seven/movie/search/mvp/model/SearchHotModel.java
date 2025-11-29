package com.seven.movie.search.mvp.model;

import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.search.mvp.contract.SearchHotContract.Model;
import javax.inject.Inject;

@FragmentScope
public class SearchHotModel extends HBaseModel implements Model {
    @Inject
    public SearchHotModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
