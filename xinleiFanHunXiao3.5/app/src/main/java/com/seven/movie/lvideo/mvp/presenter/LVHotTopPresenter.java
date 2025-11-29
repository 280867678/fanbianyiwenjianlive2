package com.seven.movie.lvideo.mvp.presenter;

import android.content.Intent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.lvideo.mvp.contract.LVHotTopContract;
import com.seven.movie.lvideo.mvp.model.entity.SortRankRule;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes14.dex */
public class LVHotTopPresenter extends HLWBasePresenter<LVHotTopContract.Model, LVHotTopContract.View> {
    int type;

    @Inject
    public LVHotTopPresenter(LVHotTopContract.Model model, LVHotTopContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        if (intent != null) {
            this.type = intent.getIntExtra("type", SortRankRule.TYPE_PLAY);
            ((LVHotTopContract.View) this.mRootView).initTitle(this.type);
        }
        super.init(intent);
    }
}
