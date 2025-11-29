package com.seven.movie.lvideo.mvp.presenter;

import android.content.Intent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.lvideo.mvp.contract.TitleLVideoContract;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes14.dex */
public class TitleLVideoPresenter extends HLWBasePresenter<TitleLVideoContract.Model, TitleLVideoContract.View> {
    @Inject
    public TitleLVideoPresenter(TitleLVideoContract.Model model, TitleLVideoContract.View view) {
        super(model, view);
    }

    public void initData(Intent intent) {
        super.initParameter(intent);
        if (intent != null) {
            ((TitleLVideoContract.View) this.mRootView).setTitle(intent.getStringExtra(ApiConstant.DATA));
        }
    }
}
