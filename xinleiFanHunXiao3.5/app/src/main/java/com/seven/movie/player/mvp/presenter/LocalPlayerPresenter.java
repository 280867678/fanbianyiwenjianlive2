package com.seven.movie.player.mvp.presenter;

import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.service.CacheService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.player.mvp.contract.LocalPlayerContract;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes3.dex */
public class LocalPlayerPresenter extends HLWBasePresenter<LocalPlayerContract.Model, LocalPlayerContract.View> {
    public CacheService mCacheService = (CacheService) ARouterUtils.convertServiceForUri(RouterHub.CacheComponent.CACHE_SERVICE);

    @Inject
    public LocalPlayerPresenter(LocalPlayerContract.Model model, LocalPlayerContract.View view) {
        super(model, view);
    }
}
