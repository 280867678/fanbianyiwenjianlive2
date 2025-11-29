package com.seven.movie.player.mvp.presenter;

import android.content.Intent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.player.mvp.contract.DetailPlayerContract;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes3.dex */
public class DetailPlayerPresenter extends HLWBasePresenter<DetailPlayerContract.Model, DetailPlayerContract.View> {
    @Inject
    public DetailPlayerPresenter(DetailPlayerContract.Model model, DetailPlayerContract.View view) {
        super(model, view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePresenter
    public void initParameter(Intent intent) {
        super.initParameter(intent);
    }
}
