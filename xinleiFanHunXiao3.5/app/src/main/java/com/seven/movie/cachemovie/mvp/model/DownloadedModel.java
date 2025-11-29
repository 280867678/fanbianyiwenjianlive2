package com.seven.movie.cachemovie.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.cachemovie.mvp.contract.DownloadedContract;
import com.seven.movie.common.model.HBaseModel;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes9.dex */
public class DownloadedModel extends HBaseModel implements DownloadedContract.Model {
    @Inject
    public DownloadedModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
