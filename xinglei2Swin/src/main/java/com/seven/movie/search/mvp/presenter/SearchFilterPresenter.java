package com.seven.movie.search.mvp.presenter;

import android.os.Bundle;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.search.mvp.contract.SearchFilterContract.Model;
import com.seven.movie.search.mvp.contract.SearchFilterContract.View;
import javax.inject.Inject;

@FragmentScope
public class SearchFilterPresenter extends HLWBasePresenter<Model, View> {
    private int type;

    public int getType() {
        return this.type;
    }

    @Inject
    public SearchFilterPresenter(Model model, View view) {
        super(model, view);
    }

    public void init(Bundle bundle) {
        super.init(bundle);
        this.type = bundle.getInt("type", 1);
        bundle = this.type;
        if (!(bundle == 21 || bundle == 22 || bundle == 23)) {
            if (bundle != 24) {
                ((View) this.mRootView).showHLWFragment();
                return;
            }
        }
        ((View) this.mRootView).showPMFragment();
    }
}
