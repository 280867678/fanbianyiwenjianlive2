package com.seven.movie.lvideo.mvp.presenter;

import android.content.Intent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.lvideo.mvp.contract.TitleLVideoContract$Model;
import com.seven.movie.lvideo.mvp.contract.TitleLVideoContract$View;
import javax.inject.Inject;

@FragmentScope
public class TitleLVideoPresenter extends HLWBasePresenter<TitleLVideoContract$Model, TitleLVideoContract$View> {
    @Inject
    public TitleLVideoPresenter(TitleLVideoContract$Model titleLVideoContract$Model, TitleLVideoContract$View titleLVideoContract$View) {
        super(titleLVideoContract$Model, titleLVideoContract$View);
    }

    public void initData(Intent intent) {
        super.initParameter(intent);
        if (intent != null) {
            ((TitleLVideoContract$View) this.mRootView).setTitle(intent.getStringExtra(ApiConstant.DATA));
        }
    }
}
