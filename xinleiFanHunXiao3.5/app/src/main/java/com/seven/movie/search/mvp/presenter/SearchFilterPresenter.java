package com.seven.movie.search.mvp.presenter;

import android.os.Bundle;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.search.mvp.contract.SearchFilterContract;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes3.dex */
public class SearchFilterPresenter extends HLWBasePresenter<SearchFilterContract.Model, SearchFilterContract.View> {
    private int type;

    public int getType() {
        return this.type;
    }

    @Inject
    public SearchFilterPresenter(SearchFilterContract.Model model, SearchFilterContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
        this.type = bundle.getInt("type", 1);
        int i = this.type;
        if (i == 21 || i == 22 || i == 23 || i == 24) {
            ((SearchFilterContract.View) this.mRootView).showPMFragment();
        } else {
            ((SearchFilterContract.View) this.mRootView).showHLWFragment();
        }
    }
}
