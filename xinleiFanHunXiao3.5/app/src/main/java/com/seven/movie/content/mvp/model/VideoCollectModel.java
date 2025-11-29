package com.seven.movie.content.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.content.mvp.contract.VideoCollectContract;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes11.dex */
public class VideoCollectModel extends HBaseModel implements VideoCollectContract.Model {
    @Inject
    public VideoCollectModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
