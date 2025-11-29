package com.seven.movie.pay.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.pay.mvp.model.entity.req.ModifyPasswordq;
import io.reactivex.Observable;

public interface ModifyPasswordContract {

    public interface Model extends IModel {
        Observable<BaseRep> setPassword(ModifyPasswordq modifyPasswordq);
    }

    public interface View extends IView {
        String getPassword();

        void setNoClearDataTwoStep(String str);

        void setTitleText(int i);

        void showOneStep();

        void showThreeStep();

        void showTwoStep();
    }
}
