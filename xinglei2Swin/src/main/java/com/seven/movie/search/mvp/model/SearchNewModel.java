package com.seven.movie.search.mvp.model;

import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.search.mvp.contract.SearchNewContract.Model;
import javax.inject.Inject;

@FragmentScope
public class SearchNewModel extends HBaseModel implements Model {
    @Inject
    public SearchNewModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
