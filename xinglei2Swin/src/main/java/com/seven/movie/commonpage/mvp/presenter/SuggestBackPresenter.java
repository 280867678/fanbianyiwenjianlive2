package com.seven.movie.commonpage.mvp.presenter;

import android.app.Application;
import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonpage.mvp.contract.SuggestBackContract$Model;
import com.seven.movie.commonpage.mvp.contract.SuggestBackContract$View;
import javax.inject.Inject;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

@ActivityScope
public class SuggestBackPresenter extends HLWBasePresenter<SuggestBackContract$Model, SuggestBackContract$View> {
    @Inject
    AppManager mAppManager;
    @Inject
    Application mApplication;
    @Inject
    RxErrorHandler mErrorHandler;
    @Inject
    ImageLoader mImageLoader;

    @Inject
    public SuggestBackPresenter(SuggestBackContract$Model suggestBackContract$Model, SuggestBackContract$View suggestBackContract$View) {
        super(suggestBackContract$Model, suggestBackContract$View);
    }

    public void onDestroy() {
        super.onDestroy();
        this.mErrorHandler = null;
        this.mAppManager = null;
        this.mImageLoader = null;
        this.mApplication = null;
    }
}
