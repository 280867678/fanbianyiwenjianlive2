package com.seven.movie.svideo.mvp.presenter;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.svideo.mvp.contract.SVideoClassifyListContract;
import com.seven.movie.svideo.mvp.p109ui.activity.SVideoClassifyListActivity;
import javax.inject.Inject;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

@ActivityScope
/* loaded from: classes4.dex */
public class SVideoClassifyListPresenter extends HLWBasePresenter<SVideoClassifyListContract.Model, SVideoClassifyListContract.View> {
    @Inject
    AppManager mAppManager;
    @Inject
    Application mApplication;
    @Inject
    RxErrorHandler mErrorHandler;
    @Inject
    ImageLoader mImageLoader;

    @Inject
    public SVideoClassifyListPresenter(SVideoClassifyListContract.Model model, SVideoClassifyListContract.View view) {
        super(model, view);
    }

    public static void startActivity(Context context) {
        context.startActivity(new Intent(context, SVideoClassifyListActivity.class));
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void onDestroy() {
        super.onDestroy();
        this.mErrorHandler = null;
        this.mAppManager = null;
        this.mImageLoader = null;
        this.mApplication = null;
    }
}
