package com.seven.movie.cachemovie.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.cachemovie.mvp.contract.DownloadingContract;
import com.seven.movie.common.model.HBaseModel;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes9.dex */
public class DownloadingModel extends HBaseModel implements DownloadingContract.Model {
    @Inject
    public DownloadingModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
