package com.seven.movie.search.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;

public interface SearchFilterContract {

    public interface Model extends IModel {
    }

    public interface View extends IView {
        void showHLWFragment();

        void showPMFragment();
    }
}
