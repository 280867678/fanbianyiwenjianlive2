package com.seven.movie.splash.mvp.presenter.startuptask;

import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.service.CacheService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.splash.mvp.presenter.base.HTask;
import com.seven.movie.splash.mvp.presenter.base.StartupTaskManager;

/* loaded from: classes4.dex */
public class LoadCacheResTask extends HTask {
    private CacheService mCacheService;

    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    protected boolean isNetTask() {
        return false;
    }

    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    protected int runTaskType() {
        return 2;
    }

    public LoadCacheResTask(StartupTaskManager startupTaskManager) {
        super(StartupTaskManager.StartupTask.LOAD_CACHE_RES_TASK, startupTaskManager);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public void init() {
        super.init();
        this.mCacheService = (CacheService) ARouterUtils.convertServiceForUri(RouterHub.CacheComponent.CACHE_SERVICE);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public void runTask() {
        super.runTask();
        loadMovieCache();
        finishSuccessTask();
    }

    private void loadMovieCache() {
        this.mCacheService.initScanMovie();
    }
}
