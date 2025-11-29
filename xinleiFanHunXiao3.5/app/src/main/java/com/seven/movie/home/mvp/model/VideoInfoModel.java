package com.seven.movie.home.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.home.mvp.contract.VideoInfoContract;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes12.dex */
public class VideoInfoModel extends HBaseModel implements VideoInfoContract.Model {
    @Inject
    public VideoInfoModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
