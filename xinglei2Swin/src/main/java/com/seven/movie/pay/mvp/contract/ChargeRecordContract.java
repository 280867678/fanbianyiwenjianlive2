package com.seven.movie.pay.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;

public interface ChargeRecordContract {

    public interface Model extends IModel {
    }

    public interface View extends IView {
        void setCurrent(int i);

        void setIndex(int i, String str);
    }
}
