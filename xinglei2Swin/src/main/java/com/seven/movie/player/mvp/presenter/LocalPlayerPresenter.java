package com.seven.movie.player.mvp.presenter;

import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.RouterHub.CacheComponent;
import com.seven.movie.commonservice.cache.service.CacheService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.player.mvp.contract.LocalPlayerContract$View;
import com.seven.movie.player.mvp.contract.LocalPlayerContract.Model;
import javax.inject.Inject;

@ActivityScope
public class LocalPlayerPresenter extends HLWBasePresenter<Model, LocalPlayerContract$View> {
    public CacheService mCacheService = ((CacheService) ARouterUtils.convertServiceForUri(CacheComponent.CACHE_SERVICE));

    @Inject
    public LocalPlayerPresenter(Model model, LocalPlayerContract$View localPlayerContract$View) {
        super(model, localPlayerContract$View);
    }
}
