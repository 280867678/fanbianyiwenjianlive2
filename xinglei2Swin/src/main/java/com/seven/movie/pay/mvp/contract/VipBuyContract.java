package com.seven.movie.pay.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;

public interface VipBuyContract {

    public interface Model extends IModel {
    }

    public interface View extends IView {
        void initTabView();

        void showNodata(boolean z);
    }
}
