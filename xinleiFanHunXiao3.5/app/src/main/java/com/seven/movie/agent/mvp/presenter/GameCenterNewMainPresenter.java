package com.seven.movie.agent.mvp.presenter;

import android.content.Intent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.agent.mvp.contract.GameCenterNewMainContract;
import com.seven.movie.common.base.HLWBasePresenter;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes9.dex */
public class GameCenterNewMainPresenter extends HLWBasePresenter<GameCenterNewMainContract.Model, GameCenterNewMainContract.View> {
    @Inject
    public GameCenterNewMainPresenter(GameCenterNewMainContract.Model model, GameCenterNewMainContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        super.init(intent);
    }
}
