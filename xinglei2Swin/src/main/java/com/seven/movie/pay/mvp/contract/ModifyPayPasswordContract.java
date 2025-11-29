package com.seven.movie.pay.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.pay.mvp.model.entity.req.SendCodeq;
import io.reactivex.Observable;

public interface ModifyPayPasswordContract {

    public interface Model extends IModel {
        Observable<BaseRep> checkSmsCaptcha(SendCodeq sendCodeq);

        Observable<BaseRep> getSendCode(SendCodeq sendCodeq);
    }

    public interface View extends IView {
        boolean isUserVerficationViewNull();

        void setSuccess();

        void setTitle(String str);

        void setTitleText(int i);

        void setUserVerificationBackground(int i);

        void setUserVerificationEnable(boolean z);

        void setUserVerificationText(String str);
    }
}
