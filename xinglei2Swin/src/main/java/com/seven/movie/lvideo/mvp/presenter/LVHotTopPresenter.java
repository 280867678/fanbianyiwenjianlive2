package com.seven.movie.lvideo.mvp.presenter;

import android.content.Intent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.lvideo.mvp.contract.LVHotTopContract$Model;
import com.seven.movie.lvideo.mvp.contract.LVHotTopContract$View;
import com.seven.movie.lvideo.mvp.model.entity.SortRankRule;
import javax.inject.Inject;

@ActivityScope
public class LVHotTopPresenter extends HLWBasePresenter<LVHotTopContract$Model, LVHotTopContract$View> {
    int type;

    @Inject
    public LVHotTopPresenter(LVHotTopContract$Model lVHotTopContract$Model, LVHotTopContract$View lVHotTopContract$View) {
        super(lVHotTopContract$Model, lVHotTopContract$View);
    }

    public void init(Intent intent) {
        if (intent != null) {
            this.type = intent.getIntExtra("type", SortRankRule.TYPE_PLAY);
            ((LVHotTopContract$View) this.mRootView).initTitle(this.type);
        }
        super.init(intent);
    }
}
