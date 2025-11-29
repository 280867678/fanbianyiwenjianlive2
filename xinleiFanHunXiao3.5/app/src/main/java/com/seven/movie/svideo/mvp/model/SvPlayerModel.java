package com.seven.movie.svideo.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.svideo.mvp.contract.SvPlayerContract;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes4.dex */
public class SvPlayerModel extends HBaseModel implements SvPlayerContract.Model {
    @Inject
    public SvPlayerModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
